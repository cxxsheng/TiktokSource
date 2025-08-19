package X;

import android.util.LruCache;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.aweme.cube.api.model.DecodeInfo;
import com.bytedance.ies.ugc.aweme.cube.api.model.DecodeRecord;
import com.bytedance.ies.ugc.aweme.cube.api.model.GeckoInfo;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0puH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1533780puH {
    public static final LruCache<GeckoInfo, DecodeInfo> LIZ = new LruCache<>(ABManager.getInstance().getIntValue(true, "poi_cube_pre_decode_cache_pool_size", 31744, 30));
    public static final LruCache<String, DecodeInfo> LIZIZ = new LruCache<>(ABManager.getInstance().getIntValue(true, "poi_cube_pre_decode_cache_pool_size", 31744, 30));
    public static final ConcurrentHashMap<GeckoInfo, DecodeRecord> LIZJ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, DecodeRecord> LIZLLL = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, List<String>> LJ = new ConcurrentHashMap<>();

    public static DecodeInfo LIZ(String str, String str2) {
        if (str != null && str.length() != 0 && str2 != null && str2.length() != 0) {
            return LIZ.get(new GeckoInfo(str, str2));
        }
        return null;
    }
}
