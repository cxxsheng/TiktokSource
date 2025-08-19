package X;

import com.bytedance.common.profilesdk.ProfileManager;

/* renamed from: X.0LSt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C547560LSt {
    public static String LJFF(String str) {
        if (str == null) {
            return "";
        }
        return str;
    }

    public static final String LIZ(Boolean bool) {
        if (bool == null || !bool.booleanValue()) {
            return "0";
        }
        return ProfileManager.VERSION;
    }

    public static final int LIZIZ(int i, Integer num) {
        if (num != null) {
            return num.intValue();
        }
        return i;
    }

    public static final long LIZJ(long j, Long l) {
        if (l != null) {
            return l.longValue();
        }
        return j;
    }

    public static final boolean LIZLLL(Boolean bool, boolean z) {
        if (bool != null) {
            return bool.booleanValue();
        }
        return z;
    }
}
