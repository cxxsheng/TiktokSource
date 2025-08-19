package X;

import com.bytedance.jedi.model.traceable.ITracePoint;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DiV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C350880DiV<T> implements InterfaceC350920DiZ<T> {
    public static final C350870DiU LIZJ = new C350870DiU();
    public final T LIZ;
    public final LinkedHashSet<Pair<ITracePoint<?>, Long>> LIZIZ;

    @Override // X.InterfaceC350920DiZ
    public final T LJ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC350920DiZ
    public final Pair<ITracePoint<?>, Long> LIZIZ() {
        LinkedHashSet<Pair<ITracePoint<?>, Long>> linkedHashSet = this.LIZIZ;
        if (!linkedHashSet.isEmpty()) {
            return (Pair) CollectionsKt___CollectionsKt.last(linkedHashSet);
        }
        return null;
    }

    @Override // X.InterfaceC350920DiZ
    public final boolean LIZJ(ITracePoint<T> point) {
        Intrinsics.checkNotNullParameter(point, "point");
        return this.LIZIZ.add(TuplesKt.to(point, Long.valueOf(System.currentTimeMillis())));
    }

    @Override // X.InterfaceC350920DiZ
    public final boolean LIZ(ITracePoint<?> point) {
        Intrinsics.checkNotNullParameter(point, "point");
        LinkedHashSet<Pair<ITracePoint<?>, Long>> linkedHashSet = this.LIZIZ;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(linkedHashSet, 10));
        Iterator<Pair<ITracePoint<?>, Long>> it = linkedHashSet.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getFirst());
        }
        return arrayList.contains(point);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC350920DiZ
    public final C350880DiV LIZLLL(Object obj) {
        if (Intrinsics.areEqual(this.LIZ, obj)) {
            Intrinsics.checkNotNull(this, "null cannot be cast to non-null type com.bytedance.jedi.model.traceable.ITraceable<V of com.bytedance.jedi.model.traceable.Traceable.clone>");
            return this;
        }
        int size = this.LIZIZ.size();
        Pair[] pairArr = new Pair[size];
        for (int i = 0; i < size; i++) {
            pairArr[i] = CollectionsKt___CollectionsKt.elementAt(this.LIZIZ, i);
        }
        return new C350880DiV(obj, SetsKt__SetsKt.linkedSetOf(pairArr));
    }

    public C350880DiV(T t2, LinkedHashSet<Pair<ITracePoint<?>, Long>> linkedHashSet) {
        this.LIZ = t2;
        this.LIZIZ = linkedHashSet;
    }
}
