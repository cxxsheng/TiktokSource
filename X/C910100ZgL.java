package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0ZgL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C910100ZgL implements IParamModel {

    @SerializedName("feedback")
    public Integer LIZ;

    @SerializedName("action")
    public String LIZIZ;

    @SerializedName("toast_info")
    public String LIZJ;

    public final Integer LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
