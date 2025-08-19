package X;

import android.util.ArrayMap;
import android.util.SparseArray;
import android.view.View;
import com.GlobalProxyLancet;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.1CRs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public class C2234691CRs {
    public final ArrayList<C2234731CRw> LIZ = new ArrayList<>();
    public final SparseArray<C2234731CRw> LIZIZ = new SparseArray<>();
    public final ArrayDeque<C2234731CRw> LIZJ = new ArrayDeque<>();

    public final void LIZ(boolean z, Map<View, Integer> map, int i, View[] viewArr, int... iArr) {
        int i2;
        C2234731CRw c2234731CRw;
        SparseArray<C2234731CRw> sparseArray = this.LIZIZ;
        ArrayList<C2234731CRw> arrayList = this.LIZ;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            C2234731CRw c2234731CRw2 = arrayList.get(i3);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_clear(c2234731CRw2.LIZIZ);
            c2234731CRw2.LIZJ.clear();
        }
        for (int i4 = 0; i4 < size; i4++) {
            C2234731CRw c2234731CRw3 = arrayList.get(i4);
            int[] rules = ((C2234711CRu) c2234731CRw3.LIZ.getLayoutParams()).getRules();
            for (int i5 : iArr) {
                int i6 = rules[i5];
                if ((i6 > 0 || (i6 != -1 && ((-16777216) & i6) != 0 && (16711680 & i6) != 0)) && (c2234731CRw = sparseArray.get(i6)) != null && c2234731CRw != c2234731CRw3) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(c2234731CRw.LIZIZ, c2234731CRw3, this);
                    c2234731CRw3.LIZJ.put(i6, c2234731CRw);
                }
            }
        }
        ArrayDeque<C2234731CRw> arrayDeque = this.LIZJ;
        arrayDeque.clear();
        for (int i7 = 0; i7 < size; i7++) {
            C2234731CRw c2234731CRw4 = arrayList.get(i7);
            if (c2234731CRw4.LIZJ.size() == 0) {
                arrayDeque.addLast(c2234731CRw4);
            }
        }
        int i8 = 0;
        while (true) {
            C2234731CRw c2234731CRwPollLast = arrayDeque.pollLast();
            if (c2234731CRwPollLast == null) {
                break;
            }
            View view = c2234731CRwPollLast.LIZ;
            int id = view.getId();
            int i9 = i8 + 1;
            viewArr[i8] = view;
            ArrayMap<C2234731CRw, C2234691CRs> arrayMap = c2234731CRwPollLast.LIZIZ;
            int size2 = arrayMap.size();
            for (int i10 = 0; i10 < size2; i10++) {
                C2234731CRw c2234731CRwKeyAt = arrayMap.keyAt(i10);
                SparseArray<C2234731CRw> sparseArray2 = c2234731CRwKeyAt.LIZJ;
                sparseArray2.remove(id);
                if (sparseArray2.size() == 0) {
                    arrayDeque.add(c2234731CRwKeyAt);
                }
            }
            if (z) {
                if (size2 == 0) {
                    i2 = 0;
                } else {
                    i2 = 1;
                }
                int i11 = i2 * i;
                HashMap map2 = (HashMap) map;
                if (map2.containsKey(view)) {
                    map2.put(view, Integer.valueOf(((Integer) map2.get(view)).intValue() + i11));
                } else {
                    map2.put(view, Integer.valueOf(i11));
                }
            }
            i8 = i9;
        }
        if (i8 < viewArr.length) {
            throw new IllegalStateException("Circular dependencies cannot exist in RelativeLayout");
        }
    }
}
