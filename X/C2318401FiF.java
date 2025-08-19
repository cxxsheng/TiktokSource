package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FiF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2318401FiF {

    @SerializedName("template_id")
    public final long LIZ;

    @SerializedName(Constants.APP_ID)
    public final int LIZIZ;

    @SerializedName("region_key")
    public final String LIZJ;

    @SerializedName("type")
    public final int LIZLLL;

    @SerializedName("media_id")
    public final long LJ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LJFF;

    @SerializedName("desc")
    public final String LJI;

    @SerializedName("width")
    public final int LJII;

    @SerializedName("height")
    public final int LJIIIIZZ;

    @SerializedName("md5")
    public final String LJIIIZ;

    @SerializedName("TemplateUri")
    public final String LJIIJ;

    @SerializedName("cover")
    public final C1342910kwQ LJIIJJI;

    @SerializedName("tags")
    public final List<String> LJIIL;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final String LJIILIIL;

    @SerializedName("video_template_ext")
    public final C2318391FiE LJIILJJIL;

    @SerializedName("provider")
    public final long LJIILL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2318401FiF)) {
            return false;
        }
        C2318401FiF c2318401FiF = (C2318401FiF) obj;
        return this.LIZ == c2318401FiF.LIZ && this.LIZIZ == c2318401FiF.LIZIZ && Intrinsics.areEqual(this.LIZJ, c2318401FiF.LIZJ) && this.LIZLLL == c2318401FiF.LIZLLL && this.LJ == c2318401FiF.LJ && Intrinsics.areEqual(this.LJFF, c2318401FiF.LJFF) && Intrinsics.areEqual(this.LJI, c2318401FiF.LJI) && this.LJII == c2318401FiF.LJII && this.LJIIIIZZ == c2318401FiF.LJIIIIZZ && Intrinsics.areEqual(this.LJIIIZ, c2318401FiF.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c2318401FiF.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c2318401FiF.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c2318401FiF.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c2318401FiF.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c2318401FiF.LJIILJJIL) && this.LJIILL == c2318401FiF.LJIILL;
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((((int) (j ^ (j >>> 32))) * 31) + this.LIZIZ) * 31;
        String str = this.LIZJ;
        int iHashCode = (((i + (str == null ? 0 : str.hashCode())) * 31) + this.LIZLLL) * 31;
        long j2 = this.LJ;
        int i2 = (iHashCode + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        String str2 = this.LJFF;
        int iHashCode2 = (i2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJI;
        int iHashCode3 = (((((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.LJII) * 31) + this.LJIIIIZZ) * 31;
        String str4 = this.LJIIIZ;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJIIJ;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        C1342910kwQ c1342910kwQ = this.LJIIJJI;
        int iHashCode6 = (iHashCode5 + (c1342910kwQ == null ? 0 : c1342910kwQ.hashCode())) * 31;
        List<String> list = this.LJIIL;
        int iHashCode7 = (iHashCode6 + (list == null ? 0 : list.hashCode())) * 31;
        String str6 = this.LJIILIIL;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        C2318391FiE c2318391FiE = this.LJIILJJIL;
        int iHashCode9 = c2318391FiE != null ? c2318391FiE.hashCode() : 0;
        long j3 = this.LJIILL;
        return ((iHashCode8 + iHashCode9) * 31) + ((int) ((j3 >>> 32) ^ j3));
    }

    public final String toString() {
        return "TemplateInfo(templateId=" + this.LIZ + ", appId=" + this.LIZIZ + ", regionKey=" + this.LIZJ + ", type=" + this.LIZLLL + ", mediaId=" + this.LJ + ", title=" + this.LJFF + ", desc=" + this.LJI + ", width=" + this.LJII + ", height=" + this.LJIIIIZZ + ", md5=" + this.LJIIIZ + ", templateUri=" + this.LJIIJ + ", cover=" + this.LJIIJJI + ", tags=" + this.LJIIL + ", extra=" + this.LJIILIIL + ", videoTemplateExt=" + this.LJIILJJIL + ", provider=" + this.LJIILL + ')';
    }

    public final C1342910kwQ LIZ() {
        return this.LJIIJJI;
    }

    public final String LIZIZ() {
        return this.LJI;
    }

    public final String LIZJ() {
        return this.LJIILIIL;
    }

    public final int LIZLLL() {
        return this.LJIIIIZZ;
    }

    public final String LJ() {
        return this.LJIIIZ;
    }

    public final long LJFF() {
        return this.LJIILL;
    }

    public final List<String> LJI() {
        return this.LJIIL;
    }

    public final long LJII() {
        return this.LIZ;
    }

    public final String LJIIIIZZ() {
        return this.LJIIJ;
    }

    public final String LJIIIZ() {
        return this.LJFF;
    }

    public final C2318391FiE LJIIJ() {
        return this.LJIILJJIL;
    }

    public final int LJIIJJI() {
        return this.LJII;
    }

    public C2318401FiF() {
        this(0L, 0, "", 0, 0L, "", "", 0, 0, "", "", null, null, "", null, 0L);
    }

    public C2318401FiF(long j, int i, String str, int i2, long j2, String str2, String str3, int i3, int i4, String str4, String str5, C1342910kwQ c1342910kwQ, List<String> list, String str6, C2318391FiE c2318391FiE, long j3) {
        this.LIZ = j;
        this.LIZIZ = i;
        this.LIZJ = str;
        this.LIZLLL = i2;
        this.LJ = j2;
        this.LJFF = str2;
        this.LJI = str3;
        this.LJII = i3;
        this.LJIIIIZZ = i4;
        this.LJIIIZ = str4;
        this.LJIIJ = str5;
        this.LJIIJJI = c1342910kwQ;
        this.LJIIL = list;
        this.LJIILIIL = str6;
        this.LJIILJJIL = c2318391FiE;
        this.LJIILL = j3;
    }
}
