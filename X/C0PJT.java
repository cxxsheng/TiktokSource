package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0PJT, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PJT implements IParamModel {

    @SerializedName("schema")
    public String LIZ;

    @SerializedName("appId")
    public String LIZIZ;

    public final String LIZ() {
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
