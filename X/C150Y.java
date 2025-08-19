package X;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.luckydog.api.ab.ABServiceManager;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.util.SharePrefHelper;
import java.util.HashMap;
import org.json.JSONObject;

/* renamed from: X.150Y, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C150Y {
    public static String LIZ;

    public C150Y() {
        LIZ = SharePrefHelper.getInstance("luckydog_ab_settings.prefs").getPref("key_ab_settings", "");
    }

    public static void LIZ(JSONObject jSONObject) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        if (jSONObject != null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        } else {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "{}";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("update(), newConfig = ");
        sb.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        LuckyDogLogger.i("ABServiceConfigManager", StringBuilderCache.release(sb));
        if (!strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString.equals(LIZ)) {
            LIZ = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
            SharePrefHelper.getInstance("luckydog_ab_settings.prefs").setPref("key_ab_settings", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            if (!ABServiceManager.LJ.get()) {
                ABServiceManager.LIZJ();
                return;
            }
            for (Class cls : ((HashMap) ABServiceManager.LIZIZ).keySet()) {
                ABServiceManager.LIZIZ(cls, (String) ((HashMap) ABServiceManager.LIZIZ).get(cls));
            }
        }
    }
}
