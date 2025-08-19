package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0od9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1484720od9 implements IParamModel {

    @SerializedName("imageUrl")
    public String LIZ;

    @SerializedName("qrCodeScheme")
    public String LIZIZ;

    @SerializedName("worldCupLogoUrl")
    public String LIZJ;

    @SerializedName("qrShareScene")
    public String LIZLLL;

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZLLL;
    }

    public final String LIZLLL() {
        return this.LIZJ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
