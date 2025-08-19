package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BJ5, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BJ5 {
    public long LIZ;
    public Long LIZIZ;
    public Long LIZJ;
    public Long LIZLLL;
    public Long LJ;
    public Long LJFF;

    public C1BJ5() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1BJ5)) {
            return false;
        }
        C1BJ5 c1bj5 = (C1BJ5) obj;
        return this.LIZ == c1bj5.LIZ && Intrinsics.areEqual(this.LIZIZ, c1bj5.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1bj5.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1bj5.LIZLLL) && Intrinsics.areEqual(this.LJ, c1bj5.LJ) && Intrinsics.areEqual(this.LJFF, c1bj5.LJFF);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        Long l = this.LIZIZ;
        int iHashCode = (i + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Long l4 = this.LJ;
        int iHashCode4 = (iHashCode3 + (l4 == null ? 0 : l4.hashCode())) * 31;
        Long l5 = this.LJFF;
        return iHashCode4 + (l5 != null ? l5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MobPreview(touchTime=");
        sb.append(this.LIZ);
        sb.append(", finishRecognitionTs=");
        sb.append(this.LIZIZ);
        sb.append(", startEnterPreviewTs=");
        sb.append(this.LIZJ);
        sb.append(", endEnterPreviewTs=");
        sb.append(this.LIZLLL);
        sb.append(", startEnterC2Ts=");
        sb.append(this.LJ);
        sb.append(", endEnterC2Ts=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1BJ5(int i) {
        this.LIZ = 0L;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
    }
}
