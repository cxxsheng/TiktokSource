package X;

import com.ss.ugc.aweme.creative.PublishStageSettingParams;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TRD, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TRD {
    public final String LIZ;
    public final List<String> LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final Long LJ;
    public final boolean LJFF;
    public final String LJI;
    public final PublishStageSettingParams LJII;
    public final Boolean LJIIIIZZ;
    public final String LJIIIZ;
    public final Integer LJIIJ;
    public final String LJIIJJI;
    public final String LJIIL;
    public final Long LJIILIIL;
    public final Float LJIILJJIL;
    public final Float LJIILL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0TRD)) {
            return false;
        }
        C0TRD c0trd = (C0TRD) obj;
        return Intrinsics.areEqual(this.LIZ, c0trd.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0trd.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0trd.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0trd.LIZLLL) && Intrinsics.areEqual(this.LJ, c0trd.LJ) && this.LJFF == c0trd.LJFF && Intrinsics.areEqual(this.LJI, c0trd.LJI) && Intrinsics.areEqual(this.LJII, c0trd.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c0trd.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c0trd.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c0trd.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c0trd.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c0trd.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c0trd.LJIILIIL) && Intrinsics.areEqual((Object) this.LJIILJJIL, (Object) c0trd.LJIILJJIL) && Intrinsics.areEqual((Object) this.LJIILL, (Object) c0trd.LJIILL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Long l = this.LJ;
        int iHashCode4 = (((((iHashCode3 + (l == null ? 0 : l.hashCode())) * 31) + (this.LJFF ? 1231 : 1237)) * 31) + this.LJI.hashCode()) * 31;
        PublishStageSettingParams publishStageSettingParams = this.LJII;
        int iHashCode5 = (iHashCode4 + (publishStageSettingParams == null ? 0 : publishStageSettingParams.hashCode())) * 31;
        Boolean bool = this.LJIIIIZZ;
        int iHashCode6 = (iHashCode5 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str4 = this.LJIIIZ;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num = this.LJIIJ;
        int iHashCode8 = (iHashCode7 + (num == null ? 0 : num.hashCode())) * 31;
        String str5 = this.LJIIJJI;
        int iHashCode9 = (iHashCode8 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJIIL;
        int iHashCode10 = (iHashCode9 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Long l2 = this.LJIILIIL;
        int iHashCode11 = (iHashCode10 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Float f = this.LJIILJJIL;
        int iHashCode12 = (iHashCode11 + (f == null ? 0 : f.hashCode())) * 31;
        Float f2 = this.LJIILL;
        return iHashCode12 + (f2 != null ? f2.hashCode() : 0);
    }

    public final String toString() {
        return "VideoQualityCompileKeyParams(materialType=" + this.LIZ + ", materialIdList=" + this.LIZIZ + ", resolution=" + this.LIZJ + ", bitrate=" + this.LIZLLL + ", fileSize=" + this.LJ + ", isReencode=" + this.LJFF + ", packUuid=" + this.LJI + ", publishSetting=" + this.LJII + ", isHDR=" + this.LJIIIIZZ + ", colorSpace=" + this.LJIIIZ + ", bitDepth=" + this.LJIIJ + ", fps=" + this.LJIIJJI + ", codecType=" + this.LJIIL + ", duration=" + this.LJIILIIL + ", vqScore=" + this.LJIILJJIL + ", sourceVqScore=" + this.LJIILL + ')';
    }

    public final String LIZ() {
        return this.LIZLLL;
    }

    public final Long LIZIZ() {
        return this.LJ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final String LIZLLL() {
        return this.LIZJ;
    }

    public final boolean LJ() {
        return this.LJFF;
    }

    public C0TRD(String str, List<String> materialIdList, String str2, String str3, Long l, boolean z, String packUuid, PublishStageSettingParams publishStageSettingParams, Boolean bool, String str4, Integer num, String str5, String str6, Long l2, Float f, Float f2) {
        Intrinsics.checkNotNullParameter(materialIdList, "materialIdList");
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
        this.LIZ = str;
        this.LIZIZ = materialIdList;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = l;
        this.LJFF = z;
        this.LJI = packUuid;
        this.LJII = publishStageSettingParams;
        this.LJIIIIZZ = bool;
        this.LJIIIZ = str4;
        this.LJIIJ = num;
        this.LJIIJJI = str5;
        this.LJIIL = str6;
        this.LJIILIIL = l2;
        this.LJIILJJIL = f;
        this.LJIILL = f2;
    }
}
