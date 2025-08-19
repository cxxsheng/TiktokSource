package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0PGs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C646350PGs implements IParamModel {

    @SerializedName("eventName")
    public String LIZ;

    @SerializedName("params")
    public JsonObject LIZIZ;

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
