package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0PKk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C647310PKk implements IParamModel {

    @SerializedName("key")
    public String LIZ;

    @SerializedName("data")
    public Object LIZIZ;

    @SerializedName("biz")
    public String LIZJ;

    public final String LIZ() {
        return this.LIZJ;
    }

    public final Object LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
