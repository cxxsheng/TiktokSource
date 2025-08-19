package X;

import kotlin.ranges.IntRange;

/* renamed from: X.0GSo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C420110GSo {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(Integer num) {
        if (num == null || num.intValue() != 20000) {
            IntRange intRange = new IntRange(21000, 21003);
            if (num == null || !intRange.contains(num.intValue())) {
                IntRange intRange2 = new IntRange(22000, 22001);
                if (num != null && intRange2.contains(num.intValue())) {
                    return true;
                }
                return false;
            }
        }
        return true;
    }
}
