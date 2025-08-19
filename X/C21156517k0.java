package X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17k0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21156517k0 {
    public static final /* synthetic */ int LIZ = 0;

    public static C21156617k1 LIZ(InterfaceC21156717k2 original, List list, Long l, Long l2, Map map, Map map2, int i) {
        InterfaceC21156717k2 interfaceC21156717k2;
        long jLJIIIIZZ;
        long jLJIILJJIL;
        Map mapLJFF = map;
        List<C21156817k3> listLIZJ = list;
        Map panelExtraInfo = null;
        if ((i & 2) != 0) {
            listLIZJ = null;
        }
        if ((i & 8) != 0) {
            l = null;
        }
        if ((i & 16) != 0) {
            l2 = null;
        }
        if ((i & 32) != 0) {
            mapLJFF = null;
        }
        if ((i & 64) == 0) {
            panelExtraInfo = map2;
        }
        Intrinsics.checkNotNullParameter(original, "original");
        if (original instanceof C21156617k1) {
            interfaceC21156717k2 = ((C21156617k1) original).LIZ;
        } else {
            interfaceC21156717k2 = original;
        }
        if (listLIZJ == null) {
            listLIZJ = original.LIZJ();
        }
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZJ, 10));
        for (C21156817k3 c21156817k3 : listLIZJ) {
            long j = c21156817k3.LIZIZ;
            long j2 = c21156817k3.LIZJ;
            int i2 = c21156817k3.LIZLLL;
            int i3 = c21156817k3.LJ;
            String description = c21156817k3.LJFF;
            String iapProductId = c21156817k3.LJI;
            boolean z = c21156817k3.LJII;
            int i4 = c21156817k3.LJIIIIZZ;
            int i5 = c21156817k3.LJIIIZ;
            String diamondSignInfo = c21156817k3.LJIIJ;
            Intrinsics.checkNotNullParameter(description, "description");
            Intrinsics.checkNotNullParameter(iapProductId, "iapProductId");
            Intrinsics.checkNotNullParameter(diamondSignInfo, "diamondSignInfo");
            arrayList.add(new C21156817k3(j, j2, i2, i3, description, iapProductId, z, i4, i5, diamondSignInfo));
        }
        List<C21165317lQ> listLJIILIIL = original.LJIILIIL();
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJIILIIL, 10));
        Iterator<T> it = listLJIILIIL.iterator();
        while (it.hasNext()) {
            arrayList2.add(C21165317lQ.LJIIIZ((C21165317lQ) it.next(), 0L, false, 1023));
        }
        if (l != null) {
            jLJIIIIZZ = l.longValue();
        } else {
            jLJIIIIZZ = original.LJIIIIZZ();
        }
        if (l2 != null) {
            jLJIILJJIL = l2.longValue();
        } else {
            jLJIILJJIL = original.LJIILJJIL();
        }
        if (mapLJFF == null) {
            mapLJFF = original.LJFF();
        }
        if (panelExtraInfo == null) {
            panelExtraInfo = original.getPanelExtraInfo();
        }
        return new C21156617k1(interfaceC21156717k2, arrayList, arrayList2, jLJIIIIZZ, jLJIILJJIL, mapLJFF, panelExtraInfo);
    }
}
