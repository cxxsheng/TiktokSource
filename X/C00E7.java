package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("profile_multi_ip_opt")
/* renamed from: X.00E7, reason: invalid class name */
/* loaded from: classes.dex */
public final class C00E7 {
    public static final boolean LIZ = SettingsManager.getInstance().getBooleanValue("profile_multi_ip_opt", false);
}
