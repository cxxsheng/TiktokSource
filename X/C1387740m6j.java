package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.memories.settings.PastMemoryThemeVideoConfig;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0m6j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1387740m6j {

    @SerializedName("upload_asset_size")
    public final int LIZ;

    @SerializedName("title_text_y")
    public final float LIZIZ;

    @SerializedName("title_text_size")
    public final float LIZJ;

    @SerializedName("title_text_end_time")
    public final int LIZLLL;

    @SerializedName("sub_title_text_y")
    public final float LJ;

    @SerializedName("sub_title_text_size")
    public final float LJFF;

    @SerializedName("sub_title_text_end_time")
    public final int LJI;

    @SerializedName("end_anim_scale")
    public final float LJII;

    @SerializedName("scale_anim_duration")
    public final long LJIIIIZZ;

    @SerializedName("clip_end_time")
    public final int LJIIIZ;

    @SerializedName("similarity_threshold")
    public final float LJIIJ;

    @SerializedName("video_min_duration")
    public final long LJIIJJI;

    @SerializedName("video_max_duration")
    public final long LJIIL;

    @SerializedName("clean_video_interval")
    public final long LJIILIIL;

    @SerializedName("pre_compile_count")
    public final int LJIILJJIL;

    @SerializedName("upload_time_limit")
    public final long LJIILL;

    @SerializedName("music_time_out")
    public final long LJIILLIIL;

    @SerializedName("chunk_size")
    public final int LJIIZILJ;

    @SerializedName("backup_music")
    public final List<String> LJIJ;

    public C1387740m6j() {
        this(0, 0.0f, 0.0f, 0, 0.0f, 0.0f, 0, 0.0f, 0L, 0, 0.0f, 0L, 0L, 0L, 0, 0L, 0L, 0, null, 524287, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1387740m6j)) {
            return false;
        }
        C1387740m6j c1387740m6j = (C1387740m6j) obj;
        return this.LIZ == c1387740m6j.LIZ && Float.compare(this.LIZIZ, c1387740m6j.LIZIZ) == 0 && Float.compare(this.LIZJ, c1387740m6j.LIZJ) == 0 && this.LIZLLL == c1387740m6j.LIZLLL && Float.compare(this.LJ, c1387740m6j.LJ) == 0 && Float.compare(this.LJFF, c1387740m6j.LJFF) == 0 && this.LJI == c1387740m6j.LJI && Float.compare(this.LJII, c1387740m6j.LJII) == 0 && this.LJIIIIZZ == c1387740m6j.LJIIIIZZ && this.LJIIIZ == c1387740m6j.LJIIIZ && Float.compare(this.LJIIJ, c1387740m6j.LJIIJ) == 0 && this.LJIIJJI == c1387740m6j.LJIIJJI && this.LJIIL == c1387740m6j.LJIIL && this.LJIILIIL == c1387740m6j.LJIILIIL && this.LJIILJJIL == c1387740m6j.LJIILJJIL && this.LJIILL == c1387740m6j.LJIILL && this.LJIILLIIL == c1387740m6j.LJIILLIIL && this.LJIIZILJ == c1387740m6j.LJIIZILJ && Intrinsics.areEqual(this.LJIJ, c1387740m6j.LJIJ);
    }

    public final int hashCode() {
        int iFloatToIntBits = ((((((((((((((this.LIZ * 31) + Float.floatToIntBits(this.LIZIZ)) * 31) + Float.floatToIntBits(this.LIZJ)) * 31) + this.LIZLLL) * 31) + Float.floatToIntBits(this.LJ)) * 31) + Float.floatToIntBits(this.LJFF)) * 31) + this.LJI) * 31) + Float.floatToIntBits(this.LJII)) * 31;
        long j = this.LJIIIIZZ;
        int iFloatToIntBits2 = (((((iFloatToIntBits + ((int) (j ^ (j >>> 32)))) * 31) + this.LJIIIZ) * 31) + Float.floatToIntBits(this.LJIIJ)) * 31;
        long j2 = this.LJIIJJI;
        int i = (iFloatToIntBits2 + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.LJIIL;
        int i2 = (i + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        long j4 = this.LJIILIIL;
        int i3 = (((i2 + ((int) (j4 ^ (j4 >>> 32)))) * 31) + this.LJIILJJIL) * 31;
        long j5 = this.LJIILL;
        int i4 = (i3 + ((int) (j5 ^ (j5 >>> 32)))) * 31;
        long j6 = this.LJIILLIIL;
        int i5 = (((i4 + ((int) (j6 ^ (j6 >>> 32)))) * 31) + this.LJIIZILJ) * 31;
        List<String> list = this.LJIJ;
        return i5 + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        return "PastMemoryThemeVideoConfigModel(uploadAssetSize=" + this.LIZ + ", titleTextY=" + this.LIZIZ + ", titleTextSize=" + this.LIZJ + ", titleTextEndTime=" + this.LIZLLL + ", subTitleTextY=" + this.LJ + ", subTitleTextSize=" + this.LJFF + ", subTitleTextEndTime=" + this.LJI + ", endAnimScale=" + this.LJII + ", animDuration=" + this.LJIIIIZZ + ", clipEndTime=" + this.LJIIIZ + ", similarityThreshold=" + this.LJIIJ + ", videoMinDuration=" + this.LJIIJJI + ", videoMaxDuration=" + this.LJIIL + ", cleanCacheInterval=" + this.LJIILIIL + ", preCompileCount=" + this.LJIILJJIL + ", uploadTimeLimit=" + this.LJIILL + ", musicTimeOut=" + this.LJIILLIIL + ", chunkSize=" + this.LJIIZILJ + ", musicIDS=" + this.LJIJ + ')';
    }

    public final long LIZ() {
        return this.LJIIIIZZ;
    }

    public final int LIZIZ() {
        return this.LJIIZILJ;
    }

    public final long LIZJ() {
        return this.LJIILIIL;
    }

    public final int LIZLLL() {
        return this.LJIIIZ;
    }

    public final float LJ() {
        return this.LJII;
    }

    public final List<String> LJFF() {
        return this.LJIJ;
    }

    public final long LJI() {
        return this.LJIILLIIL;
    }

    public final int LJII() {
        return this.LJIILJJIL;
    }

    public final float LJIIIIZZ() {
        return this.LJIIJ;
    }

    public final int LJIIIZ() {
        return this.LJI;
    }

    public final float LJIIJ() {
        return this.LJFF;
    }

    public final float LJIIJJI() {
        return this.LJ;
    }

    public final int LJIIL() {
        return this.LIZLLL;
    }

    public final float LJIILIIL() {
        return this.LIZJ;
    }

    public final float LJIILJJIL() {
        return this.LIZIZ;
    }

    public final int LJIILL() {
        return this.LIZ;
    }

    public final long LJIILLIIL() {
        return this.LJIILL;
    }

    public final long LJIIZILJ() {
        return this.LJIIL;
    }

    public final long LJIJ() {
        return this.LJIIJJI;
    }

    public C1387740m6j(int i, float f, float f2, int i2, float f3, float f4, int i3, float f5, long j, int i4, float f6, long j2, long j3, long j4, int i5, long j5, long j6, int i6, List<String> list) {
        this.LIZ = i;
        this.LIZIZ = f;
        this.LIZJ = f2;
        this.LIZLLL = i2;
        this.LJ = f3;
        this.LJFF = f4;
        this.LJI = i3;
        this.LJII = f5;
        this.LJIIIIZZ = j;
        this.LJIIIZ = i4;
        this.LJIIJ = f6;
        this.LJIIJJI = j2;
        this.LJIIL = j3;
        this.LJIILIIL = j4;
        this.LJIILJJIL = i5;
        this.LJIILL = j5;
        this.LJIILLIIL = j6;
        this.LJIIZILJ = i6;
        this.LJIJ = list;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C1387740m6j(int i, float f, float f2, int i2, float f3, float f4, int i3, float f5, long j, int i4, float f6, long j2, long j3, long j4, int i5, long j5, long j6, int i6, List list, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        long j7 = j6;
        long j8 = j5;
        int i8 = i5;
        long j9 = j4;
        long j10 = j;
        long j11 = j3;
        int i9 = i4;
        float f7 = f5;
        float f8 = f4;
        float f9 = f3;
        int i10 = i2;
        float f10 = f2;
        List list2 = list;
        float f11 = f;
        float f12 = f6;
        int i11 = i6;
        int i12 = (i7 & 1) != 0 ? 300 : i;
        f11 = (i7 & 2) != 0 ? 0.7f : f11;
        f10 = (i7 & 4) != 0 ? 30.0f : f10;
        int i13 = i7 & 8;
        int i14 = Constants.ASSEMBLE_PUSH_RETRY_INTERVAL;
        i10 = i13 != 0 ? Constants.ASSEMBLE_PUSH_RETRY_INTERVAL : i10;
        f9 = (i7 & 16) != 0 ? 0.75f : f9;
        f8 = (i7 & 32) != 0 ? 18.0f : f8;
        i14 = (i7 & 64) == 0 ? i3 : i14;
        f7 = (i7 & 128) != 0 ? 1.1f : f7;
        int i15 = i7 & 256;
        long j12 = PageSessionHandleDelay.DEFAULT;
        j10 = i15 != 0 ? PageSessionHandleDelay.DEFAULT : j10;
        i9 = (i7 & 512) != 0 ? 3000 : i9;
        f12 = (i7 & 1024) != 0 ? 0.86f : f12;
        j12 = (i7 & 2048) == 0 ? j2 : j12;
        j11 = (i7 & 4096) != 0 ? Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL : j11;
        j9 = (i7 & 8192) != 0 ? 43200000L : j9;
        i8 = (i7 & 16384) != 0 ? 2 : i8;
        j8 = (32768 & i7) != 0 ? 86400000L : j8;
        j7 = (65536 & i7) != 0 ? 8L : j7;
        i11 = (131072 & i7) != 0 ? 60 : i11;
        if ((i7 & 262144) != 0) {
            C1387740m6j c1387740m6j = PastMemoryThemeVideoConfig.LIZ;
            list2 = PastMemoryThemeVideoConfig.LIZJ;
        }
        this(i12, f11, f10, i10, f9, f8, i14, f7, j10, i9, f12, j12, j11, j9, i8, j8, j7, i11, list2);
    }
}
