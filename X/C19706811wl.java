package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11wl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19706811wl implements InterfaceC19626311jm {
    public final String LIZ;
    public final Integer LIZIZ;
    public final Long LIZJ;
    public final Long LIZLLL;
    public final Integer LJ;
    public final Long LJFF;

    /* JADX WARN: Multi-variable type inference failed */
    public C19706811wl() {
        this(63, null, 0 == true ? 1 : 0, 0 == true ? 1 : 0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19706811wl)) {
            return false;
        }
        C19706811wl c19706811wl = (C19706811wl) obj;
        return Intrinsics.areEqual(this.LIZ, c19706811wl.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19706811wl.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19706811wl.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19706811wl.LIZLLL) && Intrinsics.areEqual(this.LJ, c19706811wl.LJ) && Intrinsics.areEqual(this.LJFF, c19706811wl.LJFF);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Long l = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Integer num2 = this.LJ;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Long l3 = this.LJFF;
        return iHashCode5 + (l3 != null ? l3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StrategyFeedItemState(aid=");
        sb.append(this.LIZ);
        sb.append(", diggStatus=");
        sb.append(this.LIZIZ);
        sb.append(", diggCount=");
        sb.append(this.LIZJ);
        sb.append(", commentCount=");
        sb.append(this.LIZLLL);
        sb.append(", collectStatus=");
        sb.append(this.LJ);
        sb.append(", collectCount=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C19706811wl(int i, Integer num, Long l, String str) {
        Long l2;
        Integer num2;
        Long l3 = l;
        Integer num3 = num;
        String str2 = (i & 1) != 0 ? "" : str;
        num3 = (i & 2) != 0 ? -1 : num3;
        l3 = (i & 4) != 0 ? -1L : l3;
        if ((i & 8) != 0) {
            l2 = -1L;
        } else {
            l2 = null;
        }
        if ((i & 16) != 0) {
            num2 = -1;
        } else {
            num2 = null;
        }
        this(l3, str2, l2, (i & 32) != 0 ? -1L : null, num3, num2);
    }

    public C19706811wl(Long l, String str, Long l2, Long l3, Integer num, Integer num2) {
        this.LIZ = str;
        this.LIZIZ = num;
        this.LIZJ = l;
        this.LIZLLL = l2;
        this.LJ = num2;
        this.LJFF = l3;
    }
}
