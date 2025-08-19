package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0PIL, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PIL implements IParamModel {

    @SerializedName("animated")
    public Boolean LIZ;

    @SerializedName("openSchema")
    public String LIZIZ;

    public final String LIZ() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
