package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("profile_page_load_monitor_opt")
/* renamed from: X.01Aa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C330901Aa {
    public static final boolean LIZ = SettingsManager.getInstance().getBooleanValue("profile_page_load_monitor_opt", true);
}
