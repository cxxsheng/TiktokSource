package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("home_search_icon_stable")
/* renamed from: X.0hta, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1225830hta {
    public static final String[] LIZ;

    static {
        String[] strArr = (String[]) SettingsManager.getInstance().getValueSafely("home_search_icon_stable", String[].class, null);
        if (strArr == null) {
            strArr = new String[]{"IFeedListType.RECOMMEND"};
        }
        LIZ = strArr;
    }
}
