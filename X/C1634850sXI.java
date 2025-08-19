package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0sXI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1634850sXI implements IParamModel {

    @SerializedName("source")
    public String LIZ;

    @SerializedName("lotteryId")
    public String LIZIZ;

    @SerializedName("lotteryType")
    public Integer LIZJ;

    public final String LIZ() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
