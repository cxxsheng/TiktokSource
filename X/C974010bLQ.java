package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bLQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C974010bLQ {
    public final String LIZ;
    public final boolean LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public boolean LJ;
    public long LJFF;

    public final long LIZ() {
        int i;
        long j = this.LIZJ;
        if (j == -1) {
            return 4611686018427387903L;
        }
        if (this.LIZLLL == -1) {
            return j + 2305843009213693951L;
        }
        if (this.LIZIZ) {
            i = 100;
        } else {
            i = 0;
        }
        return j - i;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LibRecord: ");
        sb.append(this.LIZ);
        sb.append(" -> ");
        sb.append(this.LIZIZ);
        sb.append(" -> ");
        sb.append(this.LIZJ);
        sb.append(" -> ");
        sb.append(this.LIZLLL);
        sb.append(" -> ");
        sb.append(this.LJFF);
        return StringBuilderCache.release(sb);
    }

    public C974010bLQ(String name, boolean z) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.LIZ = name;
        this.LIZIZ = z;
        this.LIZJ = -1L;
        this.LIZLLL = -1L;
        this.LJFF = 4611686018427387903L;
    }
}
