package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0PIP, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PIP implements IParamModel {

    @SerializedName("anchor_id")
    public String LIZ;

    @SerializedName("room_id")
    public String LIZIZ;

    @SerializedName("status")
    public Integer LIZJ;

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final Integer LIZJ() {
        return this.LIZJ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
