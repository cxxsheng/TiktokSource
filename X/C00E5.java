package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("post_network_state_observer_opt")
/* renamed from: X.00E5, reason: invalid class name */
/* loaded from: classes.dex */
public final class C00E5 {
    public static final boolean LIZ = SettingsManager.getInstance().getBooleanValue("post_network_state_observer_opt", true);
}
