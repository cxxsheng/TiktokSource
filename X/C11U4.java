package X;

import java.util.Arrays;

/* renamed from: X.11U4, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11U4 implements C1G62 {
    public static final C11U4 LIZIZ = new C11U4(new Object[0]);
    public final Object[] LIZ;

    @Override // X.C1G62
    public final Object get() {
        C11IL c11il = C11IM.LIZ;
        int i = 0;
        while (true) {
            Object[] objArr = this.LIZ;
            if (i < objArr.length) {
                if (objArr[i] == c11il) {
                    return objArr[i + 1];
                }
                i += 2;
            } else {
                return null;
            }
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("{");
        int i = 0;
        while (true) {
            Object[] objArr = this.LIZ;
            if (i >= objArr.length) {
                break;
            }
            sb.append(objArr[i]);
            sb.append('=');
            sb.append(this.LIZ[i + 1]);
            sb.append(", ");
            i += 2;
        }
        if (sb.length() > 1) {
            sb.setLength(sb.length() - 2);
        }
        sb.append('}');
        return sb.toString();
    }

    public C11U4(Object[] objArr) {
        this.LIZ = objArr;
    }

    @Override // X.C1G62
    public final C11U4 LIZ(Object obj) {
        C11IL c11il = C11IM.LIZ;
        int i = 0;
        while (true) {
            Object[] objArr = this.LIZ;
            if (i < objArr.length) {
                if (objArr[i] == c11il) {
                    int i2 = i + 1;
                    if (objArr[i2] == obj) {
                        return this;
                    }
                    Object[] objArr2 = (Object[]) objArr.clone();
                    objArr2[i2] = obj;
                    return new C11U4(objArr2);
                }
                i += 2;
            } else {
                Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length + 2);
                objArrCopyOf[objArrCopyOf.length - 2] = c11il;
                objArrCopyOf[objArrCopyOf.length - 1] = obj;
                return new C11U4(objArrCopyOf);
            }
        }
    }
}
