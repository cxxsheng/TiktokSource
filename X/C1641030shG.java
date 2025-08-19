package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0shG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1641030shG implements IParamModel {

    @SerializedName("resourcePath")
    public String LIZ;

    @SerializedName("enableAudio")
    public Boolean LIZIZ;

    @SerializedName("enableVibrate")
    public Boolean LIZJ;

    @SerializedName("displayImmediately")
    public Boolean LIZLLL;

    @SerializedName("aboveLynxView")
    public Boolean LJ;

    @SerializedName("trackExtra")
    public JsonObject LJFF;

    public final Boolean LIZ() {
        return this.LJ;
    }

    public final Boolean LIZIZ() {
        return this.LIZLLL;
    }

    public final Boolean LIZJ() {
        return this.LIZIZ;
    }

    public final Boolean LIZLLL() {
        return this.LIZJ;
    }

    public final String LJ() {
        return this.LIZ;
    }

    public final JsonObject LJFF() {
        return this.LJFF;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
