package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.124H, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C124H implements IParamModel {

    @SerializedName("gameId")
    public String LIZ;

    @SerializedName("targetGiftPackageId")
    public String LIZIZ;

    public final String LIZ() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
