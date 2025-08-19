package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0PEo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C645790PEo implements IParamModel {

    @SerializedName("initialData")
    public JsonObject LIZ;

    @SerializedName("needAnimation")
    public Boolean LIZIZ;

    @SerializedName("isAnchorIntroduce")
    public Boolean LIZJ;

    public final JsonObject LIZ() {
        return this.LIZ;
    }

    public final Boolean LIZIZ() {
        return this.LIZIZ;
    }

    public final Boolean LIZJ() {
        return this.LIZJ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
