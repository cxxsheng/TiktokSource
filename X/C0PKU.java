package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0PKU, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PKU implements IParamModel {

    @SerializedName("functionName")
    public String LIZ;

    @SerializedName("isShow")
    public Boolean LIZIZ;

    public final String LIZ() {
        return this.LIZ;
    }

    public final Boolean LIZIZ() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
