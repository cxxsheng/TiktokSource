package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0Blj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C301920Blj implements IParamModel {

    @SerializedName("text")
    public String LIZ;

    @SerializedName("fontSize")
    public Integer LIZIZ;

    public final Integer LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
