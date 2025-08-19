package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0PDa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C645390PDa implements IParamModel {

    @SerializedName("url")
    public String LIZ;

    @SerializedName("paramsData")
    public JsonObject LIZIZ;

    public final JsonObject LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
