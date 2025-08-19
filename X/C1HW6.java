package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.1HW6, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HW6 implements IParamModel {

    @SerializedName("gameId")
    public String LIZ;

    @SerializedName("isAuth")
    public Boolean LIZIZ;

    @SerializedName("scopes")
    public String LIZJ;

    @SerializedName("clientKey")
    public String LIZLLL;

    @SerializedName("activityId")
    public String LJ;

    @SerializedName("commentId")
    public String LJFF;

    @SerializedName("roleUpdateTime")
    public String LJI;

    @SerializedName("route")
    public String LJII;

    @SerializedName("commonParams")
    public String LJIIIIZZ;

    @SerializedName("extraParams")
    public String LJIIIZ;

    @SerializedName("extraAttr")
    public String LJIIJ;

    @SerializedName("singlePlatform")
    public Boolean LJIIJJI;

    public final String LIZ() {
        return this.LJ;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LJFF;
    }

    public final String LIZLLL() {
        return this.LJIIIIZZ;
    }

    public final String LJ() {
        return this.LJIIJ;
    }

    public final String LJFF() {
        return this.LJIIIZ;
    }

    public final String LJI() {
        return this.LIZ;
    }

    public final String LJII() {
        return this.LJI;
    }

    public final String LJIIIIZZ() {
        return this.LJII;
    }

    public final String LJIIIZ() {
        return this.LIZJ;
    }

    public final Boolean LJIIJ() {
        return this.LJIIJJI;
    }

    public final Boolean LJIIJJI() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
