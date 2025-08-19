package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("login_methods_cache_settings")
/* renamed from: X.00CT, reason: invalid class name */
/* loaded from: classes.dex */
public final class C00CT {
    public static final int LIZ = SettingsManager.getInstance().getIntValue("login_methods_cache_settings", 5);
}
