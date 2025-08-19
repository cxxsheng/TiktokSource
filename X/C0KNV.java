package X;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KNV, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KNV {

    @SerializedName("rank_feed_new_inner_list")
    public final Integer LIZ;

    @SerializedName("same_rank_show_interval_natural_day")
    public final int LIZIZ;

    @SerializedName("rank_inner_list_load_more_count")
    public final int LIZJ;

    @SerializedName("enable_secondary_editing")
    public final int LIZLLL;

    @SerializedName("enable_music_async_load")
    public final int LJ;

    @SerializedName("poi_comment_draft_clean_frequency")
    public final int LJFF;

    @SerializedName("upload_comment_image_max_retry_count")
    public final int LJI;

    @SerializedName("remove_image_base64")
    public final int LJII;

    @SerializedName("enable_compress_optimize")
    public final int LJIIIIZZ;

    @SerializedName("enable_copy_album_image_by_content")
    public final int LJIIIZ;

    @SerializedName("enable_download_image")
    public final int LJIIJ;

    @SerializedName("enable_preload_veimage")
    public final int LJIIJJI;

    @SerializedName("collect_poi_bundle_constructor_stacktrace")
    public final int LJIIL;

    @SerializedName("transfer_img_keva")
    public final int LJIILIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0KNV)) {
            return false;
        }
        C0KNV c0knv = (C0KNV) obj;
        return Intrinsics.areEqual(this.LIZ, c0knv.LIZ) && this.LIZIZ == c0knv.LIZIZ && this.LIZJ == c0knv.LIZJ && this.LIZLLL == c0knv.LIZLLL && this.LJ == c0knv.LJ && this.LJFF == c0knv.LJFF && this.LJI == c0knv.LJI && this.LJII == c0knv.LJII && this.LJIIIIZZ == c0knv.LJIIIIZZ && this.LJIIIZ == c0knv.LJIIIZ && this.LJIIJ == c0knv.LJIIJ && this.LJIIJJI == c0knv.LJIIJJI && this.LJIIL == c0knv.LJIIL && this.LJIILIIL == c0knv.LJIILIIL;
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        return ((((((((((((((((((((((((((num == null ? 0 : num.hashCode()) * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31) + this.LJ) * 31) + this.LJFF) * 31) + this.LJI) * 31) + this.LJII) * 31) + this.LJIIIIZZ) * 31) + this.LJIIIZ) * 31) + this.LJIIJ) * 31) + this.LJIIJJI) * 31) + this.LJIIL) * 31) + this.LJIILIIL;
    }

    public final String toString() {
        return "PoiContentSettingEntity(rankFeedNewInnerList=" + this.LIZ + ", sameRankShowIntervalNaturalDay=" + this.LIZIZ + ", rankInnerListLoadMoreCount=" + this.LIZJ + ", enableSecondaryEditing=" + this.LIZLLL + ", enableMusicAsyncLoad=" + this.LJ + ", poiCommentDraftCleanFrequency=" + this.LJFF + ", uploadCommentImageMaxRetryCount=" + this.LJI + ", removeImageBase64=" + this.LJII + ", enableCompressOptimize=" + this.LJIIIIZZ + ", enableCopyAlbumImageByContent=" + this.LJIIIZ + ", enableDownloadImage=" + this.LJIIJ + ", enablePreloadVEImage=" + this.LJIIJJI + ", collectPoiBundleConstructorStacktrace=" + this.LJIIL + ", transferImgKeva=" + this.LJIILIIL + ')';
    }

    public final int LIZ() {
        return this.LJIIL;
    }

    public final int LIZIZ() {
        return this.LJIIIIZZ;
    }

    public final int LIZJ() {
        return this.LJIIIZ;
    }

    public final int LIZLLL() {
        return this.LJIIJ;
    }

    public final int LJ() {
        return this.LJ;
    }

    public final int LJFF() {
        return this.LJIIJJI;
    }

    public final int LJI() {
        return this.LIZLLL;
    }

    public final int LJII() {
        return this.LJFF;
    }

    public final Integer LJIIIIZZ() {
        return this.LIZ;
    }

    public final int LJIIIZ() {
        return this.LIZJ;
    }

    public final int LJIIJ() {
        return this.LJII;
    }

    public final int LJIIJJI() {
        return this.LIZIZ;
    }

    public final int LJIIL() {
        return this.LJIILIIL;
    }

    public final int LJIILIIL() {
        return this.LJI;
    }

    public C0KNV() {
        this(null, 1, 5, 1, 1, 30, 1, 0, 1, 1, 1, 1, 0, 1);
    }

    public C0KNV(Integer num, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13) {
        this.LIZ = num;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = i3;
        this.LJ = i4;
        this.LJFF = i5;
        this.LJI = i6;
        this.LJII = i7;
        this.LJIIIIZZ = i8;
        this.LJIIIZ = i9;
        this.LJIIJ = i10;
        this.LJIIJJI = i11;
        this.LJIIL = i12;
        this.LJIILIIL = i13;
    }
}
