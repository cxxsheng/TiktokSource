package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.17qN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21196017qN implements IParamModel {

    @SerializedName("charge_reason")
    public String LIZ;

    @SerializedName("price")
    public Integer LIZIZ;

    @SerializedName("manual_open_recharge")
    public Boolean LIZJ;

    @SerializedName("args")
    public C21196117qO LIZLLL;

    public final C21196117qO LIZ() {
        return this.LIZLLL;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final Boolean LIZJ() {
        return this.LIZJ;
    }

    public final Integer LIZLLL() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
