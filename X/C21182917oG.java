package X;

import com.bytedance.android.live.browser.jsbridge.base.IResultModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.17oG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21182917oG implements IResultModel {

    @SerializedName("code")
    public Number LIZ;

    @SerializedName("msg")
    public String LIZIZ;

    @SerializedName("orderId")
    public String LIZJ;

    @Override // com.bytedance.android.live.browser.jsbridge.base.IResultModel
    public final String empty() {
        return IResultModel.DefaultImpls.empty(this);
    }

    public final void LIZ(Number number) {
        this.LIZ = number;
    }

    public final void LIZIZ(String str) {
        this.LIZIZ = str;
    }

    public final void LIZJ(String str) {
        this.LIZJ = str;
    }
}
