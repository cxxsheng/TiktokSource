package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HVx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2363181HVx {
    public String LIZ;
    public long LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public Long LJ;
    public Long LJFF;

    public C2363181HVx() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2363181HVx)) {
            return false;
        }
        C2363181HVx c2363181HVx = (C2363181HVx) obj;
        return Intrinsics.areEqual(this.LIZ, c2363181HVx.LIZ) && this.LIZIZ == c2363181HVx.LIZIZ && this.LIZJ == c2363181HVx.LIZJ && this.LIZLLL == c2363181HVx.LIZLLL && Intrinsics.areEqual(this.LJ, c2363181HVx.LJ) && Intrinsics.areEqual(this.LJFF, c2363181HVx.LJFF);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.LIZIZ;
        int i = ((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LIZJ;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.LIZLLL;
        int i3 = (i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        Long l = this.LJ;
        int iHashCode2 = (i3 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.LJFF;
        return iHashCode2 + (l2 != null ? l2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MicroVideo(\n            mime=");
        sb.append((Object) this.LIZ);
        sb.append(", offset=");
        sb.append(this.LIZIZ);
        sb.append(", length=");
        sb.append(this.LIZJ);
        sb.append(", realLength=");
        sb.append(this.LIZLLL);
        sb.append(", videoStartUs=");
        sb.append(this.LJ);
        sb.append(", videoEndUs=");
        sb.append(this.LJFF);
        sb.append("\n            )");
        return StringBuilderCache.release(sb);
    }

    public C2363181HVx(int i) {
        this.LIZ = null;
        this.LIZIZ = 0L;
        this.LIZJ = 0L;
        this.LIZLLL = 0L;
        this.LJ = null;
        this.LJFF = null;
    }
}
