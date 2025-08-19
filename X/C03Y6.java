package X;

import android.animation.Animator;
import android.animation.ValueAnimator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.03Y6, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03Y6 {
    public static final Animator LIZ(long j, Function1<? super C03Y7<Float>, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(j);
        Intrinsics.checkNotNull(valueAnimatorOfFloat);
        C03Y7 c03y7 = new C03Y7();
        block.invoke(c03y7);
        valueAnimatorOfFloat.addUpdateListener(c03y7);
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, c03y7);
        valueAnimatorOfFloat.start();
        return valueAnimatorOfFloat;
    }
}
