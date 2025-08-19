package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("enable_self_postwork_count_mismatch_detect")
/* renamed from: X.00EG, reason: invalid class name */
/* loaded from: classes.dex */
public final class C00EG {
    public static final boolean LIZ = SettingsManager.getInstance().getBooleanValue("enable_self_postwork_count_mismatch_detect", false);
}
