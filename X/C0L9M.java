package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0L9M, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0L9M {
    public final String LIZ;
    public volatile int LIZIZ;
    public volatile String LIZJ;
    public final C0L9T LIZLLL;
    public long LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0L9M)) {
            return false;
        }
        C0L9M c0l9m = (C0L9M) obj;
        return Intrinsics.areEqual(this.LIZ, c0l9m.LIZ) && this.LIZIZ == c0l9m.LIZIZ && Intrinsics.areEqual(this.LIZJ, c0l9m.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0l9m.LIZLLL) && this.LJ == c0l9m.LJ;
    }

    public final int hashCode() {
        int iHashCode = ((((((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31) + (this.LIZJ == null ? 0 : this.LIZJ.hashCode())) * 31) + hashCode()) * 31;
        long j = this.LJ;
        return iHashCode + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NewStyleFetchState(effectId=");
        sb.append(this.LIZ);
        sb.append(", state=");
        sb.append(this.LIZIZ);
        sb.append(", path=");
        sb.append(this.LIZJ);
        sb.append(", lock=");
        sb.append(this.LIZLLL);
        sb.append(", lastFetchTime=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0L9M(String effectId, C0L9T lock, long j) {
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        Intrinsics.checkNotNullParameter(lock, "lock");
        this.LIZ = effectId;
        this.LIZIZ = 1;
        this.LIZJ = null;
        this.LIZLLL = lock;
        this.LJ = j;
    }
}
