package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0PDU, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PDU implements IParamModel {

    @SerializedName("orientation")
    public String LIZ;

    @SerializedName("duration")
    public String LIZIZ;

    @SerializedName("extraInfo")
    public JsonObject LIZJ;

    public final String LIZ() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
