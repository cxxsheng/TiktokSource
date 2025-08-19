package Y;

import X.C1573790qwo;
import X.C21412018k7;
import X.C21412118k8;
import X.C21588619Ub;
import X.C21588719Uc;
import android.animation.ValueAnimator;
import android.graphics.Point;
import com.bytedance.lighten.loader.SmartImageView;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.generalvideoscaling.VideoScaleServiceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes40.dex */
public class AUListenerS62S0400000_44 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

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

    public static final void onAnimationUpdate$0(AUListenerS62S0400000_44 aUListenerS62S0400000_44, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        float animatedFraction = it.getAnimatedFraction();
        Point pointEvaluate = ((C21412018k7) aUListenerS62S0400000_44.l0).evaluate(animatedFraction, (Point) aUListenerS62S0400000_44.l1, (Point) aUListenerS62S0400000_44.l2);
        ((SmartImageView) aUListenerS62S0400000_44.l3).setTranslationX(pointEvaluate.x - ((Point) aUListenerS62S0400000_44.l1).x);
        ((SmartImageView) aUListenerS62S0400000_44.l3).setTranslationY(pointEvaluate.y - ((Point) aUListenerS62S0400000_44.l1).y);
        if (animatedFraction >= 0.5d) {
            ((SmartImageView) aUListenerS62S0400000_44.l3).setAlpha(1.5f - animatedFraction);
        }
    }

    public static final void onAnimationUpdate$1(AUListenerS62S0400000_44 aUListenerS62S0400000_44, ValueAnimator it) {
        Float f;
        float fFloatValue;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = ((ValueAnimator) aUListenerS62S0400000_44.l0).getAnimatedValue();
        if (animatedValue instanceof Float) {
            f = (Float) animatedValue;
        } else {
            f = null;
        }
        if (f != null) {
            fFloatValue = f.floatValue();
            if (fFloatValue < 0.0f) {
                Ref.BooleanRef booleanRef = (Ref.BooleanRef) aUListenerS62S0400000_44.l1;
                if (!booleanRef.element) {
                    booleanRef.element = true;
                    ((C21588719Uc) aUListenerS62S0400000_44.l2).LIZ = 0.0f;
                    VideoScaleServiceImpl.LIZ().startScaleVideo(((C1573790qwo) aUListenerS62S0400000_44.l3).LIZ, C21588619Ub.LIZ((C21588719Uc) aUListenerS62S0400000_44.l2));
                    return;
                }
                return;
            }
        } else {
            fFloatValue = 0.0f;
        }
        ((C21588719Uc) aUListenerS62S0400000_44.l2).LIZ = fFloatValue;
        VideoScaleServiceImpl.LIZ().startScaleVideo(((C1573790qwo) aUListenerS62S0400000_44.l3).LIZ, C21588619Ub.LIZ((C21588719Uc) aUListenerS62S0400000_44.l2));
    }

    public static final void onAnimationUpdate$2(AUListenerS62S0400000_44 aUListenerS62S0400000_44, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        float animatedFraction = it.getAnimatedFraction();
        Point pointEvaluate = ((C21412118k8) aUListenerS62S0400000_44.l0).evaluate(animatedFraction, (Point) aUListenerS62S0400000_44.l1, (Point) aUListenerS62S0400000_44.l2);
        ((SimpleDraweeView) aUListenerS62S0400000_44.l3).setTranslationX(pointEvaluate.x - ((Point) aUListenerS62S0400000_44.l1).x);
        ((SimpleDraweeView) aUListenerS62S0400000_44.l3).setTranslationY(pointEvaluate.y - ((Point) aUListenerS62S0400000_44.l1).y);
        if (animatedFraction >= 0.5d) {
            ((SimpleDraweeView) aUListenerS62S0400000_44.l3).setAlpha(1.5f - animatedFraction);
        }
    }

    public AUListenerS62S0400000_44(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
        this.l3 = obj4;
    }
}
