package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.12NH, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12NH implements IParamModel {

    @SerializedName("decision")
    public String LIZ;

    public final String LIZ() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
