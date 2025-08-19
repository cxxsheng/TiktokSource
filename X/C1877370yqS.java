package X;

import com.ss.android.ugc.aweme.setting.SmartVideoEntrance;

/* renamed from: X.0yqS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1877370yqS {
    public static boolean LIZ(Integer num) {
        if (!SmartVideoEntrance.withSmartVideo() || num == null) {
            return false;
        }
        if (num.intValue() != 0 && num.intValue() != 19 && num.intValue() != 25 && num.intValue() != 14 && num.intValue() != 21) {
            return false;
        }
        return true;
    }
}
