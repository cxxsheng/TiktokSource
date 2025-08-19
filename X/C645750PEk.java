package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.0PEk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C645750PEk implements IParamModel {

    @SerializedName("nodeIdList")
    public List<String> LIZ;

    @SerializedName("policy")
    public String LIZIZ;

    public final List<String> LIZ() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
