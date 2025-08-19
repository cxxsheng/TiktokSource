package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("live_reflow_applink_switch")
/* renamed from: X.00CU, reason: invalid class name */
/* loaded from: classes.dex */
public final class C00CU {
    public static final boolean LIZ = SettingsManager.getInstance().getBooleanValue("live_reflow_applink_switch", true);
}
