package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GKQ, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1GKQ {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1GKQ)) {
            return false;
        }
        C1GKQ c1gkq = (C1GKQ) obj;
        return this.LIZ == c1gkq.LIZ && this.LIZIZ == c1gkq.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1gkq.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1gkq.LIZLLL) && Intrinsics.areEqual(this.LJ, c1gkq.LJ);
    }

    public final int hashCode() {
        int i = (((this.LIZ ? 1231 : 1237) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        String str = this.LIZJ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJ;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FollowInfo(checked=");
        sb.append(this.LIZ);
        sb.append(", defaultChecked=");
        sb.append(this.LIZIZ);
        sb.append(", toUserId=");
        sb.append(this.LIZJ);
        sb.append(", followToken=");
        sb.append(this.LIZLLL);
        sb.append(", desc=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1GKQ(String str, String str2, String str3, boolean z, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = str3;
    }
}
