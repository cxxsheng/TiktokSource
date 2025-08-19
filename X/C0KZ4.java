package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0KZ4, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KZ4 implements IParamModel {

    @SerializedName("keepOpen")
    public Boolean LIZ;

    @SerializedName("context")
    public JsonObject LIZIZ;

    public final JsonObject LIZ() {
        return this.LIZIZ;
    }

    public final Boolean LIZIZ() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
