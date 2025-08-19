package X;

import android.graphics.Rect;

/* renamed from: X.1Dwz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2276581Dwz {
    public static Rect LIZ(int i, int i2) {
        int i3;
        float f = i2;
        if (i / f > 0.5625f) {
            i3 = (int) ((f / 16) * 9);
        } else {
            i3 = i;
        }
        int i4 = (i - i3) / 2;
        return new Rect(i4, 0, i3 + i4, i2);
    }
}
