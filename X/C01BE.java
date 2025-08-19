package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("has_creator_dash_board")
/* renamed from: X.01BE, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01BE {
    public static boolean LIZ() {
        return SettingsManager.getInstance().getBooleanValue("has_creator_dash_board", false);
    }
}
