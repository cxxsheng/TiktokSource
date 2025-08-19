package X;

import android.animation.ObjectAnimator;
import android.view.View;
import com.ss.android.ugc.aweme.ad.base.animatorkit.animator.BaseValueAnimator;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lIF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1356440lIF extends BaseValueAnimator {
    /* JADX WARN: Illegal instructions before constructor call */
    public C1356440lIF(View view, float... values) {
        Intrinsics.checkNotNullParameter(values, "values");
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", Arrays.copyOf(values, values.length));
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "ofFloat(...)");
        super(6, objectAnimatorOfFloat);
    }
}
