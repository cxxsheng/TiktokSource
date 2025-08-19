package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;

/* renamed from: X.0D3m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C337150D3m {

    @SerializedName("delay_init_duration")
    public final long LIZ;

    @SerializedName("delay_slice_duration")
    public final long LIZIZ;

    @SerializedName("preload_classes")
    public final boolean LIZJ;

    @SerializedName("preload_slice")
    public final boolean LIZLLL;

    @SerializedName("opt_slice")
    public final int LJ;

    @SerializedName("jit_batch_number")
    public final int LJFF;

    @SerializedName("sleep_time")
    public final long LJI;

    @SerializedName("async_render_time")
    public final int LJII;

    @SerializedName("opt_main_thread")
    public final boolean LJIIIIZZ;

    @SerializedName("opt_wire_frame")
    public final boolean LJIIIZ;

    @SerializedName("opt_half_list_height")
    public final boolean LJIIJ;

    public final int LIZ() {
        return this.LJII;
    }

    public final long LIZIZ() {
        return this.LIZ;
    }

    public final long LIZJ() {
        return this.LIZIZ;
    }

    public final int LIZLLL() {
        return this.LJFF;
    }

    public final boolean LJ() {
        return this.LJIIJ;
    }

    public final boolean LJFF() {
        return this.LJIIIIZZ;
    }

    public final int LJI() {
        return this.LJ;
    }

    public final boolean LJII() {
        return this.LJIIIZ;
    }

    public final boolean LJIIIIZZ() {
        return this.LIZJ;
    }

    public final boolean LJIIIZ() {
        return this.LIZLLL;
    }

    public final long LJIIJ() {
        return this.LJI;
    }

    public C337150D3m() {
        this(PageSessionHandleDelay.DEFAULT, 2000L, false, false, 1, 80, 50L, 2, false, false, true);
    }

    public C337150D3m(long j, long j2, boolean z, boolean z2, int i, int i2, long j3, int i3, boolean z3, boolean z4, boolean z5) {
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = z;
        this.LIZLLL = z2;
        this.LJ = i;
        this.LJFF = i2;
        this.LJI = j3;
        this.LJII = i3;
        this.LJIIIIZZ = z3;
        this.LJIIIZ = z4;
        this.LJIIJ = z5;
    }
}
