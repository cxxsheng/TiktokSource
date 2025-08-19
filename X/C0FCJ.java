package X;

import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.Map;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FCJ, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FCJ<K, V> {
    public int[] LIZ;
    public Object[] LIZIZ;
    public int LIZJ;

    public C0FCJ() {
        this(0);
    }

    public final int hashCode() {
        int iHashCode;
        int[] iArr = this.LIZ;
        Object[] objArr = this.LIZIZ;
        int i = this.LIZJ;
        int i2 = 1;
        int i3 = 0;
        int i4 = 0;
        while (i3 < i) {
            Object obj = objArr[i2];
            int i5 = iArr[i3];
            if (obj != null) {
                iHashCode = obj.hashCode();
            } else {
                iHashCode = 0;
            }
            i4 += iHashCode ^ i5;
            i3++;
            i2 += 2;
        }
        return i4;
    }

    public final int LIZJ() {
        int i;
        int i2 = this.LIZJ;
        if (i2 == 0) {
            return -1;
        }
        int[] iArr = this.LIZ;
        int i3 = i2 - 1;
        int i4 = 0;
        while (true) {
            if (i4 <= i3) {
                i = (i4 + i3) >>> 1;
                int i5 = iArr[i];
                if (i5 < 0) {
                    i4 = i + 1;
                } else {
                    if (i5 <= 0) {
                        break;
                    }
                    i3 = i - 1;
                }
            } else {
                i = ~i4;
                break;
            }
        }
        if (i < 0 || this.LIZIZ[i << 1] == null) {
            return i;
        }
        int i6 = i + 1;
        while (i6 < i2 && this.LIZ[i6] == 0) {
            if (this.LIZIZ[i6 << 1] == null) {
                return i6;
            }
            i6++;
        }
        for (int i7 = i - 1; i7 >= 0 && this.LIZ[i7] == 0; i7--) {
            if (this.LIZIZ[i7 << 1] == null) {
                return i7;
            }
        }
        return ~i6;
    }

    public final String toString() {
        int i = this.LIZJ;
        if (i <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(i * 28);
        sb.append('{');
        int i2 = this.LIZJ;
        for (int i3 = 0; i3 < i2; i3++) {
            if (i3 > 0) {
                sb.append(", ");
            }
            int i4 = i3 << 1;
            Object obj = this.LIZIZ[i4];
            if (obj != this) {
                sb.append(obj);
            } else {
                sb.append("(this Map)");
            }
            sb.append('=');
            Object obj2 = this.LIZIZ[i4 + 1];
            if (obj2 != this) {
                sb.append(obj2);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public C0FCJ(int i) {
        this.LIZ = C0FCK.LIZ;
        this.LIZIZ = C0FCK.LIZIZ;
        this.LIZJ = 0;
    }

    public final V LIZ(K k) {
        int iLIZIZ;
        if (k == null) {
            iLIZIZ = LIZJ();
        } else {
            iLIZIZ = LIZIZ(k, k.hashCode());
        }
        if (iLIZIZ >= 0) {
            return (V) this.LIZIZ[(iLIZIZ << 1) + 1];
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean equals(Object obj) {
        int iLIZIZ;
        if (this == obj) {
            return true;
        }
        try {
            if (obj instanceof C0FCJ) {
                C0FCJ c0fcj = (C0FCJ) obj;
                int i = this.LIZJ;
                if (i != c0fcj.LIZJ) {
                    return false;
                }
                for (int i2 = 0; i2 < i; i2++) {
                    Object[] objArr = this.LIZIZ;
                    int i3 = i2 << 1;
                    Object obj2 = objArr[i3];
                    Object obj3 = objArr[i3 + 1];
                    Object objLIZ = c0fcj.LIZ(obj2);
                    if (obj3 == null) {
                        if (objLIZ == null) {
                            if (obj2 == null) {
                                iLIZIZ = c0fcj.LIZJ();
                            } else {
                                iLIZIZ = c0fcj.LIZIZ(obj2, obj2.hashCode());
                            }
                            if (iLIZIZ >= 0) {
                            }
                        }
                        return false;
                    }
                    if (!Intrinsics.areEqual(obj3, objLIZ)) {
                        return false;
                    }
                }
                return true;
            }
            if (!(obj instanceof Map) || this.LIZJ != ((Map) obj).size()) {
                return false;
            }
            int i4 = this.LIZJ;
            for (int i5 = 0; i5 < i4; i5++) {
                Object[] objArr2 = this.LIZIZ;
                int i6 = i5 << 1;
                Object obj4 = objArr2[i6];
                Object obj5 = objArr2[i6 + 1];
                Object obj6 = ((Map) obj).get(obj4);
                if (obj5 == null) {
                    if (obj6 == null && ((Map) obj).containsKey(obj4)) {
                    }
                    return false;
                }
                if (!Intrinsics.areEqual(obj5, obj6)) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
        }
        return false;
    }

    public final int LIZIZ(Object obj, int i) {
        int i2;
        int i3 = this.LIZJ;
        if (i3 == 0) {
            return -1;
        }
        int[] iArr = this.LIZ;
        int i4 = i3 - 1;
        int i5 = 0;
        while (true) {
            if (i5 <= i4) {
                i2 = (i5 + i4) >>> 1;
                int i6 = iArr[i2];
                if (i6 < i) {
                    i5 = i2 + 1;
                } else {
                    if (i6 <= i) {
                        break;
                    }
                    i4 = i2 - 1;
                }
            } else {
                i2 = ~i5;
                break;
            }
        }
        if (i2 < 0 || Intrinsics.areEqual(obj, this.LIZIZ[i2 << 1])) {
            return i2;
        }
        int i7 = i2 + 1;
        while (i7 < i3 && this.LIZ[i7] == i) {
            if (Intrinsics.areEqual(obj, this.LIZIZ[i7 << 1])) {
                return i7;
            }
            i7++;
        }
        for (int i8 = i2 - 1; i8 >= 0 && this.LIZ[i8] == i; i8--) {
            if (Intrinsics.areEqual(obj, this.LIZIZ[i8 << 1])) {
                return i8;
            }
        }
        return ~i7;
    }

    public final Object LIZLLL(C0FC0 c0fc0, C0FC1 c0fc1) {
        int iHashCode;
        int iLIZIZ;
        int i = this.LIZJ;
        if (c0fc0 == null) {
            iLIZIZ = LIZJ();
            iHashCode = 0;
        } else {
            iHashCode = c0fc0.hashCode();
            iLIZIZ = LIZIZ(c0fc0, iHashCode);
        }
        if (iLIZIZ >= 0) {
            int i2 = (iLIZIZ << 1) + 1;
            Object[] objArr = this.LIZIZ;
            Object obj = objArr[i2];
            objArr[i2] = c0fc1;
            return obj;
        }
        int i3 = ~iLIZIZ;
        int[] iArr = this.LIZ;
        if (i >= iArr.length) {
            int i4 = 8;
            if (i >= 8) {
                i4 = (i >> 1) + i;
            } else if (i < 4) {
                i4 = 4;
            }
            int[] iArrCopyOf = Arrays.copyOf(iArr, i4);
            Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(this, newSize)");
            this.LIZ = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.LIZIZ, i4 << 1);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
            this.LIZIZ = objArrCopyOf;
            if (i != this.LIZJ) {
                throw new ConcurrentModificationException();
            }
        }
        if (i3 < i) {
            int[] iArr2 = this.LIZ;
            int i5 = i3 + 1;
            ArraysKt.copyInto(iArr2, iArr2, i5, i3, i);
            Object[] objArr2 = this.LIZIZ;
            ArraysKt.copyInto(objArr2, objArr2, i5 << 1, i3 << 1, this.LIZJ << 1);
        }
        int i6 = this.LIZJ;
        if (i == i6) {
            int[] iArr3 = this.LIZ;
            if (i3 < iArr3.length) {
                iArr3[i3] = iHashCode;
                Object[] objArr3 = this.LIZIZ;
                int i7 = i3 << 1;
                objArr3[i7] = c0fc0;
                objArr3[i7 + 1] = c0fc1;
                this.LIZJ = i6 + 1;
                return null;
            }
        }
        throw new ConcurrentModificationException();
    }
}
