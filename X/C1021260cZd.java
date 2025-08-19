package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.0cZd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1021260cZd extends AbstractC1021280cZf {

    @SerializedName("cost_time")
    public Long LIZ;

    @SerializedName("is_first_request")
    public String LIZIZ;

    @SerializedName("status")
    public String LIZJ;

    @SerializedName("column_mode")
    public String LIZLLL;

    @SerializedName("request_type")
    public String LJ;

    @SerializedName("error_code")
    public Integer LJFF;

    @SerializedName("is_empty")
    public int LJI;

    @SerializedName("version_type")
    public int LJII;

    public final void LJIIIIZZ() {
        this.LJII = 1;
    }

    public final String LIZ() {
        return this.LJ;
    }

    public final void LIZIZ() {
        this.LIZLLL = "";
    }

    public final void LIZJ(Long l) {
        this.LIZ = l;
    }

    public final void LIZLLL(int i) {
        this.LJI = i;
    }

    public final void LJ(Integer num) {
        this.LJFF = num;
    }

    public final void LJFF(String str) {
        this.LIZIZ = str;
    }

    public final void LJI(String str) {
        this.LJ = str;
    }

    public final void LJII(String str) {
        this.LIZJ = str;
    }
}
