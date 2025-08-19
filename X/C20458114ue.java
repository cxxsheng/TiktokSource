package X;

import android.util.SparseIntArray;
import com.bytedance.ies.im.core.api.exp.IMServiceInitOptAB;
import com.bytedance.im.core.exp.StrategyConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.JvmStatic;

/* renamed from: X.14ue, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20458114ue {
    public static final SparseIntArray LIZ;

    static {
        int iLIZJ;
        int i;
        SparseIntArray sparseIntArray = new SparseIntArray(50);
        LIZ = sparseIntArray;
        sparseIntArray.put(1, 2);
        sparseIntArray.put(2, 2);
        sparseIntArray.put(3, 2);
        sparseIntArray.put(4, 1);
        sparseIntArray.put(5, 2);
        sparseIntArray.put(6, 1);
        sparseIntArray.put(7, 2);
        sparseIntArray.put(8, 2);
        sparseIntArray.put(9, 2);
        sparseIntArray.put(11, 2);
        sparseIntArray.put(12, 2);
        sparseIntArray.put(13, 2);
        sparseIntArray.put(14, 2);
        sparseIntArray.put(15, 2);
        sparseIntArray.put(16, 2);
        sparseIntArray.put(17, 2);
        sparseIntArray.put(18, 2);
        sparseIntArray.put(19, 1);
        sparseIntArray.put(20, 2);
        sparseIntArray.put(21, 2);
        sparseIntArray.put(22, 2);
        sparseIntArray.put(23, 2);
        sparseIntArray.put(24, 2);
        sparseIntArray.put(25, 1);
        sparseIntArray.put(26, 2);
        sparseIntArray.put(27, 2);
        sparseIntArray.put(28, 2);
        sparseIntArray.put(29, 2);
        sparseIntArray.put(34, 1);
        sparseIntArray.put(36, 1);
        sparseIntArray.put(37, 2);
        sparseIntArray.put(38, 2);
        sparseIntArray.put(39, 2);
        sparseIntArray.put(40, 2);
        sparseIntArray.put(41, 2);
        sparseIntArray.put(42, 2);
        sparseIntArray.put(43, 2);
        sparseIntArray.put(44, 1);
        sparseIntArray.put(1001, 2);
        StrategyConfig strategyConfigLJ = IMServiceInitOptAB.LJ();
        if (strategyConfigLJ != null) {
            StrategyConfig strategyConfigLJ2 = IMServiceInitOptAB.LJ();
            int i2 = 0;
            if (strategyConfigLJ2 != null && (iLIZJ = strategyConfigLJ2.LIZJ() & 3) > 0) {
                if (iLIZJ > 1) {
                    i = 368;
                } else {
                    i = 120;
                }
                LIZJ(41, i);
                LIZJ(1001, i);
            }
            SparseIntArray sparseIntArray2 = new SparseIntArray(50);
            List<Integer> listLIZLLL = strategyConfigLJ.LIZLLL();
            if (listLIZLLL != null) {
                Iterator<T> it = listLIZLLL.iterator();
                while (it.hasNext()) {
                    sparseIntArray2.put(((Number) it.next()).intValue(), 1);
                }
            }
            List<Integer> listLJ = strategyConfigLJ.LJ();
            if (listLJ != null) {
                Iterator<T> it2 = listLJ.iterator();
                while (it2.hasNext()) {
                    sparseIntArray2.put(((Number) it2.next()).intValue(), 0);
                }
            }
            int size = sparseIntArray2.size();
            for (int i3 = 0; i3 < size; i3++) {
                int iKeyAt = sparseIntArray2.keyAt(i3);
                if (1 == sparseIntArray2.valueAt(i3)) {
                    LIZ.put(iKeyAt, 0);
                }
            }
            int iLJFF = strategyConfigLJ.LJFF();
            if (iLJFF != -1) {
                if (iLJFF != 0) {
                    SparseIntArray sparseIntArray3 = LIZ;
                    int size2 = sparseIntArray3.size();
                    while (i2 < size2) {
                        int iKeyAt2 = sparseIntArray3.keyAt(i2);
                        sparseIntArray3.valueAt(i2);
                        LIZJ(iKeyAt2, 1);
                        i2++;
                    }
                    return;
                }
                Map<Integer, Integer> mapLJII = strategyConfigLJ.LJII();
                if (mapLJII != null) {
                    SparseIntArray sparseIntArray4 = LIZ;
                    int size3 = sparseIntArray4.size();
                    while (i2 < size3) {
                        int iKeyAt3 = sparseIntArray4.keyAt(i2);
                        sparseIntArray4.valueAt(i2);
                        if (!LIZIZ(iKeyAt3)) {
                            LIZJ(iKeyAt3, 1);
                        }
                        i2++;
                    }
                    for (Map.Entry<Integer, Integer> entry : mapLJII.entrySet()) {
                        if (!LIZIZ(entry.getKey().intValue())) {
                            LIZJ(entry.getKey().intValue(), entry.getValue().intValue());
                        }
                    }
                }
                Map<Integer, Integer> mapLJI = strategyConfigLJ.LJI();
                if (mapLJI != null) {
                    for (Map.Entry<Integer, Integer> entry2 : mapLJI.entrySet()) {
                        if (!LIZIZ(entry2.getKey().intValue())) {
                            LIZJ(entry2.getKey().intValue(), entry2.getValue().intValue());
                        }
                    }
                }
            }
        }
    }

    @JvmStatic
    public static final boolean LIZIZ(int i) {
        int i2 = LIZ.get(i, 0);
        if (i2 != 0 && (i2 & 1073741823) != 0) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final List<Integer> LIZ(int i) {
        int i2;
        ArrayList arrayList = new ArrayList();
        SparseIntArray sparseIntArray = LIZ;
        int size = sparseIntArray.size();
        for (int i3 = 0; i3 < size; i3++) {
            int iKeyAt = sparseIntArray.keyAt(i3);
            int iValueAt = sparseIntArray.valueAt(i3);
            if (iValueAt != 0 && (i2 = 1073741823 & iValueAt) != 0) {
                if ((iValueAt & 1073741824) == 0 && 1 != i) {
                    if (i == (C20457814ub.LIZ(iKeyAt).LIZJ() & i)) {
                        arrayList.add(Integer.valueOf(iKeyAt));
                    }
                } else if (i == (i2 & i)) {
                    arrayList.add(Integer.valueOf(iKeyAt));
                }
            }
        }
        return arrayList;
    }

    @JvmStatic
    public static final void LIZJ(int i, int i2) {
        SparseIntArray sparseIntArray = LIZ;
        int i3 = sparseIntArray.get(i, -1);
        if (-1 == i3 || i2 == (1073741823 & i3)) {
            return;
        }
        if (i2 == 0) {
            sparseIntArray.put(i, 0);
        } else {
            sparseIntArray.put(i, i2 | 1073741824);
        }
    }
}
