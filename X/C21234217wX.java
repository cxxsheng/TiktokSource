package X;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17wX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21234217wX<K, V> implements InterfaceC21200117r2 {
    public final Map<K, List<V>> LIZ;
    public final Function0<List<V>> LIZIZ;

    @Override // X.InterfaceC21200117r2
    public final Collection LIZ(Object obj) {
        List<V> list = this.LIZ.get(obj);
        if (list == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return list;
    }

    @Override // X.InterfaceC21200117r2
    public final V get(K k) {
        List<V> list = this.LIZ.get(k);
        if (list != null) {
            return (V) CollectionsKt___CollectionsKt.lastOrNull((List) list);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C21234217wX(Map<K, List<V>> map, Function0<? extends List<V>> listFactory) {
        Intrinsics.checkNotNullParameter(map, "map");
        Intrinsics.checkNotNullParameter(listFactory, "listFactory");
        this.LIZ = map;
        this.LIZIZ = listFactory;
    }

    public final void LIZIZ(K k, V v) {
        Map<K, List<V>> map = this.LIZ;
        Function0<List<V>> function0 = this.LIZIZ;
        List<V> listInvoke = (List<V>) map.get(k);
        if (listInvoke == null) {
            listInvoke = function0.invoke();
            map.put(k, listInvoke);
        }
        ((List) listInvoke).add(v);
    }
}
