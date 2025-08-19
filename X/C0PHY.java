package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0PHY, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PHY implements IParamModel {

    @SerializedName("params")
    public JsonObject LIZ;

    public final JsonObject LIZ() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
