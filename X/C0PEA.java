package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0PEA, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PEA implements IParamModel {

    @SerializedName("imageUrl")
    public String LIZ;

    @SerializedName("gameID")
    public String LIZIZ;

    @SerializedName("source")
    public Integer LIZJ;

    public final String LIZ() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
