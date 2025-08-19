package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.127b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C197452127b implements IParamModel {

    @SerializedName("cgLynxId")
    public String LIZ;

    @SerializedName("isVisible")
    public Boolean LIZIZ;

    @SerializedName("layoutParams")
    public JsonObject LIZJ;

    public final String LIZ() {
        return this.LIZ;
    }

    public final JsonObject LIZIZ() {
        return this.LIZJ;
    }

    public final Boolean LIZJ() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
