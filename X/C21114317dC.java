package X;

import com.bytedance.android.anya.MVIState;
import com.bytedance.android.anya.internal.SubStatePropertyImpl;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17dC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21114317dC {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v1, types: [X.17dj, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v0, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r13v1, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r13v2, types: [java.util.List] */
    public static C21114817dH LIZ(MVIState mVIState, boolean z) {
        Collection<AbstractC21117617dj<?, ?>> collectionValues;
        ?? arrayList;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        LinkedHashSet linkedHashSet3 = new LinkedHashSet();
        LinkedHashSet linkedHashSet4 = new LinkedHashSet();
        if (z) {
            collectionValues = mVIState.properties.values();
        } else {
            collectionValues = mVIState.modifiedProperties;
        }
        Intrinsics.checkExpressionValueIsNotNull(collectionValues, "if (isFullDiffCollection…stance.modifiedProperties");
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            ?? p = (AbstractC21117617dj) it.next();
            if (p instanceof InterfaceC21118517ds) {
                Intrinsics.checkExpressionValueIsNotNull(p, "p");
                linkedHashSet.add(new C21115017dJ(p, p.LIZJ()));
            } else if (p instanceof SubStatePropertyImpl) {
                linkedHashSet2.add(new C21114717dG(LIZ((MVIState) p.LIZJ(), z), new C21115017dJ(p, p.LIZJ())));
            } else if (p instanceof C21117517di) {
                linkedHashSet3.add(new C21114717dG(LIZ((MVIState) p.LIZJ(), z), new C21115017dJ(p, p.LIZJ())));
            } else if (p instanceof C21117817dl) {
                if (z) {
                    C21120317eA c21120317eA = (C21120317eA) p.LIZJ();
                    InterfaceC21118117do interfaceC21118117do = (InterfaceC21118117do) p;
                    int size = c21120317eA.size();
                    ArrayList arrayList2 = new ArrayList(size);
                    for (int i = 0; i < size; i++) {
                        arrayList2.add(new C21115317dM(LIZ(c21120317eA.get(i), true)));
                    }
                    linkedHashSet4.add(new C21114917dI(interfaceC21118117do, arrayList2));
                } else {
                    Intrinsics.checkExpressionValueIsNotNull(p, "p");
                    C21117817dl c21117817dl = (C21117817dl) p;
                    C21120317eA c21120317eA2 = (C21120317eA) c21117817dl.LIZJ();
                    List<AbstractC21114417dD> list = c21120317eA2.c;
                    if (Intrinsics.areEqual((AbstractC21114417dD) CollectionsKt___CollectionsKt.firstOrNull((List) list), C21115617dP.LIZJ)) {
                        arrayList = CollectionsKt__CollectionsKt.emptyList();
                    } else {
                        int size2 = c21120317eA2.size();
                        arrayList = new ArrayList(size2);
                        for (int i2 = 0; i2 < size2; i2++) {
                            arrayList.add(Integer.valueOf(i2));
                        }
                        for (AbstractC21114417dD abstractC21114417dD : CollectionsKt___CollectionsKt.reversed(list)) {
                            if (abstractC21114417dD instanceof C21120217e9) {
                                int i3 = abstractC21114417dD.LIZ;
                                arrayList.subList(i3, abstractC21114417dD.LIZIZ + i3).clear();
                            } else if (abstractC21114417dD instanceof C21120117e8) {
                                int i4 = abstractC21114417dD.LIZ;
                                int i5 = abstractC21114417dD.LIZIZ;
                                ArrayList arrayList3 = new ArrayList(i5);
                                for (int i6 = 0; i6 < i5; i6++) {
                                    arrayList3.add(-1);
                                }
                                arrayList.addAll(i4, arrayList3);
                            }
                        }
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    int i7 = 0;
                    for (Object obj : arrayList) {
                        int i8 = i7 + 1;
                        if (i7 < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        int iIntValue = ((Number) obj).intValue();
                        if (iIntValue >= 0) {
                            linkedHashMap.put(Integer.valueOf(iIntValue), Integer.valueOf(i7));
                        }
                        i7 = i8;
                    }
                    int size3 = c21120317eA2.size();
                    ArrayList arrayList4 = new ArrayList(size3);
                    for (int i9 = 0; i9 < size3; i9++) {
                        Integer num = (Integer) linkedHashMap.get(Integer.valueOf(i9));
                        if (num != null) {
                            num.intValue();
                        }
                        arrayList4.add(new C21115317dM(LIZ(c21120317eA2.get(i9), false)));
                    }
                    linkedHashSet4.add(new C21114917dI(c21117817dl, arrayList4));
                }
            } else {
                continue;
            }
        }
        return new C21114817dH(linkedHashSet, linkedHashSet2, linkedHashSet3, linkedHashSet4);
    }
}
