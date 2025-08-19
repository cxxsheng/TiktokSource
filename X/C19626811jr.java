package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11jr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19626811jr implements InterfaceC19618611iX {

    @SerializedName("common_game_info")
    public final C19681511sg LIZ;

    @SerializedName("common_download_info")
    public final C19619311ie LIZIZ;

    @SerializedName("common_meta_data")
    public final C19618911ia LIZJ;

    @SerializedName("user_game_stats")
    public final C2544109rI LIZLLL;

    @SerializedName("common_style_info")
    public final C19638211lh LJ;
    public String LJFF;
    public boolean LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19626811jr)) {
            return false;
        }
        C19626811jr c19626811jr = (C19626811jr) obj;
        return Intrinsics.areEqual(this.LIZ, c19626811jr.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19626811jr.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19626811jr.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19626811jr.LIZLLL) && Intrinsics.areEqual(this.LJ, c19626811jr.LJ);
    }

    public final int hashCode() {
        C19681511sg c19681511sg = this.LIZ;
        int iHashCode = (c19681511sg == null ? 0 : c19681511sg.hashCode()) * 31;
        C19619311ie c19619311ie = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c19619311ie == null ? 0 : c19619311ie.hashCode())) * 31;
        C19618911ia c19618911ia = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c19618911ia == null ? 0 : c19618911ia.hashCode())) * 31;
        C2544109rI c2544109rI = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c2544109rI == null ? 0 : c2544109rI.hashCode())) * 31;
        C19638211lh c19638211lh = this.LJ;
        return iHashCode4 + (c19638211lh != null ? c19638211lh.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GameDetailCommonParams(gameInfo=");
        sb.append(this.LIZ);
        sb.append(", downloadInfo=");
        sb.append(this.LIZIZ);
        sb.append(", metaData=");
        sb.append(this.LIZJ);
        sb.append(", userGameStats=");
        sb.append(this.LIZLLL);
        sb.append(", commonStyleInfo=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C19638211lh LIZJ() {
        return this.LJ;
    }

    public final C19619311ie LIZLLL() {
        return this.LIZIZ;
    }

    public final C19681511sg LJ() {
        return this.LIZ;
    }

    public final C19618911ia LJFF() {
        return this.LIZJ;
    }

    public final C2544109rI LJI() {
        return this.LIZLLL;
    }

    public C19626811jr() {
        this(null, null, null, null, null);
    }

    public final boolean LJII() {
        C19650911nk c19650911nkLIZIZ;
        C399830FfG c399830FfGLIZJ;
        C19638211lh c19638211lh = this.LJ;
        String strLIZ = null;
        if (c19638211lh != null) {
            c19650911nkLIZIZ = c19638211lh.LIZIZ();
        } else {
            c19650911nkLIZIZ = null;
        }
        C19618911ia c19618911ia = this.LIZJ;
        if (c19618911ia != null && (c399830FfGLIZJ = c19618911ia.LIZJ()) != null) {
            strLIZ = c399830FfGLIZJ.LIZ();
        }
        if (Intrinsics.areEqual(strLIZ, "v3") || (c19650911nkLIZIZ != null && c19650911nkLIZIZ.LIZJ() != 1 && c19650911nkLIZIZ.LIZJ() != 0)) {
            return true;
        }
        return false;
    }

    public C19626811jr(C19681511sg c19681511sg, C19619311ie c19619311ie, C19618911ia c19618911ia, C2544109rI c2544109rI, C19638211lh c19638211lh) {
        this.LIZ = c19681511sg;
        this.LIZIZ = c19619311ie;
        this.LIZJ = c19618911ia;
        this.LIZLLL = c2544109rI;
        this.LJ = c19638211lh;
    }
}
