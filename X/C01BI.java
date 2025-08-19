package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("familiar_recommend_to_friends_show_tag")
/* renamed from: X.01BI, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01BI {
    public static boolean LIZ() {
        if (true == SettingsManager.getInstance().getBooleanValue("familiar_recommend_to_friends_show_tag", true)) {
            return true;
        }
        return false;
    }
}
