package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("profile_unblock_revert_post")
/* renamed from: X.00EH, reason: invalid class name */
/* loaded from: classes.dex */
public final class C00EH {
    public static final boolean LIZ = SettingsManager.getInstance().getBooleanValue("profile_unblock_revert_post", true);
}
