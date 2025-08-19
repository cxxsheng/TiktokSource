package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.huawei.searchabilitymanager.client.model.AttributeSet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11vN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19698211vN {
    public final boolean LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final Integer LJIIIZ;
    public final String LJIIJ;
    public final String LJIIJJI;
    public final String LJIIL;
    public final String LJIILIIL;
    public final String LJIILJJIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19698211vN)) {
            return false;
        }
        C19698211vN c19698211vN = (C19698211vN) obj;
        return this.LIZ == c19698211vN.LIZ && Intrinsics.areEqual(this.LIZIZ, c19698211vN.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19698211vN.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19698211vN.LIZLLL) && Intrinsics.areEqual(this.LJ, c19698211vN.LJ) && Intrinsics.areEqual(this.LJFF, c19698211vN.LJFF) && Intrinsics.areEqual(this.LJI, c19698211vN.LJI) && Intrinsics.areEqual(this.LJII, c19698211vN.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c19698211vN.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c19698211vN.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c19698211vN.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c19698211vN.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c19698211vN.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c19698211vN.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c19698211vN.LJIILJJIL);
    }

    public final int hashCode() {
        int iHashCode = (((((((this.LIZ ? 1231 : 1237) * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31;
        String str = this.LJ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJFF;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJI;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJII;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJIIIIZZ;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num = this.LJIIIZ;
        int iHashCode7 = (iHashCode6 + (num == null ? 0 : num.hashCode())) * 31;
        String str6 = this.LJIIJ;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJIIJJI;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.LJIIL;
        int iHashCode10 = (iHashCode9 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.LJIILIIL;
        int iHashCode11 = (iHashCode10 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.LJIILJJIL;
        return iHashCode11 + (str10 != null ? str10.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{isLiving=");
        sb.append(this.LIZ);
        sb.append(", liveType=");
        sb.append(this.LIZIZ);
        sb.append(", userId=");
        sb.append(this.LIZJ);
        sb.append(", enterFrom=");
        sb.append(this.LIZLLL);
        sb.append(", anchorId=");
        sb.append(this.LJ);
        sb.append(", roomId=");
        sb.append(this.LJFF);
        sb.append(", category=");
        sb.append(this.LJIIIIZZ);
        sb.append(", promotionScene=");
        sb.append(this.LJIIIZ);
        sb.append(", route=");
        sb.append(this.LJIILJJIL);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C19698211vN(String liveType, String userId, String str, String str2, Integer num, String str3) {
        Intrinsics.checkNotNullParameter(liveType, "liveType");
        Intrinsics.checkNotNullParameter(userId, "userId");
        this.LIZ = true;
        this.LIZIZ = liveType;
        this.LIZJ = userId;
        this.LIZLLL = "live_detail";
        this.LJ = str;
        this.LJFF = str2;
        this.LJI = "";
        this.LJII = "";
        this.LJIIIIZZ = null;
        this.LJIIIZ = num;
        this.LJIIJ = "live_detail";
        this.LJIIJJI = AttributeSet.CREATOR;
        this.LJIIL = "";
        this.LJIILIIL = "";
        this.LJIILJJIL = str3;
    }
}
