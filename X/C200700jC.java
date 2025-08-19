package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("token_block_list_settings")
/* renamed from: X.00jC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C200700jC {
    public static final String[] LIZ;

    static {
        String[] strArr = {"hosptest.bytedance.net"};
        String[] strArr2 = (String[]) SettingsManager.getInstance().getValueSafely("token_block_list_settings", String[].class, strArr);
        if (strArr2 != null) {
            strArr = strArr2;
        }
        LIZ = strArr;
    }
}
