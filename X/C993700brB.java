package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0brB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C993700brB {
    public static long LIZIZ;
    public static boolean LIZJ;
    public static String LJII;
    public static long LIZ = System.currentTimeMillis();
    public static String LIZLLL = "default";
    public static final Set<String> LJ = new LinkedHashSet();
    public static final Set<String> LJFF = new LinkedHashSet();
    public static boolean LJI = true;
    public static final Map<String, Object> LJIIIIZZ = new LinkedHashMap();

    public static void LIZ(String moduleName) {
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        if (LIZJ) {
            return;
        }
        LIZIZ("click_skylight", moduleName);
        LIZJ = true;
        LJI = false;
    }

    public static void LIZIZ(String str, String str2) {
        String str3;
        long jCurrentTimeMillis = (System.currentTimeMillis() - LIZ) + LIZIZ;
        HashMap map = new HashMap();
        map.put(MiPushCommandMessage.KEY_REASON, str);
        map.put("duration", String.valueOf(jCurrentTimeMillis));
        map.put("enter_method", LIZLLL);
        map.put("total_element_id", CollectionsKt___CollectionsKt.joinToString$default(LJ, null, null, null, 0, null, null, 63, null));
        map.put("loading_element_id", CollectionsKt___CollectionsKt.joinToString$default(LJFF, null, null, null, 0, null, null, 63, null));
        if (LJI) {
            str3 = ProfileManager.VERSION;
        } else {
            str3 = "0";
        }
        map.put("is_first", str3);
        String str4 = "";
        if (str2 == null) {
            str2 = "";
        }
        map.put("module_name", str2);
        String str5 = LJII;
        if (str5 != null) {
            str4 = str5;
        }
        map.put("poi_backend_type", str4);
        for (Map.Entry entry : ((LinkedHashMap) LJIIIIZZ).entrySet()) {
            map.put(entry.getKey(), entry.getValue().toString());
        }
        if (LJI) {
            map.put("first_time_interval", String.valueOf(System.currentTimeMillis() - C997103oM.LIZ.LJIIIIZZ));
        }
        C1002310c54.LIZJ("skylight_stay_time", map);
    }
}
