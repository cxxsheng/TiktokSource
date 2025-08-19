package X;

import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.14Gc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20278314Gc {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("cover_strategy")
    public final int LIZIZ;

    @SerializedName("adapt_fake_horizontal")
    public final boolean LIZJ;

    @SerializedName("ad_strategy")
    public final int LIZLLL;

    @SerializedName("black_score_threshold")
    public final float LJ;

    @SerializedName(Scene.SCENE_SERVICE)
    public final String LJFF;

    @SerializedName("ratio")
    public final float LJI;

    @SerializedName("edge")
    public final float LJII;

    @SerializedName("strength")
    public final float LJIIIIZZ;

    @SerializedName("scale")
    public final float LJIIIZ;

    @SerializedName("repeat_type")
    public final int LJIIJ;

    @SerializedName("video_time_filter")
    public final int LJIIJJI;

    public final int LIZ() {
        return this.LIZLLL;
    }

    public final boolean LIZIZ() {
        return this.LIZJ;
    }

    public final float LIZJ() {
        return this.LJ;
    }

    public final int LIZLLL() {
        return this.LIZIZ;
    }

    public final float LJ() {
        return this.LJII;
    }

    public final boolean LJFF() {
        return this.LIZ;
    }

    public final float LJI() {
        return this.LJI;
    }

    public final int LJII() {
        return this.LJIIJ;
    }

    public final float LJIIIIZZ() {
        return this.LJIIIZ;
    }

    public final String LJIIIZ() {
        return this.LJFF;
    }

    public final float LJIIJ() {
        return this.LJIIIIZZ;
    }

    public final int LJIIJJI() {
        return this.LJIIJJI;
    }

    public C20278314Gc() {
        this(false, 0, false, 0, 0.0f, "", 0.5f, 0.0f, 1.0f, 1.0f, 0, 0);
    }

    public C20278314Gc(boolean z, int i, boolean z2, int i2, float f, String str, float f2, float f3, float f4, float f5, int i3, int i4) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = z2;
        this.LIZLLL = i2;
        this.LJ = f;
        this.LJFF = str;
        this.LJI = f2;
        this.LJII = f3;
        this.LJIIIIZZ = f4;
        this.LJIIIZ = f5;
        this.LJIIJ = i3;
        this.LJIIJJI = i4;
    }
}
