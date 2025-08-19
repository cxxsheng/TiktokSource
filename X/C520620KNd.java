package X;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KNd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C520620KNd {

    @SerializedName("enable_remove_compress_image")
    public final int LIZ;

    @SerializedName("disable_report_alog")
    public final int LIZIZ;

    @SerializedName("disable_copy_materials_to_cache")
    public final int LIZJ;

    @SerializedName("disable_delete_materials_cache")
    public final int LIZLLL;

    @SerializedName("video_compress_params")
    public final C520630KNe LJ;

    @SerializedName("progress_params")
    public final C033Z LJFF;

    @SerializedName("video_upload_opt_config")
    public final C0KOP LJI;

    @SerializedName("upload_token_prefetch_config")
    public final C520640KNf LJII;

    @SerializedName("camera_process_opt")
    public final C428260Gk1 LJIIIIZZ;

    @SerializedName("disable_use_file_path")
    public final int LJIIIZ;

    @SerializedName("disable_creation_heic2jpeg")
    public final int LJIIJ;

    @SerializedName("disable_dynamic_to_image")
    public final int LJIIJJI;

    @SerializedName("disable_name_with_uuid")
    public final int LJIIL;

    @SerializedName("disable_copy_by_uri")
    public final int LJIILIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C520620KNd)) {
            return false;
        }
        C520620KNd c520620KNd = (C520620KNd) obj;
        return this.LIZ == c520620KNd.LIZ && this.LIZIZ == c520620KNd.LIZIZ && this.LIZJ == c520620KNd.LIZJ && this.LIZLLL == c520620KNd.LIZLLL && Intrinsics.areEqual(this.LJ, c520620KNd.LJ) && Intrinsics.areEqual(this.LJFF, c520620KNd.LJFF) && Intrinsics.areEqual(this.LJI, c520620KNd.LJI) && Intrinsics.areEqual(this.LJII, c520620KNd.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c520620KNd.LJIIIIZZ) && this.LJIIIZ == c520620KNd.LJIIIZ && this.LJIIJ == c520620KNd.LJIIJ && this.LJIIJJI == c520620KNd.LJIIJJI && this.LJIIL == c520620KNd.LJIIL && this.LJIILIIL == c520620KNd.LJIILIIL;
    }

    public final int hashCode() {
        int i = ((((((this.LIZ * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31;
        C520630KNe c520630KNe = this.LJ;
        int iHashCode = (i + (c520630KNe == null ? 0 : c520630KNe.hashCode())) * 31;
        C033Z c033z = this.LJFF;
        int iHashCode2 = (iHashCode + (c033z == null ? 0 : c033z.hashCode())) * 31;
        C0KOP c0kop = this.LJI;
        int iHashCode3 = (iHashCode2 + (c0kop == null ? 0 : c0kop.hashCode())) * 31;
        C520640KNf c520640KNf = this.LJII;
        int iHashCode4 = (iHashCode3 + (c520640KNf == null ? 0 : c520640KNf.hashCode())) * 31;
        C428260Gk1 c428260Gk1 = this.LJIIIIZZ;
        return ((((((((((iHashCode4 + (c428260Gk1 != null ? c428260Gk1.hashCode() : 0)) * 31) + this.LJIIIZ) * 31) + this.LJIIJ) * 31) + this.LJIIJJI) * 31) + this.LJIIL) * 31) + this.LJIILIIL;
    }

    public final String toString() {
        return "PoiCommentSettingsEntity(enableRemoveCompressImage=" + this.LIZ + ", disableReportALog=" + this.LIZIZ + ", disableCopyMaterialsToCache=" + this.LIZJ + ", disableDeleteMaterialsCache=" + this.LIZLLL + ", videoCompressParams=" + this.LJ + ", progressParams=" + this.LJFF + ", videoUploadOptConfig=" + this.LJI + ", tokenPrefetchConfig=" + this.LJII + ", cameraProcessOpt=" + this.LJIIIIZZ + ", disableUseFilePath=" + this.LJIIIZ + ", disableCreationHeic2Jpeg=" + this.LJIIJ + ", disableDynamicToImage=" + this.LJIIJJI + ", disableNameWithUUID=" + this.LJIIL + ", disableCopyByUri=" + this.LJIILIIL + ')';
    }

    public final C428260Gk1 LIZ() {
        return this.LJIIIIZZ;
    }

    public final int LIZIZ() {
        return this.LJIILIIL;
    }

    public final int LIZJ() {
        return this.LIZJ;
    }

    public final int LIZLLL() {
        return this.LJIIJ;
    }

    public final int LJ() {
        return this.LIZLLL;
    }

    public final int LJFF() {
        return this.LJIIJJI;
    }

    public final int LJI() {
        return this.LJIIL;
    }

    public final int LJII() {
        return this.LIZIZ;
    }

    public final int LJIIIIZZ() {
        return this.LJIIIZ;
    }

    public final int LJIIIZ() {
        return this.LIZ;
    }

    public final C033Z LJIIJ() {
        return this.LJFF;
    }

    public final C520640KNf LJIIJJI() {
        return this.LJII;
    }

    public final C520630KNe LJIIL() {
        return this.LJ;
    }

    public final C0KOP LJIILIIL() {
        return this.LJI;
    }

    public C520620KNd() {
        this(0, 0, 0, 0, null, null, null, null, null, 0, 0, 0, 0, 0);
    }

    public C520620KNd(int i, int i2, int i3, int i4, C520630KNe c520630KNe, C033Z c033z, C0KOP c0kop, C520640KNf c520640KNf, C428260Gk1 c428260Gk1, int i5, int i6, int i7, int i8, int i9) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = c520630KNe;
        this.LJFF = c033z;
        this.LJI = c0kop;
        this.LJII = c520640KNf;
        this.LJIIIIZZ = c428260Gk1;
        this.LJIIIZ = i5;
        this.LJIIJ = i6;
        this.LJIIJJI = i7;
        this.LJIIL = i8;
        this.LJIILIIL = i9;
    }
}
