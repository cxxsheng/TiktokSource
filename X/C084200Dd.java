package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("following_online_status_settings")
/* renamed from: X.00Dd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C084200Dd {
    public static final boolean LIZ = SettingsManager.getInstance().getBooleanValue("following_online_status_settings", false);
}
