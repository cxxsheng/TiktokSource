package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0pvE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1534370pvE implements IParamModel {

    @SerializedName("mainUrl")
    public String LIZ;

    @SerializedName("subRes")
    public JsonObject LIZIZ;

    @SerializedName("containerType")
    public String LIZJ;

    public final String LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final JsonObject LIZJ() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
