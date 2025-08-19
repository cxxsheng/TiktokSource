package X;

import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.0N4K, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0N4K {
    public static final String LIZ(Object obj) {
        List list;
        if (obj instanceof String) {
            return (String) obj;
        }
        if (!(obj instanceof Map)) {
            return null;
        }
        Object obj2 = ((Map) obj).get("url_list");
        if (!(obj2 instanceof List) || (list = (List) obj2) == null) {
            return null;
        }
        return (String) CollectionsKt___CollectionsKt.getOrNull(list, 0);
    }
}
