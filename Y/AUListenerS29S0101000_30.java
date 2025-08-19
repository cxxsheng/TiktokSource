package Y;

import X.C1458270nwU;
import X.C1458280nwV;
import android.animation.ValueAnimator;
import android.view.View;
import com.bytedance.android.live.broadcast.floatview.BroadcastFloatWindowManager;
import com.bytedance.android.livesdk.floatwindow.LiveFloatWindow;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public class AUListenerS29S0101000_30 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public int i1;
    public Object l0;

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
            case 3:
                onAnimationUpdate$3(this, valueAnimator);
                break;
            case 4:
                onAnimationUpdate$4(this, valueAnimator);
                break;
        }
    }

    public static final void onAnimationUpdate$0(AUListenerS29S0101000_30 aUListenerS29S0101000_30, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        View rootView = ((C1458270nwU) aUListenerS29S0101000_30.l0).b.get(aUListenerS29S0101000_30.i1).getRootView();
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        rootView.setAlpha(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$1(AUListenerS29S0101000_30 aUListenerS29S0101000_30, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        View rootView = ((C1458270nwU) aUListenerS29S0101000_30.l0).b.get(aUListenerS29S0101000_30.i1).getRootView();
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        rootView.setAlpha(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$2(AUListenerS29S0101000_30 aUListenerS29S0101000_30, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        View rootView = ((C1458280nwV) aUListenerS29S0101000_30.l0).c.get(aUListenerS29S0101000_30.i1).getRootView();
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        rootView.setAlpha(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$3(AUListenerS29S0101000_30 aUListenerS29S0101000_30, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        View rootView = ((C1458280nwV) aUListenerS29S0101000_30.l0).c.get(aUListenerS29S0101000_30.i1).getRootView();
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        rootView.setAlpha(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$4(AUListenerS29S0101000_30 aUListenerS29S0101000_30, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        float f = aUListenerS29S0101000_30.i1 + ((((BroadcastFloatWindowManager) aUListenerS29S0101000_30.l0).LJIIIIZZ - r1) * fFloatValue);
        LiveFloatWindow liveFloatWindowLJI = BroadcastFloatWindowManager.LJI(BroadcastFloatWindowManager.Companion.BroadcastAudioFloatViewConfig.TAG_BROADCAST_FLOAT_MSG_VIEW);
        if (liveFloatWindowLJI != null) {
            liveFloatWindowLJI.updateX((int) f);
        }
    }

    public AUListenerS29S0101000_30(int i, Object obj, int i2) {
        this.$t = i2;
        this.i1 = i;
        this.l0 = obj;
    }
}
