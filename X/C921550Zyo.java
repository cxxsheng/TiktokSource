package X;

import android.os.Message;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.exception.ApiException;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.api.IRoomModuleService;
import com.bytedance.android.livesdk.chatroom.detail.ILivePingController;
import com.bytedance.android.livesdk.config.AUDIENCE_PING_INTERVAL;
import com.bytedance.android.livesdk.config.LIVE_PING_AUDIENCE_OPTIMIZE;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.ping.PingResult;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.google.gson.Gson;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;

/* renamed from: X.0Zyo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C921550Zyo implements WeakHandler.IHandler, ILivePingController {
    public final long a;
    public final WeakHandler b;
    public final long c;
    public final long d;
    public final boolean e;
    public final ILivePingController.PingListener f;
    public boolean g;
    public final Gson h;
    public long i;
    public final DataCenter j;

    @Override // com.bytedance.android.livesdk.chatroom.detail.ILivePingController
    public final void start() {
        if (this.g) {
            return;
        }
        this.g = true;
        LIZ(true);
    }

    @Override // com.bytedance.android.livesdk.chatroom.detail.ILivePingController
    public final void stop() {
        if (!this.g) {
            return;
        }
        this.g = false;
        QmiHandler.removeCallbacksAndMessages2(this.b, null);
    }

    public final void LIZ(boolean z) {
        boolean z2;
        if (this.g && this.f.onPingCheck() && ServiceManager.getService(IRoomModuleService.class) != null) {
            if (z && LIVE_PING_AUDIENCE_OPTIMIZE.INSTANCE.getValue().booleanValue()) {
                this.i = this.a;
            } else {
                ((IRoomModuleService) ServiceManager.getService(IRoomModuleService.class)).getRoomManager().sendPlayingPing(this.b, this.c, this.d, this.e, 7, this.j);
            }
            LIVE_PING_AUDIENCE_OPTIMIZE live_ping_audience_optimize = LIVE_PING_AUDIENCE_OPTIMIZE.INSTANCE;
            if ((live_ping_audience_optimize.getValue().booleanValue() || this.i < AUDIENCE_PING_INTERVAL.INSTANCE.getValue().intValue()) && !live_ping_audience_optimize.getValue().booleanValue()) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (this.i > 0 && z2) {
                C921520Zyl c921520Zyl = C921520Zyl.a;
                DataCenter dataCenter = this.j;
                c921520Zyl.getClass();
                if (dataCenter == null || !C921520Zyl.LJI((Room) dataCenter.get("data_room", (String) null))) {
                    this.b.sendMessageDelayed(this.b.obtainMessage(8), this.i * 1000);
                }
            }
            C04RE.LIZ(1, "send", this.i, new HashMap());
            return;
        }
        stop();
        C04RE.LIZ(1, "stop", this.i, new HashMap());
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        String string;
        if (!this.g) {
            return;
        }
        int i = message.what;
        if (i != 7) {
            if (i == 8) {
                LIZ(false);
                return;
            }
            return;
        }
        Object obj = message.obj;
        if (obj == null) {
            string = "";
        } else {
            string = obj.toString();
        }
        long j = this.i;
        HashMap map = new HashMap();
        map.put(MiPushMessage.KEY_EXTRA, string);
        C04RE.LIZ(0, "result", j, map);
        if (obj instanceof ApiServerException) {
            int errorCode = ((ApiException) obj).getErrorCode();
            if (30001 != errorCode && 30003 != errorCode && 30004 != errorCode) {
                if (50002 != errorCode) {
                    return;
                }
                this.f.onUserNotInRoom();
                return;
            }
            this.f.onPingError(errorCode);
            return;
        }
        if (!(obj instanceof PingResult)) {
            return;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        ALogger.json(2, "pingresult", GsonProtectorUtils.toJson(this.h, obj));
        ALogger.v("pingresultCostTime", new InterfaceC212618182j() { // from class: X.0Zyp
            @Override // X.InterfaceC212618182j
            public final String generate() {
                return String.valueOf(System.currentTimeMillis() - jCurrentTimeMillis);
            }
        });
        PingResult pingResult = (PingResult) obj;
        this.i = pingResult.getNextPingInterval();
        if (4 == pingResult.getRoomStatus() && pingResult.getRoomId() == this.c) {
            this.f.onRoomFinished();
        } else if (pingResult.getMosaicStatus() != 0) {
            this.f.onIllegal(pingResult.getRoomId(), pingResult.getMosaicStatus());
        }
        if (ServiceManager.getService(IRoomModuleService.class) == null) {
            return;
        }
        C921520Zyl c921520Zyl = C921520Zyl.a;
        DataCenter dataCenter = this.j;
        c921520Zyl.getClass();
        if (dataCenter == null || !C921520Zyl.LJI((Room) dataCenter.get("data_room", (String) null))) {
            return;
        }
        QmiHandler.removeMessages2(this.b, 8);
        WeakHandler weakHandler = this.b;
        weakHandler.sendMessageDelayed(weakHandler.obtainMessage(8), this.i * 1000);
    }

    public C921550Zyo(long j, long j2, boolean z, ILivePingController.PingListener pingListener, DataCenter dataCenter, long j3) {
        WeakHandler weakHandler = new WeakHandler(this);
        QmiHandler.setName2(weakHandler, "LivePingController_<init>_mHandler");
        this.b = weakHandler;
        this.g = false;
        this.i = AUDIENCE_PING_INTERVAL.INSTANCE.getValue().intValue();
        this.c = j;
        this.d = j2;
        this.e = z;
        this.f = pingListener;
        this.h = GsonHelper.get();
        this.j = dataCenter;
        this.a = j3;
    }
}
