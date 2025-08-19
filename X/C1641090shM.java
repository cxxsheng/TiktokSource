package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0shM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1641090shM implements IParamModel {

    @SerializedName("showVerticalRank")
    public Boolean LIZ;

    @SerializedName("showGlobalRank")
    public Boolean LIZIZ;

    @SerializedName("firstLoad")
    public Boolean LIZJ;

    public final Boolean LIZ() {
        return this.LIZJ;
    }

    public final Boolean LIZIZ() {
        return this.LIZIZ;
    }

    public final Boolean LIZJ() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
