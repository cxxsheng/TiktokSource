package Y;

import X.C2301661EwL;
import X.C979103lS;
import android.animation.ValueAnimator;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.c2feed.helper.C2MoveAnimHelper;
import com.ss.android.ugc.aweme.c2feed.helper.C2OtherEntranceViewModel;
import com.ss.android.ugc.aweme.fund.redpacket.widget.DetailPasswordSendLayout;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.shortvideo.widget.live.LiveAnimation;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public class AUListenerS233S0200000_46 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.$t) {
            case 0:
                onAnimationUpdate$0(this, valueAnimator);
                break;
            case 1:
                onAnimationUpdate$1(this, valueAnimator);
                break;
            case 2:
                onAnimationUpdate$2(this, valueAnimator);
                break;
        }
    }

    public static final void onAnimationUpdate$0(AUListenerS233S0200000_46 aUListenerS233S0200000_46, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        ((C2OtherEntranceViewModel) aUListenerS233S0200000_46.l0).ll1((FragmentActivity) aUListenerS233S0200000_46.l1, ((Float) animatedValue).floatValue(), C2MoveAnimHelper.ScaleRule.BOTTOM_CENTER);
    }

    public static final void onAnimationUpdate$2(AUListenerS233S0200000_46 aUListenerS233S0200000_46, ValueAnimator valueAnimator) {
        float f;
        float f2;
        Intrinsics.checkNotNullParameter(valueAnimator, "<unused var>");
        Object animatedValue = ((ValueAnimator) aUListenerS233S0200000_46.l0).getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        float f3 = 1.0f;
        if (iIntValue < 200) {
            f = iIntValue / CameraPositionSearchWaitTime.DEFAULT;
            f2 = iIntValue / CameraPositionSearchWaitTime.DEFAULT;
        } else {
            f = 1.0f;
            f2 = 1.0f;
        }
        if (iIntValue < 50) {
            f3 = 0.0f;
        } else if (iIntValue < 300) {
            f3 = (iIntValue - 50) / 250;
        }
        LiveAnimation liveAnimation = (LiveAnimation) aUListenerS233S0200000_46.l1;
        C2301661EwL c2301661EwL = new C2301661EwL(f, f2, f3, 24);
        liveAnimation.getClass();
        liveAnimation.LJIIJ = c2301661EwL;
        ((LiveAnimation) aUListenerS233S0200000_46.l1).LIZ.invoke();
    }

    public static final void onAnimationUpdate$1(AUListenerS233S0200000_46 aUListenerS233S0200000_46, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        if (iIntValue >= 90) {
            DetailPasswordSendLayout detailPasswordSendLayout = (DetailPasswordSendLayout) aUListenerS233S0200000_46.l0;
            if (!detailPasswordSendLayout.LJIIJJI) {
                Boolean value = detailPasswordSendLayout.LJIIIIZZ().getValue();
                Boolean bool = Boolean.TRUE;
                if (!Intrinsics.areEqual(value, bool)) {
                    DetailPasswordSendLayout detailPasswordSendLayout2 = (DetailPasswordSendLayout) aUListenerS233S0200000_46.l0;
                    detailPasswordSendLayout2.LJIIJJI = true;
                    Boolean value2 = detailPasswordSendLayout2.LJIIIIZZ().getValue();
                    if (value2 == null) {
                        ((ValueAnimator) aUListenerS233S0200000_46.l1).pause();
                        C979103lS.LIZ(((DetailPasswordSendLayout) aUListenerS233S0200000_46.l0).LJIIIIZZ(), ((DetailPasswordSendLayout) aUListenerS233S0200000_46.l0).LJIIIIZZ, new AObjectS158S0100000_20((ValueAnimator) aUListenerS233S0200000_46.l1, 51));
                        return;
                    } else if (Intrinsics.areEqual(value2, Boolean.FALSE)) {
                        ((ValueAnimator) aUListenerS233S0200000_46.l1).cancel();
                        return;
                    } else {
                        if (Intrinsics.areEqual(value2, bool)) {
                            ((DetailPasswordSendLayout) aUListenerS233S0200000_46.l0).LIZLLL().setProgress(iIntValue);
                            return;
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                }
            }
        }
        ((DetailPasswordSendLayout) aUListenerS233S0200000_46.l0).LIZLLL().setProgress(iIntValue);
    }

    public AUListenerS233S0200000_46(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
