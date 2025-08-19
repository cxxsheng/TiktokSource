package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.0ag7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C948400ag7 {

    @SerializedName("id")
    public final Long LIZ;

    @SerializedName("video_id")
    public final String LIZIZ;

    @SerializedName("video_desc")
    public final String LIZJ;

    @SerializedName("video_post_url")
    public String LIZLLL;

    @SerializedName("digg_count")
    public final Long LJ;

    @SerializedName("comment_count")
    public final Long LJFF;

    @SerializedName("publish_time")
    public final Long LJI;

    @SerializedName("author")
    public final C948410ag8 LJII;

    @SerializedName("challenge_id")
    public final String LJIIIIZZ;

    public final C948410ag8 LIZ() {
        return this.LJII;
    }

    public final String LIZIZ() {
        return this.LJIIIIZZ;
    }

    public final Long LIZJ() {
        return this.LJFF;
    }

    public final Long LIZLLL() {
        return this.LJ;
    }

    public final Long LJ() {
        return this.LJI;
    }

    public final String LJFF() {
        return this.LIZJ;
    }

    public final String LJI() {
        return this.LIZIZ;
    }

    public final String LJII() {
        return this.LIZLLL;
    }

    public C948400ag7() {
        this(null, null, null, null, null, null, null, null, null);
    }

    public C948400ag7(Long l, String str, String str2, String str3, Long l2, Long l3, Long l4, C948410ag8 c948410ag8, String str4) {
        this.LIZ = l;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = l2;
        this.LJFF = l3;
        this.LJI = l4;
        this.LJII = c948410ag8;
        this.LJIIIIZZ = str4;
    }
}
