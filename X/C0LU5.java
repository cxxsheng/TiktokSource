package X;

import com.google.gson.JsonElement;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LU5, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LU5<E, T> {
    public final Map<Integer, Pair<Class<?>, Function1<Object, T>>> LIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public C0LU5(Map<Integer, ? extends Pair<? extends Class<?>, ? extends Function1<Object, ? extends T>>> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        this.LIZ = map;
    }

    public final Object LIZ(C264110AGo item) {
        Pair<Class<?>, Function1<Object, T>> pair;
        Object objLIZ;
        Intrinsics.checkNotNullParameter(item, "item");
        if ((item.LIZ() == null && item.LIZIZ() == null) || (pair = this.LIZ.get(item.LIZIZ())) == null) {
            return null;
        }
        Class<?> first = pair.getFirst();
        Function1<Object, T> second = pair.getSecond();
        JsonElement jsonElementLIZ = item.LIZ();
        if (first == null || jsonElementLIZ == null || (objLIZ = C616402Lv.LIZ(jsonElementLIZ, first)) == null) {
            return null;
        }
        return second.invoke(objLIZ);
    }
}
