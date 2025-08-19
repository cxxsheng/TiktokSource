package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("download_permission_diff")
/* renamed from: X.00Dv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C086000Dv {
    public static final boolean LIZ = SettingsManager.getInstance().getBooleanValue("download_permission_diff", false);
}
