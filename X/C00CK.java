package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("ug_widget_check_provider_enable_setting")
/* renamed from: X.00CK, reason: invalid class name */
/* loaded from: classes.dex */
public final class C00CK {
    public static final boolean LIZ = SettingsManager.getInstance().getBooleanValue("ug_widget_check_provider_enable_setting", true);
}
