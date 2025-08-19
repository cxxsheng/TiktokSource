package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hWN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1211440hWN {

    @SerializedName("fps")
    public final int LIZ;

    @SerializedName("aspect_ratio")
    public final float LIZIZ;

    @SerializedName("bitrate")
    public final int LIZJ;

    @SerializedName("effect_id")
    public final String LIZLLL;

    @SerializedName("scroll_time_per_page")
    public final int LJ;

    @SerializedName("camera_edit_support_nle")
    public final boolean LJFF;

    @SerializedName("is_create_video_time_opt")
    public final boolean LJI;

    @SerializedName("is_need_scale_image_again")
    public final boolean LJII;

    @SerializedName("is_need_texture_size_opt")
    public final boolean LJIIIIZZ;

    @SerializedName("camera_edit_fps")
    public final int LJIIIZ;

    public final Object[] LJIIIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Float.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), this.LIZLLL, Integer.valueOf(this.LJ), Boolean.valueOf(this.LJFF), Boolean.valueOf(this.LJI), Boolean.valueOf(this.LJII), Boolean.valueOf(this.LJIIIIZZ), Integer.valueOf(this.LJIIIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1211440hWN) {
            return CheckNpe.checkEqual(((C1211440hWN) obj).LJIIIZ(), LJIIIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJIIIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("VideoGenerationConfig:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LJIIIZ());
    }

    public final float LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LIZJ;
    }

    public final int LIZJ() {
        return this.LJIIIZ;
    }

    public final boolean LIZLLL() {
        return this.LJFF;
    }

    public final boolean LJ() {
        return this.LJI;
    }

    public final String LJFF() {
        return this.LIZLLL;
    }

    public final int LJI() {
        return this.LIZ;
    }

    public final boolean LJII() {
        return this.LJII;
    }

    public final boolean LJIIIIZZ() {
        return this.LJIIIIZZ;
    }

    public final int LJIIJ() {
        return this.LJ;
    }

    public C1211440hWN() {
        this(30, 1.7777778f, 1048576, "108745943", 11000, false, true, true, true, 60);
    }

    public C1211440hWN(int i, float f, int i2, String effectId, int i3, boolean z, boolean z2, boolean z3, boolean z4, int i4) {
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        this.LIZ = i;
        this.LIZIZ = f;
        this.LIZJ = i2;
        this.LIZLLL = effectId;
        this.LJ = i3;
        this.LJFF = z;
        this.LJI = z2;
        this.LJII = z3;
        this.LJIIIIZZ = z4;
        this.LJIIIZ = i4;
    }
}
