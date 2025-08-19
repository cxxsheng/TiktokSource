package X;

/* renamed from: X.1H8n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2357101H8n<T> {
    public int LIZ;
    public int LIZIZ;
    public int LIZJ;
    public T[] LIZLLL;

    public C2357101H8n() {
        int iLIZ = C1634280sWN.LIZ(16);
        this.LIZ = iLIZ - 1;
        this.LIZJ = (int) (iLIZ * 0.75f);
        this.LIZLLL = (T[]) new Object[iLIZ];
    }

    public final void LIZ(Object obj) {
        T t2;
        Object obj2;
        Object[] objArr = this.LIZLLL;
        int i = this.LIZ;
        int iHashCode = obj.hashCode() * (-1640531527);
        int i2 = (iHashCode ^ (iHashCode >>> 16)) & i;
        Object obj3 = objArr[i2];
        if (obj3 != null) {
            if (obj3.equals(obj)) {
                return;
            }
            do {
                i2 = (i2 + 1) & i;
                obj2 = objArr[i2];
                if (obj2 != null) {
                }
            } while (!obj2.equals(obj));
            return;
        }
        objArr[i2] = obj;
        int i3 = this.LIZIZ + 1;
        this.LIZIZ = i3;
        if (i3 >= this.LIZJ) {
            T[] tArr = this.LIZLLL;
            int length = tArr.length;
            int i4 = length << 1;
            int i5 = i4 - 1;
            T[] tArr2 = (T[]) new Object[i4];
            while (true) {
                int i6 = i3 - 1;
                if (i3 == 0) {
                    this.LIZ = i5;
                    this.LIZJ = (int) (i4 * 0.75f);
                    this.LIZLLL = tArr2;
                    return;
                }
                do {
                    length--;
                    t2 = tArr[length];
                } while (t2 == null);
                int iHashCode2 = t2.hashCode() * (-1640531527);
                int i7 = (iHashCode2 ^ (iHashCode2 >>> 16)) & i5;
                if (tArr2[i7] != null) {
                    do {
                        i7 = (i7 + 1) & i5;
                    } while (tArr2[i7] != null);
                }
                tArr2[i7] = tArr[length];
                i3 = i6;
            }
        }
    }

    public final void LIZIZ(int i, int i2, Object[] objArr) {
        int i3;
        Object obj;
        this.LIZIZ--;
        while (true) {
            int i4 = i + 1;
            while (true) {
                i3 = i4 & i2;
                obj = objArr[i3];
                if (obj == null) {
                    objArr[i] = null;
                    return;
                }
                int iHashCode = obj.hashCode() * (-1640531527);
                int i5 = (iHashCode ^ (iHashCode >>> 16)) & i2;
                if (i <= i3) {
                    if (i >= i5 || i5 > i3) {
                        break;
                    } else {
                        i4 = i3 + 1;
                    }
                } else if (i < i5 || i5 <= i3) {
                    i4 = i3 + 1;
                }
            }
            objArr[i] = obj;
            i = i3;
        }
    }
}
