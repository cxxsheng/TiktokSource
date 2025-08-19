package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.search.sse.model.LoadState;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hjv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1219840hjv {
    public final LoadState LIZ;
    public final C1219900hk1<?> LIZIZ;
    public final Throwable LIZJ;
    public final String LIZLLL;
    public final long LJ;
    public final long LJFF;

    public C1219840hjv() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1219840hjv)) {
            return false;
        }
        C1219840hjv c1219840hjv = (C1219840hjv) obj;
        return this.LIZ == c1219840hjv.LIZ && Intrinsics.areEqual(this.LIZIZ, c1219840hjv.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1219840hjv.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1219840hjv.LIZLLL) && this.LJ == c1219840hjv.LJ && this.LJFF == c1219840hjv.LJFF;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        C1219900hk1<?> c1219900hk1 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c1219900hk1 == null ? 0 : c1219900hk1.hashCode())) * 31;
        Throwable th = this.LIZJ;
        int iHashCode3 = (((iHashCode2 + (th != null ? th.hashCode() : 0)) * 31) + this.LIZLLL.hashCode()) * 31;
        long j = this.LJ;
        int i = (iHashCode3 + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LJFF;
        return i + ((int) (j2 ^ (j2 >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SseNetworkState(loadState=");
        sb.append(this.LIZ);
        sb.append(", response=");
        sb.append(this.LIZIZ);
        sb.append(", error=");
        sb.append(this.LIZJ);
        sb.append(", errorReason=");
        sb.append(this.LIZLLL);
        sb.append(", sseResponseTime=");
        sb.append(this.LJ);
        sb.append(", processCost=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1219840hjv(LoadState loadState, C1219900hk1 c1219900hk1, Throwable th, String errorReason, long j, long j2, int i) {
        c1219900hk1 = (i & 2) != 0 ? null : c1219900hk1;
        th = (i & 4) != 0 ? null : th;
        errorReason = (i & 8) != 0 ? "" : errorReason;
        j = (i & 16) != 0 ? 0L : j;
        j2 = (i & 32) != 0 ? 0L : j2;
        Intrinsics.checkNotNullParameter(loadState, "loadState");
        Intrinsics.checkNotNullParameter(errorReason, "errorReason");
        this.LIZ = loadState;
        this.LIZIZ = c1219900hk1;
        this.LIZJ = th;
        this.LIZLLL = errorReason;
        this.LJ = j;
        this.LJFF = j2;
    }
}
