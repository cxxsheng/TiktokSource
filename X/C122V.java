package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.122V, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C122V implements IParamModel {

    @SerializedName("orderId")
    public String LIZ;

    @SerializedName("payStatus")
    public String LIZIZ;

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
