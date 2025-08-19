package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0PEs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C645830PEs implements IParamModel {

    @SerializedName("downloadInfo")
    public JsonObject LIZ;

    public final JsonObject LIZ() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
