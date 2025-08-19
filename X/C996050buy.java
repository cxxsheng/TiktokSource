package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0buy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C996050buy {

    @SerializedName("enable_speed_up_boost")
    public final int LIZ;

    @SerializedName("enable_disable_verify")
    public final int LIZIZ;

    @SerializedName("enable_thread_opt")
    public final int LIZJ;

    @SerializedName("set_thread_priority")
    public final int LIZLLL;

    @SerializedName("build_viewtree_in_mainthread")
    public final int LJ;

    @SerializedName("build_viewtree_in_thread")
    public final int LJFF;

    @SerializedName("build_viewtree_in_thread_v2")
    public final int LJI;

    @SerializedName("build_viewtree_in_mainthread_for_fist_card")
    public final int LJII;

    @SerializedName("tempo_load_is_async_for_first_card")
    public final int LJIIIIZZ;

    @SerializedName("tempo_load_is_async")
    public final int LJIIIZ;

    @SerializedName("tempo_load_back_mainthread_opt")
    public final int LJIIJ;

    @SerializedName("tempo_load_force_do_frame")
    public final int LJIIJJI;

    @SerializedName("tempo_next_frame_do_temp_task")
    public final int LJIIL;

    @SerializedName("enable_parallel_viewtree_build")
    public final int LJIILIIL;

    @SerializedName("enable_improve_scroll_fps")
    public final int LJIILJJIL;

    public final Object[] LJIILJJIL() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Integer.valueOf(this.LJFF), Integer.valueOf(this.LJI), Integer.valueOf(this.LJII), Integer.valueOf(this.LJIIIIZZ), Integer.valueOf(this.LJIIIZ), Integer.valueOf(this.LJIIJ), Integer.valueOf(this.LJIIJJI), Integer.valueOf(this.LJIIL), Integer.valueOf(this.LJIILIIL), Integer.valueOf(this.LJIILJJIL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C996050buy) {
            return CheckNpe.checkEqual(((C996050buy) obj).LJIILJJIL(), LJIILJJIL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJIILJJIL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Config:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LJIILJJIL());
    }

    public final int LIZ() {
        return this.LJIIJ;
    }

    public final int LIZIZ() {
        return this.LJFF;
    }

    public final int LIZJ() {
        return this.LJI;
    }

    public final int LIZLLL() {
        return this.LJ;
    }

    public final int LJ() {
        return this.LJII;
    }

    public final int LJFF() {
        return this.LIZIZ;
    }

    public final int LJI() {
        return this.LJIILJJIL;
    }

    public final int LJII() {
        return this.LJIILIIL;
    }

    public final int LJIIIIZZ() {
        return this.LIZ;
    }

    public final int LJIIIZ() {
        return this.LIZJ;
    }

    public final int LJIIJ() {
        return this.LJIIJJI;
    }

    public final int LJIIJJI() {
        return this.LJIIIZ;
    }

    public final int LJIIL() {
        return this.LJIIIIZZ;
    }

    public final int LJIILIIL() {
        return this.LJIIL;
    }

    public final int LJIILL() {
        return this.LIZLLL;
    }

    public C996050buy() {
        this(1, 1, 1, -20, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0);
    }

    public C996050buy(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = i5;
        this.LJFF = i6;
        this.LJI = i7;
        this.LJII = i8;
        this.LJIIIIZZ = i9;
        this.LJIIIZ = i10;
        this.LJIIJ = i11;
        this.LJIIJJI = i12;
        this.LJIIL = i13;
        this.LJIILIIL = i14;
        this.LJIILJJIL = i15;
    }
}
