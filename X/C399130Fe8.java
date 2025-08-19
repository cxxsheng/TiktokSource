package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("im_safe_shared_album")
/* renamed from: X.0Fe8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C399130Fe8 {
    public static boolean LIZ() {
        return SettingsManager.getInstance().getBooleanValue("im_safe_shared_album", true);
    }
}
