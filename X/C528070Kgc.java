package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.0Kgc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C528070Kgc implements IParamModel {

    @SerializedName("keys")
    public List<String> LIZ;

    public final List<String> LIZ() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
