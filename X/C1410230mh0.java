package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0mh0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1410230mh0 implements IParamModel {

    @SerializedName("succeed")
    public Boolean LIZ;

    @SerializedName("dressId")
    public String LIZIZ;

    @SerializedName("errorMsg")
    public String LIZJ;

    public final String LIZ() {
        return this.LIZJ;
    }

    public final Boolean LIZIZ() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
