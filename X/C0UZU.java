package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UZU, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UZU {
    public final Aweme LIZ;
    public final long LIZIZ;
    public Long LIZJ;
    public long LIZLLL;
    public int LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0UZU)) {
            return false;
        }
        C0UZU c0uzu = (C0UZU) obj;
        return Intrinsics.areEqual(this.LIZ, c0uzu.LIZ) && this.LIZIZ == c0uzu.LIZIZ && Intrinsics.areEqual(this.LIZJ, c0uzu.LIZJ) && this.LIZLLL == c0uzu.LIZLLL && this.LJ == c0uzu.LJ;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        long j = this.LIZIZ;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        Long l = this.LIZJ;
        int iHashCode2 = l == null ? 0 : l.hashCode();
        long j2 = this.LIZLLL;
        return ((((i + iHashCode2) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31) + this.LJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShowInfo(aweme=");
        sb.append(this.LIZ);
        sb.append(", showStartTime=");
        sb.append(this.LIZIZ);
        sb.append(", effectiveStartTime=");
        sb.append(this.LIZJ);
        sb.append(", effectiveDuration=");
        sb.append(this.LIZLLL);
        sb.append(", lastPercent=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0UZU(Aweme aweme, long j) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.LIZ = aweme;
        this.LIZIZ = j;
        this.LIZJ = null;
        this.LIZLLL = 0L;
        this.LJ = 0;
    }
}
