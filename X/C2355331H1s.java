package X;

import android.text.TextUtils;
import com.bytedance.common.utility.Logger;
import com.bytedance.frameworks.baselib.network.http.NetworkParams;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import java.util.Map;

/* renamed from: X.1H1s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2355331H1s {
    public static long LIZLLL = 100;
    public static volatile boolean LJ;
    public final long LIZ;
    public final long LIZIZ;
    public volatile boolean LIZJ;

    public static boolean LIZIZ(String str, boolean z) {
        if (!LJ || TextUtils.isEmpty(str)) {
            return false;
        }
        if (z) {
            if (!str.contains("\\\"net_error\\\":-7") || !str.contains("WebSocket opening handshake timed out")) {
                return false;
            }
            return true;
        }
        if (!str.contains("\"error_code\":-193") && (!str.contains("\"error_code\":-356") || !str.contains("\\\"internal_error\\\":67"))) {
            return false;
        }
        return true;
    }

    public C2355331H1s(Map<String, Object> map, boolean z) {
        this.LIZJ = true;
        if (NetworkParams.getDestroyDeltaMillis() <= 0) {
            Logger.debug();
            return;
        }
        LIZLLL = NetworkParams.getDestroyDeltaMillis();
        long jLIZ = LIZ(0L, "destroy_timeout_millis", map);
        if (jLIZ < 1000) {
            Logger.debug();
            return;
        }
        LJ = true;
        if (z) {
            this.LIZ = jLIZ - LIZLLL;
            Logger.debug();
            return;
        }
        long jLIZ2 = LIZ(ImSdkSlowDbOpCostLimitSettings.DEFAULT, "fallback_timeout_mills", map);
        Logger.debug();
        if (jLIZ2 >= jLIZ) {
            this.LIZJ = false;
            Logger.debug();
            this.LIZIZ = jLIZ - LIZLLL;
            return;
        }
        long j = LIZLLL;
        this.LIZIZ = jLIZ2 - j;
        long j2 = (jLIZ - jLIZ2) - j;
        this.LIZ = j2;
        if (j2 < 0) {
            Logger.debug();
            this.LIZJ = false;
        }
    }

    public static long LIZ(long j, String str, Map map) {
        Map map2 = (Map) map.get("custom_headers");
        if (map2 == null || map2.isEmpty() || !map2.containsKey(str)) {
            return j;
        }
        String str2 = (String) map2.get(str);
        if (TextUtils.isEmpty(str2)) {
            return j;
        }
        try {
            int iIntValue = Integer.valueOf(str2).intValue();
            if (iIntValue > 0) {
                return iIntValue;
            }
            return j;
        } catch (Exception unused) {
            return j;
        }
    }
}
