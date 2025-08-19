package X;

import android.view.animation.Interpolator;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0e2L, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1077500e2L {
    public static final C1077500e2L LIZ = new C1077500e2L();
    public static final float LIZIZ = UnitUtils.dp2px(14.0d);
    public static final Interpolator LIZJ;
    public static final Interpolator LIZLLL;

    static {
        Interpolator interpolatorCreate = PathInterpolatorCompat.create(0.42f, 0.0f, 1.0f, 1.0f);
        Intrinsics.checkNotNullExpressionValue(interpolatorCreate, "create(...)");
        LIZJ = interpolatorCreate;
        Interpolator interpolatorCreate2 = PathInterpolatorCompat.create(0.0f, 0.0f, 0.58f, 1.0f);
        Intrinsics.checkNotNullExpressionValue(interpolatorCreate2, "create(...)");
        LIZLLL = interpolatorCreate2;
    }
}
