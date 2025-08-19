package X;

import X.InterfaceC377530EkO;
import com.ss.android.ugc.aweme.localize.core.storage.memory.MemoryCacheState;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0EkK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C377490EkK<E extends InterfaceC377530EkO> implements InterfaceC377510EkM<E> {
    public boolean LIZ;
    public final ConcurrentHashMap<String, E> LIZIZ = new ConcurrentHashMap<>();

    @Override // X.InterfaceC377510EkM
    public final Integer LIZJ() {
        return null;
    }

    @Override // X.InterfaceC377510EkM
    public final int count() {
        return this.LIZIZ.size();
    }

    @Override // X.InterfaceC377510EkM
    public final void deleteAll() {
        this.LIZIZ.clear();
    }

    @Override // X.InterfaceC377510EkM
    public final MemoryCacheState getState() {
        if (this.LIZ) {
            return MemoryCacheState.Ready;
        }
        if (!this.LIZIZ.isEmpty()) {
            return MemoryCacheState.Incomplete;
        }
        return MemoryCacheState.Idle;
    }

    @Override // X.InterfaceC377510EkM
    public final Object query(String str) {
        if (str == null) {
            return null;
        }
        return this.LIZIZ.get(str);
    }

    @Override // X.InterfaceC377510EkM
    public final void LIZIZ(List<? extends E> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        Iterator<T> it = items.iterator();
        while (it.hasNext()) {
            InterfaceC377530EkO interfaceC377530EkO = (InterfaceC377530EkO) it.next();
            this.LIZIZ.put(interfaceC377530EkO.getPrimaryKey(), interfaceC377530EkO);
        }
    }

    @Override // X.InterfaceC377510EkM
    public final void delete(List<String> list) {
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                TypeIntrinsics.asMutableMap(this.LIZIZ).remove(it.next());
            }
        }
    }

    @Override // X.InterfaceC377510EkM
    public final void LIZLLL(List<? extends E> items, boolean z) {
        Intrinsics.checkNotNullParameter(items, "items");
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(items, 10)), 16));
        for (Object obj : items) {
            linkedHashMap.put(((InterfaceC377530EkO) obj).getPrimaryKey(), obj);
        }
        this.LIZIZ.clear();
        this.LIZIZ.putAll(linkedHashMap);
        this.LIZ = z;
    }
}
