package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.127d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C197454127d implements IParamModel {

    @SerializedName("eventType")
    public String LIZ;

    @SerializedName("extraInfo")
    public JsonObject LIZIZ;

    @SerializedName("cgLynxId")
    public String LIZJ;

    public final String LIZ() {
        return this.LIZ;
    }

    public final JsonObject LIZIZ() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
