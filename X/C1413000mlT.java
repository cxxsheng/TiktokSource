package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0mlT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1413000mlT implements IParamModel {

    @SerializedName("panel")
    public String LIZ;

    @SerializedName("categoryKey")
    public String LIZIZ;

    @SerializedName("selectEffectID")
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
