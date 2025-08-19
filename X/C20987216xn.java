package X;

import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16xn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20987216xn {

    @SerializedName("channel_id")
    public long LIZ;

    @SerializedName("reply_status")
    public long LIZIZ;

    @SerializedName("room_id")
    public long LIZJ;

    @SerializedName("invite_user_id")
    public long LIZLLL;

    @SerializedName(Scene.SCENE_SERVICE)
    public long LJFF;

    @SerializedName("multi_pk_mode")
    public int LJI;

    @SerializedName("switch_play_mode")
    public int LJII;

    @SerializedName("match_type")
    public long LJIIIIZZ;

    @SerializedName("biz_type")
    public int LJIIJJI;

    @SerializedName("bitrate_kbps")
    public long LJIIL;

    @SerializedName("resolution_width")
    public long LJIILIIL;

    @SerializedName("resolution_height")
    public long LJIILJJIL;

    @SerializedName("sec_invite_user_id")
    public String LJ = "";

    @SerializedName("client_attached_info")
    public String LJIIIZ = "";

    @SerializedName("open_game_app_id")
    public String LJIIJ = "";

    @SerializedName("invite_open_id")
    public String LJIILL = "";

    public final long LIZ() {
        return this.LJIIL;
    }

    public final int LIZIZ() {
        return this.LJIIJJI;
    }

    public final long LIZJ() {
        return this.LIZ;
    }

    public final String LIZLLL() {
        return this.LJIIIZ;
    }

    public final long LJ() {
        return this.LJIIIIZZ;
    }

    public final int LJFF() {
        return this.LJI;
    }

    public final String LJI() {
        return this.LJIIJ;
    }

    public final long LJII() {
        return this.LIZIZ;
    }

    public final long LJIIIIZZ() {
        return this.LJIILJJIL;
    }

    public final long LJIIIZ() {
        return this.LJIILIIL;
    }

    public final long LJIIJ() {
        return this.LIZJ;
    }

    public final long LJIIJJI() {
        return this.LJFF;
    }

    public final String LJIIL() {
        return this.LJ;
    }

    public final int LJIILIIL() {
        return this.LJII;
    }

    public final String LJIILJJIL() {
        return String.valueOf(this.LIZLLL);
    }

    public final void LJIILL(long j) {
        this.LJIIL = j;
    }

    public final void LJIILLIIL(int i) {
        this.LJIIJJI = i;
    }

    public final void LJIIZILJ(long j) {
        this.LIZ = j;
    }

    public final void LJIJI(long j) {
        this.LIZLLL = j;
    }

    public final void LJIJJ(long j) {
        this.LJIIIIZZ = j;
    }

    public final void LJIJJLI(int i) {
        this.LJI = i;
    }

    public final void LJJ(long j) {
        this.LIZIZ = j;
    }

    public final void LJJI(long j) {
        this.LJIILJJIL = j;
    }

    public final void LJJIFFI(long j) {
        this.LJIILIIL = j;
    }

    public final void LJJII(long j) {
        this.LIZJ = j;
    }

    public final void LJJIII(long j) {
        this.LJFF = j;
    }

    public final void LJJIIJZLJL(int i) {
        this.LJII = i;
    }

    public final void LJIJ(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LJIIIZ = str;
    }

    public final void LJIL(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LJIIJ = str;
    }

    public final void LJJIIJ(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LJ = str;
    }
}
