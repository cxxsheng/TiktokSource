package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ctn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1033760ctn {
    public final Long LIZ;
    public final String LIZIZ;
    public final Long LIZJ;
    public final String LIZLLL;
    public final Long LJ;
    public final String LJFF;
    public final String LJI;
    public Map<String, String> LJII;

    public C1033760ctn() {
        this(null, null, null, null, null, null, null, 255);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1033760ctn)) {
            return false;
        }
        C1033760ctn c1033760ctn = (C1033760ctn) obj;
        return Intrinsics.areEqual(this.LIZ, c1033760ctn.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1033760ctn.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1033760ctn.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1033760ctn.LIZLLL) && Intrinsics.areEqual(this.LJ, c1033760ctn.LJ) && Intrinsics.areEqual(this.LJFF, c1033760ctn.LJFF) && Intrinsics.areEqual(this.LJI, c1033760ctn.LJI) && Intrinsics.areEqual(this.LJII, c1033760ctn.LJII);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Long l2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l3 = this.LJ;
        int iHashCode5 = (iHashCode4 + (l3 == null ? 0 : l3.hashCode())) * 31;
        String str3 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Map<String, String> map = this.LJII;
        return iHashCode7 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CmtDialogFragmentVO(spuId=");
        sb.append(this.LIZ);
        sb.append(", serviceId=");
        sb.append(this.LIZIZ);
        sb.append(", selectAggregatedId=");
        sb.append(this.LIZJ);
        sb.append(", focusCommentId=");
        sb.append(this.LIZLLL);
        sb.append(", commentTotal=");
        sb.append(this.LJ);
        sb.append(", validTime=");
        sb.append(this.LJFF);
        sb.append(", sourceBtmToken=");
        sb.append(this.LJI);
        sb.append(", _trackParams=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1033760ctn(Long l, String str, Long l2, String str2, Long l3, String str3, String str4, int i) {
        l = (i & 1) != 0 ? null : l;
        str = (i & 2) != 0 ? null : str;
        l2 = (i & 4) != 0 ? null : l2;
        str2 = (i & 8) != 0 ? null : str2;
        l3 = (i & 16) != 0 ? null : l3;
        str3 = (i & 32) != 0 ? null : str3;
        str4 = (i & 64) != 0 ? null : str4;
        this.LIZ = l;
        this.LIZIZ = str;
        this.LIZJ = l2;
        this.LIZLLL = str2;
        this.LJ = l3;
        this.LJFF = str3;
        this.LJI = str4;
        this.LJII = null;
    }
}
