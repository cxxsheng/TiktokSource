package X;

import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YIc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C876030YIc {
    public static int LIZIZ;
    public static final C876030YIc LIZ = new C876030YIc();
    public static final SparseArray<C0YD0> LIZJ = new SparseArray<>();
    public static final SparseArray<List<Integer>> LIZLLL = new SparseArray<>();
    public static int LJ = -1;

    public final synchronized C0YD0 LIZIZ(int i) {
        return LIZJ.get(i);
    }

    public final synchronized void LIZ(int i) {
        SparseArray<List<Integer>> sparseArray = LIZLLL;
        List<Integer> list = sparseArray.get(i);
        sparseArray.remove(i);
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                LIZJ.remove(((Number) it.next()).intValue());
            }
        }
        if (LIZLLL.size() == 0) {
            LIZJ.clear();
            LIZIZ = 0;
        }
    }

    public final synchronized int LIZLLL(C0YD0 item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (LJ == -1) {
            return -1;
        }
        int i = LIZIZ;
        LIZIZ = i + 1;
        LIZJ.put(i, item);
        item.LIZIZ = Integer.valueOf(i);
        SparseArray<List<Integer>> sparseArray = LIZLLL;
        List<Integer> arrayList = sparseArray.get(LJ);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        arrayList.add(Integer.valueOf(i));
        sparseArray.put(LJ, arrayList);
        return i;
    }

    public final synchronized void LJ(int i) {
        KeyEvent.Callback callback;
        if (LJ == -1) {
            return;
        }
        C0YD0 c0yd0 = LIZJ.get(i);
        if (c0yd0 == null) {
            return;
        }
        WeakReference<View> weakReference = c0yd0.LJ;
        if (weakReference != null) {
            callback = (View) weakReference.get();
        } else {
            callback = null;
        }
        if (callback instanceof C0Y8T) {
            ((C0Y8T) callback).LJII(i);
        }
        Iterator it = ((ArrayList) c0yd0.LJIIIIZZ).iterator();
        int i2 = 0;
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            if (i2 < 100) {
                i2++;
                LJ(iIntValue);
            }
        }
        c0yd0.LIZIZ = null;
        LIZJ.remove(i);
        SparseArray<List<Integer>> sparseArray = LIZLLL;
        List<Integer> list = sparseArray.get(LJ);
        if (list != null) {
            list.remove(Integer.valueOf(i));
            sparseArray.put(LJ, list);
        }
    }

    public final synchronized C0YD0 LIZJ(int i, Integer num) {
        Map<Integer, Integer> map;
        Integer num2;
        C0YD0 c0yd0LIZIZ = LIZIZ(i);
        if (num != null) {
            num.intValue();
            if (c0yd0LIZIZ != null && (map = c0yd0LIZIZ.LJIIIZ) != null && (num2 = (Integer) ((LinkedHashMap) map).get(num)) != null) {
                C0YD0 c0yd0 = LIZJ.get(num2.intValue());
                if (c0yd0 != null) {
                    c0yd0LIZIZ = c0yd0;
                }
                return c0yd0LIZIZ;
            }
            return c0yd0LIZIZ;
        }
        return c0yd0LIZIZ;
    }
}
