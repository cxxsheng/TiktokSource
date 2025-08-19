package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.12ZL, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12ZL implements IParamModel {

    @SerializedName("enterFrom")
    public String LIZ;

    @SerializedName("gameId")
    public String LIZIZ;

    @SerializedName("gameName")
    public String LIZJ;

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
