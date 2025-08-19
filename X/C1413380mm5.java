package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0mm5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1413380mm5 implements IParamModel {

    @SerializedName("type")
    public String LIZ;

    @SerializedName("data")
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
