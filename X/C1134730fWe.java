package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.0fWe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1134730fWe {

    @SerializedName("is_open_mini_series")
    public final boolean LIZ;

    @SerializedName("pendant")
    public final C1132990fTq LIZIZ;

    @SerializedName("playlet_token")
    public final String LIZJ;

    @SerializedName("need_play_guide_lottie")
    public final boolean LIZLLL;

    @SerializedName("is_playlet_black_box_node")
    public final boolean LJ;

    @SerializedName("pendant_speed_info")
    public final C959890aye LJFF;

    @SerializedName("long_video_limit_time")
    public final Integer LJI;

    public final Integer LIZ() {
        return this.LJI;
    }

    public final boolean LIZIZ() {
        return this.LIZLLL;
    }

    public final C1132990fTq LIZJ() {
        return this.LIZIZ;
    }

    public final C959890aye LIZLLL() {
        return this.LJFF;
    }

    public final String LJ() {
        return this.LIZJ;
    }

    public final boolean LJFF() {
        return this.LJ;
    }

    public final boolean LJI() {
        return this.LIZ;
    }

    public C1134730fWe() {
        this(false, null, null, false, false, null, null);
    }

    public C1134730fWe(boolean z, C1132990fTq c1132990fTq, String str, boolean z2, boolean z3, C959890aye c959890aye, Integer num) {
        this.LIZ = z;
        this.LIZIZ = c1132990fTq;
        this.LIZJ = str;
        this.LIZLLL = z2;
        this.LJ = z3;
        this.LJFF = c959890aye;
        this.LJI = num;
    }
}
