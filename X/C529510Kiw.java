package X;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Kiw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C529510Kiw extends C529480Kit {
    public static final /* synthetic */ int LJFF = 0;

    public final C529520Kix LJIIIIZZ() {
        Long lLIZLLL;
        Long lLIZLLL2;
        ArrayList<C529570Kj2> arrayListLJIIIZ;
        List<C529570Kj2> list;
        C529580Kj3 c529580Kj3LIZJ;
        HashMap<String, C529620Kj7> mapLJIIIZ;
        Map map;
        C529580Kj3 c529580Kj3LIZJ2;
        HashMap<String, C529560Kj1> mapLJII;
        Map map2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C529900KjZ c529900KjZLIZJ = LIZJ();
        if (c529900KjZLIZJ != null && (mapLJII = c529900KjZLIZJ.LJII()) != null && (map2 = MapsKt__MapsKt.toMap(mapLJII)) != null) {
            for (Map.Entry entry : map2.entrySet()) {
                Boolean boolLJ = ((C529560Kj1) entry.getValue()).LJ();
                Boolean bool = Boolean.TRUE;
                if (Intrinsics.areEqual(boolLJ, bool)) {
                    linkedHashMap.put(entry.getKey(), new C529590Kj4(((C529560Kj1) entry.getValue()).LJFF(), ((C529560Kj1) entry.getValue()).LIZLLL(), bool, ((C529600Kj5) entry.getValue()).LIZIZ()));
                }
            }
        }
        C529610Kj6 c529610Kj6LIZIZ = LIZIZ();
        ArrayList arrayList = null;
        if (c529610Kj6LIZIZ != null && (c529580Kj3LIZJ2 = c529610Kj6LIZIZ.LIZJ()) != null) {
            lLIZLLL = c529580Kj3LIZJ2.LIZLLL();
        } else {
            lLIZLLL = null;
        }
        C529610Kj6 c529610Kj6LIZIZ2 = LIZIZ();
        if (c529610Kj6LIZIZ2 != null && (mapLJIIIZ = c529610Kj6LIZIZ2.LJIIIZ()) != null && (map = MapsKt__MapsKt.toMap(mapLJIIIZ)) != null) {
            for (Map.Entry entry2 : map.entrySet()) {
                if (!linkedHashMap.containsKey(entry2.getKey())) {
                    linkedHashMap.put(entry2.getKey(), new C529590Kj4(((C529620Kj7) entry2.getValue()).LIZJ(), ((C529620Kj7) entry2.getValue()).LIZIZ(), Boolean.FALSE, lLIZLLL));
                }
            }
        }
        C526470Ke2 c526470Ke2LJ = LJ();
        if (c526470Ke2LJ != null && (c529580Kj3LIZJ = c526470Ke2LJ.LIZJ()) != null) {
            lLIZLLL2 = c529580Kj3LIZJ.LIZLLL();
        } else {
            lLIZLLL2 = null;
        }
        C529540Kiz c529540Kiz = new C529540Kiz(lLIZLLL2);
        C526470Ke2 c526470Ke2LJ2 = LJ();
        if (c526470Ke2LJ2 != null && (arrayListLJIIIZ = c526470Ke2LJ2.LJIIIZ()) != null && (list = CollectionsKt___CollectionsKt.toList(arrayListLJIIIZ)) != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (C529570Kj2 c529570Kj2 : list) {
                arrayList.add(new C529530Kiy(c529570Kj2.LIZJ(), c529570Kj2.LIZLLL(), c529570Kj2.LIZIZ()));
            }
        }
        return new C529520Kix(c529540Kiz, linkedHashMap, arrayList);
    }
}
