package Y;

import X.C0B2A;
import X.C0B2H;
import X.C0C7H;
import X.C271440Adf;
import X.C285770B1w;
import X.C286130B3g;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.interact.audience.fragment.InteractAudienceSettingFragment;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import io.reactivex.functions.Consumer;
import t.TimonTransmit;

/* loaded from: classes52.dex */
public class AConsumerS176S0000000_6 implements Consumer {
    public final int $t;

    public static final void accept$0(AConsumerS176S0000000_6 aConsumerS176S0000000_6, Object obj) {
    }

    public static final void accept$13(AConsumerS176S0000000_6 aConsumerS176S0000000_6, Object obj) {
    }

    public static final void accept$4(AConsumerS176S0000000_6 aConsumerS176S0000000_6, Object obj) {
    }

    public static final void accept$5(AConsumerS176S0000000_6 aConsumerS176S0000000_6, Object obj) {
        InteractAudienceSettingFragment.lambda$onCreate$2((Throwable) obj);
    }

    public static final void accept$7(AConsumerS176S0000000_6 aConsumerS176S0000000_6, Object obj) {
    }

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
                C271440Adf.J5;
                break;
            case 9:
                accept$9(this, obj);
                break;
            case 10:
                accept$10(this, obj);
                break;
            case 11:
                C271440Adf.J5;
                break;
            case 12:
                C286130B3g.f1378Y;
                break;
            case 13:
                accept$13(this, obj);
                break;
            case 14:
                accept$14(this, obj);
                break;
            case 15:
                C0B2H.s;
                break;
            case 16:
                accept$16(this, obj);
                break;
        }
    }

    public AConsumerS176S0000000_6(int i) {
        this.$t = i;
    }

    public static final void accept$1(AConsumerS176S0000000_6 aConsumerS176S0000000_6, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
    }

    public static final void accept$14(AConsumerS176S0000000_6 aConsumerS176S0000000_6, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
    }

    public static final void accept$16(AConsumerS176S0000000_6 aConsumerS176S0000000_6, Object obj) {
        ALogger.e("MultiRoomIdListProvider", (Throwable) obj);
    }

    public static final void accept$2(AConsumerS176S0000000_6 aConsumerS176S0000000_6, Object obj) {
        ALogger.e("LiveBroadcastFragment", (Throwable) obj);
    }

    public static final void accept$3(AConsumerS176S0000000_6 aConsumerS176S0000000_6, Object obj) {
        ALogger.e("InteractAudienceContainerFragment LinkmicAudienceListError", (Throwable) obj);
    }

    public static final void accept$6(AConsumerS176S0000000_6 aConsumerS176S0000000_6, Object obj) {
        ALogger.w("LinkControlPresenter", "cancel_prepare_apply request error", (Throwable) obj);
        C0C7H.LJIIJ().LJIILL(0);
    }

    public static final void accept$9(AConsumerS176S0000000_6 aConsumerS176S0000000_6, Object obj) {
        TextView textView = ((C285770B1w) obj).LIZLLL;
        ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(textView, "width", textView.getWidth(), 0);
        objectAnimatorOfInt.setDuration(150L);
        objectAnimatorOfInt.start();
    }

    public static final void accept$10(AConsumerS176S0000000_6 aConsumerS176S0000000_6, Object obj) {
        final C0B2A c0b2a = (C0B2A) obj;
        ValueAnimator valueAnimator = c0b2a.LJIILLIIL;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (RoomContext.vo1() != null && RoomContext.vo1().Tn1()) {
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(c0b2a.LIZLLL.getWidth(), 0);
            c0b2a.LJIILLIIL = valueAnimatorOfInt;
            valueAnimatorOfInt.addUpdateListener(new AUListenerS193S0100000_6(c0b2a, 5));
        } else {
            TextView textView = c0b2a.LIZLLL;
            c0b2a.LJIILLIIL = ObjectAnimator.ofInt(textView, "width", textView.getWidth(), 0);
        }
        c0b2a.LJIILLIIL.setDuration(150L);
        c0b2a.LJIILLIIL.start();
        TimonTransmit.android_animation_Animator_addListener(c0b2a.LJIILLIIL, new AnimatorListenerAdapter() { // from class: X.0B2B
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                super.onAnimationCancel(animator);
                animator.removeAllListeners();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                c0b2a.LJI(150);
            }
        });
    }
}
