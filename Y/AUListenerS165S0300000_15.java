package Y;

import android.animation.ValueAnimator;
import com.bytedance.android.livesdk.ktvimpl.base.lyrics.CommonLyricDisplayView;
import com.bytedance.android.livesdk.ktvimpl.base.lyrics.KtvSingAndListenerLyricViewV2;
import com.bytedance.android.livesdk.ktvimpl.base.view.KtvAnchorLyricsDisplayView;
import com.bytedance.component.lyric.ViewPainter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes8.dex */
public class AUListenerS165S0300000_15 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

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
        }
    }

    public static final void onAnimationUpdate$2(AUListenerS165S0300000_15 aUListenerS165S0300000_15, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((KtvAnchorLyricsDisplayView) aUListenerS165S0300000_15.l0).I = true;
        Ref.IntRef intRef = (Ref.IntRef) aUListenerS165S0300000_15.l1;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        intRef.element = ((Integer) animatedValue).intValue();
        Ref.IntRef intRef2 = (Ref.IntRef) aUListenerS165S0300000_15.l2;
        int i = intRef2.element;
        Ref.IntRef intRef3 = (Ref.IntRef) aUListenerS165S0300000_15.l1;
        int i2 = intRef3.element;
        if (i == i2) {
            return;
        }
        intRef2.element = i2;
        KtvAnchorLyricsDisplayView ktvAnchorLyricsDisplayView = (KtvAnchorLyricsDisplayView) aUListenerS165S0300000_15.l0;
        ktvAnchorLyricsDisplayView.q = intRef3.element;
        ktvAnchorLyricsDisplayView.invalidate();
    }

    public static final void onAnimationUpdate$0(AUListenerS165S0300000_15 aUListenerS165S0300000_15, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((CommonLyricDisplayView) aUListenerS165S0300000_15.l0).setInScroll(true);
        Ref.IntRef intRef = (Ref.IntRef) aUListenerS165S0300000_15.l1;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        intRef.element = ((Integer) animatedValue).intValue();
        Ref.IntRef intRef2 = (Ref.IntRef) aUListenerS165S0300000_15.l2;
        int i = intRef2.element;
        Ref.IntRef intRef3 = (Ref.IntRef) aUListenerS165S0300000_15.l1;
        int i2 = intRef3.element;
        if (i == i2) {
            return;
        }
        intRef2.element = i2;
        ((CommonLyricDisplayView) aUListenerS165S0300000_15.l0).setAnimationY(intRef3.element);
        ((CommonLyricDisplayView) aUListenerS165S0300000_15.l0).invalidate();
    }

    public static final void onAnimationUpdate$1(AUListenerS165S0300000_15 aUListenerS165S0300000_15, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((KtvSingAndListenerLyricViewV2) aUListenerS165S0300000_15.l0).setInScroll(true);
        Ref.IntRef intRef = (Ref.IntRef) aUListenerS165S0300000_15.l1;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        intRef.element = ((Integer) animatedValue).intValue();
        Ref.IntRef intRef2 = (Ref.IntRef) aUListenerS165S0300000_15.l2;
        int i = intRef2.element;
        Ref.IntRef intRef3 = (Ref.IntRef) aUListenerS165S0300000_15.l1;
        int i2 = intRef3.element;
        if (i != i2) {
            KtvSingAndListenerLyricViewV2 ktvSingAndListenerLyricViewV2 = (KtvSingAndListenerLyricViewV2) aUListenerS165S0300000_15.l0;
            if (i2 > i + ktvSingAndListenerLyricViewV2.G) {
                intRef2.element = i2;
                ktvSingAndListenerLyricViewV2.setAnimationY(intRef3.element);
                ((KtvSingAndListenerLyricViewV2) aUListenerS165S0300000_15.l0).invalidate();
            }
        }
    }

    public static final void onAnimationUpdate$3(AUListenerS165S0300000_15 aUListenerS165S0300000_15, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((ViewPainter) aUListenerS165S0300000_15.l0).setInScroll(true);
        Ref.IntRef intRef = (Ref.IntRef) aUListenerS165S0300000_15.l1;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        intRef.element = ((Integer) animatedValue).intValue();
        Ref.IntRef intRef2 = (Ref.IntRef) aUListenerS165S0300000_15.l2;
        int i = intRef2.element;
        Ref.IntRef intRef3 = (Ref.IntRef) aUListenerS165S0300000_15.l1;
        int i2 = intRef3.element;
        if (i == i2) {
            return;
        }
        intRef2.element = i2;
        ((ViewPainter) aUListenerS165S0300000_15.l0).setAnimationY(intRef3.element);
        ((ViewPainter) aUListenerS165S0300000_15.l0).invalidate();
    }

    public AUListenerS165S0300000_15(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
