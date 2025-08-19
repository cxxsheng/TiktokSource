package X;

import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Y7V, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Y7V {
    public final ItemMobParam LIZ;
    public final Map<String, Object> LIZIZ;
    public final int LIZJ;
    public final Map<String, Object> LIZLLL;
    public final Map<String, Object> LJ;

    public final String LIZ() {
        String str;
        Map<String, Object> map = this.LIZIZ;
        Object obj = null;
        if (map != null) {
            obj = map.get("ala_src");
        }
        if (!(obj instanceof String) || (str = (String) obj) == null) {
            return "";
        }
        return str;
    }

    public final String LIZIZ() {
        String str;
        Map<String, String> map = this.LIZ.LJJIIJZLJL;
        if (map == null || (str = map.get("search_result_id")) == null) {
            return "";
        }
        return str;
    }

    public C0Y7V(ItemMobParam itemMobParam, Map<String, ? extends Object> map, int i) {
        Object obj;
        Map<String, Object> map2;
        Object obj2;
        Intrinsics.checkNotNullParameter(itemMobParam, "itemMobParam");
        this.LIZ = itemMobParam;
        this.LIZIZ = map;
        this.LIZJ = i;
        if (map != null) {
            obj = map.get("city_info");
        } else {
            obj = null;
        }
        if (obj instanceof Map) {
            map2 = (Map) obj;
        } else {
            map2 = null;
        }
        this.LIZLLL = map2;
        Map<String, String> map3 = itemMobParam.LJJIIJZLJL;
        if (map3 != null) {
            obj2 = (String) map3.get("logpb");
        } else {
            obj2 = null;
        }
        this.LJ = obj2 instanceof Map ? (Map) obj2 : null;
    }
}
