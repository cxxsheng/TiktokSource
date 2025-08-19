package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("show_clear_school_info_button")
/* renamed from: X.00E6, reason: invalid class name */
/* loaded from: classes.dex */
public final class C00E6 {
    public static final boolean LIZ = SettingsManager.getInstance().getBooleanValue("show_clear_school_info_button", true);
}
