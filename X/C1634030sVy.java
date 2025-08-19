package X;

/* renamed from: X.0sVy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1634030sVy<T> {
    public final float LIZ;
    public int LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public T[] LJ;

    public C1634030sVy() {
        this(16, 0);
    }

    public C1634030sVy(int i) {
        this(i, 0);
    }

    public final boolean LIZIZ(T t2) {
        T t3;
        T[] tArr = this.LJ;
        int i = this.LIZIZ;
        int iHashCode = t2.hashCode() * (-1640531527);
        int i2 = (iHashCode ^ (iHashCode >>> 16)) & i;
        T t4 = tArr[i2];
        if (t4 == null) {
            return false;
        }
        if (t4.equals(t2)) {
            LIZJ(i2, i, tArr);
            return true;
        }
        do {
            i2 = (i2 + 1) & i;
            t3 = tArr[i2];
            if (t3 == null) {
                return false;
            }
        } while (!t3.equals(t2));
        LIZJ(i2, i, tArr);
        return true;
    }

    public final void LIZ(Object obj) {
        T t2;
        Object obj2;
        Object[] objArr = this.LJ;
        int i = this.LIZIZ;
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
        int i3 = this.LIZJ + 1;
        this.LIZJ = i3;
        if (i3 >= this.LIZLLL) {
            T[] tArr = this.LJ;
            int length = tArr.length;
            int i4 = length << 1;
            int i5 = i4 - 1;
            T[] tArr2 = (T[]) new Object[i4];
            while (true) {
                int i6 = i3 - 1;
                if (i3 == 0) {
                    this.LIZIZ = i5;
                    this.LIZLLL = (int) (i4 * this.LIZ);
                    this.LJ = tArr2;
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

    public C1634030sVy(int i, int i2) {
        this.LIZ = 0.75f;
        int iNumberOfLeadingZeros = 1 << (32 - Integer.numberOfLeadingZeros(i - 1));
        this.LIZIZ = iNumberOfLeadingZeros - 1;
        this.LIZLLL = (int) (0.75f * iNumberOfLeadingZeros);
        this.LJ = (T[]) new Object[iNumberOfLeadingZeros];
    }

    public final void LIZJ(int i, int i2, Object[] objArr) {
        int i3;
        Object obj;
        this.LIZJ--;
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
