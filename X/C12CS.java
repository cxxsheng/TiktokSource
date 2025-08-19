package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12CS, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12CS {
    public final String LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final long LIZLLL;
    public final AnonymousClass1282 LJ;
    public final C12CV LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C12CS)) {
            return false;
        }
        C12CS c12cs = (C12CS) obj;
        return Intrinsics.areEqual(this.LIZ, c12cs.LIZ) && this.LIZIZ == c12cs.LIZIZ && Intrinsics.areEqual(this.LIZJ, c12cs.LIZJ) && this.LIZLLL == c12cs.LIZLLL && Intrinsics.areEqual(this.LJ, c12cs.LJ) && Intrinsics.areEqual(this.LJFF, c12cs.LJFF);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31) + this.LIZJ.hashCode()) * 31;
        long j = this.LIZLLL;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        AnonymousClass1282 anonymousClass1282 = this.LJ;
        int iHashCode2 = (i + (anonymousClass1282 == null ? 0 : anonymousClass1282.hashCode())) * 31;
        C12CV c12cv = this.LJFF;
        return iHashCode2 + (c12cv != null ? c12cv.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ExcitingVideoParams(adFrom=");
        sb.append(this.LIZ);
        sb.append(", ritIdentity=");
        sb.append(this.LIZIZ);
        sb.append(", creatorId=");
        sb.append(this.LIZJ);
        sb.append(", creatorType=");
        sb.append(this.LIZLLL);
        sb.append(", customRewardInfo=");
        sb.append(this.LJ);
        sb.append(", callback=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C12CS(String adFrom, int i, String creatorId, long j, AnonymousClass1282 anonymousClass1282, C197403125e c197403125e) {
        Intrinsics.checkNotNullParameter(adFrom, "adFrom");
        Intrinsics.checkNotNullParameter(creatorId, "creatorId");
        this.LIZ = adFrom;
        this.LIZIZ = i;
        this.LIZJ = creatorId;
        this.LIZLLL = j;
        this.LJ = anonymousClass1282;
        this.LJFF = c197403125e;
    }
}
