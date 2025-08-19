package X;

import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.aweme.shortvideo.cut.model.VideoSegment;
import com.ss.android.vesdk.VEVideoEncodeSettings;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1ANJ, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1ANJ {
    public final List<VideoSegment> LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final boolean LJI;
    public final VEVideoEncodeSettings.ENCODE_STANDARD LJII;
    public final VEVideoEncodeSettings.ENCODE_PROFILE LJIIIIZZ;
    public final VEVideoEncodeSettings.ENCODE_BITRATE_MODE LJIIIZ;
    public final int LJIIJ;
    public final int LJIIJJI;
    public final int LJIIL;
    public final boolean LJIILIIL;
    public final String LJIILJJIL;

    public C1ANJ() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1ANJ)) {
            return false;
        }
        C1ANJ c1anj = (C1ANJ) obj;
        return Intrinsics.areEqual(this.LIZ, c1anj.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1anj.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1anj.LIZJ) && this.LIZLLL == c1anj.LIZLLL && this.LJ == c1anj.LJ && this.LJFF == c1anj.LJFF && this.LJI == c1anj.LJI && this.LJII == c1anj.LJII && this.LJIIIIZZ == c1anj.LJIIIIZZ && this.LJIIIZ == c1anj.LJIIIZ && this.LJIIJ == c1anj.LJIIJ && this.LJIIJJI == c1anj.LJIIJJI && this.LJIIL == c1anj.LJIIL && this.LJIILIIL == c1anj.LJIILIIL && Intrinsics.areEqual(this.LJIILJJIL, c1anj.LJIILJJIL);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        String str = this.LIZJ;
        return ((((((((((((((((((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.LIZLLL) * 31) + this.LJ) * 31) + this.LJFF) * 31) + (this.LJI ? 1231 : 1237)) * 31) + this.LJII.hashCode()) * 31) + this.LJIIIIZZ.hashCode()) * 31) + this.LJIIIZ.hashCode()) * 31) + this.LJIIJ) * 31) + this.LJIIJJI) * 31) + this.LJIIL) * 31) + (this.LJIILIIL ? 1231 : 1237)) * 31) + this.LJIILJJIL.hashCode();
    }

    public final String toString() {
        return "CutVideoCompileSettings(segments=" + this.LIZ + ", videoOutputPath=" + this.LIZIZ + ", audioOutputPath=" + this.LIZJ + ", videoWidth=" + this.LIZLLL + ", videoHeight=" + this.LJ + ", fps=" + this.LJFF + ", isHWEncode=" + this.LJI + ", encodeStandard=" + this.LJII + ", encodeProfile=" + this.LJIIIIZZ + ", videoEncodeBitrateMode=" + this.LJIIIZ + ", videoBitrate=" + this.LJIIJ + ", resizeMode=" + this.LJIIJJI + ", rotate=" + this.LJIIL + ", enableReEncodeOpt=" + this.LJIILIIL + ", externalSettings=" + this.LJIILJJIL + ')';
    }

    public C1ANJ(List segments, String videoOutputPath, String str, int i, int i2, int i3, boolean z, VEVideoEncodeSettings.ENCODE_STANDARD encode_standard, int i4, String str2, int i5) {
        VEVideoEncodeSettings.ENCODE_PROFILE encodeProfile;
        int i6;
        int i7 = i2;
        int i8 = i3;
        boolean z2 = z;
        VEVideoEncodeSettings.ENCODE_STANDARD encodeStandard = encode_standard;
        int i9 = i4;
        String externalSettings = str2;
        int i10 = (i5 & 8) != 0 ? OpenOptimizeTakePhotoMaxW.OPTION_W : i;
        i7 = (i5 & 16) != 0 ? OpenOptimizeTakePhotoMaxH.OPTION_H : i7;
        i8 = (i5 & 32) != 0 ? 30 : i8;
        z2 = (i5 & 64) != 0 ? false : z2;
        encodeStandard = (i5 & 128) != 0 ? VEVideoEncodeSettings.ENCODE_STANDARD.ENCODE_STANDARD_H264 : encodeStandard;
        if ((i5 & 256) != 0) {
            encodeProfile = VEVideoEncodeSettings.ENCODE_PROFILE.ENCODE_PROFILE_BASELINE;
        } else {
            encodeProfile = null;
        }
        VEVideoEncodeSettings.ENCODE_BITRATE_MODE videoEncodeBitrateMode = (i5 & 512) != 0 ? VEVideoEncodeSettings.ENCODE_BITRATE_MODE.ENCODE_BITRATE_CRF : null;
        if ((i5 & 1024) != 0) {
            i6 = 19;
        } else {
            i6 = 0;
        }
        i9 = (i5 & 2048) != 0 ? 1 : i9;
        externalSettings = (i5 & 16384) != 0 ? "" : externalSettings;
        Intrinsics.checkNotNullParameter(segments, "segments");
        Intrinsics.checkNotNullParameter(videoOutputPath, "videoOutputPath");
        Intrinsics.checkNotNullParameter(encodeStandard, "encodeStandard");
        Intrinsics.checkNotNullParameter(encodeProfile, "encodeProfile");
        Intrinsics.checkNotNullParameter(videoEncodeBitrateMode, "videoEncodeBitrateMode");
        Intrinsics.checkNotNullParameter(externalSettings, "externalSettings");
        this.LIZ = segments;
        this.LIZIZ = videoOutputPath;
        this.LIZJ = str;
        this.LIZLLL = i10;
        this.LJ = i7;
        this.LJFF = i8;
        this.LJI = z2;
        this.LJII = encodeStandard;
        this.LJIIIIZZ = encodeProfile;
        this.LJIIIZ = videoEncodeBitrateMode;
        this.LJIIJ = i6;
        this.LJIIJJI = i9;
        this.LJIIL = 0;
        this.LJIILIIL = false;
        this.LJIILJJIL = externalSettings;
    }
}
