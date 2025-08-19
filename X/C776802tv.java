package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.jvm.JvmStatic;

@SettingsKey("system_auth_setting_opt_exp")
/* renamed from: X.02tv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C776802tv {
    @JvmStatic
    public static final boolean LIZ() {
        return SettingsManager.getInstance().getBooleanValue("system_auth_setting_opt_exp", true);
    }
}
