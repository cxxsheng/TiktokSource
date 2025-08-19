package X;

import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.16xl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20987016xl {

    @SerializedName("room_id")
    public long LIZ;

    @SerializedName("to_room_id")
    public long LIZIZ;

    @SerializedName("to_user_id")
    public long LIZJ;

    @SerializedName("duration")
    public long LJ;

    @SerializedName("invite_type")
    public long LJII;

    @SerializedName(Scene.SCENE_SERVICE)
    public long LJIIIIZZ;

    @SerializedName("match_sub_type")
    public int LJIIJ;

    @SerializedName("invite_source")
    public int LJIIJJI;

    @SerializedName("multi_pk_mode")
    public int LJIIL;

    @SerializedName("invitee_scene")
    public long LJIILIIL;

    @SerializedName("invite_status")
    public int LJIILLIIL;

    @SerializedName("channel_id")
    public long LJIJJ;

    @SerializedName("biz_type")
    public int LJIJJLI;

    @SerializedName("bitrate_kbps")
    public long LJIL;

    @SerializedName("resolution_width")
    public long LJJ;

    @SerializedName("resolution_height")
    public long LJJI;

    @SerializedName("match_type")
    public String LIZLLL = "";

    @SerializedName("theme")
    public String LJFF = "";

    @SerializedName("sec_to_user_id")
    public String LJI = "";

    @SerializedName("activity_name")
    public String LJIIIZ = "";

    @SerializedName("invitee_followed_user_ids")
    public String LJIILJJIL = "";

    @SerializedName("battle_config_setting")
    public String LJIILL = "";

    @SerializedName("battle_attached_info")
    public String LJIIZILJ = "";

    @SerializedName("client_attached_info")
    public String LJIJ = "";

    @SerializedName("open_game_app_id")
    public String LJIJI = "";

    @SerializedName("to_open_id")
    public String LJJIFFI = "";

    @SerializedName("invitee_followed_user_open_ids")
    public String LJJII = "";

    public final String LIZ() {
        return this.LJIIIZ;
    }

    public final String LIZIZ() {
        return this.LJIIZILJ;
    }

    public final String LIZJ() {
        return this.LJIILL;
    }

    public final long LIZLLL() {
        return this.LJIL;
    }

    public final int LJ() {
        return this.LJIJJLI;
    }

    public final long LJFF() {
        return this.LJIJJ;
    }

    public final String LJI() {
        return this.LJIJ;
    }

    public final long LJII() {
        return this.LJ;
    }

    public final int LJIIIIZZ() {
        return this.LJIIJJI;
    }

    public final int LJIIIZ() {
        return this.LJIILLIIL;
    }

    public final long LJIIJ() {
        return this.LJII;
    }

    public final long LJIIJJI() {
        return this.LJIILIIL;
    }

    public final int LJIILIIL() {
        return this.LJIIJ;
    }

    public final String LJIILJJIL() {
        return this.LIZLLL;
    }

    public final int LJIILL() {
        return this.LJIIL;
    }

    public final String LJIILLIIL() {
        return this.LJIJI;
    }

    public final long LJIIZILJ() {
        return this.LJJI;
    }

    public final long LJIJ() {
        return this.LJJ;
    }

    public final long LJIJI() {
        return this.LIZ;
    }

    public final long LJIJJ() {
        return this.LJIIIIZZ;
    }

    public final String LJIJJLI() {
        return this.LJI;
    }

    public final String LJIL() {
        return this.LJFF;
    }

    public final long LJJ() {
        return this.LIZIZ;
    }

    public final long LJJI() {
        return this.LIZJ;
    }

    public final List<String> LJIIL() {
        return StringsKt__StringsKt.split$default((CharSequence) this.LJIILJJIL, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
    }

    public final void LJJIIJ(long j) {
        this.LJIL = j;
    }

    public final void LJJIIJZLJL(int i) {
        this.LJIJJLI = i;
    }

    public final void LJJIIZ(long j) {
        this.LJIJJ = j;
    }

    public final void LJJIJ(long j) {
        this.LJ = j;
    }

    public final void LJJIJIIJI(int i) {
        this.LJIIJJI = i;
    }

    public final void LJJIJIIJIL(int i) {
        this.LJIILLIIL = i;
    }

    public final void LJJIJIL(long j) {
        this.LJII = j;
    }

    public final void LJJIJLIJ(long j) {
        this.LJIILIIL = j;
    }

    public final void LJJIL(int i) {
        this.LJIIJ = i;
    }

    public final void LJJJ(int i) {
        this.LJIIL = i;
    }

    public final void LJJJIL(long j) {
        this.LJJI = j;
    }

    public final void LJJJJ(long j) {
        this.LJJ = j;
    }

    public final void LJJJJI(long j) {
        this.LIZ = j;
    }

    public final void LJJJJIZL(long j) {
        this.LJIIIIZZ = j;
    }

    public final void LJJJJL(long j) {
        this.LIZIZ = j;
    }

    public final void LJJJJLI(long j) {
        this.LIZJ = j;
    }

    public final void LJJIFFI(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LJIIIZ = str;
    }

    public final void LJJII(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LJIIZILJ = str;
    }

    public final void LJJIII(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LJIILL = str;
    }

    public final void LJJIIZI(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LJIJ = str;
    }

    public final void LJJIJL(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LJIILJJIL = str;
    }

    public final void LJJIZ(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZLLL = str;
    }

    public final void LJJJI(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LJIJI = str;
    }

    public final void LJJJJJ(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LJI = str;
    }

    public final void LJJJJJL(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LJFF = str;
    }
}
