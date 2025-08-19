package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.188O, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C188O implements IParamModel {

    @SerializedName("taskId")
    public String LIZ;

    @SerializedName("timeout")
    public Integer LIZIZ;

    @SerializedName("preloadId")
    public String LIZJ;

    public final String LIZ() {
        return this.LIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
