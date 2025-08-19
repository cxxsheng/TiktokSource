package X;

import com.bytedance.android.ec.core.abtest.ECSettingKeys;

/* renamed from: X.0Czk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C336090Czk {
    public static final boolean LIZ;

    static {
        boolean z;
        if (ECSettingKeys.getLAW_WINDOW_SHOW_DELAY() != 2 && ECSettingKeys.getLAW_WINDOW_SHOW_DELAY() != 3) {
            z = false;
        } else {
            z = true;
        }
        LIZ = z;
    }

    public static boolean LIZ() {
        if (ECSettingKeys.getLAW_WINDOW_SHOW_DELAY() != 2 && ECSettingKeys.getLAW_WINDOW_SHOW_DELAY() != 3) {
            return false;
        }
        return true;
    }
}
