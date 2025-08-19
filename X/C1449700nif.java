package X;

import com.bytedance.android.live.browser.jsbridge.base.IParamModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0nif, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1449700nif implements IParamModel {

    @SerializedName("x")
    public Double LIZ;

    @SerializedName("y")
    public Double LIZIZ;

    @SerializedName("width")
    public Double LIZJ;

    @SerializedName("height")
    public Double LIZLLL;

    @SerializedName("token")
    public String LJ;

    public final Double LIZ() {
        return this.LIZLLL;
    }

    public final Double LIZIZ() {
        return this.LIZJ;
    }

    public final Double LIZJ() {
        return this.LIZ;
    }

    public final Double LIZLLL() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.android.live.browser.jsbridge.base.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
