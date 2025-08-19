package X;

import android.util.ArrayMap;
import android.util.SparseArray;
import android.view.View;
import com.GlobalProxyLancet;
import java.util.ArrayDeque;
import java.util.ArrayList;

/* renamed from: X.1CRz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public class C2234761CRz {
    public final ArrayList<C1CS0> LIZ = new ArrayList<>();
    public final SparseArray<C1CS0> LIZIZ = new SparseArray<>();
    public final ArrayDeque<C1CS0> LIZJ = new ArrayDeque<>();

    public final void LIZ(View[] viewArr, int... iArr) {
        C1CS0 c1cs0;
        SparseArray<C1CS0> sparseArray = this.LIZIZ;
        ArrayList<C1CS0> arrayList = this.LIZ;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            C1CS0 c1cs02 = arrayList.get(i);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_clear(c1cs02.LIZIZ);
            c1cs02.LIZJ.clear();
        }
        for (int i2 = 0; i2 < size; i2++) {
            C1CS0 c1cs03 = arrayList.get(i2);
            int[] iArr2 = ((C1CS1) c1cs03.LIZ.getLayoutParams()).LIZ;
            for (int i3 : iArr) {
                int i4 = iArr2[i3];
                if ((i4 > 0 || (i4 != -1 && ((-16777216) & i4) != 0 && (16711680 & i4) != 0)) && (c1cs0 = sparseArray.get(i4)) != null && c1cs0 != c1cs03) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(c1cs0.LIZIZ, c1cs03, this);
                    c1cs03.LIZJ.put(i4, c1cs0);
                }
            }
        }
        ArrayDeque<C1CS0> arrayDeque = this.LIZJ;
        arrayDeque.clear();
        for (int i5 = 0; i5 < size; i5++) {
            C1CS0 c1cs04 = arrayList.get(i5);
            if (c1cs04.LIZJ.size() == 0) {
                arrayDeque.addLast(c1cs04);
            }
        }
        int i6 = 0;
        while (true) {
            C1CS0 c1cs0PollLast = arrayDeque.pollLast();
            if (c1cs0PollLast == null) {
                break;
            }
            View view = c1cs0PollLast.LIZ;
            int id = view.getId();
            int i7 = i6 + 1;
            viewArr[i6] = view;
            ArrayMap<C1CS0, C2234761CRz> arrayMap = c1cs0PollLast.LIZIZ;
            int size2 = arrayMap.size();
            for (int i8 = 0; i8 < size2; i8++) {
                C1CS0 c1cs0KeyAt = arrayMap.keyAt(i8);
                SparseArray<C1CS0> sparseArray2 = c1cs0KeyAt.LIZJ;
                sparseArray2.remove(id);
                if (sparseArray2.size() == 0) {
                    arrayDeque.add(c1cs0KeyAt);
                }
            }
            i6 = i7;
        }
        if (i6 < viewArr.length) {
            throw new IllegalStateException("Circular dependencies cannot exist in RelativeLayout");
        }
    }
}
