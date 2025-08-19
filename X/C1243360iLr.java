package X;

import com.bytedance.timonbase.cache.TMCacheService;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.0iLr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1243360iLr {
    public static final Map<String, Object> LIZ = new LinkedHashMap();
    public static boolean LIZIZ;

    public static long LIZIZ() {
        long jLongValue;
        if (!LIZIZ) {
            LIZIZ = TMCacheService.LIZIZ().getBoolean("init.is_update_config_successfully", false);
        }
        if (!LIZIZ) {
            LIZLLL();
        }
        Object obj = ((LinkedHashMap) LIZ).get("silent_mode_duration");
        if (!(obj instanceof Long)) {
            obj = null;
        }
        Long l = (Long) obj;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 60000;
        }
        return TMCacheService.LIZIZ().getLong("silent_mode_duration", jLongValue);
    }

    /* JADX WARN: Removed duplicated region for block: B:89:0x01c0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZLLL() {
        /*
            Method dump skipped, instructions count: 465
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1243360iLr.LIZLLL():void");
    }

    public static void LIZJ(String str, boolean z) {
        TMCacheService.LIZIZ().putBoolean(str, z);
    }

    public static boolean LIZ(String str, boolean z) {
        if (!LIZIZ) {
            LIZIZ = TMCacheService.LIZIZ().getBoolean("init.is_update_config_successfully", false);
        }
        if (!LIZIZ) {
            LIZLLL();
        }
        Object obj = ((LinkedHashMap) LIZ).get(str);
        if (!(obj instanceof Boolean)) {
            obj = null;
        }
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            z = bool.booleanValue();
        }
        return TMCacheService.LIZIZ().getBoolean(str, z);
    }
}
