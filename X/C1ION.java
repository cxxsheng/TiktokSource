package X;

import androidx.compose.runtime.collection.IdentityArraySet;
import kotlin.collections.ArraysKt;

/* renamed from: X.1ION, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1ION<Key, Value> {
    public Object[] LIZ = new Object[16];
    public Object[] LIZIZ = new Object[16];
    public int LIZJ;

    public final Value LIZIZ(Key key) {
        int iLIZ = LIZ(key);
        if (iLIZ >= 0) {
            return (Value) this.LIZIZ[iLIZ];
        }
        return null;
    }

    public final int LIZ(Object obj) {
        Object obj2;
        int iIdentityHashCode = System.identityHashCode(obj);
        int i = this.LIZJ - 1;
        Object[] objArr = this.LIZ;
        int i2 = 0;
        while (i2 <= i) {
            int i3 = (i2 + i) >>> 1;
            Object obj3 = objArr[i3];
            int iIdentityHashCode2 = System.identityHashCode(obj3);
            if (iIdentityHashCode2 < iIdentityHashCode) {
                i2 = i3 + 1;
            } else {
                if (iIdentityHashCode2 <= iIdentityHashCode) {
                    if (obj == obj3) {
                        return i3;
                    }
                    Object[] objArr2 = this.LIZ;
                    int i4 = this.LIZJ;
                    for (int i5 = i3 - 1; -1 < i5; i5--) {
                        Object obj4 = objArr2[i5];
                        if (obj4 != obj) {
                            if (System.identityHashCode(obj4) != iIdentityHashCode) {
                                break;
                            }
                        } else {
                            return i5;
                        }
                    }
                    do {
                        i3++;
                        if (i3 < i4) {
                            obj2 = objArr2[i3];
                            if (obj2 == obj) {
                                return i3;
                            }
                        } else {
                            return -(i4 + 1);
                        }
                    } while (System.identityHashCode(obj2) == iIdentityHashCode);
                    return -(i3 + 1);
                }
                i = i3 - 1;
            }
        }
        return -(i2 + 1);
    }

    public final void LIZJ(Object obj, IdentityArraySet identityArraySet) {
        boolean z;
        Object[] objArr;
        Object[] objArr2;
        Object[] objArr3 = this.LIZ;
        Object[] objArr4 = this.LIZIZ;
        int i = this.LIZJ;
        int iLIZ = LIZ(obj);
        if (iLIZ >= 0) {
            objArr4[iLIZ] = identityArraySet;
            return;
        }
        int i2 = -(iLIZ + 1);
        if (i == objArr3.length) {
            z = true;
            objArr = new Object[i * 2];
        } else {
            z = false;
            objArr = objArr3;
        }
        int i3 = i2 + 1;
        ArraysKt.copyInto(objArr3, objArr, i3, i2, i);
        if (z) {
            ArraysKt.copyInto$default(objArr3, objArr, 0, 0, i2, 6, (Object) null);
        }
        objArr[i2] = obj;
        this.LIZ = objArr;
        if (z) {
            objArr2 = new Object[i * 2];
        } else {
            objArr2 = objArr4;
        }
        ArraysKt.copyInto(objArr4, objArr2, i3, i2, i);
        if (z) {
            ArraysKt.copyInto$default(objArr4, objArr2, 0, 0, i2, 6, (Object) null);
        }
        objArr2[i2] = identityArraySet;
        this.LIZIZ = objArr2;
        this.LIZJ++;
    }
}
