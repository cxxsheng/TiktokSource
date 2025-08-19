package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11HA, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11HA {
    public final String LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final long LIZLLL;
    public final long LJ;
    public final long LJFF;
    public final boolean LJI;

    public C11HA() {
        this(null, false, false, 0L, 0L, false, NitaOptAB.OPEN_ALL);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C11HA)) {
            return false;
        }
        C11HA c11ha = (C11HA) obj;
        return Intrinsics.areEqual(this.LIZ, c11ha.LIZ) && this.LIZIZ == c11ha.LIZIZ && this.LIZJ == c11ha.LIZJ && this.LIZLLL == c11ha.LIZLLL && this.LJ == c11ha.LJ && this.LJFF == c11ha.LJFF && this.LJI == c11ha.LJI;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        int i = this.LIZJ ? 1231 : 1237;
        long j = this.LIZLLL;
        int i2 = (((iHashCode + i) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LJ;
        int i3 = (i2 + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.LJFF;
        return ((i3 + ((int) (j3 ^ (j3 >>> 32)))) * 31) + (this.LJI ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UploadBundle(microAppId=");
        sb.append(this.LIZ);
        sb.append(", isRequestAIMusicAdvance=");
        sb.append(this.LIZIZ);
        sb.append(", useAIMusic=");
        sb.append(this.LIZJ);
        sb.append(", videoDuration=");
        sb.append(this.LIZLLL);
        sb.append(", videoStartTime=");
        sb.append(this.LJ);
        sb.append(", videoEndTime=");
        sb.append(this.LJFF);
        sb.append(", fromPhoto=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C11HA(String str, boolean z, boolean z2, long j, long j2, boolean z3, int i) {
        str = (i & 1) != 0 ? "" : str;
        z = (i & 2) != 0 ? false : z;
        z2 = (i & 4) != 0 ? false : z2;
        j = (i & 8) != 0 ? -1L : j;
        j2 = (i & 32) != 0 ? 0L : j2;
        z3 = (i & 64) != 0 ? false : z3;
        this.LIZ = str;
        this.LIZIZ = z;
        this.LIZJ = z2;
        this.LIZLLL = j;
        this.LJ = 0L;
        this.LJFF = j2;
        this.LJI = z3;
    }
}
