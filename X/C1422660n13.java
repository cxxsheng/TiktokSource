package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0n13, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1422660n13 implements IParamModel {

    @SerializedName("message")
    public String LIZ;

    @SerializedName("customIcon")
    public String LIZIZ;

    @SerializedName("icon")
    public String LIZJ;

    @SerializedName("duration")
    public Integer LIZLLL;

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
