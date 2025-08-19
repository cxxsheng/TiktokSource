package X;

import android.os.Message;
import com.bytedance.android.xr.chatroom.data.server.ServerRoom;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0xEA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1815190xEA {
    public long LIZ;
    public long LIZIZ;
    public long LIZJ;
    public int LIZLLL;
    public int LJ;
    public int LJFF;
    public long LJI;
    public long LJII;
    public long LJIIIIZZ;
    public long LJIIIZ;
    public long LJIIJ;
    public long LJIIJJI;
    public long LJIIL;
    public long LJIILIIL;
    public boolean LJIILJJIL;
    public final C0H4J LJIILL;

    public C1815190xEA() {
        TransmitHandler transmitHandler = new TransmitHandler(this) { // from class: X.0H4J
            public final WeakReference<C1815190xEA> r;

            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            {
                Intrinsics.checkNotNullParameter(this, "feedPointRef");
                this.r = new WeakReference<>(this);
            }

            public final void LJI(Message msg) {
                WeakReference<C1815190xEA> weakReference;
                C1815190xEA c1815190xEA;
                Intrinsics.checkNotNullParameter(msg, "msg");
                WeakReference<C1815190xEA> weakReference2 = this.r;
                if (weakReference2 != null && weakReference2.get() != null && msg.what == 1002 && (weakReference = this.r) != null && (c1815190xEA = weakReference.get()) != null) {
                    c1815190xEA.LJFF++;
                    QmiHandler.removeMessages2(c1815190xEA.LJIILL, 1002);
                    c1815190xEA.LJIILL.sendEmptyMessageDelayed(1002, 2000L);
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "XrFeedPointInfo_<init>_feedShareMsgHandler");
        this.LJIILL = (C0H4J) transmitHandler;
    }

    public final void LIZ() {
        C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "[xr_feed] XrFeedShareManager", "startSEIMonitor ========>>>  SEI monitor start", 1);
        this.LIZLLL = 0;
        this.LJ = 0;
        this.LJFF = 0;
        if (this.LJI == 0) {
            this.LJI = System.currentTimeMillis();
        }
        sendEmptyMessage(1002);
    }

    public final void LIZIZ(ServerRoom serverRoom) {
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stopSEIMonitor <<<========  SEI monitor stop current =");
        sb.append(System.currentTimeMillis());
        sb.append(",mSEIMonitorStartTime=");
        sb.append(this.LJI);
        String roomId = null;
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_feed] XrFeedShareManager", StringBuilderCache.release(sb), 1);
        QmiHandler.removeMessages2(this.LJIILL, 1002);
        C1817530xHw c1817530xHw = C1817530xHw.LIZ;
        if (serverRoom != null) {
            roomId = serverRoom.getRoomId();
        }
        Long lValueOf = Long.valueOf(System.currentTimeMillis() - this.LJI);
        Integer numValueOf = Integer.valueOf(this.LIZLLL);
        Integer numValueOf2 = Integer.valueOf(this.LJ);
        Integer numValueOf3 = Integer.valueOf(this.LJFF);
        JSONObject jSONObject = new JSONObject();
        c1817530xHw.getClass();
        if (roomId != null) {
            try {
                jSONObject.put("room_id", roomId);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.x.fus.fee5.fee8", "lfeshseista12", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        if (lValueOf != null) {
            jSONObject.put("duration", lValueOf.longValue());
        }
        if (numValueOf3 != null) {
            jSONObject.put("sei_monitor_count", numValueOf3.intValue());
        }
        if (numValueOf != null) {
            jSONObject.put("sei_valid_count", numValueOf.intValue());
        }
        if (numValueOf2 != null) {
            jSONObject.put("rtm_valid_count", numValueOf2.intValue());
        }
        C1817530xHw.LJI("rtv_feed_share_sei_statistics", jSONObject);
        this.LJI = 0L;
    }
}
