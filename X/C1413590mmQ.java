package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0mmQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1413590mmQ implements IParamModel {

    @SerializedName("assetId")
    public Integer LIZ;

    @SerializedName("source")
    public String LIZIZ;

    @SerializedName("priority")
    public Integer LIZJ;

    public final Integer LIZ() {
        return this.LIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
