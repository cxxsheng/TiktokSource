package X;

import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogApiConfigManager;
import com.bytedance.ug.sdk.luckydog.api.util.SharePrefHelper;

/* renamed from: X.14xV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20475814xV {
    public static volatile int LIZ = -1;

    public static boolean LIZ() {
        int appId = LuckyDogApiConfigManager.INSTANCE.getAppId();
        if (appId != 8662 && appId != 8661) {
            return true;
        }
        if (LIZ == -1) {
            LIZ = SharePrefHelper.getInstance().getPref("sp_key_new_timer", Boolean.FALSE) ? 1 : 0;
        }
        if (LIZ == 1) {
            return true;
        }
        return false;
    }
}
