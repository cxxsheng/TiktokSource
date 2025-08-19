package X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0RKw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C698390RKw {
    public static final void LIZ(ArrayList<String> arrayList, ArrayList<Integer> arrayList2, Ref.BooleanRef booleanRef, C1391640mD1 c1391640mD1) {
        if (!Intrinsics.areEqual(c1391640mD1.LIZ.getName(), "无") && c1391640mD1.LIZ() && c1391640mD1.LJ.LJII.LIZIZ > 0) {
            arrayList.add(c1391640mD1.LIZ.getName());
            arrayList2.add(Integer.valueOf(c1391640mD1.LJ.LJII.LIZIZ));
            C698400RKx c698400RKx = c1391640mD1.LJ.LJII;
            if (c698400RKx.LIZIZ != c698400RKx.LIZ) {
                booleanRef.element = true;
                return;
            }
            return;
        }
        if (!c1391640mD1.LIZ()) {
            return;
        }
        List<C1391640mD1> list = c1391640mD1.LIZJ;
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : list) {
            if (((C1391640mD1) obj).LJ.LIZ) {
                arrayList3.add(obj);
            }
        }
        Iterator it = arrayList3.iterator();
        while (it.hasNext()) {
            C1391640mD1 c1391640mD12 = (C1391640mD1) it.next();
            if (!Intrinsics.areEqual(c1391640mD12.LIZ.getName(), "无") && c1391640mD12.LJ.LJII.LIZIZ > 0) {
                arrayList.add(c1391640mD1.LIZ.getName());
                arrayList2.add(Integer.valueOf(c1391640mD12.LJ.LJII.LIZIZ));
            }
        }
    }
}
