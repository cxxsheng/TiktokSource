package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("top_one_filter_card_type_settings")
/* renamed from: X.00CA, reason: invalid class name */
/* loaded from: classes.dex */
public final class C00CA {
    public static final String[] LIZ;

    static {
        String[] strArr = {"250324", "250323", "250322", "250321", "250320"};
        String[] strArr2 = (String[]) SettingsManager.getInstance().getValueSafely("top_one_filter_card_type_settings", String[].class, strArr);
        if (strArr2 != null) {
            strArr = strArr2;
        }
        LIZ = strArr;
    }
}
