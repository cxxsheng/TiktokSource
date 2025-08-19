package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0nQ7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1438200nQ7 implements IParamModel {

    @SerializedName("panel")
    public String LIZ;

    @SerializedName("category")
    public String LIZIZ;

    @SerializedName("sticker")
    public String LIZJ;

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
