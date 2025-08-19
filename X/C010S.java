package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("account_login_block_error_code_list")
/* renamed from: X.010S, reason: invalid class name */
/* loaded from: classes.dex */
public final class C010S {
    public static final int[] LIZ;

    static {
        int[] iArr = {1075, 1091, 1092, 1093, 2003, 2004, 2027, 2028, 1034, 2104, 1945, 1039, 1049, 1050, 2030, 2122, 2015, 2052, 4009, -10003, 1454, 2083, 4023, 2046, 2080};
        int[] iArr2 = (int[]) SettingsManager.getInstance().getValueSafely("account_login_block_error_code_list", int[].class, iArr);
        if (iArr2 != null) {
            iArr = iArr2;
        }
        LIZ = iArr;
    }
}
