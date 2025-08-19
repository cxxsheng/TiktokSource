package X;

import com.bytedance.common.profilesdk.ProfileManager;

/* renamed from: X.0FX4, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FX4 {
    public static final String LIZ(String str) {
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != 665205) {
                if (iHashCode != 675215) {
                    if (iHashCode == 903144 && str.equals("活跃")) {
                        return "3";
                    }
                    return "";
                }
                if (str.equals("冒泡")) {
                    return "2";
                }
                return "";
            }
            if (str.equals("低调")) {
                return ProfileManager.VERSION;
            }
            return "";
        }
        return "";
    }
}
