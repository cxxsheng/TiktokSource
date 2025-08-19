package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.11mu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19645711mu implements IParamModel {

    @SerializedName("isShow")
    public Boolean LIZ;

    @SerializedName("extraParam")
    public JsonObject LIZIZ;

    public final Boolean LIZ() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
