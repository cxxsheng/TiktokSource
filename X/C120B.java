package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.120B, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C120B implements IParamModel {

    @SerializedName("promoteGameId")
    public String LIZ;

    @SerializedName("gameName")
    public String LIZIZ;

    @SerializedName("roomId")
    public String LIZJ;

    @SerializedName("anchorId")
    public String LIZLLL;

    @SerializedName("clientKey")
    public String LJ;

    @SerializedName("agreementText")
    public String LJFF;

    @SerializedName("agreementUrl")
    public String LJI;

    @SerializedName("playType")
    public String LJII;

    public final String LIZ() {
        return this.LJFF;
    }

    public final String LIZIZ() {
        return this.LJI;
    }

    public final String LIZJ() {
        return this.LIZLLL;
    }

    public final String LIZLLL() {
        return this.LJ;
    }

    public final String LJ() {
        return this.LIZIZ;
    }

    public final String LJFF() {
        return this.LJII;
    }

    public final String LJI() {
        return this.LIZ;
    }

    public final String LJII() {
        return this.LIZJ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
