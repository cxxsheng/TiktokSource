package X;

import android.util.ArrayMap;
import android.util.SparseArray;
import android.view.View;
import com.GlobalProxyLancet;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Map;

/* renamed from: X.1CRt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public class C2234701CRt {
    public final ArrayList<C2234741CRx> LIZ = new ArrayList<>();
    public final SparseArray<C2234741CRx> LIZIZ = new SparseArray<>();
    public final ArrayDeque<C2234741CRx> LIZJ = new ArrayDeque<>();

    public final void LIZ(boolean z, Map<View, Integer> map, int i, View[] viewArr, int... iArr) {
        int i2;
        C2234741CRx c2234741CRx;
        SparseArray<C2234741CRx> sparseArray = this.LIZIZ;
        ArrayList<C2234741CRx> arrayList = this.LIZ;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            C2234741CRx c2234741CRx2 = arrayList.get(i3);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_clear(c2234741CRx2.LIZIZ);
            c2234741CRx2.LIZJ.clear();
        }
        for (int i4 = 0; i4 < size; i4++) {
            C2234741CRx c2234741CRx3 = arrayList.get(i4);
            int[] rules = ((C2234721CRv) c2234741CRx3.LIZ.getLayoutParams()).getRules();
            for (int i5 : iArr) {
                int i6 = rules[i5];
                if ((i6 > 0 || (i6 != -1 && ((-16777216) & i6) != 0 && (16711680 & i6) != 0)) && (c2234741CRx = sparseArray.get(i6)) != null && c2234741CRx != c2234741CRx3) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(c2234741CRx.LIZIZ, c2234741CRx3, this);
                    c2234741CRx3.LIZJ.put(i6, c2234741CRx);
                }
            }
        }
        ArrayDeque<C2234741CRx> arrayDeque = this.LIZJ;
        arrayDeque.clear();
        for (int i7 = 0; i7 < size; i7++) {
            C2234741CRx c2234741CRx4 = arrayList.get(i7);
            if (c2234741CRx4.LIZJ.size() == 0) {
                arrayDeque.addLast(c2234741CRx4);
            }
        }
        int i8 = 0;
        while (true) {
            C2234741CRx c2234741CRxPollLast = arrayDeque.pollLast();
            if (c2234741CRxPollLast == null) {
                break;
            }
            View view = c2234741CRxPollLast.LIZ;
            int id = view.getId();
            int i9 = i8 + 1;
            viewArr[i8] = view;
            ArrayMap<C2234741CRx, C2234701CRt> arrayMap = c2234741CRxPollLast.LIZIZ;
            int size2 = arrayMap.size();
            for (int i10 = 0; i10 < size2; i10++) {
                C2234741CRx c2234741CRxKeyAt = arrayMap.keyAt(i10);
                SparseArray<C2234741CRx> sparseArray2 = c2234741CRxKeyAt.LIZJ;
                sparseArray2.remove(id);
                if (sparseArray2.size() == 0) {
                    arrayDeque.add(c2234741CRxKeyAt);
                }
            }
            if (z) {
                if (size2 == 0) {
                    i2 = 0;
                } else {
                    i2 = 1;
                }
                int i11 = i2 * i;
                if (map.containsKey(view)) {
                    map.put(view, Integer.valueOf(map.get(view).intValue() + i11));
                } else {
                    map.put(view, Integer.valueOf(i11));
                }
            }
            i8 = i9;
        }
        if (i8 < viewArr.length) {
            throw new IllegalStateException("Circular dependencies cannot exist in RelativeLayout");
        }
    }
}
