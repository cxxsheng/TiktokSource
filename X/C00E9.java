package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("profile_android_collect_dot_log_switch")
/* renamed from: X.00E9, reason: invalid class name */
/* loaded from: classes.dex */
public final class C00E9 {
    public static final boolean LIZ = SettingsManager.getInstance().getBooleanValue("profile_android_collect_dot_log_switch", false);
}
