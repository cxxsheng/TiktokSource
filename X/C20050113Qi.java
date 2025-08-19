package X;

import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.network.NetworkCommonParams;
import com.ss.android.common.applog.AppLog;
import com.ss.android.ugc.aweme.app.SharePrefCache;
import com.ss.android.ugc.aweme.video.experiment.PlayerAbUrlAddParamsUseCacheExp;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13Qi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20050113Qi {
    public static Map<String, String> LIZ = new HashMap();
    public static long LIZIZ = -1;

    public static String LIZJ(String str) {
        if (!TextUtils.isEmpty(str) && str.contains("aweme/v1/play")) {
            return LIZ(str).LJ();
        }
        return str;
    }

    public static Map<String, String> LIZLLL(String str) {
        HashMap map = new HashMap();
        Uri uri = Uri.parse(str);
        for (String str2 : uri.getQueryParameterNames()) {
            map.put(str2, uri.getQueryParameter(str2));
        }
        return map;
    }

    public static String LIZIZ(String url) {
        C1440650nU4 c1440650nU4 = new C1440650nU4(url);
        if (!SharePrefCache.inst().getTTRegion().getCache().booleanValue()) {
            c1440650nU4.LIZLLL("pass-region", ProfileManager.VERSION);
        }
        if (!SharePrefCache.inst().getTTRoute().getCache().booleanValue()) {
            c1440650nU4.LIZLLL("pass-route", ProfileManager.VERSION);
        }
        if (C167200dn.LIZ) {
            Intrinsics.checkNotNullParameter(url, "url");
            return NetworkCommonParams.LIZIZ(url, false, 14);
        }
        return AppLog.addCommonParams(c1440650nU4.LJ(), true);
    }

    public static C1440650nU4 LIZ(String str) {
        Map<String, String> map;
        if (((Boolean) PlayerAbUrlAddParamsUseCacheExp.LIZ.getValue()).booleanValue()) {
            if (LIZIZ > SystemClock.elapsedRealtime() && (map = LIZ) != null && ((HashMap) map).size() > 0) {
                C1440650nU4 c1440650nU4 = new C1440650nU4(str);
                for (Map.Entry entry : ((HashMap) LIZ).entrySet()) {
                    c1440650nU4.LIZLLL((String) entry.getKey(), (String) entry.getValue());
                }
                return c1440650nU4;
            }
            String strLIZIZ = LIZIZ(str);
            Map<String, String> mapLIZLLL = LIZLLL(str);
            HashMap map2 = new HashMap(LIZLLL(strLIZIZ));
            Iterator it = ((HashMap) mapLIZLLL).keySet().iterator();
            while (it.hasNext()) {
                map2.remove(it.next());
            }
            LIZ = map2;
            if (map2.size() > 0) {
                LIZIZ = SystemClock.elapsedRealtime() + 1000;
            }
            return new C1440650nU4(strLIZIZ);
        }
        return new C1440650nU4(LIZIZ(str));
    }
}
