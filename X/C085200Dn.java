package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("im_tab_unread_count_accessibility_update_immediately")
/* renamed from: X.00Dn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C085200Dn {
    public static final boolean LIZ = SettingsManager.getInstance().getBooleanValue("im_tab_unread_count_accessibility_update_immediately", true);
}
