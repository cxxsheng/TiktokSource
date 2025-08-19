package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("account_intercept_error_black_list")
/* renamed from: X.010R, reason: invalid class name */
/* loaded from: classes.dex */
public final class C010R {
    public static final int[] LIZ;

    static {
        int[] iArr = {1075, 1091, 1092, 1093, 2003, 2004, 2027, 2028};
        int[] iArr2 = (int[]) SettingsManager.getInstance().getValueSafely("account_intercept_error_black_list", int[].class, iArr);
        if (iArr2 != null) {
            iArr = iArr2;
        }
        LIZ = iArr;
    }
}
