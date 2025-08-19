package X;

import com.bytedance.retrofit2.Retrofit;
import com.xiaomi.mipush.sdk.Constants;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.0wci, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1791970wci {
    public static volatile C1791970wci LIZJ;
    public Retrofit LIZ;
    public volatile Map<String, String> LIZIZ;

    public static synchronized C1791970wci LIZIZ() {
        if (LIZJ == null) {
            LIZJ = new C1791970wci();
        }
        return LIZJ;
    }

    public final Map<String, String> LIZ() {
        if (this.LIZIZ == null) {
            synchronized (C1791970wci.class) {
                if (this.LIZIZ == null) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("sdk_version", "2.0.10-1");
                    linkedHashMap.put("device_type", C2268001Dj9.LJIJI.LIZIZ);
                    linkedHashMap.put("device_platform", "android");
                    linkedHashMap.put("status", String.valueOf(C2268001Dj9.LJIJI.LIZJ));
                    linkedHashMap.put("aid", String.valueOf(C2268001Dj9.LJIJI.LIZLLL));
                    linkedHashMap.put("app_name", C2268001Dj9.LJIJI.LJ);
                    linkedHashMap.put(Constants.EXTRA_KEY_APP_VERSION, C2268001Dj9.LJIJI.LJFF);
                    linkedHashMap.put("update_version_code", String.valueOf(C2268001Dj9.LJIJI.LJI));
                    linkedHashMap.put("device_id", C2268001Dj9.LJIJI.LJII);
                    linkedHashMap.put("user_id", C2268001Dj9.LJIJI.LJIIIIZZ);
                    linkedHashMap.put("net_status", C0IJ2.LIZ());
                    this.LIZIZ = new LinkedHashMap(linkedHashMap);
                }
            }
        }
        return this.LIZIZ;
    }
}
