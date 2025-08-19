package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.0cma, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1029290cma {

    @SerializedName("tab_id")
    public final String LIZ;

    @SerializedName("shop_id")
    public final String LIZIZ;

    @SerializedName("shop_title_style")
    public final int LIZJ;

    @SerializedName("shop_title_info")
    public final C1029300cmb LIZLLL;

    public final C1029300cmb LIZIZ() {
        return this.LIZLLL;
    }

    public final int LIZJ() {
        return this.LIZJ;
    }

    public C1029290cma() {
        this("", "", 0, null);
    }

    public final long LIZ(long j) {
        int iLIZ;
        C1029300cmb c1029300cmb = this.LIZLLL;
        if (c1029300cmb != null) {
            iLIZ = c1029300cmb.LIZ();
        } else {
            iLIZ = 0;
        }
        return Math.min((iLIZ * 1000) + 0, j);
    }

    public C1029290cma(String str, String str2, int i, C1029300cmb c1029300cmb) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = i;
        this.LIZLLL = c1029300cmb;
    }
}
