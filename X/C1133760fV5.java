package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.0fV5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1133760fV5 {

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
    public final C959880ayd LJFF;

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

    public final C959880ayd LIZLLL() {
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

    public C1133760fV5() {
        this(false, null, null, false, false, null, null);
    }

    public C1133760fV5(boolean z, C1132990fTq c1132990fTq, String str, boolean z2, boolean z3, C959880ayd c959880ayd, Integer num) {
        this.LIZ = z;
        this.LIZIZ = c1132990fTq;
        this.LIZJ = str;
        this.LIZLLL = z2;
        this.LJ = z3;
        this.LJFF = c959880ayd;
        this.LJI = num;
    }
}
