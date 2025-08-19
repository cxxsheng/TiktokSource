package X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0yDe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1853310yDe {
    public static long LIZ;
    public static final /* synthetic */ int LIZIZ = 0;

    public static void LIZ(List list, List finalList) {
        List listSubList;
        Intrinsics.checkNotNullParameter(finalList, "finalList");
        if (list != null && (!list.isEmpty())) {
            ArrayList arrayList = (ArrayList) finalList;
            if (RangesKt___RangesKt.coerceAtMost(20 - arrayList.size(), list.size()) <= 0) {
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list) {
                C1853330yDg c1853330yDg = (C1853330yDg) obj;
                Iterator it = finalList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (Intrinsics.areEqual(((C1853330yDg) next).LIZ, c1853330yDg.LIZ)) {
                        if (next == null) {
                        }
                    }
                }
                arrayList2.add(obj);
            }
            int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(20 - arrayList.size(), arrayList2.size());
            if (iCoerceAtMost >= 0 && (!arrayList2.isEmpty()) && (listSubList = arrayList2.subList(0, iCoerceAtMost)) != null && (!listSubList.isEmpty())) {
                arrayList.addAll(listSubList);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0068, code lost:
    
        r8.add(r7);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(java.util.List r10, java.util.Map r11, boolean r12) {
        /*
            Method dump skipped, instructions count: 301
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1853310yDe.LIZIZ(java.util.List, java.util.Map, boolean):void");
    }
}
