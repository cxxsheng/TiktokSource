package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("tab_accessibility_slide")
/* renamed from: X.00EI, reason: invalid class name */
/* loaded from: classes.dex */
public final class C00EI {
    public static final boolean LIZ = SettingsManager.getInstance().getBooleanValue("tab_accessibility_slide", true);
}
