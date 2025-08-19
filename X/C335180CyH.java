package X;

import com.bytedance.android.ec.core.abtest.ECExperiments;
import com.bytedance.android.ec.core.opt.ab.BusinessSample;
import com.bytedance.android.ec.model.pdp.ab.WireframeAbValue;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CyH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C335180CyH {
    public static final C335180CyH LIZ = new C335180CyH();
    public static final WireframeAbValue LIZIZ;
    public static final int LIZJ;
    public static int LIZLLL;
    public static boolean LJ;

    public static boolean LIZIZ() {
        if (C335350CyY.LIZ()) {
            return true;
        }
        return LJ;
    }

    static {
        int iLJIILIIL;
        WireframeAbValue wireframeAbValueLJIIL = ECExperiments.LJIIL();
        LIZIZ = wireframeAbValueLJIIL;
        if (wireframeAbValueLJIIL.getAbValue() > 0) {
            iLJIILIIL = 3;
        } else {
            iLJIILIIL = BusinessSample.LJIILIIL();
        }
        LIZJ = iLJIILIIL;
    }

    public static boolean LIZ(List list, List list2) {
        Boolean boolValueOf;
        boolean z;
        if (list == null) {
            return false;
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            int iIntValue = ((Number) list.get(i)).intValue();
            List list3 = (List) CollectionsKt___CollectionsKt.getOrNull(list2, i);
            if (list3 != null) {
                if ((list3 instanceof Collection) && list3.isEmpty()) {
                    z = false;
                    boolValueOf = Boolean.valueOf(z);
                } else {
                    Iterator it = list3.iterator();
                    while (it.hasNext()) {
                        if (((Number) it.next()).intValue() == iIntValue) {
                            z = true;
                            break;
                        }
                    }
                    z = false;
                    boolValueOf = Boolean.valueOf(z);
                }
            } else {
                boolValueOf = null;
            }
            if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                return true;
            }
        }
        return false;
    }
}
