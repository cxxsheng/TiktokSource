package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("scan_tag_click_opt")
/* renamed from: X.00FC, reason: invalid class name */
/* loaded from: classes.dex */
public final class C00FC {
    public static final boolean LIZ = SettingsManager.getInstance().getBooleanValue("scan_tag_click_opt", true);
}
