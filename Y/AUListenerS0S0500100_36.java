package Y;

import X.C1821510xOM;
import android.animation.ValueAnimator;
import android.view.View;
import com.bytedance.android.xr.fusion.view.GroupMemberDisplayDelegate;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes31.dex */
public class AUListenerS0S0500100_36 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public long j5;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;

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

    public static final void onAnimationUpdate$0(AUListenerS0S0500100_36 aUListenerS0S0500100_36, ValueAnimator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
        Object animatedValue = animator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        View view = (View) aUListenerS0S0500100_36.l0;
        float f = ((Ref.IntRef) aUListenerS0S0500100_36.l1).element;
        view.setTranslationY((0.25f * f) + ((f * fFloatValue) / 2.0f));
        View view2 = (View) aUListenerS0S0500100_36.l2;
        Object animatedValue2 = animator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
        view2.setScaleY((((Float) animatedValue2).floatValue() / 2.0f) + 0.5f);
        ((View) aUListenerS0S0500100_36.l2).setTranslationY(((Ref.IntRef) aUListenerS0S0500100_36.l1).element * (-0.25f) * (1 - fFloatValue));
        if (fFloatValue == 1.0f) {
            ((View) aUListenerS0S0500100_36.l0).setVisibility(8);
            List<C1821510xOM> list = ((GroupMemberDisplayDelegate) aUListenerS0S0500100_36.l3).b;
            long j = aUListenerS0S0500100_36.j5;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((C1821510xOM) obj).LIZ == j) {
                    arrayList.add(obj);
                }
            }
            ((GroupMemberDisplayDelegate) aUListenerS0S0500100_36.l3).b.removeAll(arrayList);
            ((GroupMemberDisplayDelegate) aUListenerS0S0500100_36.l3).LJIILL(null);
            ((Function0) aUListenerS0S0500100_36.l4).invoke();
        }
    }

    public static final void onAnimationUpdate$1(AUListenerS0S0500100_36 aUListenerS0S0500100_36, ValueAnimator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
        Object animatedValue = animator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        View view = (View) aUListenerS0S0500100_36.l0;
        float f = ((Ref.IntRef) aUListenerS0S0500100_36.l1).element;
        view.setTranslationX((0.25f * f) + ((f * fFloatValue) / 2.0f));
        ((View) aUListenerS0S0500100_36.l2).setScaleX((fFloatValue / 2.0f) + 0.5f);
        ((View) aUListenerS0S0500100_36.l2).setTranslationX(((Ref.IntRef) aUListenerS0S0500100_36.l1).element * (-0.25f) * (1 - fFloatValue));
        if (fFloatValue == 1.0f) {
            ((View) aUListenerS0S0500100_36.l0).setVisibility(8);
            List<C1821510xOM> list = ((GroupMemberDisplayDelegate) aUListenerS0S0500100_36.l3).b;
            long j = aUListenerS0S0500100_36.j5;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((C1821510xOM) obj).LIZ == j) {
                    arrayList.add(obj);
                }
            }
            ((GroupMemberDisplayDelegate) aUListenerS0S0500100_36.l3).b.removeAll(arrayList);
            ((GroupMemberDisplayDelegate) aUListenerS0S0500100_36.l3).LJIILL(null);
            ((Function0) aUListenerS0S0500100_36.l4).invoke();
        }
    }

    public static final void onAnimationUpdate$2(AUListenerS0S0500100_36 aUListenerS0S0500100_36, ValueAnimator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
        Object animatedValue = animator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        View view = (View) aUListenerS0S0500100_36.l0;
        float f = ((Ref.IntRef) aUListenerS0S0500100_36.l1).element;
        float f2 = 1;
        float f3 = (fFloatValue * f2) / 2.0f;
        view.setTranslationX((0.25f * f) + (f * f3));
        ((View) aUListenerS0S0500100_36.l2).setScaleX(f3 + 0.5f);
        ((View) aUListenerS0S0500100_36.l2).setTranslationX(((Ref.IntRef) aUListenerS0S0500100_36.l1).element * (-0.25f) * (f2 - fFloatValue));
        if (fFloatValue == 1.0f) {
            ((View) aUListenerS0S0500100_36.l0).setVisibility(8);
            List<C1821510xOM> list = ((GroupMemberDisplayDelegate) aUListenerS0S0500100_36.l3).b;
            long j = aUListenerS0S0500100_36.j5;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((C1821510xOM) obj).LIZ == j) {
                    arrayList.add(obj);
                }
            }
            ((GroupMemberDisplayDelegate) aUListenerS0S0500100_36.l3).b.removeAll(arrayList);
            ((GroupMemberDisplayDelegate) aUListenerS0S0500100_36.l3).LJIILL(null);
            ((Function0) aUListenerS0S0500100_36.l4).invoke();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 9, insn: 0x0000: IPUT (r9 I:int), (r1 I:Y.AUListenerS0S0500100_36) (LINE:117637120) Y.AUListenerS0S0500100_36.$t int, block:B:2:0x0000 */
    public AUListenerS0S0500100_36(View view, View view2, Ref.IntRef intRef, View view3, GroupMemberDisplayDelegate groupMemberDisplayDelegate, Function0<Unit> function0, long j) {
        int i;
        this.$t = i;
        this.l0 = view;
        this.l1 = view2;
        this.l2 = intRef;
        this.l3 = view3;
        this.l4 = groupMemberDisplayDelegate;
        this.j5 = function0;
    }
}
