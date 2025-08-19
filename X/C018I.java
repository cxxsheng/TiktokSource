package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("fix_check_user_live_status")
/* renamed from: X.018I, reason: invalid class name */
/* loaded from: classes.dex */
public final class C018I {
    public static final boolean LIZ = SettingsManager.getInstance().getBooleanValue("fix_check_user_live_status", false);
}
