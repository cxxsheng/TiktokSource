package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14uE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20455514uE {
    public int LIZ;
    public long LIZIZ;
    public long LIZJ;
    public final long LIZLLL;
    public C20455414uD LJ;
    public int LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20455514uE)) {
            return false;
        }
        C20455514uE c20455514uE = (C20455514uE) obj;
        return this.LIZ == c20455514uE.LIZ && this.LIZIZ == c20455514uE.LIZIZ && this.LIZJ == c20455514uE.LIZJ && this.LIZLLL == c20455514uE.LIZLLL && Intrinsics.areEqual(this.LJ, c20455514uE.LJ) && this.LJFF == c20455514uE.LJFF;
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        long j = this.LIZIZ;
        int i2 = (i + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LIZJ;
        int i3 = (i2 + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.LIZLLL;
        int i4 = (i3 + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        C20455414uD c20455414uD = this.LJ;
        return ((i4 + (c20455414uD == null ? 0 : c20455414uD.hashCode())) * 31) + this.LJFF;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMUserStatusRecord(liveStatus=");
        sb.append(this.LIZ);
        sb.append(", checkTime=");
        sb.append(this.LIZIZ);
        sb.append(", roomId=");
        sb.append(this.LIZJ);
        sb.append(", userId=");
        sb.append(this.LIZLLL);
        sb.append(", certificate=");
        sb.append(this.LJ);
        sb.append(", lastLiveStatus=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C20455514uE(int i, long j, long j2, long j3, C20455414uD c20455414uD) {
        this.LIZ = i;
        this.LIZIZ = j;
        this.LIZJ = j2;
        this.LIZLLL = j3;
        this.LJ = c20455414uD;
        this.LJFF = i;
    }
}
