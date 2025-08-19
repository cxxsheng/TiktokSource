package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.0fQg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1131030fQg {

    @SerializedName("status")
    public final int LIZ;

    @SerializedName("watch_seconds")
    public int LIZIZ;

    @SerializedName("ready_time")
    public final long LIZJ;

    @SerializedName("amount")
    public int LIZLLL;

    @SerializedName("amount_type")
    public final int LJ;

    @SerializedName("banner_text")
    public final String LJFF;

    @SerializedName("redeem_text")
    public final String LJI;

    @SerializedName("reward_text")
    public final String LJII;

    @SerializedName("widget_text")
    public String LJIIIIZZ;

    @SerializedName("session_id")
    public final String LJIIIZ;

    @SerializedName("experience")
    public final int LJIIJ;

    @SerializedName("ab_params")
    public final C1131080fQl LJIIJJI;
    public String LJIIL;
    public String LJIILIIL = "init";

    public final C1131080fQl LIZ() {
        return this.LJIIJJI;
    }

    public final int LIZIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LJFF;
    }

    public final int LIZLLL() {
        return this.LJIIJ;
    }

    public final long LJ() {
        return this.LIZJ;
    }

    public final String LJFF() {
        return this.LJII;
    }

    public final String LJI() {
        return this.LJIIIZ;
    }

    public final int LJII() {
        return this.LIZ;
    }

    public final int LJIIIIZZ() {
        return this.LIZIZ;
    }

    public final String LJIIIZ() {
        return this.LJIIIIZZ;
    }

    public C1131030fQg(int i, int i2, long j, int i3, int i4, String str, String str2, String str3, String str4, String str5, int i5, C1131080fQl c1131080fQl) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = j;
        this.LIZLLL = i3;
        this.LJ = i4;
        this.LJFF = str;
        this.LJI = str2;
        this.LJII = str3;
        this.LJIIIIZZ = str4;
        this.LJIIIZ = str5;
        this.LJIIJ = i5;
        this.LJIIJJI = c1131080fQl;
    }
}
