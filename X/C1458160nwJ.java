package X;

import android.graphics.Paint;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nwJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1458160nwJ {
    public static final Paint LIZ = new Paint();

    public static int LIZIZ(float f, float f2, String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        Paint paint = LIZ;
        paint.setTextSize(f);
        if (paint.measureText(text) <= f2) {
            return text.length();
        }
        return LIZ(f, f2 - paint.measureText("..."), text.length(), text);
    }

    public static int LIZ(float f, float f2, int i, String str) {
        if (i <= 2) {
            return 2;
        }
        Paint paint = LIZ;
        paint.setTextSize(f);
        if (paint.measureText(str, 0, i) <= f2) {
            return i;
        }
        return LIZ(f, f2, i - 1, str);
    }
}
