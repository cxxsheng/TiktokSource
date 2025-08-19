package X;

import android.util.LruCache;
import com.bytedance.locallife.cube.api.model.DecodeInfo;
import com.bytedance.locallife.cube.api.model.DecodeRecord;
import com.bytedance.locallife.cube.api.model.GeckoInfo;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0puI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1533790puI {
    public static final LruCache<GeckoInfo, DecodeInfo> LIZ;
    public static final LruCache<String, DecodeInfo> LIZIZ;
    public static final ConcurrentHashMap<GeckoInfo, DecodeRecord> LIZJ;
    public static final ConcurrentHashMap<String, DecodeRecord> LIZLLL;
    public static final ConcurrentHashMap<String, List<String>> LJ;

    static {
        int iLIZ;
        InterfaceC1533850puO interfaceC1533850puOLIZ = C1533980pub.LIZ();
        int iLIZ2 = 30;
        if (interfaceC1533850puOLIZ != null) {
            iLIZ = ((C1534030pug) interfaceC1533850puOLIZ).LIZ("poi_cube_pre_decode_cache_pool_size", 30);
        } else {
            iLIZ = 30;
        }
        LIZ = new LruCache<>(iLIZ);
        InterfaceC1533850puO interfaceC1533850puOLIZ2 = C1533980pub.LIZ();
        if (interfaceC1533850puOLIZ2 != null) {
            iLIZ2 = ((C1534030pug) interfaceC1533850puOLIZ2).LIZ("poi_cube_pre_decode_cache_pool_size", 30);
        }
        LIZIZ = new LruCache<>(iLIZ2);
        LIZJ = new ConcurrentHashMap<>();
        LIZLLL = new ConcurrentHashMap<>();
        LJ = new ConcurrentHashMap<>();
    }

    public static DecodeInfo LIZ(String str, String str2) {
        if (str != null && str.length() != 0 && str2 != null && str2.length() != 0) {
            return LIZ.get(new GeckoInfo(str, str2));
        }
        return null;
    }
}
