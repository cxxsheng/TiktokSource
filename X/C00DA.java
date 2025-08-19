package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("profile_preload_holder_call_time_opt")
/* renamed from: X.00DA, reason: invalid class name */
/* loaded from: classes.dex */
public final class C00DA {
    public static final boolean LIZ = SettingsManager.getInstance().getBooleanValue("profile_preload_holder_call_time_opt", false);
}
