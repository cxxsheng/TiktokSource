package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fRV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1131540fRV {

    @SerializedName("allowance_balance")
    public final C810602zN LIZ;

    @SerializedName("current_allowance")
    public final C1132940fTl LIZIZ;

    @SerializedName("allowance_suffix")
    public final C1132940fTl LIZJ;

    @SerializedName("need_animation")
    public final boolean LIZLLL;

    @SerializedName("allowance_bg")
    public final String LJ;

    @SerializedName("allowance_text_color")
    public final String LJFF;

    @SerializedName("timestamp")
    public final long LJI;

    @SerializedName("newbie_allowance_mask")
    public final C392801Xv LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1131540fRV)) {
            return false;
        }
        C1131540fRV c1131540fRV = (C1131540fRV) obj;
        return Intrinsics.areEqual(this.LIZ, c1131540fRV.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1131540fRV.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1131540fRV.LIZJ) && this.LIZLLL == c1131540fRV.LIZLLL && Intrinsics.areEqual(this.LJ, c1131540fRV.LJ) && Intrinsics.areEqual(this.LJFF, c1131540fRV.LJFF) && this.LJI == c1131540fRV.LJI && Intrinsics.areEqual(this.LJII, c1131540fRV.LJII);
    }

    public final int hashCode() {
        C810602zN c810602zN = this.LIZ;
        int iHashCode = (c810602zN == null ? 0 : c810602zN.hashCode()) * 31;
        C1132940fTl c1132940fTl = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c1132940fTl == null ? 0 : c1132940fTl.hashCode())) * 31;
        C1132940fTl c1132940fTl2 = this.LIZJ;
        int iHashCode3 = (((iHashCode2 + (c1132940fTl2 == null ? 0 : c1132940fTl2.hashCode())) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31;
        String str = this.LJ;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJFF;
        int iHashCode5 = str2 == null ? 0 : str2.hashCode();
        long j = this.LJI;
        int i = (((iHashCode4 + iHashCode5) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        C392801Xv c392801Xv = this.LJII;
        return i + (c392801Xv != null ? c392801Xv.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AllowanceInfo(allowanceBalance=");
        sb.append(this.LIZ);
        sb.append(", currentAllowance=");
        sb.append(this.LIZIZ);
        sb.append(", allowanceSuffix=");
        sb.append(this.LIZJ);
        sb.append(", needAnimation=");
        sb.append(this.LIZLLL);
        sb.append(", allowanceBg=");
        sb.append(this.LJ);
        sb.append(", allowanceTextColor=");
        sb.append(this.LJFF);
        sb.append(", timestamp=");
        sb.append(this.LJI);
        sb.append(", allowanceGuideMaskCondition=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C810602zN LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LJ;
    }

    public final C1132940fTl LIZJ() {
        return this.LIZJ;
    }

    public final C1132940fTl LIZLLL() {
        return this.LIZIZ;
    }

    public final boolean LJ() {
        return this.LIZLLL;
    }

    public final long LJFF() {
        return this.LJI;
    }

    public C1131540fRV() {
        this(null, null, null, false, "", "", 0L, null);
    }

    public C1131540fRV(C810602zN c810602zN, C1132940fTl c1132940fTl, C1132940fTl c1132940fTl2, boolean z, String str, String str2, long j, C392801Xv c392801Xv) {
        this.LIZ = c810602zN;
        this.LIZIZ = c1132940fTl;
        this.LIZJ = c1132940fTl2;
        this.LIZLLL = z;
        this.LJ = str;
        this.LJFF = str2;
        this.LJI = j;
        this.LJII = c392801Xv;
    }
}
