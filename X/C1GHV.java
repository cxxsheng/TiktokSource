package X;

import android.util.Printer;
import androidx.gridlayout.widget.GridLayout;
import java.lang.reflect.Array;
import java.util.HashMap;

/* renamed from: X.1GHV, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1GHV<K, V> {
    public final int[] LIZ;
    public final K[] LIZIZ;
    public final V[] LIZJ;

    public C1GHV(K[] kArr, V[] vArr) {
        int length = kArr.length;
        int[] iArr = new int[length];
        HashMap map = new HashMap();
        for (int i = 0; i < length; i++) {
            K k = kArr[i];
            Integer numValueOf = (Integer) map.get(k);
            if (numValueOf == null) {
                numValueOf = Integer.valueOf(map.size());
                map.put(k, numValueOf);
            }
            iArr[i] = numValueOf.intValue();
        }
        this.LIZ = iArr;
        this.LIZIZ = (K[]) LIZ(iArr, kArr);
        this.LIZJ = (V[]) LIZ(iArr, vArr);
    }

    public static Object[] LIZ(int[] iArr, Object[] objArr) {
        int length = objArr.length;
        Class<?> componentType = objArr.getClass().getComponentType();
        Printer printer = GridLayout.i;
        int iMax = -1;
        for (int i : iArr) {
            iMax = Math.max(iMax, i);
        }
        Object[] objArr2 = (Object[]) Array.newInstance(componentType, iMax + 1);
        for (int i2 = 0; i2 < length; i2++) {
            objArr2[iArr[i2]] = objArr[i2];
        }
        return objArr2;
    }
}
