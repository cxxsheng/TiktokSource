package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0ajR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C950460ajR implements IParamModel {

    @SerializedName("status")
    public Integer LIZ;

    @SerializedName("userId")
    public String LIZIZ;

    @SerializedName("secUserId")
    public String LIZJ;

    @SerializedName("userName")
    public String LIZLLL;

    public final Integer LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZLLL;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
