package X;

import java.util.Arrays;
import java.util.Iterator;

/* renamed from: X.1Dq7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2272321Dq7 implements Iterable<C2272311Dq6>, Cloneable {
    public static final String[] d = new String[0];
    public int a;
    public String[] b;
    public String[] c;

    @Override // java.lang.Iterable
    public final Iterator<C2272311Dq6> iterator() {
        return new C2272331Dq8(this);
    }

    public C2272321Dq7() {
        String[] strArr = d;
        this.b = strArr;
        this.c = strArr;
    }

    public final int hashCode() {
        return (((this.a * 31) + Arrays.hashCode(this.b)) * 31) + Arrays.hashCode(this.c);
    }

    public final Object clone() {
        try {
            C2272321Dq7 c2272321Dq7 = (C2272321Dq7) super.clone();
            c2272321Dq7.a = this.a;
            String[] strArr = this.b;
            int i = this.a;
            String[] strArr2 = new String[i];
            System.arraycopy(strArr, 0, strArr2, 0, Math.min(strArr.length, i));
            this.b = strArr2;
            String[] strArr3 = this.c;
            int i2 = this.a;
            String[] strArr4 = new String[i2];
            System.arraycopy(strArr3, 0, strArr4, 0, Math.min(strArr3.length, i2));
            this.c = strArr4;
            return c2272321Dq7;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        C2272331Dq8 c2272331Dq8 = new C2272331Dq8(this);
        while (c2272331Dq8.hasNext()) {
            C2272311Dq6 c2272311Dq6 = (C2272311Dq6) c2272331Dq8.next();
            sb.append(c2272311Dq6.a);
            sb.append("=\"");
            sb.append(c2272311Dq6.b);
            sb.append("\" ");
        }
        return sb.toString();
    }

    public final int LIZ(String str) {
        if (str != null) {
            for (int i = 0; i < this.a; i++) {
                if (str.equals(this.b[i])) {
                    return i;
                }
            }
            return -1;
        }
        throw new IllegalArgumentException("Object must not be null");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C2272321Dq7.class != obj.getClass()) {
            return false;
        }
        C2272321Dq7 c2272321Dq7 = (C2272321Dq7) obj;
        if (this.a != c2272321Dq7.a || !Arrays.equals(this.b, c2272321Dq7.b)) {
            return false;
        }
        return Arrays.equals(this.c, c2272321Dq7.c);
    }
}
