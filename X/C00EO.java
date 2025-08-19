package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("enable_user_setting_alog")
/* renamed from: X.00EO, reason: invalid class name */
/* loaded from: classes.dex */
public final class C00EO {
    public static final boolean LIZ = SettingsManager.getInstance().getBooleanValue("enable_user_setting_alog", true);
}
