package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("yyg_enable")
/* renamed from: X.00oH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C232200oH {
    public static boolean LIZ() {
        return SettingsManager.getInstance().getBooleanValue("yyg_enable", true);
    }
}
