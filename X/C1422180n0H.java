package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0n0H, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1422180n0H implements IParamModel {

    @SerializedName("socketTaskID")
    public String LIZ;

    @SerializedName("data")
    public String LIZIZ;

    @SerializedName("dataType")
    public String LIZJ;

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
