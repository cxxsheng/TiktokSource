package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.18MJ, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18MJ implements IParamModel {

    @SerializedName("image")
    public JsonObject LIZ;

    @SerializedName("action")
    public String LIZIZ;

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final JsonObject LIZIZ() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
