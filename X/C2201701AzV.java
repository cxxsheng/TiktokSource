package X;

import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import androidx.interpolator.view.animation.FastOutLinearInInterpolator;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;
import androidx.interpolator.view.animation.LinearOutSlowInInterpolator;

/* renamed from: X.1AzV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2201701AzV {
    public static final FastOutSlowInInterpolator LIZ;

    static {
        new LinearInterpolator();
        LIZ = new FastOutSlowInInterpolator();
        new FastOutLinearInInterpolator();
        new LinearOutSlowInInterpolator();
        new DecelerateInterpolator();
    }
}
