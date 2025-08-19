package Y;

import X.AbstractC212611182c;
import X.C1430760nE7;
import X.C303350Bo2;
import X.C921500Zyj;
import X.C921510Zyk;
import X.C926300a6T;
import X.C941200aUV;
import X.RunnableC941190aUU;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import com.bytedance.android.live.base.exception.ApiException;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.network.CustomApiServerException;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.network.impl.handler.RoomParamHandler;
import com.bytedance.android.livesdk.chatroom.event.LiveEvent;
import com.bytedance.android.livesdk.chatroom.model.EnterRoomExtra;
import com.bytedance.android.livesdk.config.LIVE_ROOM_SIGNATURE_PARAM;
import com.bytedance.android.livesdk.log.LiveTraceLogger;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.model.BackendGeneratedData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.live.feedpage.LiveStateResponse;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.functions.Consumer;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* loaded from: classes16.dex */
public class AConsumerS4S0100100_22 implements Consumer {
    public final int $t;
    public long j1;
    public Object l0;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        switch (this.$t) {
            case 0:
                accept$0(this, obj);
                break;
            case 1:
                accept$1(this, obj);
                break;
            case 2:
                accept$2(this, obj);
                break;
            case 3:
                accept$3(this, obj);
                break;
        }
    }

    public static final void accept$3(AConsumerS4S0100100_22 aConsumerS4S0100100_22, Object obj) {
        long j = aConsumerS4S0100100_22.j1;
        Handler handler = (Handler) aConsumerS4S0100100_22.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("failure: ");
        sb.append(((Throwable) obj).toString());
        ALogger.i("enter_backend", StringBuilderCache.release(sb));
        BackendGeneratedData backendGeneratedData = new BackendGeneratedData();
        backendGeneratedData.roomId = j;
        Message messageObtainMessage = handler.obtainMessage(40);
        messageObtainMessage.obj = backendGeneratedData;
        handler.sendMessage(messageObtainMessage);
    }

    public static final void accept$0(AConsumerS4S0100100_22 aConsumerS4S0100100_22, Object obj) {
        String strRelease;
        R r;
        C926300a6T c926300a6T = (C926300a6T) aConsumerS4S0100100_22.l0;
        C1430760nE7 c1430760nE7 = (C1430760nE7) obj;
        C303350Bo2.LIZ(c926300a6T.a.getId(), aConsumerS4S0100100_22.j1, ProfileManager.VERSION);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reEnterSucc: ");
        sb.append(c926300a6T.a.getId());
        if (c1430760nE7 != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            sb2.append(c1430760nE7.logId);
            strRelease = StringBuilderCache.release(sb2);
        } else {
            strRelease = "";
        }
        sb.append(strRelease);
        c926300a6T.Jg(StringBuilderCache.release(sb));
        if (c1430760nE7 != null && (r = c1430760nE7.extra) != 0 && !TextUtils.isEmpty(((EnterRoomExtra) r).rSignature)) {
            long id = c926300a6T.a.getId();
            String str = ((EnterRoomExtra) c1430760nE7.extra).rSignature;
            LIVE_ROOM_SIGNATURE_PARAM live_room_signature_param = LIVE_ROOM_SIGNATURE_PARAM.INSTANCE;
            if (live_room_signature_param.getValue() != null && live_room_signature_param.getValue().getEnable()) {
                RoomParamHandler.updateRoomSignature(id, str);
            }
        }
    }

    public static final void accept$2(AConsumerS4S0100100_22 aConsumerS4S0100100_22, Object obj) {
        RunnableC941190aUU runnableC941190aUU = (RunnableC941190aUU) aConsumerS4S0100100_22.l0;
        long j = aConsumerS4S0100100_22.j1;
        LiveStateResponse liveStateResponse = (LiveStateResponse) obj;
        runnableC941190aUU.getClass();
        if (!liveStateResponse.LJJLIIIJLJLI().isEmpty()) {
            Set<Long> setKeySet = liveStateResponse.LJJLIIIJLJLI().keySet();
            Map<Long, Long> mapLJJLIIIJLJLI = liveStateResponse.LJJLIIIJLJLI();
            for (Long l : setKeySet) {
                ((HashMap) runnableC941190aUU.g.LIZIZ).put(l, Long.valueOf(j));
                Long l2 = mapLJJLIIIJLJLI.get(l);
                if (l2 == null) {
                    l2 = 0L;
                }
                if (!C941200aUV.LJIIIIZZ.equals(l2)) {
                    ((HashMap) runnableC941190aUU.g.LIZ).put(l, l2);
                } else {
                    ((HashMap) runnableC941190aUU.g.LIZ).remove(l);
                }
            }
        } else {
            ((HashMap) runnableC941190aUU.g.LIZ).put(runnableC941190aUU.b, 0L);
        }
        runnableC941190aUU.LIZ();
    }

    public static final void accept$1(AConsumerS4S0100100_22 aConsumerS4S0100100_22, Object obj) {
        String strRelease;
        C926300a6T c926300a6T = (C926300a6T) aConsumerS4S0100100_22.l0;
        Throwable th = (Throwable) obj;
        C303350Bo2.LIZ(c926300a6T.a.getId(), aConsumerS4S0100100_22.j1, "0");
        if (th != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("reEnterErr: ");
            sb.append(th.getClass().getSimpleName());
            String strRelease2 = "";
            if (!(th instanceof ApiServerException)) {
                strRelease = "";
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                sb2.append(((ApiException) th).getErrorCode());
                strRelease = StringBuilderCache.release(sb2);
            }
            sb.append(strRelease);
            if (th instanceof CustomApiServerException) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                sb3.append(((CustomApiServerException) th).getXTtLogId());
                strRelease2 = StringBuilderCache.release(sb3);
            }
            sb.append(strRelease2);
            c926300a6T.Jg(StringBuilderCache.release(sb));
        }
        if (th instanceof ApiServerException) {
            ApiServerException apiServerException = (ApiServerException) th;
            int errorCode = apiServerException.getErrorCode();
            String prompt = apiServerException.getPrompt();
            C921500Zyj value = C921510Zyk.LIZ.getValue();
            if (value != null && value.LIZIZ()) {
                if (value.LIZJ(errorCode)) {
                    if (TextUtils.isEmpty(prompt)) {
                        prompt = "进入房间失败";
                    }
                    ToastUtil.centerToastBySdk(prompt, 1);
                    RxBus.LIZJ().LIZ(new LiveEvent(63));
                    return;
                }
            } else {
                if (errorCode != 4001047) {
                    if (errorCode >= 30001 && errorCode <= 30006) {
                        if (!TextUtils.isEmpty(prompt)) {
                            ToastUtil.centerToast(prompt, 1);
                        }
                    }
                }
                RxBus.LIZJ().LIZ(new LiveEvent(35));
                return;
            }
        }
        LiveTraceLogger liveTraceLoggerInst = LiveTraceLogger.inst();
        StackTraceElement[] stackTrace = th.getStackTrace();
        liveTraceLoggerInst.getClass();
        AbstractC212611182c.LJIILJJIL(stackTrace, 6);
    }

    public AConsumerS4S0100100_22(long j, Object obj, int i) {
        this.$t = i;
        this.j1 = j;
        this.l0 = obj;
    }
}
