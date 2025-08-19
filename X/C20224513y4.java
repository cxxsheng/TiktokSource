package X;

import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13y4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20224513y4 {
    public static final void LIZ(Object obj, List list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        if (!list.contains(obj)) {
            list.add(obj);
        }
    }

    public static final <T> void LIZIZ(List<T> list, T t2) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        if (t2 == null) {
            return;
        }
        list.add(t2);
    }

    public static final <KEY, VALUE> void LIZJ(Map<KEY, VALUE> map, KEY key, VALUE value) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        if (!map.containsKey(key)) {
            map.put(key, value);
        }
    }

    public static final List LIZLLL(int i, int i2, List list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        if (i >= 0 && i < list.size()) {
            return CollectionsKt___CollectionsKt.take(list.subList(i, list.size()), i2);
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }
}
