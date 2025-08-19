package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("homepage_edit_panel_haptic_enable")
/* renamed from: X.00De, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C084300De {
    public static final boolean LIZ = SettingsManager.getInstance().getBooleanValue("homepage_edit_panel_haptic_enable", true);
}
