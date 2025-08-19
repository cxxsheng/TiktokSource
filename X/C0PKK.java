package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.0PKK, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PKK implements IParamModel {

    @SerializedName("settingKeys")
    public List<C0PKL> LIZ;

    public final List<C0PKL> LIZ() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
