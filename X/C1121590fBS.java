package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0fBS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1121590fBS implements IParamModel {

    @SerializedName("sceneName")
    public String LIZ;

    @SerializedName("enterFrom")
    public String LIZIZ;

    @SerializedName("passControlLevel")
    public String LIZJ;

    @SerializedName("guideStyleType")
    public String LIZLLL;

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
