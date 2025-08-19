package X;

import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12Eu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19765312Eu {

    @SerializedName("tip_version_code")
    public Integer LIZ;

    @SerializedName("real_version_code")
    public Integer LIZIZ;

    @SerializedName("tip_version_name")
    public String LIZJ;

    @SerializedName("real_version_name")
    public String LIZLLL;

    @SerializedName("download_url")
    public String LJ;

    @SerializedName("whats_new")
    public String LJFF;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String LJI;

    @SerializedName("force_update")
    public Integer LJII;

    @SerializedName("already_download_tips")
    public String LJIIIIZZ;

    @SerializedName("interval_since_notify_update")
    public Integer LJIIIZ;

    @SerializedName("md5")
    public String LJIIJ;

    @SerializedName("latency")
    public Integer LJIIJJI;

    @SerializedName("diff_package_info")
    public C964300b5l LJIIL;

    @SerializedName("artifact_id")
    public Integer LJIILIIL;

    @SerializedName("distribute_id")
    public String LJIILJJIL;

    @SerializedName("package_type")
    public Integer LJIILL;

    @SerializedName("hit_strategy")
    public Integer LJIILLIIL;

    @SerializedName("hit_id")
    public Integer LJIIZILJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19765312Eu)) {
            return false;
        }
        C19765312Eu c19765312Eu = (C19765312Eu) obj;
        return Intrinsics.areEqual(this.LIZ, c19765312Eu.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19765312Eu.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19765312Eu.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19765312Eu.LIZLLL) && Intrinsics.areEqual(this.LJ, c19765312Eu.LJ) && Intrinsics.areEqual(this.LJFF, c19765312Eu.LJFF) && Intrinsics.areEqual(this.LJI, c19765312Eu.LJI) && Intrinsics.areEqual(this.LJII, c19765312Eu.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c19765312Eu.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c19765312Eu.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c19765312Eu.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c19765312Eu.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c19765312Eu.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c19765312Eu.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c19765312Eu.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, c19765312Eu.LJIILL) && Intrinsics.areEqual(this.LJIILLIIL, c19765312Eu.LJIILLIIL) && Intrinsics.areEqual(this.LJIIZILJ, c19765312Eu.LJIIZILJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num3 = this.LJII;
        int iHashCode8 = (iHashCode7 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str6 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Integer num4 = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (num4 == null ? 0 : num4.hashCode())) * 31;
        String str7 = this.LJIIJ;
        int iHashCode11 = (iHashCode10 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Integer num5 = this.LJIIJJI;
        int iHashCode12 = (iHashCode11 + (num5 == null ? 0 : num5.hashCode())) * 31;
        C964300b5l c964300b5l = this.LJIIL;
        int iHashCode13 = (iHashCode12 + (c964300b5l == null ? 0 : c964300b5l.hashCode())) * 31;
        Integer num6 = this.LJIILIIL;
        int iHashCode14 = (iHashCode13 + (num6 == null ? 0 : num6.hashCode())) * 31;
        String str8 = this.LJIILJJIL;
        int iHashCode15 = (iHashCode14 + (str8 == null ? 0 : str8.hashCode())) * 31;
        Integer num7 = this.LJIILL;
        int iHashCode16 = (iHashCode15 + (num7 == null ? 0 : num7.hashCode())) * 31;
        Integer num8 = this.LJIILLIIL;
        int iHashCode17 = (iHashCode16 + (num8 == null ? 0 : num8.hashCode())) * 31;
        Integer num9 = this.LJIIZILJ;
        return iHashCode17 + (num9 != null ? num9.hashCode() : 0);
    }

    public final String toString() {
        return "UpdateInfoData(tipVersionCode=" + this.LIZ + ", realVersionCode=" + this.LIZIZ + ", tipVersionName=" + this.LIZJ + ", realVersionName=" + this.LIZLLL + ", url=" + this.LJ + ", whatsNew=" + this.LJFF + ", title=" + this.LJI + ", forceUpdate=" + this.LJII + ", alreadyDownloadTips=" + this.LJIIIIZZ + ", intervalSinceNotifyUpdate=" + this.LJIIIZ + ", md5=" + this.LJIIJ + ", latency=" + this.LJIIJJI + ", diffPackageInfo=" + this.LJIIL + ", artifactId=" + this.LJIILIIL + ", distributeId=" + this.LJIILJJIL + ", packageType=" + this.LJIILL + ", hitStrategy=" + this.LJIILLIIL + ", hitId=" + this.LJIIZILJ + ')';
    }

    public final String LIZ() {
        return this.LJIIIIZZ;
    }

    public final Integer LIZIZ() {
        return this.LJIILIIL;
    }

    public final C964300b5l LIZJ() {
        return this.LJIIL;
    }

    public final String LIZLLL() {
        return this.LJIILJJIL;
    }

    public final Integer LJ() {
        return this.LJII;
    }

    public final Integer LJFF() {
        return this.LJIIJJI;
    }

    public final String LJI() {
        return this.LJIIJ;
    }

    public final Integer LJII() {
        return this.LJIILL;
    }

    public final Integer LJIIIIZZ() {
        return this.LIZIZ;
    }

    public final String LJIIIZ() {
        return this.LIZLLL;
    }

    public final Integer LJIIJ() {
        return this.LIZ;
    }

    public final String LJIIJJI() {
        return this.LIZJ;
    }

    public final String LJIIL() {
        return this.LJI;
    }

    public final String LJIILIIL() {
        return this.LJ;
    }

    public final String LJIILJJIL() {
        return this.LJFF;
    }

    public final void LJIILLIIL() {
        this.LJIIIIZZ = "观看体验优化，快来更新试试吧";
    }

    public final void LJIIZILJ() {
        this.LJI = "检测到更新";
    }

    public final void LJIJ() {
        this.LJFF = "观看体验优化，快来更新试试吧";
    }

    public final boolean LJIILL() {
        int iIntValue;
        Integer num = this.LIZIZ;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        if (iIntValue <= AppContextManager.INSTANCE.getUpdateVersionCode()) {
            return false;
        }
        return true;
    }

    public C19765312Eu(Integer num, Integer num2, String str, String str2, String str3, String str4, String str5, Integer num3, String str6, Integer num4, String str7, Integer num5, C964300b5l c964300b5l, Integer num6, String str8, Integer num7, Integer num8, Integer num9) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = str3;
        this.LJFF = str4;
        this.LJI = str5;
        this.LJII = num3;
        this.LJIIIIZZ = str6;
        this.LJIIIZ = num4;
        this.LJIIJ = str7;
        this.LJIIJJI = num5;
        this.LJIIL = c964300b5l;
        this.LJIILIIL = num6;
        this.LJIILJJIL = str8;
        this.LJIILL = num7;
        this.LJIILLIIL = num8;
        this.LJIIZILJ = num9;
    }
}
