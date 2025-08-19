package X;

import com.bytedance.android.live.api.IImageModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0agg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C948750agg {

    @SerializedName("type")
    public final Long LIZ;

    @SerializedName("cover")
    public final IImageModel LIZIZ;

    @SerializedName("fragment_id")
    public final Long LIZJ;

    @SerializedName("item_id")
    public final Long LIZLLL;

    @SerializedName("status")
    public final Long LJ;

    @SerializedName("play_number")
    public final Long LJFF;

    @SerializedName("duration")
    public final Long LJI;

    @SerializedName("paid_live_type")
    public final Integer LJII;

    @SerializedName("fragment_id_str")
    public final String LJIIIIZZ;

    @SerializedName("item_id_str")
    public final String LJIIIZ;

    @SerializedName("vs_episode_id_str")
    public final String LJIIJ;

    @SerializedName("digg_count")
    public final Long LJIIJJI;

    public final IImageModel LIZ() {
        return this.LIZIZ;
    }

    public final Long LIZIZ() {
        return this.LJIIJJI;
    }

    public final Long LIZJ() {
        return this.LJI;
    }

    public final String LIZLLL() {
        return this.LJIIIIZZ;
    }

    public final String LJ() {
        return this.LJIIIZ;
    }

    public final Integer LJFF() {
        return this.LJII;
    }

    public final Long LJI() {
        return this.LJFF;
    }

    public final Long LJII() {
        return this.LIZ;
    }

    public final String LJIIIIZZ() {
        return this.LJIIJ;
    }

    public C948750agg() {
        this(null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public C948750agg(Long l, IImageModel iImageModel, Long l2, Long l3, Long l4, Long l5, Long l6, Integer num, String str, String str2, String str3, Long l7) {
        this.LIZ = l;
        this.LIZIZ = iImageModel;
        this.LIZJ = l2;
        this.LIZLLL = l3;
        this.LJ = l4;
        this.LJFF = l5;
        this.LJI = l6;
        this.LJII = num;
        this.LJIIIIZZ = str;
        this.LJIIIZ = str2;
        this.LJIIJ = str3;
        this.LJIIJJI = l7;
    }
}
