package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("live_single_feature_upload_config")
/* renamed from: X.00CB, reason: invalid class name */
/* loaded from: classes.dex */
public final class C00CB {
    public static final String[] LIZ;

    static {
        String[] strArr = new String[0];
        String[] strArr2 = (String[]) SettingsManager.getInstance().getValueSafely("live_single_feature_upload_config", String[].class, strArr);
        if (strArr2 != null) {
            strArr = strArr2;
        }
        LIZ = strArr;
    }
}
