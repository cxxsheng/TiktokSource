package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.0n0f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1422420n0f implements IParamModel {

    @SerializedName("url")
    public String LIZ;

    @SerializedName("header")
    public JsonObject LIZIZ;

    @SerializedName("protocols")
    public List<String> LIZJ;

    public final JsonObject LIZ() {
        return this.LIZIZ;
    }

    public final List<String> LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
