package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rdr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C704720Rdr {

    @SerializedName("camera_resolution_size")
    public final String LIZ;

    @SerializedName("camera_render_size")
    public final String LIZIZ;

    @SerializedName("record_output_size")
    public final String LIZJ;

    @SerializedName("is_take_photo_mode")
    public final boolean LIZLLL;

    @SerializedName("photo_bitmap_width")
    public final int LJ;

    @SerializedName("take_photo_max_width")
    public final int LJFF;

    @SerializedName("camera_mode_type")
    public final int LJI;

    @SerializedName("init_camera_facing")
    public final Integer LJII;

    @SerializedName("camera_fps_min")
    public final Integer LJIIIIZZ;

    @SerializedName("camera_fps_max")
    public final Integer LJIIIZ;

    @SerializedName("record_encode_bitrate")
    public final Float LJIIJ;

    @SerializedName("record_soft_encode_qp")
    public final Integer LJIIJJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C704720Rdr)) {
            return false;
        }
        C704720Rdr c704720Rdr = (C704720Rdr) obj;
        return Intrinsics.areEqual(this.LIZ, c704720Rdr.LIZ) && Intrinsics.areEqual(this.LIZIZ, c704720Rdr.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c704720Rdr.LIZJ) && this.LIZLLL == c704720Rdr.LIZLLL && this.LJ == c704720Rdr.LJ && this.LJFF == c704720Rdr.LJFF && this.LJI == c704720Rdr.LJI && Intrinsics.areEqual(this.LJII, c704720Rdr.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c704720Rdr.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c704720Rdr.LJIIIZ) && Intrinsics.areEqual((Object) this.LJIIJ, (Object) c704720Rdr.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c704720Rdr.LJIIJJI);
    }

    public final int hashCode() {
        int iHashCode = ((((((((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + this.LJ) * 31) + this.LJFF) * 31) + this.LJI) * 31;
        Integer num = this.LJII;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LJIIIIZZ;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LJIIIZ;
        int iHashCode4 = (iHashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Float f = this.LJIIJ;
        int iHashCode5 = (iHashCode4 + (f == null ? 0 : f.hashCode())) * 31;
        Integer num4 = this.LJIIJJI;
        return iHashCode5 + (num4 != null ? num4.hashCode() : 0);
    }

    public final String toString() {
        return "BTCSessionContext(cameraResolutionSize=" + this.LIZ + ", cameraRenderSize=" + this.LIZIZ + ", recordOutputSize=" + this.LIZJ + ", isTakePhotoMode=" + this.LIZLLL + ", photoBitmapWidth=" + this.LJ + ", takePhotoMaxWidth=" + this.LJFF + ", cameraModeType=" + this.LJI + ", initCameraFacing=" + this.LJII + ", cameraFpsMin=" + this.LJIIIIZZ + ", cameraFpsMax=" + this.LJIIIZ + ", recordEncodeBitrate=" + this.LJIIJ + ", recordSoftEncodeQP=" + this.LJIIJJI + ')';
    }

    public final Integer LIZ() {
        return this.LJIIIZ;
    }

    public final Integer LIZIZ() {
        return this.LJIIIIZZ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public final Integer LJ() {
        return this.LJII;
    }

    public final Float LJFF() {
        return this.LJIIJ;
    }

    public final String LJI() {
        return this.LIZJ;
    }

    public final Integer LJII() {
        return this.LJIIJJI;
    }

    public C704720Rdr() {
        this("720x1280", "720x1280", "720x1280", false, OpenOptimizeTakePhotoMaxW.OPTION_W, 2500, 0, null, null, null, null, null);
    }

    public C704720Rdr(String cameraResolutionSize, String cameraRenderSize, String recordOutputSize, boolean z, int i, int i2, int i3, Integer num, Integer num2, Integer num3, Float f, Integer num4) {
        Intrinsics.checkNotNullParameter(cameraResolutionSize, "cameraResolutionSize");
        Intrinsics.checkNotNullParameter(cameraRenderSize, "cameraRenderSize");
        Intrinsics.checkNotNullParameter(recordOutputSize, "recordOutputSize");
        this.LIZ = cameraResolutionSize;
        this.LIZIZ = cameraRenderSize;
        this.LIZJ = recordOutputSize;
        this.LIZLLL = z;
        this.LJ = i;
        this.LJFF = i2;
        this.LJI = i3;
        this.LJII = num;
        this.LJIIIIZZ = num2;
        this.LJIIIZ = num3;
        this.LJIIJ = f;
        this.LJIIJJI = num4;
    }
}
