package X;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0d4S, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1040370d4S implements InterfaceC1040380d4T {
    public final Map<Class<? extends InterfaceC788970UqS>, AbstractC1040350d4Q<? extends InterfaceC961310b0w>> LIZ;

    @Override // X.InterfaceC1040380d4T
    public final <SS extends InterfaceC961310b0w, T extends AbstractC1040350d4Q<SS>> T get(Class<T> c) {
        Intrinsics.checkNotNullParameter(c, "c");
        InterfaceC788970UqS interfaceC788970UqS = this.LIZ.get(c);
        if (interfaceC788970UqS instanceof AbstractC1040350d4Q) {
            return (T) interfaceC788970UqS;
        }
        return null;
    }

    public C1040370d4S(List<? extends AbstractC1040350d4Q<? extends InterfaceC961310b0w>> componentList) {
        Intrinsics.checkNotNullParameter(componentList, "componentList");
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(componentList, 10)), 16));
        for (Object obj : componentList) {
            linkedHashMap.put(obj.getClass(), obj);
        }
        this.LIZ = MapsKt__MapsKt.toMutableMap(linkedHashMap);
    }

    @Override // X.InterfaceC1040380d4T
    public final <T extends AbstractC1040350d4Q<? extends InterfaceC961310b0w>> void LIZ(Class<T> c, T instance) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(instance, "instance");
        this.LIZ.put(c, instance);
    }
}
