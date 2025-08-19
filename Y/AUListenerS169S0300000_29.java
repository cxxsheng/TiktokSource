package Y;

import X.AbstractC1363220lTB;
import X.C10788043r;
import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.dsp.playpage.playerview.common.lyrics.shortl.MDShortLyricsView;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes24.dex */
public class AUListenerS169S0300000_29 implements ValueAnimator.AnimatorUpdateListener {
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
        }
    }

    public static final void onAnimationUpdate$0(AUListenerS169S0300000_29 aUListenerS169S0300000_29, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        LayerDrawable layerDrawable = (LayerDrawable) aUListenerS169S0300000_29.l0;
        Drawable drawable = (Drawable) aUListenerS169S0300000_29.l1;
        C10788043r.LIZLLL(drawable, iIntValue);
        layerDrawable.setDrawable(1, drawable);
        View view = (View) aUListenerS169S0300000_29.l2;
        if (view != null) {
            view.setBackground((LayerDrawable) aUListenerS169S0300000_29.l0);
        }
    }

    public static final void onAnimationUpdate$1(AUListenerS169S0300000_29 aUListenerS169S0300000_29, ValueAnimator it) {
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(it, "it");
        ((Ref.FloatRef) aUListenerS169S0300000_29.l0).element = it.getAnimatedFraction();
        Ref.FloatRef floatRef = (Ref.FloatRef) aUListenerS169S0300000_29.l0;
        if (floatRef.element >= 1.0f) {
            floatRef.element = 1.0f;
        }
        AbstractC1363220lTB abstractC1363220lTB = (AbstractC1363220lTB) aUListenerS169S0300000_29.l1;
        if (abstractC1363220lTB instanceof MDShortLyricsView) {
            Object parent = abstractC1363220lTB.getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
            ((View) parent).setAlpha(((Ref.FloatRef) aUListenerS169S0300000_29.l0).element);
        } else if (abstractC1363220lTB != null) {
            abstractC1363220lTB.setAlpha(floatRef.element);
        }
        AbstractC1363220lTB abstractC1363220lTB2 = (AbstractC1363220lTB) aUListenerS169S0300000_29.l2;
        if (abstractC1363220lTB2 instanceof MDShortLyricsView) {
            Object parent2 = abstractC1363220lTB2.getParent();
            Intrinsics.checkNotNull(parent2, "null cannot be cast to non-null type android.view.View");
            ((View) parent2).setAlpha(1 - ((Ref.FloatRef) aUListenerS169S0300000_29.l0).element);
            return;
        }
        if (abstractC1363220lTB2 != null) {
            abstractC1363220lTB2.setAlpha(1 - ((Ref.FloatRef) aUListenerS169S0300000_29.l0).element);
        }
        if (((Ref.FloatRef) aUListenerS169S0300000_29.l0).element != 1.0f) {
            return;
        }
        AbstractC1363220lTB abstractC1363220lTB3 = (AbstractC1363220lTB) aUListenerS169S0300000_29.l2;
        ViewParent parent3 = null;
        if (abstractC1363220lTB3 != null) {
            parent3 = abstractC1363220lTB3.getParent();
        }
        if (!(parent3 instanceof ViewGroup) || (viewGroup = (ViewGroup) parent3) == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, (AbstractC1363220lTB) aUListenerS169S0300000_29.l2);
    }

    public AUListenerS169S0300000_29(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
