package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("im_multi_choose_msg_type_not_support")
/* renamed from: X.0MWX, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MWX {
    public static final String[] LIZ;

    static {
        String[] strArr = new String[0];
        String[] strArr2 = (String[]) SettingsManager.getInstance().getValueSafely("im_multi_choose_msg_type_not_support", String[].class, strArr);
        if (strArr2 != null) {
            strArr = strArr2;
        }
        LIZ = strArr;
    }
}
