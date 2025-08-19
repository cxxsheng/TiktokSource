package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0PLQ, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PLQ implements IParamModel {

    @SerializedName("operateType")
    public String LIZ;

    @SerializedName("cameraType")
    public String LIZIZ;

    @SerializedName("params")
    public JsonObject LIZJ;

    @SerializedName("direction")
    public String LIZLLL;

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final JsonObject LIZLLL() {
        return this.LIZJ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
