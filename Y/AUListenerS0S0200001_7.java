package Y;

import X.C0E2M;
import X.C0E2P;
import X.C0E2Q;
import android.animation.ValueAnimator;
import android.view.View;
import com.bytedance.android.shopping.orderlist.list.widget.horizontalpull.OftenShopPullLayout;
import com.bytedance.android.shopping.orderlist.list.widget.horizontalpull.PageHorizontalPullLayout;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public class AUListenerS0S0200001_7 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public float f2;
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

    public static final void onAnimationUpdate$0(AUListenerS0S0200001_7 aUListenerS0S0200001_7, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = ((ValueAnimator) aUListenerS0S0200001_7.l0).getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        Integer num = ((OftenShopPullLayout) aUListenerS0S0200001_7.l1).i;
        if (num != null && (num.intValue() == 0 || num.intValue() == 2)) {
            Iterator<Map.Entry<View, C0E2Q>> it2 = ((OftenShopPullLayout) aUListenerS0S0200001_7.l1).getChildViews().entrySet().iterator();
            while (it2.hasNext()) {
                it2.next().getKey().setX(r0.getValue().LIZ + (aUListenerS0S0200001_7.f2 * fFloatValue));
            }
        }
        C0E2P c0e2p = ((OftenShopPullLayout) aUListenerS0S0200001_7.l1).j;
        if (c0e2p != null) {
            c0e2p.LIZIZ();
        }
    }

    public static final void onAnimationUpdate$1(AUListenerS0S0200001_7 aUListenerS0S0200001_7, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = ((ValueAnimator) aUListenerS0S0200001_7.l0).getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        Integer num = ((PageHorizontalPullLayout) aUListenerS0S0200001_7.l1).f7210m;
        if (num != null && (num.intValue() == 0 || num.intValue() == 2)) {
            Iterator<Map.Entry<View, C0E2Q>> it2 = ((PageHorizontalPullLayout) aUListenerS0S0200001_7.l1).getChildViews().entrySet().iterator();
            while (it2.hasNext()) {
                it2.next().getKey().setX(r0.getValue().LIZ + (aUListenerS0S0200001_7.f2 * fFloatValue));
            }
        }
        C0E2M c0e2m = ((PageHorizontalPullLayout) aUListenerS0S0200001_7.l1).o;
        if (c0e2m != null) {
            c0e2m.LIZIZ();
        }
    }

    public AUListenerS0S0200001_7(ValueAnimator valueAnimator, PageHorizontalPullLayout pageHorizontalPullLayout, float f, float f2, int i) {
        this.$t = i;
        this.l0 = valueAnimator;
        this.l1 = pageHorizontalPullLayout;
        this.f2 = f;
    }

    public AUListenerS0S0200001_7(ValueAnimator valueAnimator, OftenShopPullLayout oftenShopPullLayout, float f, float f2, int i) {
        this.$t = i;
        this.l0 = valueAnimator;
        this.l1 = oftenShopPullLayout;
        this.f2 = f;
    }
}
