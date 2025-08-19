package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.0c3o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1001530c3o {

    @SerializedName("enable_diamond_render_delay")
    public int LJII;

    @SerializedName("enable_prefetch")
    public boolean LJIIIZ;

    @SerializedName("remove_delay")
    public boolean LJIIJ;

    @SerializedName("enable_open_ahead")
    public boolean LIZ = true;

    @SerializedName("disable_diamond_cache")
    public boolean LIZIZ = true;

    @SerializedName("disable_feed_cache")
    public boolean LIZJ = true;

    @SerializedName("disable_lynx_preload")
    public boolean LIZLLL = true;

    @SerializedName("enable_feed_render_delay")
    public boolean LJ = true;

    @SerializedName("enable_feed_render_trigger_from_event")
    public boolean LJFF = true;

    @SerializedName("feed_render_delay_timeout")
    public long LJI = 2000;

    @SerializedName("diamond_render_delay_timeout")
    public long LJIIIIZZ = 2000;

    public final long LIZ() {
        return this.LJIIIIZZ;
    }

    public final boolean LIZIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZJ() {
        return this.LIZJ;
    }

    public final boolean LIZLLL() {
        return this.LIZLLL;
    }

    public final int LJ() {
        return this.LJII;
    }

    public final boolean LJFF() {
        return this.LJ;
    }

    public final boolean LJI() {
        return this.LJFF;
    }

    public final boolean LJII() {
        return this.LIZ;
    }

    public final long LJIIIIZZ() {
        return this.LJI;
    }

    public final boolean LJIIIZ() {
        return this.LJIIJ;
    }

    public final void LJIIJ(long j) {
        this.LJIIIIZZ = j;
    }

    public final void LJIIJJI(boolean z) {
        this.LIZIZ = z;
    }

    public final void LJIIL(boolean z) {
        this.LIZJ = z;
    }

    public final void LJIILIIL(boolean z) {
        this.LIZLLL = z;
    }

    public final void LJIILJJIL(int i) {
        this.LJII = i;
    }

    public final void LJIILL(boolean z) {
        this.LJ = z;
    }

    public final void LJIILLIIL(boolean z) {
        this.LJFF = z;
    }

    public final void LJIIZILJ(boolean z) {
        this.LIZ = z;
    }

    public final void LJIJ(boolean z) {
        this.LJIIIZ = z;
    }

    public final void LJIJI(long j) {
        this.LJI = j;
    }

    public final void LJIJJ(boolean z) {
        this.LJIIJ = z;
    }
}
