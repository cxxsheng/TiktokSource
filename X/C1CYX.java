package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("notice_force_single_mode_settings")
/* renamed from: X.1CYX, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1CYX {
    public static final C1CYX LIZ = new C1CYX();
    public static final boolean LIZIZ = SettingsManager.getInstance().getBooleanValue("notice_force_single_mode_settings", true);
}
