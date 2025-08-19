package X;

import com.coremedia.iso.boxes.FreeSpaceBox;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Iaf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C473420Iaf {
    public static final C473430Iag LJIIIZ = new C473430Iag();
    public static C473420Iaf LJIIJ;
    public long LIZ;
    public boolean LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public long LJ;
    public long LJFF;
    public long LJI;
    public long LJII;
    public String LJIIIIZZ = FreeSpaceBox.TYPE;

    public final long LIZ() {
        long j = this.LJFF;
        if (j <= 0) {
            return 0L;
        }
        return j - this.LIZJ;
    }

    public final long LIZIZ() {
        long j = this.LIZ;
        if (j <= 0) {
            return 0L;
        }
        return j - 0;
    }

    public final long LIZJ() {
        long j = this.LJ;
        if (j <= 0) {
            return 0L;
        }
        return j - this.LIZLLL;
    }

    public final long LIZLLL() {
        long j = this.LIZ;
        if (j <= 0) {
            return 0L;
        }
        return j - 0;
    }

    public final long LJ() {
        long j = this.LJI;
        if (j != 0) {
            long j2 = this.LJII;
            if (j2 != 0) {
                return j2 - j;
            }
        }
        return 0L;
    }

    public final void LJFF(String state) {
        String str;
        Intrinsics.checkNotNullParameter(state, "state");
        this.LIZ = System.currentTimeMillis();
        switch (state.hashCode()) {
            case -1933685950:
                if (!state.equals("pkg_download_fail")) {
                    return;
                }
                this.LJ = this.LIZ;
                return;
            case -1573378397:
                if (!state.equals("start_load")) {
                    return;
                }
                this.LIZJ = this.LIZ;
                return;
            case -1367724422:
                if (!state.equals("cancel")) {
                    return;
                }
                this.LJFF = this.LIZ;
                return;
            case -952462130:
                str = "startup_assets_error";
                break;
            case -814375911:
                str = "meta_request_success";
                break;
            case 12529144:
                str = "meta_request_start";
                break;
            case 197842110:
                if (!state.equals("pkg_download_start")) {
                    return;
                }
                this.LIZLLL = this.LIZ;
                return;
            case 359509835:
                if (!state.equals("unzip_start")) {
                    return;
                }
                this.LJI = this.LIZ;
                return;
            case 1177725279:
                if (!state.equals("pkg_download_success")) {
                    return;
                }
                this.LJ = this.LIZ;
                return;
            case 1389161175:
                if (!state.equals("load_fail")) {
                    return;
                }
                this.LJFF = this.LIZ;
                return;
            case 1430526468:
                if (!state.equals("unzip_end")) {
                    return;
                }
                this.LJII = this.LIZ;
                return;
            case 1710187946:
                if (!state.equals("load_success")) {
                    return;
                }
                this.LJFF = this.LIZ;
                return;
            case 1939661512:
                str = "meta_request_fail";
                break;
            default:
                return;
        }
        state.equals(str);
    }
}
