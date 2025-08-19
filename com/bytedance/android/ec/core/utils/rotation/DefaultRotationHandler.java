package com.bytedance.android.ec.core.utils.rotation;

import Y.AUListenerS189S0100000_1;
import android.animation.ValueAnimator;
import android.view.View;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public abstract class DefaultRotationHandler<T> extends RotationHandler<T> {
    public final boolean LJIIIZ;

    @Override // com.bytedance.android.ec.core.utils.rotation.RotationHandler
    public ValueAnimator createFadeInAnimation(View layout) {
        long j;
        Intrinsics.checkNotNullParameter(layout, "layout");
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(300L);
        if (!this.LJIIIZ) {
            j = 80;
        } else {
            j = 120;
        }
        valueAnimatorOfFloat.setStartDelay(j);
        if (!this.LJIIIZ) {
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS189S0100000_1(layout, 12));
        }
        return valueAnimatorOfFloat;
    }

    @Override // com.bytedance.android.ec.core.utils.rotation.RotationHandler
    public ValueAnimator createFadeOutAnimation(View layout) {
        Intrinsics.checkNotNullParameter(layout, "layout");
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.setDuration(120L);
        if (!this.LJIIIZ) {
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS189S0100000_1(layout, 13));
        }
        return valueAnimatorOfFloat;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultRotationHandler(List rotationData, long j, long j2, boolean z) {
        super(rotationData, j, j2, true);
        Intrinsics.checkNotNullParameter(rotationData, "rotationData");
        this.LJIIIZ = z;
    }
}
