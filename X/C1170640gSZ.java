package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.0gSZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1170640gSZ {

    @SerializedName("style_unique_id")
    public String LIZ = "";

    @SerializedName("end_time")
    public long LIZIZ;

    @SerializedName("search_header_background_config")
    public C1170660gSb LIZJ;
    public transient boolean LIZLLL;

    public final long LIZ() {
        return this.LIZIZ;
    }

    public final C1170660gSb LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public final void LJFF() {
        this.LIZIZ = 0L;
    }

    public final int LJ() {
        C1170660gSb c1170660gSb = this.LIZJ;
        if (c1170660gSb != null) {
            return c1170660gSb.LIZIZ();
        }
        return 2;
    }

    public final String LIZIZ() {
        C1170650gSa c1170650gSaLIZ;
        String strLIZ;
        C1170660gSb c1170660gSb = this.LIZJ;
        if (c1170660gSb == null || (c1170650gSaLIZ = c1170660gSb.LIZ()) == null || (strLIZ = c1170650gSaLIZ.LIZ()) == null) {
            return "";
        }
        return strLIZ;
    }

    public final void LJI(C1170660gSb c1170660gSb) {
        this.LIZJ = c1170660gSb;
    }
}
