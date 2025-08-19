package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.1277, reason: invalid class name */
/* loaded from: classes35.dex */
public final class AnonymousClass1277 implements IParamModel {

    @SerializedName("buttonType")
    public String LIZ;

    @SerializedName("text")
    public String LIZIZ;

    @SerializedName("schema")
    public String LIZJ;

    @SerializedName("eventType")
    public String LIZLLL;

    @SerializedName("extraInfo")
    public JsonObject LJ;

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final JsonObject LIZJ() {
        return this.LJ;
    }

    public final String LIZLLL() {
        return this.LIZJ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
