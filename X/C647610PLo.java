package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0PLo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C647610PLo implements IParamModel {

    @SerializedName("enableDiggAnimStyle")
    public Boolean LIZ;

    public final Boolean LIZ() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
