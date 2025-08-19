package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0nmD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1451900nmD implements IParamModel {

    @SerializedName("width")
    public Integer LIZ;

    @SerializedName("height")
    public Integer LIZIZ;

    @SerializedName("maxFileSize")
    public Integer LIZJ;

    public final Integer LIZ() {
        return this.LIZIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZJ;
    }

    public final Integer LIZJ() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
