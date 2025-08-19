package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("flow_force_show_share")
/* renamed from: X.00ET, reason: invalid class name */
/* loaded from: classes.dex */
public final class C00ET {
    public static final boolean LIZ = SettingsManager.getInstance().getBooleanValue("flow_force_show_share", false);
}
