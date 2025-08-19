package Y;

import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.livesdk.chatroom.LivePlayFragment;
import io.reactivex.functions.Consumer;

/* loaded from: classes23.dex */
public class AConsumerS173S0000000_2 implements Consumer {
    public final int $t;

    public static final void accept$2(AConsumerS173S0000000_2 aConsumerS173S0000000_2, Object obj) {
        ALogger.e("LinkInRoomGuestCancelApplyDialog", "LinkAudienceApi#getUserWaitingRankPosition()失败", (Throwable) obj);
    }

    public static final void accept$3(AConsumerS173S0000000_2 aConsumerS173S0000000_2, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
    }

    public static final void accept$4(AConsumerS173S0000000_2 aConsumerS173S0000000_2, Object obj) {
        ALogger.e("handleSkinInfo", (Throwable) obj);
    }

    public static final void accept$5(AConsumerS173S0000000_2 aConsumerS173S0000000_2, Object obj) {
        LivePlayFragment.lambda$initRtcSeiWatcher$35((Throwable) obj);
    }

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        switch (this.$t) {
            case 0:
                accept$0(this, obj);
                break;
            case 1:
                RxUtil.LIZ;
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
        }
    }

    public AConsumerS173S0000000_2(int i) {
        this.$t = i;
    }

    public static final void accept$0(AConsumerS173S0000000_2 aConsumerS173S0000000_2, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
    }

    public static final void accept$8(AConsumerS173S0000000_2 aConsumerS173S0000000_2, Object obj) {
        ALogger.e("handleSkinInfo", (Throwable) obj);
    }

    public static final void accept$6(AConsumerS173S0000000_2 aConsumerS173S0000000_2, Object obj) {
        ALogger.e("RoomMessageBusiness", ((Throwable) obj).getMessage());
    }

    public static final void accept$7(AConsumerS173S0000000_2 aConsumerS173S0000000_2, Object obj) {
        ALogger.e("RoomGameNode", ((Throwable) obj).getMessage());
    }

    public static final void accept$9(AConsumerS173S0000000_2 aConsumerS173S0000000_2, Object obj) {
        ALogger.e("CastScreenRoomBusiness", ((Throwable) obj).getMessage());
    }
}
