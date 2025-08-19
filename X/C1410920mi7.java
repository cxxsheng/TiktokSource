package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0mi7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1410920mi7 implements IParamModel {

    @SerializedName("source")
    public String LIZ;

    public final String LIZ() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
