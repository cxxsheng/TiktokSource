package X;

import com.bytedance.android.live.browser.jsbridge.base.IParamModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.17ii, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21148517ii implements IParamModel {

    @SerializedName("dealId")
    public Integer LIZ;

    @SerializedName("price")
    public Integer LIZIZ;

    @SerializedName("couponId")
    public String LIZJ;

    @SerializedName("preCalcInfo")
    public String LIZLLL;

    @SerializedName("operate")
    public Integer LJ;

    public final String LIZ() {
        return this.LIZJ;
    }

    public final Integer LIZIZ() {
        return this.LIZ;
    }

    public final Integer LIZJ() {
        return this.LJ;
    }

    public final Integer LIZLLL() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.android.live.browser.jsbridge.base.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
