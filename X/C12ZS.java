package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.12ZS, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12ZS implements IParamModel {

    @SerializedName("label")
    public String LIZ;

    @SerializedName("refer")
    public String LIZIZ;

    @SerializedName("ad_extra_data")
    public C12ZR LIZJ;

    public final C12ZR LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
