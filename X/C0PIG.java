package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0PIG, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PIG implements IParamModel {

    @SerializedName("type")
    public Integer LIZ;

    @SerializedName("gameId")
    public String LIZIZ;

    @SerializedName("actionCode")
    public Integer LIZJ;

    public final Integer LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final Integer LIZJ() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
