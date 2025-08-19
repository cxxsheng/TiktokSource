package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0FIC, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FIC {
    public static final C0FIC LIZJ = new C0FIC(C0FIE.LIZJ(0), C0FIE.LIZJ(0));
    public final long LIZ;
    public final long LIZIZ;

    public final int hashCode() {
        return (C0FIR.LIZLLL(this.LIZ) * 31) + C0FIR.LIZLLL(this.LIZIZ);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TextIndent(firstLine=");
        sb.append((Object) C0FIR.LJ(this.LIZ));
        sb.append(", restLine=");
        sb.append((Object) C0FIR.LJ(this.LIZIZ));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0FIC)) {
            return false;
        }
        C0FIC c0fic = (C0FIC) obj;
        if (C0FIR.LIZ(this.LIZ, c0fic.LIZ) && C0FIR.LIZ(this.LIZIZ, c0fic.LIZIZ)) {
            return true;
        }
        return false;
    }

    public C0FIC(long j, long j2) {
        this.LIZ = j;
        this.LIZIZ = j2;
    }
}
