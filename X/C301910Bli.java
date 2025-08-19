package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0Bli, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C301910Bli implements IParamModel {

    @SerializedName("requestPage")
    public String LIZ;

    @SerializedName("authorId")
    public String LIZIZ;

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
