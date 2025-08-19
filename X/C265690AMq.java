package X;

import com.bytedance.android.live.api.IImageModel;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;

/* renamed from: X.0AMq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C265690AMq {

    @SerializedName("release_time")
    public final Long LIZ;

    @SerializedName("scheduled_time")
    public final Long LIZIZ;

    @SerializedName("video_title")
    public final String LIZJ;

    @SerializedName("cover_urls")
    public final ArrayList<String> LIZLLL;

    @SerializedName("play_number")
    public final Long LJ;

    @SerializedName("item_id")
    public final Long LJFF;

    @SerializedName("item_id_str")
    public final String LJI;

    @SerializedName("id")
    public final Long LJII;

    @SerializedName("id_str")
    public final String LJIIIIZZ;

    @SerializedName("subscribe_count")
    public final Long LJIIIZ;

    @SerializedName("subscribe_user_avatar")
    public final ArrayList<IImageModel> LJIIJ;

    public final Long LIZ() {
        return this.LIZ;
    }

    public final Long LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public C265690AMq() {
        this(null, null, null, null, null, null, null, null, null, null, null);
    }

    public C265690AMq(Long l, Long l2, String str, ArrayList<String> arrayList, Long l3, Long l4, String str2, Long l5, String str3, Long l6, ArrayList<IImageModel> arrayList2) {
        this.LIZ = l;
        this.LIZIZ = l2;
        this.LIZJ = str;
        this.LIZLLL = arrayList;
        this.LJ = l3;
        this.LJFF = l4;
        this.LJI = str2;
        this.LJII = l5;
        this.LJIIIIZZ = str3;
        this.LJIIIZ = l6;
        this.LJIIJ = arrayList2;
    }
}
