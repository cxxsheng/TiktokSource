package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0e2l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1077760e2l {
    public final String LIZ;
    public final int LIZIZ;
    public final long LIZJ;
    public final String LIZLLL;
    public final Long LJ;
    public final Long LJFF;
    public final Long LJI;
    public final Long LJII;
    public final Long LJIIIIZZ;
    public final String LJIIIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1077760e2l)) {
            return false;
        }
        C1077760e2l c1077760e2l = (C1077760e2l) obj;
        return Intrinsics.areEqual(this.LIZ, c1077760e2l.LIZ) && this.LIZIZ == c1077760e2l.LIZIZ && this.LIZJ == c1077760e2l.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1077760e2l.LIZLLL) && Intrinsics.areEqual(this.LJ, c1077760e2l.LJ) && Intrinsics.areEqual(this.LJFF, c1077760e2l.LJFF) && Intrinsics.areEqual(this.LJI, c1077760e2l.LJI) && Intrinsics.areEqual(this.LJII, c1077760e2l.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1077760e2l.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1077760e2l.LJIIIZ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31;
        long j = this.LIZJ;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        String str = this.LIZLLL;
        int iHashCode2 = (i + (str == null ? 0 : str.hashCode())) * 31;
        Long l = this.LJ;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.LJFF;
        int iHashCode4 = (iHashCode3 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.LJI;
        int iHashCode5 = (iHashCode4 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Long l4 = this.LJII;
        int iHashCode6 = (iHashCode5 + (l4 == null ? 0 : l4.hashCode())) * 31;
        Long l5 = this.LJIIIIZZ;
        int iHashCode7 = (iHashCode6 + (l5 == null ? 0 : l5.hashCode())) * 31;
        String str2 = this.LJIIIZ;
        return iHashCode7 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentTabSliMobParams(type=");
        sb.append(this.LIZ);
        sb.append(", tabId=");
        sb.append(this.LIZIZ);
        sb.append(", durationTotal=");
        sb.append(this.LIZJ);
        sb.append(", groupId=");
        sb.append(this.LIZLLL);
        sb.append(", durationUi=");
        sb.append(this.LJ);
        sb.append(", durationLoad=");
        sb.append(this.LJFF);
        sb.append(", durationLynxLoad=");
        sb.append(this.LJI);
        sb.append(", durationDataConversion=");
        sb.append(this.LJII);
        sb.append(", durationLynxUi=");
        sb.append(this.LJIIIIZZ);
        sb.append(", errorType=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1077760e2l(int i, long j, String str, Long l, Long l2, Long l3, Long l4, Long l5, String str2, int i2) {
        String type;
        if ((i2 & 1) != 0) {
            type = "template_tab_display";
        } else {
            type = null;
        }
        l = (i2 & 16) != 0 ? null : l;
        l2 = (i2 & 32) != 0 ? null : l2;
        l3 = (i2 & 64) != 0 ? null : l3;
        l4 = (i2 & 128) != 0 ? null : l4;
        l5 = (i2 & 256) != 0 ? null : l5;
        str2 = (i2 & 512) != 0 ? null : str2;
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = type;
        this.LIZIZ = i;
        this.LIZJ = j;
        this.LIZLLL = str;
        this.LJ = l;
        this.LJFF = l2;
        this.LJI = l3;
        this.LJII = l4;
        this.LJIIIIZZ = l5;
        this.LJIIIZ = str2;
    }
}
