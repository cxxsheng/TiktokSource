package X;

import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.13GS, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13GS {
    public static List LIZ(List list) {
        if (list != null) {
            List listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(list);
            if (listFilterNotNull.size() != list.size()) {
                return CollectionsKt__CollectionsKt.emptyList();
            }
            return listFilterNotNull;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }
}
