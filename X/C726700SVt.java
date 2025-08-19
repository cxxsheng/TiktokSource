package X;

import android.graphics.PointF;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SVt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C726700SVt {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZ(float f, float f2, float f3, PointF point) {
        Intrinsics.checkNotNullParameter(point, "point");
        if (Math.abs(f3) <= 0.0f) {
            return;
        }
        double d = f3;
        float fCos = (float) ((((point.x - f) * Math.cos(d)) - ((point.y - f2) * Math.sin(d))) + f);
        float fSin = (float) (((point.x - f) * Math.sin(d)) + ((point.y - f2) * Math.cos(d)) + f2);
        point.set(fCos, fSin);
        new PointF(fCos, fSin);
    }
}
