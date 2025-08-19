package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.11yu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19720111yu implements IParamModel {

    @SerializedName("gameID")
    public String LIZ;

    @SerializedName("needCheckPersonalRecommendSwitchOn")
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
