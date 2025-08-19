package Y;

import X.C0Z05;
import X.C1164450gIa;
import X.C1196020h7V;
import X.C1196090h7c;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes20.dex */
public class AUListenerS23S0201000_26 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public int i2;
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
            case 3:
                onAnimationUpdate$3(this, valueAnimator);
                break;
            case 4:
                onAnimationUpdate$4(this, valueAnimator);
                break;
        }
    }

    public static final void onAnimationUpdate$4(AUListenerS23S0201000_26 aUListenerS23S0201000_26, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        int iFloatValue = (int) (aUListenerS23S0201000_26.i2 * ((Float) animatedValue).floatValue());
        Ref.BooleanRef booleanRef = (Ref.BooleanRef) aUListenerS23S0201000_26.l0;
        if (!booleanRef.element) {
            if (iFloatValue == 0) {
                booleanRef.element = true;
            }
            ((C1164450gIa) aUListenerS23S0201000_26.l1).LJFF(iFloatValue);
        }
    }

    public static final void onAnimationUpdate$1(AUListenerS23S0201000_26 aUListenerS23S0201000_26, ValueAnimator it) {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        Intrinsics.checkNotNullParameter(it, "it");
        float f = aUListenerS23S0201000_26.i2;
        Object animatedValue = ((ValueAnimator) aUListenerS23S0201000_26.l0).getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        int iFloatValue = (int) (f * ((Float) animatedValue).floatValue());
        DmtTextView dmtTextView = ((C1196020h7V) aUListenerS23S0201000_26.l1).f;
        if (dmtTextView != null && (layoutParams2 = dmtTextView.getLayoutParams()) != null) {
            layoutParams2.width = iFloatValue;
        }
        View entranceView = ((C1196020h7V) aUListenerS23S0201000_26.l1).getEntranceView();
        if (entranceView != null && (layoutParams = entranceView.getLayoutParams()) != null) {
            layoutParams.width = iFloatValue + ((C1196020h7V) aUListenerS23S0201000_26.l1).getEntranceViewInitWidth();
        }
        DmtTextView dmtTextView2 = ((C1196020h7V) aUListenerS23S0201000_26.l1).f;
        if (dmtTextView2 != null) {
            dmtTextView2.requestLayout();
        }
        View entranceView2 = ((C1196020h7V) aUListenerS23S0201000_26.l1).getEntranceView();
        if (entranceView2 != null) {
            entranceView2.requestLayout();
        }
    }

    public static final void onAnimationUpdate$2(AUListenerS23S0201000_26 aUListenerS23S0201000_26, ValueAnimator it) {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        Intrinsics.checkNotNullParameter(it, "it");
        float f = aUListenerS23S0201000_26.i2;
        Object animatedValue = ((ValueAnimator) aUListenerS23S0201000_26.l0).getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        int iFloatValue = (int) (f * ((Float) animatedValue).floatValue());
        if (C0Z05.LIZ().LIZJ()) {
            Object parent = ((C1196090h7c) aUListenerS23S0201000_26.l1).getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
            ((View) parent).setAlpha(1.0f);
        }
        DmtTextView dmtTextView = ((C1196090h7c) aUListenerS23S0201000_26.l1).e;
        if (dmtTextView != null && (layoutParams2 = dmtTextView.getLayoutParams()) != null) {
            layoutParams2.width = iFloatValue;
        }
        View entranceView = ((C1196090h7c) aUListenerS23S0201000_26.l1).getEntranceView();
        if (entranceView != null && (layoutParams = entranceView.getLayoutParams()) != null) {
            layoutParams.width = ((C1196090h7c) aUListenerS23S0201000_26.l1).getEntranceViewInitWidth() + iFloatValue;
        }
        DmtTextView dmtTextView2 = ((C1196090h7c) aUListenerS23S0201000_26.l1).e;
        if (dmtTextView2 != null) {
            dmtTextView2.requestLayout();
        }
        View entranceView2 = ((C1196090h7c) aUListenerS23S0201000_26.l1).getEntranceView();
        if (entranceView2 != null) {
            entranceView2.requestLayout();
        }
    }

    public static final void onAnimationUpdate$3(AUListenerS23S0201000_26 aUListenerS23S0201000_26, ValueAnimator it) {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        Intrinsics.checkNotNullParameter(it, "it");
        float f = aUListenerS23S0201000_26.i2;
        Object animatedValue = ((ValueAnimator) aUListenerS23S0201000_26.l0).getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        int iFloatValue = (int) (f * ((Float) animatedValue).floatValue());
        DmtTextView dmtTextView = ((C1196020h7V) aUListenerS23S0201000_26.l1).f;
        if (dmtTextView != null && (layoutParams2 = dmtTextView.getLayoutParams()) != null) {
            layoutParams2.width = iFloatValue;
        }
        View entranceView = ((C1196020h7V) aUListenerS23S0201000_26.l1).getEntranceView();
        if (entranceView != null && (layoutParams = entranceView.getLayoutParams()) != null) {
            layoutParams.width = ((C1196020h7V) aUListenerS23S0201000_26.l1).getEntranceViewInitWidth() + iFloatValue;
        }
        DmtTextView dmtTextView2 = ((C1196020h7V) aUListenerS23S0201000_26.l1).f;
        if (dmtTextView2 != null) {
            dmtTextView2.requestLayout();
        }
        View entranceView2 = ((C1196020h7V) aUListenerS23S0201000_26.l1).getEntranceView();
        if (entranceView2 != null) {
            entranceView2.requestLayout();
        }
    }

    public static final void onAnimationUpdate$0(AUListenerS23S0201000_26 aUListenerS23S0201000_26, ValueAnimator it) {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        Intrinsics.checkNotNullParameter(it, "it");
        float f = aUListenerS23S0201000_26.i2;
        Object animatedValue = ((ValueAnimator) aUListenerS23S0201000_26.l0).getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        int iFloatValue = (int) (f * ((Float) animatedValue).floatValue());
        if (C0Z05.LIZ().LIZJ()) {
            Object parent = ((C1196090h7c) aUListenerS23S0201000_26.l1).getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
            ((View) parent).setAlpha(((C1196090h7c) aUListenerS23S0201000_26.l1).i);
        }
        DmtTextView dmtTextView = ((C1196090h7c) aUListenerS23S0201000_26.l1).e;
        if (dmtTextView != null && (layoutParams2 = dmtTextView.getLayoutParams()) != null) {
            layoutParams2.width = iFloatValue;
        }
        View entranceView = ((C1196090h7c) aUListenerS23S0201000_26.l1).getEntranceView();
        if (entranceView != null && (layoutParams = entranceView.getLayoutParams()) != null) {
            layoutParams.width = iFloatValue + ((C1196090h7c) aUListenerS23S0201000_26.l1).getEntranceViewInitWidth();
        }
        DmtTextView dmtTextView2 = ((C1196090h7c) aUListenerS23S0201000_26.l1).e;
        if (dmtTextView2 != null) {
            dmtTextView2.requestLayout();
        }
        View entranceView2 = ((C1196090h7c) aUListenerS23S0201000_26.l1).getEntranceView();
        if (entranceView2 != null) {
            entranceView2.requestLayout();
        }
    }

    public AUListenerS23S0201000_26(int i, Object obj, Object obj2, int i2) {
        this.$t = i2;
        this.i2 = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
