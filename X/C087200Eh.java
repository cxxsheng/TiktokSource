package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("global_digg_rollback_setting")
/* renamed from: X.00Eh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C087200Eh {
    public static final boolean LIZ = SettingsManager.getInstance().getBooleanValue("global_digg_rollback_setting", false);
}
