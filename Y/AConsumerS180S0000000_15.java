package Y;

import X.C0Q7A;
import X.C309360Bxj;
import X.C312290C5w;
import X.C944660aa5;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.NewBroadcastMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.functions.Consumer;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public class AConsumerS180S0000000_15 implements Consumer {
    public final int $t;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        switch (this.$t) {
            case 0:
                NewBroadcastMonitor.LJIIIZ(NewBroadcastMonitor.SERVICE.SERVICE_ANCHOR_CANCEL_EDUCATION);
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
            case 4:
                accept$4(this, obj);
                break;
            case 5:
                accept$5(this, obj);
                break;
            case 6:
                accept$6(this, obj);
                break;
            case 7:
                accept$7(this, obj);
                break;
            case 8:
                accept$8(this, obj);
                break;
            case 9:
                accept$9(this, obj);
                break;
            case 10:
                accept$10(this, obj);
                break;
            case 11:
                accept$11(this, obj);
                break;
            case 12:
                accept$12(this, obj);
                break;
        }
    }

    public AConsumerS180S0000000_15(int i) {
        this.$t = i;
    }

    public static final void accept$2(AConsumerS180S0000000_15 aConsumerS180S0000000_15, Object obj) {
        ALogger.e("StartLivePreviewFragment", (Throwable) obj);
    }

    public static final void accept$3(AConsumerS180S0000000_15 aConsumerS180S0000000_15, Object obj) {
        ALogger.e("StartLivePreviewFragment", (Throwable) obj);
    }

    public static final void accept$4(AConsumerS180S0000000_15 aConsumerS180S0000000_15, Object obj) {
        ALogger.e("VoiceRoomVideoView", (Throwable) obj);
    }

    public static final void accept$5(AConsumerS180S0000000_15 aConsumerS180S0000000_15, Object obj) {
        ALogger.e("VideoTalkLinkView", (Throwable) obj);
    }

    public static final void accept$6(AConsumerS180S0000000_15 aConsumerS180S0000000_15, Object obj) {
        ALogger.e("ttlive_link_video", (Throwable) obj);
    }

    public static final void accept$7(AConsumerS180S0000000_15 aConsumerS180S0000000_15, Object obj) {
        ALogger.e("LinkVideo2View", (Throwable) obj);
    }

    public static final void accept$9(AConsumerS180S0000000_15 aConsumerS180S0000000_15, Object obj) {
        ALogger.e(C0Q7A.V, "subscribe SceneEvent error");
    }

    public static final void accept$10(AConsumerS180S0000000_15 aConsumerS180S0000000_15, Object obj) {
        Throwable obj2 = (Throwable) obj;
        Intrinsics.checkNotNullParameter(obj2, "obj");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(obj2);
    }

    public static final void accept$12(AConsumerS180S0000000_15 aConsumerS180S0000000_15, Object obj) {
        ALogger.stacktrace(6, "LiveNtpUtil", ((Throwable) obj).getStackTrace());
    }

    public static final void accept$1(AConsumerS180S0000000_15 aConsumerS180S0000000_15, Object obj) {
        C944660aa5 c944660aa5LIZIZ = NewBroadcastMonitor.LIZIZ(NewBroadcastMonitor.SERVICE.SERVICE_ANCHOR_CANCEL_EDUCATION);
        c944660aa5LIZIZ.LJIILL((Throwable) obj);
        c944660aa5LIZIZ.LIZ().LIZ();
    }

    public static final void accept$11(AConsumerS180S0000000_15 aConsumerS180S0000000_15, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NTP time update result: ");
        sb.append(obj);
        ALogger.i("LiveNtpUtil", StringBuilderCache.release(sb));
    }

    public static final void accept$8(AConsumerS180S0000000_15 aConsumerS180S0000000_15, Object obj) {
        if (((C312290C5w) obj).LIZ == 0 && C309360Bxj.LJIIJ().oc() != null && C309360Bxj.LJIIJ().oc().getValue() != null) {
            C309360Bxj.LJIIJ().oc().getValue().H1(26);
            ALogger.i(C0Q7A.V, "[LinkmicIconDoubleCheck] radioWidget load refresh icon");
        }
    }
}
