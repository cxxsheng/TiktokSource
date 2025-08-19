package X;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.skylight.experiment.NearbyDiamondAnimationExperiment;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cHT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1010000cHT {
    public final InterfaceC1010030cHW LIZ;

    public C1010000cHT(InterfaceC1010030cHW provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.LIZ = provider;
    }

    public final void LIZ(C999260c09 event, AnimatorSet.Builder animatorBuilder, boolean z) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(animatorBuilder, "animatorBuilder");
        this.LIZ.LJJLIIIJLLLLLLLZ(animatorBuilder, z);
        int i = event.LIZIZ;
        if ((i == 2 || i == 4 || i == 1 || i == 3 || i == -1) && ((Number) NearbyDiamondAnimationExperiment.LIZ.getValue()).intValue() == 1) {
            this.LIZ.LJJIJIIJIL(animatorBuilder, z);
        }
    }

    public final Animator LIZIZ(final AbstractC1010100cHd start, final AbstractC1010100cHd end, final Function1<? super AbstractC1010100cHd, Unit> function1) {
        Intrinsics.checkNotNullParameter(start, "start");
        Intrinsics.checkNotNullParameter(end, "end");
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0cHU
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator animation) {
                AbstractC1010100cHd c1010090cHc;
                Intrinsics.checkNotNullParameter(animation, "animation");
                Object animatedValue = animation.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                float fFloatValue = ((Float) animatedValue).floatValue();
                C1010000cHT c1010000cHT = this.a;
                AbstractC1010100cHd start2 = start;
                AbstractC1010100cHd end2 = end;
                c1010000cHT.getClass();
                Intrinsics.checkNotNullParameter(start2, "start");
                Intrinsics.checkNotNullParameter(end2, "end");
                if ((start2 instanceof C1010070cHa) && (end2 instanceof C1010070cHa)) {
                    C1010070cHa start3 = (C1010070cHa) start2;
                    C1010070cHa end3 = (C1010070cHa) end2;
                    Intrinsics.checkNotNullParameter(start3, "start");
                    Intrinsics.checkNotNullParameter(end3, "end");
                    float f = start3.LIZ;
                    float f2 = f + ((end3.LIZ - f) * fFloatValue);
                    float f3 = start3.LIZIZ;
                    float f4 = f3 + ((end3.LIZIZ - f3) * fFloatValue);
                    float f5 = start3.LIZJ;
                    c1010090cHc = new C1010070cHa(f2, f4, f5 + (fFloatValue * (end3.LIZJ - f5)), start3.LIZLLL, start3.LJ);
                } else if ((start2 instanceof C1010090cHc) && (end2 instanceof C1010090cHc)) {
                    float f6 = start2.LIZ;
                    float f7 = f6 + ((end2.LIZ - f6) * fFloatValue);
                    float f8 = start2.LIZIZ;
                    c1010090cHc = new C1010090cHc(f7, f8 + (fFloatValue * (end2.LIZIZ - f8)));
                } else {
                    CrashlyticsWrapper.log(4, "AnimationComponent", " calculate unknown state ");
                    c1010090cHc = new C1010090cHc(0.0f, 1.0f);
                }
                C1010000cHT c1010000cHT2 = this.a;
                c1010000cHT2.getClass();
                if (c1010090cHc instanceof C1010070cHa) {
                    c1010000cHT2.LIZ.LJJLIIIJILLIZJL((C1010070cHa) c1010090cHc);
                } else if (c1010090cHc instanceof C1010090cHc) {
                    c1010000cHT2.LIZ.LJJJZ((C1010090cHc) c1010090cHc);
                } else {
                    CrashlyticsWrapper.log(4, "AnimationComponent", " apply unknown state ");
                }
                Function1<AbstractC1010100cHd, Unit> function12 = function1;
                if (function12 != null) {
                    function12.invoke(c1010090cHc);
                }
            }
        });
        Intrinsics.checkNotNull(valueAnimatorOfFloat);
        return valueAnimatorOfFloat;
    }
}
