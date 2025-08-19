package Y;

import X.C924520a3b;
import X.C924560a3f;
import android.animation.ValueAnimator;
import com.ss.android.ugc.aweme.feed.widget.entertip.view.LiveGuideProgressBgView;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public class AUListenerS220S0200000_22 implements ValueAnimator.AnimatorUpdateListener {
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
        }
    }

    public static final void onAnimationUpdate$0(AUListenerS220S0200000_22 aUListenerS220S0200000_22, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        LiveGuideProgressBgView previewBgView = ((C924520a3b) aUListenerS220S0200000_22.l0).getPreviewBgView();
        Intrinsics.checkNotNull(((ValueAnimator) aUListenerS220S0200000_22.l1).getAnimatedValue(), "null cannot be cast to non-null type kotlin.Int");
        previewBgView.LJ(((Integer) r1).intValue() / 1000.0f);
    }

    public static final void onAnimationUpdate$1(AUListenerS220S0200000_22 aUListenerS220S0200000_22, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        LiveGuideProgressBgView liveGuideProgressBgView = ((C924560a3f) aUListenerS220S0200000_22.l0).d;
        Intrinsics.checkNotNull(((ValueAnimator) aUListenerS220S0200000_22.l1).getAnimatedValue(), "null cannot be cast to non-null type kotlin.Int");
        liveGuideProgressBgView.LJ(((Integer) r1).intValue() / 1000.0f);
    }

    public AUListenerS220S0200000_22(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
