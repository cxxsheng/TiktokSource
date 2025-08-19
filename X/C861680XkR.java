package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("search_ad_ecommerce_track")
/* renamed from: X.0XkR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C861680XkR {
    public static boolean LIZ() {
        return SettingsManager.getInstance().getBooleanValue("search_ad_ecommerce_track", true);
    }
}
