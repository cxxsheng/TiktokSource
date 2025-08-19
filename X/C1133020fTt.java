package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fTt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1133020fTt {

    @SerializedName("biz_type")
    public final String LIZ;

    @SerializedName("lottie_resource")
    public C1133030fTu LIZIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public C1132930fTk LIZJ;

    @SerializedName("sub_title")
    public final C1132930fTk LIZLLL;

    @SerializedName("frequency_control")
    public final C1126490fJM LJ;

    @SerializedName("animate_key")
    public final String LJFF;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final String LJI;

    @SerializedName("offset")
    public final Float LJII;

    @SerializedName("hide_score")
    public final Boolean LJIIIIZZ;

    @SerializedName("hide_lottie")
    public final Boolean LJIIIZ;

    public final void LJIIIZ() {
        this.LIZIZ = null;
    }

    public final void LJIIJ() {
        this.LIZJ = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1133020fTt)) {
            return false;
        }
        C1133020fTt c1133020fTt = (C1133020fTt) obj;
        return Intrinsics.areEqual(this.LIZ, c1133020fTt.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1133020fTt.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1133020fTt.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1133020fTt.LIZLLL) && Intrinsics.areEqual(this.LJ, c1133020fTt.LJ) && Intrinsics.areEqual(this.LJFF, c1133020fTt.LJFF) && Intrinsics.areEqual(this.LJI, c1133020fTt.LJI) && Intrinsics.areEqual((Object) this.LJII, (Object) c1133020fTt.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1133020fTt.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1133020fTt.LJIIIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        C1133030fTu c1133030fTu = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c1133030fTu == null ? 0 : c1133030fTu.hashCode())) * 31;
        C1132930fTk c1132930fTk = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c1132930fTk == null ? 0 : c1132930fTk.hashCode())) * 31;
        C1132930fTk c1132930fTk2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c1132930fTk2 == null ? 0 : c1132930fTk2.hashCode())) * 31;
        C1126490fJM c1126490fJM = this.LJ;
        int iHashCode5 = (iHashCode4 + (c1126490fJM == null ? 0 : c1126490fJM.hashCode())) * 31;
        String str2 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Float f = this.LJII;
        int iHashCode8 = (iHashCode7 + (f == null ? 0 : f.hashCode())) * 31;
        Boolean bool = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.LJIIIZ;
        return iHashCode9 + (bool2 != null ? bool2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PendantAnimate(bizType=");
        sb.append(this.LIZ);
        sb.append(", lottieResource=");
        sb.append(this.LIZIZ);
        sb.append(", title=");
        sb.append(this.LIZJ);
        sb.append(", subTitle=");
        sb.append(this.LIZLLL);
        sb.append(", frequencyControl=");
        sb.append(this.LJ);
        sb.append(", animateKey=");
        sb.append(this.LJFF);
        sb.append(", extra=");
        sb.append(this.LJI);
        sb.append(", offset=");
        sb.append(this.LJII);
        sb.append(", hideScore=");
        sb.append(this.LJIIIIZZ);
        sb.append(", hideLottie=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LJFF;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LJI;
    }

    public final C1126490fJM LIZLLL() {
        return this.LJ;
    }

    public final Boolean LJ() {
        return this.LJIIIZ;
    }

    public final C1133030fTu LJFF() {
        return this.LIZIZ;
    }

    public final Float LJI() {
        return this.LJII;
    }

    public final C1132930fTk LJII() {
        return this.LIZLLL;
    }

    public final C1132930fTk LJIIIIZZ() {
        return this.LIZJ;
    }

    public C1133020fTt() {
        this(null, null, null, null, null, null, null, null, null, null);
    }

    public C1133020fTt(String str, C1133030fTu c1133030fTu, C1132930fTk c1132930fTk, C1132930fTk c1132930fTk2, C1126490fJM c1126490fJM, String str2, String str3, Float f, Boolean bool, Boolean bool2) {
        this.LIZ = str;
        this.LIZIZ = c1133030fTu;
        this.LIZJ = c1132930fTk;
        this.LIZLLL = c1132930fTk2;
        this.LJ = c1126490fJM;
        this.LJFF = str2;
        this.LJI = str3;
        this.LJII = f;
        this.LJIIIIZZ = bool;
        this.LJIIIZ = bool2;
    }
}
