package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("logout_switch_opt_settings")
/* renamed from: X.00CL, reason: invalid class name */
/* loaded from: classes.dex */
public final class C00CL {
    public static final boolean LIZ = SettingsManager.getInstance().getBooleanValue("logout_switch_opt_settings", true);
}
