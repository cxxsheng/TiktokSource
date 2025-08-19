package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("profile_collect_pager_notify_fix")
/* renamed from: X.00EK, reason: invalid class name */
/* loaded from: classes.dex */
public final class C00EK {
    public static final boolean LIZ = SettingsManager.getInstance().getBooleanValue("profile_collect_pager_notify_fix", true);
}
