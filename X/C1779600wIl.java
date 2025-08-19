package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0wIl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public class C1779600wIl {
    public final int LIZ;
    public final int LIZIZ;

    public final int hashCode() {
        return this.LIZ ^ this.LIZIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append("(");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1779600wIl)) {
            return false;
        }
        C1779600wIl c1779600wIl = (C1779600wIl) obj;
        if (this.LIZ != c1779600wIl.LIZ || this.LIZIZ != c1779600wIl.LIZIZ) {
            return false;
        }
        return true;
    }

    public C1779600wIl(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
