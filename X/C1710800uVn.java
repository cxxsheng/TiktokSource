package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("im_cell_crash_fix")
/* renamed from: X.0uVn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1710800uVn {
    public static boolean LIZ() {
        return SettingsManager.getInstance().getBooleanValue("im_cell_crash_fix", true);
    }
}
