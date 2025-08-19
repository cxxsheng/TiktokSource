package X;

import android.graphics.ColorSpace;
import android.util.Pair;

/* renamed from: X.0z8t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1888800z8t {
    public final Pair<Integer, Integer> LIZ;
    public final ColorSpace LIZIZ;

    public C1888800z8t(int i, int i2, ColorSpace colorSpace) {
        Pair<Integer, Integer> pair;
        if (i != -1 && i2 != -1) {
            pair = new Pair<>(Integer.valueOf(i), Integer.valueOf(i2));
        } else {
            pair = null;
        }
        this.LIZ = pair;
        this.LIZIZ = colorSpace;
    }
}
