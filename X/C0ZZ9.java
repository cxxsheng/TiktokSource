package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.0ZZ9, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZZ9 {

    @SerializedName("h264_decode_enable")
    public boolean LIZ;

    @SerializedName("byte_vc1_decode_enable")
    public boolean LIZIZ;

    @SerializedName("ntp_enable")
    public boolean LIZJ;

    @SerializedName("fast_open_enable")
    public boolean LIZLLL;

    @SerializedName("enable_blur_effect")
    public boolean LJ;

    @SerializedName("enable_httpk_degrade")
    public boolean LJFF;

    @SerializedName("enable_upload_time_line")
    public boolean LJI;

    @SerializedName("rts_preload")
    public boolean LJII;

    @SerializedName("preview_rts_preload")
    public boolean LJIIIIZZ;

    @SerializedName("tfo_pre_connect")
    public boolean LJIIIZ;

    @SerializedName("dns_request_retry_intervar")
    public int LJIIJ;

    @SerializedName("dns_request_max_retry_times")
    public int LJIIJJI;

    @SerializedName("enable_session_id")
    public boolean LJIIL;

    @SerializedName("live_audio_mixed_opt")
    public boolean LJIILIIL;

    @SerializedName("use_new_live_player_sdk")
    public boolean LJIILJJIL;

    @SerializedName("clear_observer_fix_type")
    public int LJIILL;

    public final void LJIL() {
        this.LJIIL = false;
    }

    public final boolean LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LJIILL;
    }

    public final int LIZJ() {
        return this.LJIIJJI;
    }

    public final int LIZLLL() {
        return this.LJIIJ;
    }

    public final boolean LJ() {
        return this.LJ;
    }

    public final boolean LJFF() {
        return this.LJFF;
    }

    public final boolean LJI() {
        return this.LJIIL;
    }

    public final boolean LJII() {
        return this.LJI;
    }

    public final boolean LJIIIIZZ() {
        return this.LIZLLL;
    }

    public final boolean LJIIIZ() {
        return this.LIZ;
    }

    public final boolean LJIIJ() {
        return this.LJIILIIL;
    }

    public final boolean LJIIJJI() {
        return this.LIZJ;
    }

    public final boolean LJIIL() {
        return this.LJIIIIZZ;
    }

    public final boolean LJIILIIL() {
        return this.LJII;
    }

    public final boolean LJIILJJIL() {
        return this.LJIIIZ;
    }

    public final boolean LJIILL() {
        return this.LJIILJJIL;
    }

    public C0ZZ9() {
        this(true, true, true, true, true, false, true, true, true, true, 5, 5, false, false, false, 0);
    }

    public final void LJIILLIIL(boolean z) {
        this.LIZIZ = z;
    }

    public final void LJIIZILJ(int i) {
        this.LJIILL = i;
    }

    public final void LJIJ(int i) {
        this.LJIIJJI = i;
    }

    public final void LJIJI(int i) {
        this.LJIIJ = i;
    }

    public final void LJIJJ(boolean z) {
        this.LJ = z;
    }

    public final void LJIJJLI(boolean z) {
        this.LJFF = z;
    }

    public final void LJJ(boolean z) {
        this.LJI = z;
    }

    public final void LJJI(boolean z) {
        this.LIZLLL = z;
    }

    public final void LJJIFFI(boolean z) {
        this.LIZ = z;
    }

    public final void LJJII(boolean z) {
        this.LJIILIIL = z;
    }

    public final void LJJIII(boolean z) {
        this.LIZJ = z;
    }

    public final void LJJIIJ(boolean z) {
        this.LJIIIIZZ = z;
    }

    public final void LJJIIJZLJL(boolean z) {
        this.LJII = z;
    }

    public final void LJJIIZ(boolean z) {
        this.LJIIIZ = z;
    }

    public final void LJJIIZI(boolean z) {
        this.LJIILJJIL = z;
    }

    public C0ZZ9(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, int i, int i2, boolean z11, boolean z12, boolean z13, int i3) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = z4;
        this.LJ = z5;
        this.LJFF = z6;
        this.LJI = z7;
        this.LJII = z8;
        this.LJIIIIZZ = z9;
        this.LJIIIZ = z10;
        this.LJIIJ = i;
        this.LJIIJJI = i2;
        this.LJIIL = z11;
        this.LJIILIIL = z12;
        this.LJIILJJIL = z13;
        this.LJIILL = i3;
    }
}
