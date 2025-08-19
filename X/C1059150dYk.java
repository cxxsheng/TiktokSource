package X;

import android.view.animation.Interpolator;
import androidx.core.view.animation.PathInterpolatorCompat;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dYk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1059150dYk {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final Interpolator LIZ(boolean z) {
        if (!z) {
            return C1059140dYj.LIZ;
        }
        Interpolator interpolatorCreate = PathInterpolatorCompat.create(0.42f, 0.0f, 0.58f, 1.0f);
        Intrinsics.checkNotNull(interpolatorCreate);
        return interpolatorCreate;
    }
}
