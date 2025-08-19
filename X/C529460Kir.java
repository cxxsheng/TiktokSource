package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Kir, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C529460Kir {
    public final boolean LIZ;
    public final C529550Kj0 LIZIZ;
    public final C529500Kiv LIZJ;
    public final long LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C529460Kir)) {
            return false;
        }
        C529460Kir c529460Kir = (C529460Kir) obj;
        return this.LIZ == c529460Kir.LIZ && Intrinsics.areEqual(this.LIZIZ, c529460Kir.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c529460Kir.LIZJ) && this.LIZLLL == c529460Kir.LIZLLL;
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        C529550Kj0 c529550Kj0 = this.LIZIZ;
        int iHashCode = (i + (c529550Kj0 == null ? 0 : c529550Kj0.hashCode())) * 31;
        C529500Kiv c529500Kiv = this.LIZJ;
        int iHashCode2 = (iHashCode + (c529500Kiv != null ? c529500Kiv.hashCode() : 0)) * 31;
        long j = this.LIZLLL;
        return iHashCode2 + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GenMemoryPollingResult(isSuccess=");
        sb.append(this.LIZ);
        sb.append(", topicsSuccessResponse=");
        sb.append(this.LIZIZ);
        sb.append(", archivesSuccessResponse=");
        sb.append(this.LIZJ);
        sb.append(", nextGenTime=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C529460Kir(boolean z, C529550Kj0 c529550Kj0, C529500Kiv c529500Kiv, long j) {
        this.LIZ = z;
        this.LIZIZ = c529550Kj0;
        this.LIZJ = c529500Kiv;
        this.LIZLLL = j;
    }
}
