package X;

import Y.AComparatorS99S0000000_50;
import java.util.Comparator;

/* renamed from: X.1G5J, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1G5J extends C183K<C1G5L<?>, Object> implements C1G5G {
    public static final AComparatorS99S0000000_50 c = new AComparatorS99S0000000_50(7);
    public static final C1G5J d = new C1G5I().LIZ();

    public C1G5J(Object[] objArr) {
        super(objArr);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C1G5J(Comparator comparator, Object[] objArr) {
        if (objArr.length % 2 == 0) {
            if (objArr.length != 0) {
                Object[] objArr2 = new Object[objArr.length];
                System.arraycopy(objArr, 0, objArr2, 0, objArr.length);
                C183K.LIZ(objArr2, 0, objArr.length, objArr, comparator);
                Object obj = null;
                int i = 0;
                for (int i2 = 0; i2 < objArr.length; i2 += 2) {
                    Object obj2 = objArr[i2];
                    Object obj3 = objArr[i2 + 1];
                    if (obj2 != null) {
                        if (obj != null && comparator.compare(obj2, obj) == 0) {
                            i -= 2;
                        }
                        if (obj3 == null) {
                            obj = null;
                        } else {
                            int i3 = i + 1;
                            objArr[i] = obj2;
                            i = i3 + 1;
                            objArr[i3] = obj3;
                            obj = obj2;
                        }
                    }
                }
                if (objArr.length != i) {
                    Object[] objArr3 = new Object[i];
                    System.arraycopy(objArr, 0, objArr3, 0, i);
                    objArr = objArr3;
                }
            }
            super(objArr);
            return;
        }
        throw new IllegalArgumentException("You must provide an even number of key/value pair arguments.");
    }
}
