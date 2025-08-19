package X;

import com.bytedance.android.livesdk.model.RevSeiRegion;
import com.bytedance.android.livesdk.model.RevStreamSize;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.miniapp_api.MicroConstants;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.17Fv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21042017Fv implements C17CX {
    public String LIZ;

    @SerializedName("vendor")
    public String LIZIZ;

    @SerializedName(MicroConstants.Key.VERSION)
    public int LIZJ;

    @SerializedName("ui_layout")
    public int LIZLLL;

    @SerializedName("style")
    public int LJ;

    @SerializedName("timestamp")
    public long LJFF;

    @SerializedName("count")
    public long LJIIIZ;

    @SerializedName("sub_scene")
    public int LJIIJJI;

    @SerializedName("event_params")
    public JSONObject LJIIL;

    @SerializedName("anchor_interact_info")
    public C21041717Fs LJIILIIL;

    @SerializedName("stream_size")
    public RevStreamSize LJIILJJIL;

    @SerializedName("game_type")
    public int LJIILL;

    @SerializedName("game_full")
    public int LJIILLIIL;

    @SerializedName("game_full_v2")
    public int LJIIZILJ;

    @SerializedName("mix_stream_type")
    public int LJIJ;

    @SerializedName("landscape_ratio")
    public float LJIJI;

    @SerializedName("portrait_ratio")
    public float LJIJJ;

    @SerializedName("channel_id")
    public String LJI = "";

    @SerializedName("grids")
    public List<RevSeiRegion> LJII = new ArrayList();

    @SerializedName("mix_grids")
    public List<RevSeiRegion> LJIIIIZZ = new ArrayList();

    @SerializedName("canvas")
    public C21042217Fx LJIIJ = new C21042217Fx();

    @Override // X.C17CX
    public final RevStreamSize LIZ() {
        return this.LJIILJJIL;
    }

    @Override // X.C17CX
    public final int LIZIZ() {
        return this.LJIJ;
    }

    @Override // X.C17CX
    public final int LIZJ() {
        return this.LJIIZILJ;
    }

    @Override // X.C17CX
    public final List<RevSeiRegion> LIZLLL() {
        return this.LJII;
    }

    public final C21041717Fs LJ() {
        return this.LJIILIIL;
    }

    public final float LJFF() {
        return this.LJIJI;
    }

    public final List<RevSeiRegion> LJI() {
        return this.LJIIIIZZ;
    }

    public final int LJII() {
        return this.LIZLLL;
    }

    @Override // X.C17CX
    public final C21042217Fx getCanvas() {
        return this.LJIIJ;
    }

    @Override // X.C17CX
    public final String getChannelId() {
        return this.LJI;
    }

    @Override // X.C17CX
    public final int getGameType() {
        return this.LJIILL;
    }

    @Override // X.C17CX
    public final long getTimestamp() {
        return this.LJFF;
    }

    @Override // X.C17CX
    public final int getVersion() {
        return this.LIZJ;
    }

    public final void LJIIIIZZ(C21041717Fs c21041717Fs) {
        this.LJIILIIL = c21041717Fs;
    }

    public final void LJIIJJI(long j) {
        this.LJIIIZ = j;
    }

    public final void LJIIL(JSONObject jSONObject) {
        this.LJIIL = jSONObject;
    }

    public final void LJIILIIL(int i) {
        this.LJIILLIIL = i;
    }

    public final void LJIILJJIL(int i) {
        this.LJIIZILJ = i;
    }

    public final void LJIILL(int i) {
        this.LJIJ = i;
    }

    public final void LJIILLIIL(int i) {
        this.LJIILL = i;
    }

    public final void LJIJ(float f) {
        this.LJIJI = f;
    }

    public final void LJIJJ(float f) {
        this.LJIJJ = f;
    }

    public final void LJIJJLI(RevStreamSize revStreamSize) {
        this.LJIILJJIL = revStreamSize;
    }

    public final void LJIL(int i) {
        this.LJ = i;
    }

    public final void LJJ(int i) {
        this.LJIIJJI = i;
    }

    public final void LJJI(long j) {
        this.LJFF = j;
    }

    public final void LJJIFFI(int i) {
        this.LIZLLL = i;
    }

    public final void LJJII(String str) {
        this.LIZIZ = str;
    }

    public final void LJJIII(int i) {
        this.LIZJ = i;
    }

    public final void LJIIIZ(C21042217Fx c21042217Fx) {
        Intrinsics.checkNotNullParameter(c21042217Fx, "<set-?>");
        this.LJIIJ = c21042217Fx;
    }

    public final void LJIIJ(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LJI = str;
    }

    public final void LJIIZILJ(List<RevSeiRegion> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.LJII = list;
    }

    public final void LJIJI(List<RevSeiRegion> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.LJIIIIZZ = list;
    }
}
