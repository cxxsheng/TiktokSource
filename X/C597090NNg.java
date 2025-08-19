package X;

import kotlin.ranges.IntRange;

/* renamed from: X.0NNg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C597090NNg {
    public static final IntRange LIZ = new IntRange(100000, 199999);

    static {
        new IntRange(600, 699);
    }

    public static final boolean LIZ(int i) {
        IntRange intRange = LIZ;
        int first = intRange.getFirst();
        int last = intRange.getLast();
        int i2 = i & (-1073741825);
        if (first > i2 || i2 > last) {
            return false;
        }
        return true;
    }
}
