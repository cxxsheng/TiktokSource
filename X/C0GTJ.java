package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GTJ, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GTJ {
    public final String LIZ;
    public final String LIZJ;
    public final String LJ;
    public final String LJFF;
    public final Long LJI;
    public final String LIZIZ = null;
    public final String LIZLLL = null;
    public final String LJII = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0GTJ)) {
            return false;
        }
        C0GTJ c0gtj = (C0GTJ) obj;
        return Intrinsics.areEqual(this.LIZ, c0gtj.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0gtj.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0gtj.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0gtj.LIZLLL) && Intrinsics.areEqual(this.LJ, c0gtj.LJ) && Intrinsics.areEqual(this.LJFF, c0gtj.LJFF) && Intrinsics.areEqual(this.LJI, c0gtj.LJI) && Intrinsics.areEqual(this.LJII, c0gtj.LJII);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Long l = this.LJI;
        int iHashCode7 = (iHashCode6 + (l == null ? 0 : l.hashCode())) * 31;
        String str7 = this.LJII;
        return iHashCode7 + (str7 != null ? str7.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MusicDetailMobBean(enterFrom=");
        sb.append(this.LIZ);
        sb.append(", enterMethod=");
        sb.append(this.LIZIZ);
        sb.append(", shootWay=");
        sb.append(this.LIZJ);
        sb.append(", groupId=");
        sb.append(this.LIZLLL);
        sb.append(", musicId=");
        sb.append(this.LJ);
        sb.append(", propId=");
        sb.append(this.LJFF);
        sb.append(", duration=");
        sb.append(this.LJI);
        sb.append(", fromGroupId=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0GTJ(String str, String str2, String str3, String str4, Long l) {
        this.LIZ = str;
        this.LIZJ = str2;
        this.LJ = str3;
        this.LJFF = str4;
        this.LJI = l;
    }
}
