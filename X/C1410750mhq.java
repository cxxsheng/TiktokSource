package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0mhq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1410750mhq implements IParamModel {

    @SerializedName("bannerNumber")
    public Integer LIZ;

    public final Integer LIZ() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
