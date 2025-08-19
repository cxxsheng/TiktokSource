package X;

import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.0UZX, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UZX implements AnonymousClass0330<C0UZW> {
    public final /* synthetic */ Map<String, Set<String>> LIZ;

    public C0UZX(Map<String, Set<String>> map) {
        this.LIZ = map;
    }

    @Override // X.AnonymousClass0330
    public final boolean LIZ(Map<String, ? extends Object> map) {
        Set setIntersect;
        C0UZW c0uzwLIZIZ = C0UZV.LIZIZ(map);
        if (c0uzwLIZIZ == null) {
            return false;
        }
        boolean zContainsKey = this.LIZ.containsKey(c0uzwLIZIZ.LIZIZ());
        if (c0uzwLIZIZ.LIZ() != null && zContainsKey) {
            Set<String> set = this.LIZ.get(c0uzwLIZIZ.LIZIZ());
            if (set == null || (setIntersect = CollectionsKt___CollectionsKt.intersect(set, c0uzwLIZIZ.LIZ())) == null || !(!setIntersect.isEmpty())) {
                return false;
            }
            return true;
        }
        return zContainsKey;
    }
}
