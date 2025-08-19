package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0PHm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C646550PHm implements IParamModel {

    @SerializedName("isMute")
    public Boolean LIZ;

    public final Boolean LIZ() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
