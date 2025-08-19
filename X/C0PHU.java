package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0PHU, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PHU implements IParamModel {

    @SerializedName("data")
    public JsonObject LIZ;

    @SerializedName("type")
    public String LIZIZ;

    public final JsonObject LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
