package X;

import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.view.View;
import com.ss.android.ugc.aweme.ad.base.animatorkit.animator.BaseValueAnimator;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18gg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21390718gg extends BaseValueAnimator {
    /* JADX WARN: Illegal instructions before constructor call */
    public C21390718gg(View view, float... values) {
        Intrinsics.checkNotNullParameter(values, "values");
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(view, PropertyValuesHolder.ofFloat("scaleX", Arrays.copyOf(values, values.length)), PropertyValuesHolder.ofFloat("scaleY", Arrays.copyOf(values, values.length)));
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfPropertyValuesHolder, "ofPropertyValuesHolder(...)");
        super(2, objectAnimatorOfPropertyValuesHolder);
    }
}
