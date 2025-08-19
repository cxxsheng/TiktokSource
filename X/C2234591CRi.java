package X;

import android.util.ArrayMap;
import android.util.SparseArray;
import android.view.View;
import com.GlobalProxyLancet;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.1CRi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public class C2234591CRi {
    public final ArrayList<C2234601CRj> LIZ = new ArrayList<>();
    public final SparseArray<C2234601CRj> LIZIZ = new SparseArray<>();
    public final ArrayDeque<C2234601CRj> LIZJ = new ArrayDeque<>();

    public final void LIZ(Map<View, Integer> map, int i, View[] viewArr, int... iArr) {
        int i2;
        C2234601CRj c2234601CRj;
        SparseArray<C2234601CRj> sparseArray = this.LIZIZ;
        ArrayList<C2234601CRj> arrayList = this.LIZ;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            C2234601CRj c2234601CRj2 = arrayList.get(i3);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_clear(c2234601CRj2.LIZIZ);
            c2234601CRj2.LIZJ.clear();
        }
        for (int i4 = 0; i4 < size; i4++) {
            C2234601CRj c2234601CRj3 = arrayList.get(i4);
            int[] iArr2 = ((C1CS2) c2234601CRj3.LIZ.getLayoutParams()).LIZ;
            for (int i5 : iArr) {
                int i6 = iArr2[i5];
                if ((i6 > 0 || (i6 != -1 && ((-16777216) & i6) != 0 && (16711680 & i6) != 0)) && (c2234601CRj = sparseArray.get(i6)) != null && c2234601CRj != c2234601CRj3) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(c2234601CRj.LIZIZ, c2234601CRj3, this);
                    c2234601CRj3.LIZJ.put(i6, c2234601CRj);
                }
            }
        }
        ArrayDeque<C2234601CRj> arrayDeque = this.LIZJ;
        arrayDeque.clear();
        for (int i7 = 0; i7 < size; i7++) {
            C2234601CRj c2234601CRj4 = arrayList.get(i7);
            if (c2234601CRj4.LIZJ.size() == 0) {
                arrayDeque.addLast(c2234601CRj4);
            }
        }
        int i8 = 0;
        while (true) {
            C2234601CRj c2234601CRjPollLast = arrayDeque.pollLast();
            if (c2234601CRjPollLast == null) {
                break;
            }
            View view = c2234601CRjPollLast.LIZ;
            int id = view.getId();
            int i9 = i8 + 1;
            viewArr[i8] = view;
            ArrayMap<C2234601CRj, C2234591CRi> arrayMap = c2234601CRjPollLast.LIZIZ;
            int size2 = arrayMap.size();
            for (int i10 = 0; i10 < size2; i10++) {
                C2234601CRj c2234601CRjKeyAt = arrayMap.keyAt(i10);
                SparseArray<C2234601CRj> sparseArray2 = c2234601CRjKeyAt.LIZJ;
                sparseArray2.remove(id);
                if (sparseArray2.size() == 0) {
                    arrayDeque.add(c2234601CRjKeyAt);
                }
            }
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
            i8 = i9;
        }
        if (i8 < viewArr.length) {
            throw new IllegalStateException("Circular dependencies cannot exist in RelativeLayout");
        }
    }
}
