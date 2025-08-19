package X;

import com.bytedance.frameworks.baselib.network.http.util.LRUCache;
import com.ss.android.ugc.aweme.adaptation.FeedAdaptInfoReportAB;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.JvmStatic;

/* renamed from: X.13Ts, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20058913Ts {
    public static final LRUCache<String, Map<String, String>> LIZ = new LRUCache<>(5);
    public static int LIZIZ;
    public static float LIZJ;

    @JvmStatic
    public static final void LIZ(int i, String str) {
        if (!FeedAdaptInfoReportAB.LIZ() || str == null) {
            return;
        }
        LRUCache<String, Map<String, String>> lRUCache = LIZ;
        Map<String, String> mapLIZIZ = lRUCache.LIZIZ(str);
        if (mapLIZIZ == null) {
            mapLIZIZ = new ConcurrentHashMap<>();
            lRUCache.LIZJ(str, mapLIZIZ);
        }
        mapLIZIZ.put("video_fit_type", String.valueOf(i));
    }

    @JvmStatic
    public static final void LIZIZ(int i, int i2, int i3, int i4, String str) {
        float f;
        int i5;
        if (!FeedAdaptInfoReportAB.LIZ() || str == null) {
            return;
        }
        float f2 = 0.0f;
        int i6 = 0;
        if (i > i3) {
            f = (((i - i3) * i2) / (i * i2)) + 0.0f;
            i5 = 1;
        } else {
            f = 0.0f;
            i5 = 0;
        }
        if (i2 > i4) {
            i5 += 2;
            f += ((i2 - i4) * i) / (i * i2);
        }
        if (i < i3) {
            f2 = 0.0f + (((i3 - i) * i4) / (i3 * i4));
            i6 = 1;
        }
        if (i2 < i4) {
            i6 += 2;
            f2 += ((i4 - i2) * i3) / (i3 * i4);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (i5 != 0) {
            linkedHashMap.put("video_exceed_screen_type", String.valueOf(i5));
            linkedHashMap.put("video_exceed_screen_ratio", String.valueOf(f));
        }
        if (i6 != 0) {
            linkedHashMap.put("video_screen_vacancy_type", String.valueOf(i6));
            linkedHashMap.put("video_screen_vacancy_ratio", String.valueOf(f2));
        }
        if (!linkedHashMap.isEmpty()) {
            LRUCache<String, Map<String, String>> lRUCache = LIZ;
            Map<String, String> mapLIZIZ = lRUCache.LIZIZ(str);
            if (mapLIZIZ == null) {
                mapLIZIZ = new ConcurrentHashMap<>();
                lRUCache.LIZJ(str, mapLIZIZ);
            }
            mapLIZIZ.remove("video_exceed_screen_type");
            mapLIZIZ.remove("video_exceed_screen_ratio");
            mapLIZIZ.remove("video_screen_vacancy_type");
            mapLIZIZ.remove("video_screen_vacancy_ratio");
            mapLIZIZ.putAll(linkedHashMap);
        }
    }
}
