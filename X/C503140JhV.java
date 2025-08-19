package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("water_mark_setting")
/* renamed from: X.0JhV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C503140JhV {
    public static boolean LIZ() {
        return SettingsManager.getInstance().getBooleanValue("water_mark_setting", true);
    }
}
