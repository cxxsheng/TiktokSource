package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fIK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1125850fIK {

    @SerializedName("need_repeat")
    public final boolean LIZ;

    @SerializedName("lottie_url")
    public final String LIZIZ;

    @SerializedName("lottie_md5")
    public final String LIZJ;

    @SerializedName("lottie_width")
    public final int LIZLLL;

    @SerializedName("lottie_height")
    public final int LJ;

    @SerializedName("lottie_left")
    public final int LJFF;

    @SerializedName("lottie_top")
    public final int LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1125850fIK)) {
            return false;
        }
        C1125850fIK c1125850fIK = (C1125850fIK) obj;
        return this.LIZ == c1125850fIK.LIZ && Intrinsics.areEqual(this.LIZIZ, c1125850fIK.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1125850fIK.LIZJ) && this.LIZLLL == c1125850fIK.LIZLLL && this.LJ == c1125850fIK.LJ && this.LJFF == c1125850fIK.LJFF && this.LJI == c1125850fIK.LJI;
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        return ((((((((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.LIZLLL) * 31) + this.LJ) * 31) + this.LJFF) * 31) + this.LJI;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BigAwardTaskLottie(needRepeat=");
        sb.append(this.LIZ);
        sb.append(", lottieUrl=");
        sb.append(this.LIZIZ);
        sb.append(", lottieMd5=");
        sb.append(this.LIZJ);
        sb.append(", lottieWidth=");
        sb.append(this.LIZLLL);
        sb.append(", lottieHeight=");
        sb.append(this.LJ);
        sb.append(", lottieLeft=");
        sb.append(this.LJFF);
        sb.append(", lottieTop=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LJ;
    }

    public final int LIZIZ() {
        return this.LJFF;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public final int LIZLLL() {
        return this.LJI;
    }

    public final String LJ() {
        return this.LIZIZ;
    }

    public final int LJFF() {
        return this.LIZLLL;
    }

    public final boolean LJI() {
        return this.LIZ;
    }

    public C1125850fIK() {
        this(false, null, null, 0, 0, 0, 0);
    }

    public C1125850fIK(boolean z, String str, String str2, int i, int i2, int i3, int i4) {
        this.LIZ = z;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = i;
        this.LJ = i2;
        this.LJFF = i3;
        this.LJI = i4;
    }
}
