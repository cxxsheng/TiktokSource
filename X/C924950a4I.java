package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("enable_long_press_dislike_tabs")
/* renamed from: X.0a4I, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C924950a4I {
    public static final String[] LIZ;

    static {
        String[] strArr = {"homepage_hot", "homepage_follow", "homepage_fresh", "homepage_follow_ecom", "homepage_ecom_follow", "homepage_tablive", "homepage_trending", "homepage_xlive", "homepage_mediumvideo"};
        String[] strArr2 = (String[]) SettingsManager.getInstance().getValueSafely("enable_long_press_dislike_tabs", String[].class, strArr);
        if (strArr2 != null) {
            strArr = strArr2;
        }
        LIZ = strArr;
    }
}
