package X;

import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.tokenunion.helper.TokenUnionCompatibleHelper;
import com.bytedance.ug.sdk.luckydog.tokenunion.manager.TokenUnionConfigManager;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* renamed from: X.0HwN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C461400HwN {
    public static boolean LIZIZ(Map<String, String> map) {
        if (map == null || map.size() <= 0 || !map.containsKey("luckydog_base") || TextUtils.isEmpty(map.get("luckydog_base")) || !map.containsKey("luckydog_data") || TextUtils.isEmpty(map.get("luckydog_data")) || !map.containsKey("luckydog_token") || TextUtils.isEmpty(map.get("luckydog_token"))) {
            return false;
        }
        return true;
    }

    public static void LIZJ(Map<String, String> map) {
        C461510HwY.LIZIZ("NetworkManager", "putCommonParams called");
        if (map == null) {
            map = new HashMap<>();
        }
        if (!TokenUnionConfigManager.getInstance().LIZJ) {
            C461510HwY.LIZ("NetworkManager", "putCommonParams() sdk没有初始化，返回空");
            return;
        }
        map.put("luckydog_base", TokenUnionCompatibleHelper.getInstance().getActBase());
        map.put("luckydog_data", TokenUnionCompatibleHelper.getInstance().getActData());
        map.put("luckydog_token", TokenUnionCompatibleHelper.getInstance().getActToken());
    }

    public static void LIZ(Uri.Builder builder, Map<String, String> map) {
        HashMap map2 = (HashMap) map;
        if (map2.size() > 0) {
            try {
                Set<String> queryParameterNames = builder.build().getQueryParameterNames();
                for (Map.Entry entry : map2.entrySet()) {
                    String str = (String) entry.getKey();
                    String str2 = (String) entry.getValue();
                    if (!queryParameterNames.contains(str) && !TextUtils.isEmpty(str2)) {
                        builder.appendQueryParameter(str, str2);
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.tokenunion.n.NetworkManager", "acomp", "java/lang/Throwable", ProfileManager.VERSION);
                C461510HwY.LIZIZ("NetworkManager", th.getLocalizedMessage());
            }
        }
    }
}
