package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("profile_cover_load_report")
/* renamed from: X.00EM, reason: invalid class name */
/* loaded from: classes.dex */
public final class C00EM {
    public static final boolean LIZ = SettingsManager.getInstance().getBooleanValue("profile_cover_load_report", false);
}
