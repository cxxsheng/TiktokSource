package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GMf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2335181GMf {
    public final long LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public static final C2335191GMg LJ = new Object() { // from class: X.1GMg
    };
    public static final C2335181GMf LIZLLL = new C2335181GMf(0, -1, "");

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2335181GMf) {
                C2335181GMf c2335181GMf = (C2335181GMf) obj;
                if (this.LIZ != c2335181GMf.LIZ || this.LIZIZ != c2335181GMf.LIZIZ || !Intrinsics.areEqual(this.LIZJ, c2335181GMf.LIZJ)) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((((int) (j ^ (j >>> 32))) * 31) + this.LIZIZ) * 31;
        String str = this.LIZJ;
        return i + (str != null ? str.hashCode() : 0);
    }

    public final boolean LIZ() {
        if (this.LIZ > 0) {
            int i = this.LIZIZ;
            C2335181GMf c2335181GMf = LIZLLL;
            if (i == c2335181GMf.LIZIZ && Intrinsics.areEqual(this.LIZJ, c2335181GMf.LIZJ)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append('.');
        sb.append(this.LIZIZ);
        sb.append('.');
        sb.append(this.LIZJ);
        return StringBuilderCache.release(sb);
    }

    public C2335181GMf(long j, int i, String str) {
        this.LIZ = j;
        this.LIZIZ = i;
        this.LIZJ = str;
    }
}
