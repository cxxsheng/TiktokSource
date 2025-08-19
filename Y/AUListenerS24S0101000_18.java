package Y;

import android.animation.ValueAnimator;
import com.ss.android.ugc.aweme.tools.imagetemplate.templatelist.TemplateListScene;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class AUListenerS24S0101000_18 implements ValueAnimator.AnimatorUpdateListener {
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
        }
    }

    public static final void onAnimationUpdate$0(AUListenerS24S0101000_18 aUListenerS24S0101000_18, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((TemplateListScene) aUListenerS24S0101000_18.l0).LLJJIJIL().setTranslationY(aUListenerS24S0101000_18.i1 * it.getAnimatedFraction());
        ((TemplateListScene) aUListenerS24S0101000_18.l0).LLJJIJIL().setAlpha(1 - it.getAnimatedFraction());
    }

    public static final void onAnimationUpdate$1(AUListenerS24S0101000_18 aUListenerS24S0101000_18, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((TemplateListScene) aUListenerS24S0101000_18.l0).LLJJIJIL().setTranslationY(aUListenerS24S0101000_18.i1 + ((-r0) * it.getAnimatedFraction()));
        ((TemplateListScene) aUListenerS24S0101000_18.l0).LLJJIJIL().setAlpha(it.getAnimatedFraction());
    }

    public AUListenerS24S0101000_18(TemplateListScene templateListScene, int i, int i2) {
        this.$t = i2;
        this.l0 = templateListScene;
        this.i1 = i;
    }
}
