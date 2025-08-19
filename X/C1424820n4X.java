package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0n4X, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1424820n4X implements IParamModel {

    @SerializedName("interact_app_id")
    public String LIZ;

    @SerializedName("interact_id")
    public Integer LIZIZ;

    public final String LIZ() {
        return this.LIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
