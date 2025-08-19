package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0PFi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C645990PFi implements IParamModel {

    @SerializedName("roomID")
    public String LIZ;

    public final String LIZ() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
