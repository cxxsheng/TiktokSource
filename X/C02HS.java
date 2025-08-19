package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("comment_sequence_feature_config_setting")
/* renamed from: X.02HS, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02HS {
    public static final String[] LIZ;

    static {
        String[] strArr = {"font_category", "font_app_setting", "daily_session_index", "comment_index_in_session"};
        String[] strArr2 = (String[]) SettingsManager.getInstance().getValueSafely("comment_sequence_feature_config_setting", String[].class, strArr);
        if (strArr2 != null) {
            strArr = strArr2;
        }
        LIZ = strArr;
    }
}
