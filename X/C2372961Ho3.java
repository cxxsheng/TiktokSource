package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;

/* renamed from: X.1Ho3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public class C2372961Ho3 extends C2373001Ho7 implements InterfaceC2372911Hny {
    public final Object[] b;

    public final int hashCode() {
        return Arrays.hashCode(this.b);
    }

    @Override // X.InterfaceC2372911Hny
    public String toHuman() {
        String name = getClass().getName();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(name.substring(name.lastIndexOf(46) + 1));
        sb.append('{');
        return LJFF(StringBuilderCache.release(sb), "}", true);
    }

    public final String toString() {
        String name = getClass().getName();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(name.substring(name.lastIndexOf(46) + 1));
        sb.append('{');
        return LJFF(StringBuilderCache.release(sb), "}", false);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C2372961Ho3(int i) {
        boolean z;
        if (i != 0) {
            z = true;
        } else {
            z = false;
        }
        super(z);
        try {
            this.b = new Object[i];
        } catch (NegativeArraySizeException unused) {
            throw new IllegalArgumentException("size < 0");
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return Arrays.equals(this.b, ((C2372961Ho3) obj).b);
        }
        return false;
    }

    public final Object LIZLLL(int i) {
        try {
            Object obj = this.b[i];
            if (obj != null) {
                return obj;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("unset: ");
            sb.append(i);
            throw new NullPointerException(StringBuilderCache.release(sb));
        } catch (ArrayIndexOutOfBoundsException unused) {
            if (i < 0) {
                throw new IndexOutOfBoundsException("n < 0");
            }
            throw new IndexOutOfBoundsException("n >= size()");
        }
    }

    public final void LJ(int i, Object obj) {
        LIZJ();
        try {
            this.b[i] = obj;
        } catch (ArrayIndexOutOfBoundsException unused) {
            if (i < 0) {
                throw new IndexOutOfBoundsException("n < 0");
            }
            throw new IndexOutOfBoundsException("n >= size()");
        }
    }

    public final String LJFF(String str, String str2, boolean z) {
        int length = this.b.length;
        StringBuilder sb = new StringBuilder((length * 10) + 10);
        if (str != null) {
            sb.append(str);
        }
        for (int i = 0; i < length; i++) {
            if (i != 0) {
                sb.append(", ");
            }
            if (z) {
                sb.append(((InterfaceC2372911Hny) this.b[i]).toHuman());
            } else {
                sb.append(this.b[i]);
            }
        }
        if (str2 != null) {
            sb.append(str2);
        }
        return sb.toString();
    }
}
