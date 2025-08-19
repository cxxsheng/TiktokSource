package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.127v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C197472127v implements IParamModel {

    @SerializedName("buttonType")
    public String LIZ;

    @SerializedName("text")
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
