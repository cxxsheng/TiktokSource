package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0n7i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1426790n7i implements IParamModel {

    @SerializedName("key")
    public String LIZ;

    @SerializedName("value")
    public String LIZIZ;

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
