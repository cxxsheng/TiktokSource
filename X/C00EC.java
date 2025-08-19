package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("my_profile_count_fallback")
/* renamed from: X.00EC, reason: invalid class name */
/* loaded from: classes.dex */
public final class C00EC {
    public static final boolean LIZ = SettingsManager.getInstance().getBooleanValue("my_profile_count_fallback", true);
}
