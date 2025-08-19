package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.17PA, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17PA implements IParamModel {

    @SerializedName("touchPosition")
    public String LIZ;

    @SerializedName("shouldDisplay")
    public Boolean LIZIZ;

    public final String LIZ() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
