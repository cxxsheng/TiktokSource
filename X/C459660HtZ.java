package X;

import com.bytedance.common.profilesdk.ProfileManager;

/* renamed from: X.0HtZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C459660HtZ {
    public static C459660HtZ LIZ;

    public static synchronized C459660HtZ LIZ() {
        if (LIZ == null) {
            LIZ = new C459660HtZ();
        }
        return LIZ;
    }

    public static void LIZIZ(String str, String str2, String str3) {
        C0IGB.LIZ().LIZLLL(C467600IFf.LIZLLL(str, ProfileManager.VERSION, "7", "2", str2, str3, "", "", "", "", "", ""), str2, true);
    }

    public static void LIZJ(String str, String str2, String str3, String str4) {
        C0IGB.LIZ().LIZLLL(C467600IFf.LIZLLL(str, ProfileManager.VERSION, str3, "2", str2, str4, "", "0", "0", "", "", ""), str2, false);
    }

    public static void LIZLLL(String str, String str2, String str3, String str4, String str5, String str6) {
        C0IGB.LIZ().LIZLLL(C467600IFf.LIZLLL(str, str4, "3", str3, str2, str5, str6, "", "", "0", "2", "0"), str2, false);
    }
}
