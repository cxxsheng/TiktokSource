package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.06ml, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1751606ml implements IParamModel {

    @SerializedName("seekTime")
    public String LIZ;

    @SerializedName("showToast")
    public String LIZIZ;

    public final String LIZ() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
