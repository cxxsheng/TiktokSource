package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("profile_pop_trigger_fix")
/* renamed from: X.00EF, reason: invalid class name */
/* loaded from: classes.dex */
public final class C00EF {
    public static final boolean LIZ = SettingsManager.getInstance().getBooleanValue("profile_pop_trigger_fix", true);
}
