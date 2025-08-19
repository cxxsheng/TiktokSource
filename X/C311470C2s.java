package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0C2s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C311470C2s implements IParamModel {

    @SerializedName("groupType")
    public Integer LIZ;

    @SerializedName("type")
    public Integer LIZIZ;

    public final Integer LIZ() {
        return this.LIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
