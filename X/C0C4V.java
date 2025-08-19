package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0C4V, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0C4V {
    public final Long LIZ;
    public final Long LIZIZ;
    public final String LIZJ;
    public final Long LIZLLL;
    public final String LJ;
    public final Integer LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0C4V)) {
            return false;
        }
        C0C4V c0c4v = (C0C4V) obj;
        return Intrinsics.areEqual(this.LIZ, c0c4v.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0c4v.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0c4v.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0c4v.LIZLLL) && Intrinsics.areEqual(this.LJ, c0c4v.LJ) && Intrinsics.areEqual(this.LJFF, c0c4v.LJFF);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Long l3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (l3 == null ? 0 : l3.hashCode())) * 31;
        String str2 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.LJFF;
        return iHashCode5 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AwemeVideoPreviewInfo(itemId=");
        sb.append(this.LIZ);
        sb.append(", itemType=");
        sb.append(this.LIZIZ);
        sb.append(", coverUrl=");
        sb.append(this.LIZJ);
        sb.append(", likeCount=");
        sb.append(this.LIZLLL);
        sb.append(", title=");
        sb.append(this.LJ);
        sb.append(", tabType=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0C4V() {
        this(null, null, null, null, null, null);
    }

    public C0C4V(String str, Long l, Long l2, Long l3, Integer num, String str2) {
        this.LIZ = l;
        this.LIZIZ = l2;
        this.LIZJ = str;
        this.LIZLLL = l3;
        this.LJ = str2;
        this.LJFF = num;
    }
}
