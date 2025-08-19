package X;

import android.graphics.PointF;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0O6m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C618210O6m {
    public static final float LIZIZ(float f) {
        return f * GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().density;
    }

    public static final PointF LIZJ(PointF pointF, PointF point) {
        Intrinsics.checkNotNullParameter(pointF, "<this>");
        Intrinsics.checkNotNullParameter(point, "point");
        return new PointF(pointF.x - point.x, pointF.y - point.y);
    }

    public static final PointF LIZ(PointF pointF, float f, float f2) {
        Intrinsics.checkNotNullParameter(pointF, "<this>");
        return new PointF(pointF.x + f, pointF.y + f2);
    }
}
