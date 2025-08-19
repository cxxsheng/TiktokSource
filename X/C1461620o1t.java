package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0o1t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1461620o1t implements IParamModel {

    @SerializedName("card_type")
    public Integer LIZ;

    @SerializedName("card_info")
    public JsonObject LIZIZ;

    @SerializedName("keep_operation_level")
    public Boolean LIZJ;

    @SerializedName("extra_params")
    public JsonObject LIZLLL;

    public final JsonObject LIZ() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
