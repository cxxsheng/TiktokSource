package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("profile_dynamic_cover_refresh_fix")
/* renamed from: X.00D7, reason: invalid class name */
/* loaded from: classes.dex */
public final class C00D7 {
    public static final boolean LIZ = SettingsManager.getInstance().getBooleanValue("profile_dynamic_cover_refresh_fix", true);
}
