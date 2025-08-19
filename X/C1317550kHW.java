package X;

import kotlin.ranges.IntRange;

/* renamed from: X.0kHW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1317550kHW {
    public static final /* synthetic */ C1317550kHW LIZ = new C1317550kHW();

    public static boolean LIZ(Integer num) {
        if (num != null) {
            num.intValue();
            return new IntRange(1, 7).contains(num.intValue());
        }
        return false;
    }

    public static Integer LIZIZ(Integer num) {
        if (num != null) {
            num.intValue();
            if (num.intValue() == 1) {
                return 2;
            }
            if (num.intValue() == 2) {
                return 3;
            }
            if (num.intValue() == 3) {
                return 4;
            }
            if (num.intValue() == 4) {
                return 5;
            }
            if (num.intValue() == 5) {
                return 6;
            }
            if (num.intValue() == 6) {
                return 7;
            }
            if (num.intValue() == 7) {
                return 1;
            }
            return null;
        }
        return null;
    }
}
