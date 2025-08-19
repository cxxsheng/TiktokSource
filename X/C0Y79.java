package X;

import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Y79, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Y79 {
    public final ItemMobParam LIZ;
    public final Map<String, Object> LIZIZ;
    public final int LIZJ;
    public final Map<String, Object> LIZLLL;

    public final String LIZ() {
        return this.LIZ.LJIL.invoke(null);
    }

    public C0Y79(ItemMobParam itemMobParam, Map<String, ? extends Object> map, int i) {
        Object obj;
        Intrinsics.checkNotNullParameter(itemMobParam, "itemMobParam");
        this.LIZ = itemMobParam;
        this.LIZIZ = map;
        this.LIZJ = i;
        if (map != null) {
            obj = map.get("challenge_info");
        } else {
            obj = null;
        }
        this.LIZLLL = obj instanceof Map ? (Map) obj : null;
    }
}
