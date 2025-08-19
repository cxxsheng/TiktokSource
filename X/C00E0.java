package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("privacy_not_see_remove_post_opt")
/* renamed from: X.00E0, reason: invalid class name */
/* loaded from: classes.dex */
public final class C00E0 {
    public static final boolean LIZ = SettingsManager.getInstance().getBooleanValue("privacy_not_see_remove_post_opt", true);
}
