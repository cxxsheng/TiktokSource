package X;

import com.google.gson.annotations.SerializedName;
import java.util.Map;

/* renamed from: X.0nql, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1454720nql {

    @SerializedName("needExemptCameraCheck")
    public Boolean LIZ;

    @SerializedName("needExemptMicCheck")
    public Boolean LIZIZ;

    @SerializedName("exemptAllCameraCheck")
    public Boolean LIZJ;

    @SerializedName("exemptAllMicCheck")
    public Boolean LIZLLL;

    @SerializedName("needCheckCameraNotification")
    public Boolean LJ;

    @SerializedName("needCheckMicNotification")
    public Boolean LJFF;

    @SerializedName("needCheckIsFloatMode")
    public Boolean LJI;

    @SerializedName("exemptCameraCheckPageConfig")
    public C1454760nqp LJII;

    @SerializedName("exemptMicCheckPageConfig")
    public C1454760nqp LJIIIIZZ;

    @SerializedName("extraConfig")
    public Map<String, ? extends Object> LJIIIZ;

    public final Boolean LIZ() {
        return this.LIZJ;
    }

    public final Boolean LIZIZ() {
        return this.LIZLLL;
    }

    public final C1454760nqp LIZJ() {
        return this.LJII;
    }

    public final C1454760nqp LIZLLL() {
        return this.LJIIIIZZ;
    }

    public final Boolean LJ() {
        return this.LJI;
    }

    public final Boolean LJFF() {
        return this.LJFF;
    }

    public final Boolean LJI() {
        return this.LIZ;
    }

    public final Boolean LJII() {
        return this.LIZIZ;
    }

    public C1454720nql() {
        Boolean bool = Boolean.FALSE;
        this.LIZ = bool;
        this.LIZIZ = bool;
        this.LIZJ = bool;
        this.LIZLLL = bool;
        this.LJ = bool;
        this.LJFF = bool;
        this.LJI = bool;
    }

    public final void LJIIIIZZ(Boolean bool) {
        this.LIZJ = bool;
    }

    public final void LJIIIZ(Boolean bool) {
        this.LIZLLL = bool;
    }

    public final void LJIIJ(C1454760nqp c1454760nqp) {
        this.LJIIIIZZ = c1454760nqp;
    }

    public final void LJIIJJI(Boolean bool) {
        this.LJFF = bool;
    }

    public final void LJIIL(Boolean bool) {
        this.LIZ = bool;
    }

    public final void LJIILIIL(Boolean bool) {
        this.LIZIZ = bool;
    }
}
