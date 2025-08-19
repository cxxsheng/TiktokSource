package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0n1b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1423000n1b implements IParamModel {

    @SerializedName("action")
    public Integer LIZ;

    @SerializedName("params")
    public JsonObject LIZIZ;

    public final Integer LIZ() {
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
