package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("block_list_remove_item_settings")
/* renamed from: X.10Wg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19301110Wg {
    public static boolean LIZ() {
        return SettingsManager.getInstance().getBooleanValue("block_list_remove_item_settings", true);
    }
}
