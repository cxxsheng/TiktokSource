package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0aae, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C945010aae implements IParamModel {

    @SerializedName("pageType")
    public Integer LIZ;

    @SerializedName("requestType")
    public Integer LIZIZ;

    @SerializedName("bizType")
    public String LIZJ;

    public final Integer LIZ() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
