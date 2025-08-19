package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0n09, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1422100n09 implements IParamModel {

    @SerializedName("useLLM")
    public Boolean LIZ;

    public final Boolean LIZ() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
