package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.17qM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21195917qM implements IParamModel {

    @SerializedName("request_page")
    public String LIZ;

    @SerializedName("source")
    public Integer LIZIZ;

    @SerializedName("account")
    public Integer LIZJ;

    @SerializedName("enough_callback")
    public String LIZLLL;

    @SerializedName("bussiness_scene")
    public Integer LJ;

    @SerializedName("recharge_source")
    public Integer LJFF;

    @SerializedName("lack_money")
    public Integer LJI;

    @SerializedName("charge_reason")
    public String LJII;

    @SerializedName("callback_scheme")
    public String LJIIIIZZ;

    public final Integer LIZ() {
        return this.LIZJ;
    }

    public final Integer LIZIZ() {
        return this.LJ;
    }

    public final String LIZJ() {
        return this.LJIIIIZZ;
    }

    public final String LIZLLL() {
        return this.LJII;
    }

    public final String LJ() {
        return this.LIZLLL;
    }

    public final Integer LJFF() {
        return this.LJI;
    }

    public final Integer LJI() {
        return this.LJFF;
    }

    public final String LJII() {
        return this.LIZ;
    }

    public final Integer LJIIIIZZ() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
