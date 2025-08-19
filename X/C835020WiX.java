package X;

import android.graphics.Point;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0WiX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C835020WiX {
    public static final /* synthetic */ int LIZ = 0;

    public static Point LIZ(int i, int i2, int i3, Point point) {
        int i4 = point.x;
        int i5 = point.y;
        double d = (i2 * i2) + (i * i);
        return new Point(MathKt__MathJVMKt.roundToInt((((r2 * i4) - ((i * i2) * i5)) - (i * i3)) / d), MathKt__MathJVMKt.roundToInt((((((-i) * i2) * i4) + (r3 * i5)) - (i2 * i3)) / d));
    }
}
