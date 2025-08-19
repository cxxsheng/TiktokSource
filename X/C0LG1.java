package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LG1, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0LG1 {

    @SerializedName("check_signature")
    public C544220LFx LIZ;

    @SerializedName("check_scopes")
    public C0LG8 LIZIZ;

    @SerializedName("check_music_id")
    public C0LET LIZJ;

    @SerializedName("get_client_info")
    public C0LEV LIZLLL;

    @SerializedName("check_app_identity")
    public C544680LHr LJ;

    @SerializedName("check_h5_share_to_daily_popup")
    public C0LEW LJFF;

    @SerializedName("check_microapp")
    public C0LEN LJI;

    @SerializedName("check_game_anchor")
    public C0LES LJII;

    @SerializedName("check_common_schema")
    public C544630LHm LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0LG1)) {
            return false;
        }
        C0LG1 c0lg1 = (C0LG1) obj;
        return Intrinsics.areEqual(this.LIZ, c0lg1.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0lg1.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0lg1.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0lg1.LIZLLL) && Intrinsics.areEqual(this.LJ, c0lg1.LJ);
    }

    public final int hashCode() {
        C544220LFx c544220LFx = this.LIZ;
        int iHashCode = (c544220LFx == null ? 0 : c544220LFx.hashCode()) * 31;
        C0LG8 c0lg8 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c0lg8 == null ? 0 : c0lg8.hashCode())) * 31;
        C0LET c0let = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c0let == null ? 0 : c0let.hashCode())) * 31;
        C0LEV c0lev = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c0lev == null ? 0 : c0lev.hashCode())) * 31;
        C544680LHr c544680LHr = this.LJ;
        return iHashCode4 + (c544680LHr != null ? c544680LHr.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CheckPermissionBody(checkSignature=");
        sb.append(this.LIZ);
        sb.append(", checkScope=");
        sb.append(this.LIZIZ);
        sb.append(", checkMusicId=");
        sb.append(this.LIZJ);
        sb.append(", getClientInfo=");
        sb.append(this.LIZLLL);
        sb.append(", checkAppIdentity=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C544680LHr LIZ() {
        return this.LJ;
    }

    public final C0LG8 LIZIZ() {
        return this.LIZIZ;
    }

    public C0LG1() {
        this(null, null, null, null, null);
    }

    public final void LIZJ(C544680LHr c544680LHr) {
        this.LJ = c544680LHr;
    }

    public final void LIZLLL(C0LES c0les) {
        this.LJII = c0les;
    }

    public final void LJ(C0LEW c0lew) {
        this.LJFF = c0lew;
    }

    public final void LJFF(C0LEN c0len) {
        this.LJI = c0len;
    }

    public final void LJI(C544630LHm c544630LHm) {
        this.LJIIIIZZ = c544630LHm;
    }

    public final void LJII(C0LG8 c0lg8) {
        this.LIZIZ = c0lg8;
    }

    public final void LJIIIIZZ(C544220LFx c544220LFx) {
        this.LIZ = c544220LFx;
    }

    public final void LJIIIZ(C0LEV c0lev) {
        this.LIZLLL = c0lev;
    }

    public C0LG1(C544220LFx c544220LFx, C0LG8 c0lg8, C0LET c0let, C0LEV c0lev, C544680LHr c544680LHr) {
        this.LIZ = c544220LFx;
        this.LIZIZ = c0lg8;
        this.LIZJ = c0let;
        this.LIZLLL = c0lev;
        this.LJ = c544680LHr;
    }
}
