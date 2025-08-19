package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18vd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21483418vd {
    public final boolean LIZ;
    public final String LIZIZ;
    public final Long LIZJ;
    public final Long LIZLLL;
    public final Long LJ;

    /* JADX WARN: Multi-variable type inference failed */
    public C21483418vd() {
        this(false, (String) null, (Long) (0 == true ? 1 : 0), (Long) (0 == true ? 1 : 0), 31);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21483418vd)) {
            return false;
        }
        C21483418vd c21483418vd = (C21483418vd) obj;
        return this.LIZ == c21483418vd.LIZ && Intrinsics.areEqual(this.LIZIZ, c21483418vd.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c21483418vd.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c21483418vd.LIZLLL) && Intrinsics.areEqual(this.LJ, c21483418vd.LJ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    public final int hashCode() {
        boolean z = this.LIZ;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int i = r0 * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        Long l = this.LIZJ;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.LJ;
        return iHashCode3 + (l3 != null ? l3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InitParams(isSuccess=");
        sb.append(this.LIZ);
        sb.append(", componentUrl=");
        sb.append(this.LIZIZ);
        sb.append(", inspireTime=");
        sb.append(this.LIZJ);
        sb.append(", watchedTime=");
        sb.append(this.LIZLLL);
        sb.append(", remainTime=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C21483418vd(boolean z, String str, Long l, Long l2, Long l3) {
        this.LIZ = z;
        this.LIZIZ = str;
        this.LIZJ = l;
        this.LIZLLL = l2;
        this.LJ = l3;
    }

    public /* synthetic */ C21483418vd(boolean z, String str, Long l, Long l2, int i) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : l, (i & 8) == 0 ? l2 : null, (Long) null);
    }
}
