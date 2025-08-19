package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("f2f_location_legacy_fix")
/* renamed from: X.00DI, reason: invalid class name */
/* loaded from: classes.dex */
public final class C00DI {
    public static final boolean LIZ = SettingsManager.getInstance().getBooleanValue("f2f_location_legacy_fix", true);
}
