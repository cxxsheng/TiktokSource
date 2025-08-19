package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.jvm.JvmStatic;

@SettingsKey("landing_to_profile_setting")
/* renamed from: X.014e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3157014e {
    @JvmStatic
    public static final boolean LIZ() {
        return SettingsManager.getInstance().getBooleanValue("landing_to_profile_setting", true);
    }
}
