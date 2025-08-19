package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("privacy_settings_show_iron_fans")
/* renamed from: X.00mb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C221800mb {
    public static final boolean LIZ = SettingsManager.getInstance().getBooleanValue("privacy_settings_show_iron_fans", true);
}
