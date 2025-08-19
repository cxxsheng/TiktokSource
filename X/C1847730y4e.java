package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0y4e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1847730y4e implements IParamModel {

    @SerializedName("type")
    public String LIZ;

    @SerializedName("extrainfo")
    public JsonObject LIZIZ;

    public final JsonObject LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
