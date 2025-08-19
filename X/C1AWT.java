package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.1AWT, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AWT {

    @SerializedName("toast")
    public final String LIZ;

    @SerializedName("task_finish_info")
    public final C1AWU LIZIZ;

    @SerializedName("show_interaction_gift_tab")
    public final boolean LIZJ;

    @SerializedName("score_balance")
    public final int LIZLLL;

    @SerializedName("gift_panel_desc")
    public final String LJ;

    @SerializedName("effect_id")
    public final String LJFF;

    @SerializedName("diy_limit_score_amount")
    public final int LJI;

    public final String LIZ() {
        return this.LJFF;
    }

    public final String LIZIZ() {
        return this.LJ;
    }

    public final int LIZJ() {
        return this.LIZLLL;
    }

    public final boolean LIZLLL() {
        return this.LIZJ;
    }

    public final C1AWU LJ() {
        return this.LIZIZ;
    }

    public final String LJFF() {
        return this.LIZ;
    }

    public C1AWT() {
        this(null, null, false, 0, "", "", 0);
    }

    public C1AWT(String str, C1AWU c1awu, boolean z, int i, String str2, String str3, int i2) {
        this.LIZ = str;
        this.LIZIZ = c1awu;
        this.LIZJ = z;
        this.LIZLLL = i;
        this.LJ = str2;
        this.LJFF = str3;
        this.LJI = i2;
    }
}
