package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.jvm.JvmStatic;

@SettingsKey("ecom_search_lynx_goods_bind_opt_switch")
/* renamed from: X.014d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3156014d {
    @JvmStatic
    public static final boolean LIZ() {
        if (SettingsManager.getInstance().getIntValue("ecom_search_lynx_goods_bind_opt_switch", 1) == 1) {
            return true;
        }
        return false;
    }
}
