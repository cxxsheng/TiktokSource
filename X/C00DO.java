package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("max_times_supplementary_requests_red_dot_during_startup")
/* renamed from: X.00DO, reason: invalid class name */
/* loaded from: classes.dex */
public final class C00DO {
    public static final int LIZ = SettingsManager.getInstance().getIntValue("max_times_supplementary_requests_red_dot_during_startup", 1);
}
