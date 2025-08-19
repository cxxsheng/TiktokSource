package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BJk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2207051BJk {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("enter_scale")
    public final float LIZIZ;

    @SerializedName("quit_scale")
    public final float LIZJ;

    @SerializedName("quit_cover_max_scale")
    public final float LIZLLL;

    @SerializedName("enable_skeleton_background")
    public final boolean LJ;

    @SerializedName("mess_gesture_strategy")
    public final int LJFF;

    @SerializedName("enable_vibration")
    public final boolean LJI;

    @SerializedName("enable_show_entrance_hint")
    public final boolean LJII;

    @SerializedName("pinch_entrance_hint")
    public final String LJIIIIZZ;

    @SerializedName("pinch_quit_hint")
    public final String LJIIIZ;

    @SerializedName("cover_extra_scale_ratio")
    public final float LJIIJ;

    public final Object[] LJI() {
        return new Object[]{Boolean.valueOf(this.LIZ), Float.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ), Float.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ), Integer.valueOf(this.LJFF), Boolean.valueOf(this.LJI), Boolean.valueOf(this.LJII), this.LJIIIIZZ, this.LJIIIZ, Float.valueOf(this.LJIIJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2207051BJk) {
            return CheckNpe.checkEqual(((C2207051BJk) obj).LJI(), LJI());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJI());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PinchEntranceConfig:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LJI());
    }

    public final float LIZ() {
        return this.LJIIJ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final boolean LIZJ() {
        return this.LJII;
    }

    public final boolean LIZLLL() {
        return this.LJ;
    }

    public final boolean LJ() {
        return this.LJI;
    }

    public final int LJFF() {
        return this.LJFF;
    }

    public final float LJII() {
        return this.LIZIZ;
    }

    public final String LJIIIIZZ() {
        return this.LJIIIIZZ;
    }

    public final float LJIIIZ() {
        return this.LIZLLL;
    }

    public final String LJIIJ() {
        return this.LJIIIZ;
    }

    public final float LJIIJJI() {
        return this.LIZJ;
    }

    public C2207051BJk() {
        this(false, 0.8f, 1.0f, 1.0f, false, 0, false, false, "松手切换双列模式", "松手切换单列模式", 2.67f);
    }

    public C2207051BJk(boolean z, float f, float f2, float f3, boolean z2, int i, boolean z3, boolean z4, String pinchEntranceHint, String pinchQuitHint, float f4) {
        Intrinsics.checkNotNullParameter(pinchEntranceHint, "pinchEntranceHint");
        Intrinsics.checkNotNullParameter(pinchQuitHint, "pinchQuitHint");
        this.LIZ = z;
        this.LIZIZ = f;
        this.LIZJ = f2;
        this.LIZLLL = f3;
        this.LJ = z2;
        this.LJFF = i;
        this.LJI = z3;
        this.LJII = z4;
        this.LJIIIIZZ = pinchEntranceHint;
        this.LJIIIZ = pinchQuitHint;
        this.LJIIJ = f4;
    }
}
