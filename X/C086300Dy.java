package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("duet_permission_diff")
/* renamed from: X.00Dy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C086300Dy {
    public static final boolean LIZ = SettingsManager.getInstance().getBooleanValue("duet_permission_diff", false);
}
