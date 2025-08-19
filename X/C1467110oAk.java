package X;

import android.graphics.Rect;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oAk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1467110oAk {
    public static final Rect LIZ(C1467120oAl c1467120oAl, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(c1467120oAl, "<this>");
        Rect rect = new Rect();
        if ((i3 & 4) != 0) {
            if ((i3 & 1) != 0) {
                int i4 = c1467120oAl.LIZ;
                int i5 = i - (i4 / 2);
                rect.left = i5;
                rect.right = i5 + i4;
            } else {
                rect.left = i - c1467120oAl.LIZ;
                rect.right = i;
            }
        } else {
            rect.left = i;
            rect.right = i + c1467120oAl.LIZ;
        }
        if ((i3 & 8) != 0) {
            if ((i3 & 2) != 0) {
                int i6 = c1467120oAl.LIZIZ;
                int i7 = i2 - (i6 / 2);
                rect.top = i7;
                rect.bottom = i7 + i6;
                return rect;
            }
            rect.top = i2 - c1467120oAl.LIZIZ;
            rect.bottom = i2;
            return rect;
        }
        rect.top = i2;
        rect.bottom = i2 + c1467120oAl.LIZIZ;
        return rect;
    }
}
