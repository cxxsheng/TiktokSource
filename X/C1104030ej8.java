package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ej8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1104030ej8 {

    @SerializedName("text_color")
    public final String LIZ;

    @SerializedName("icon_url")
    public final String LIZIZ;

    @SerializedName("campaign_incomplete_popup")
    public String LIZJ;

    @SerializedName("campaign_incomplete_subtitle")
    public String LIZLLL;

    @SerializedName("capsule_conf")
    public C963080b3n LJ;

    @SerializedName("running")
    public final C1108180epp LJFF;

    @SerializedName("finish")
    public final C1108170epo LJI;

    @SerializedName("end")
    public final C412610Fzs LJII;

    @SerializedName("task_key")
    public String LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1104030ej8)) {
            return false;
        }
        C1104030ej8 c1104030ej8 = (C1104030ej8) obj;
        return Intrinsics.areEqual(this.LIZ, c1104030ej8.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1104030ej8.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1104030ej8.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1104030ej8.LIZLLL) && Intrinsics.areEqual(this.LJ, c1104030ej8.LJ) && Intrinsics.areEqual(this.LJFF, c1104030ej8.LJFF) && Intrinsics.areEqual(this.LJI, c1104030ej8.LJI) && Intrinsics.areEqual(this.LJII, c1104030ej8.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1104030ej8.LJIIIIZZ);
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
        C963080b3n c963080b3n = this.LJ;
        int iHashCode5 = (iHashCode4 + (c963080b3n == null ? 0 : c963080b3n.hashCode())) * 31;
        C1108180epp c1108180epp = this.LJFF;
        int iHashCode6 = (iHashCode5 + (c1108180epp == null ? 0 : c1108180epp.hashCode())) * 31;
        C1108170epo c1108170epo = this.LJI;
        int iHashCode7 = (iHashCode6 + (c1108170epo == null ? 0 : c1108170epo.hashCode())) * 31;
        C412610Fzs c412610Fzs = this.LJII;
        int iHashCode8 = (iHashCode7 + (c412610Fzs == null ? 0 : c412610Fzs.hashCode())) * 31;
        String str5 = this.LJIIIIZZ;
        return iHashCode8 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CountDownTimerFloatViewModel(textColor=");
        sb.append(this.LIZ);
        sb.append(", iconUrl=");
        sb.append(this.LIZIZ);
        sb.append(", incompletePopup=");
        sb.append(this.LIZJ);
        sb.append(", incompleteSubtitle=");
        sb.append(this.LIZLLL);
        sb.append(", capsuleConf=");
        sb.append(this.LJ);
        sb.append(", runningFloatViewParams=");
        sb.append(this.LJFF);
        sb.append(", finishFloatViewParams=");
        sb.append(this.LJI);
        sb.append(", endParams=");
        sb.append(this.LJII);
        sb.append(", taskKey=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C963080b3n LIZ() {
        return this.LJ;
    }

    public final C412610Fzs LIZIZ() {
        return this.LJII;
    }

    public final C1108170epo LIZJ() {
        return this.LJI;
    }

    public final String LIZLLL() {
        return this.LIZJ;
    }

    public final String LJ() {
        return this.LIZLLL;
    }

    public final C1108180epp LJFF() {
        return this.LJFF;
    }

    public final String LJI() {
        return this.LJIIIIZZ;
    }

    public final String LJII() {
        return this.LIZ;
    }

    public C1104030ej8() {
        this(null, null, null, null, null, null, null, null, null);
    }

    public final void LJIIIIZZ(String str) {
        this.LIZJ = str;
    }

    public final void LJIIIZ(String str) {
        this.LIZLLL = str;
    }

    public final void LJIIJ(String str) {
        this.LJIIIIZZ = str;
    }

    public C1104030ej8(String str, String str2, String str3, String str4, C963080b3n c963080b3n, C1108180epp c1108180epp, C1108170epo c1108170epo, C412610Fzs c412610Fzs, String str5) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = c963080b3n;
        this.LJFF = c1108180epp;
        this.LJI = c1108170epo;
        this.LJII = c412610Fzs;
        this.LJIIIIZZ = str5;
    }
}
