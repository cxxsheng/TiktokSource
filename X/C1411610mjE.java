package X;

import com.bytedance.android.live.browser.jsbridge.base.IParamModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0mjE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1411610mjE implements IParamModel {

    @SerializedName("loadType")
    public String LIZ;

    @SerializedName("time")
    public Integer LIZIZ;

    @SerializedName("trackID")
    public String LIZJ;

    @SerializedName("isCustom")
    public Boolean LIZLLL;

    @SerializedName("name")
    public String LJ;

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LJ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public final Boolean LIZLLL() {
        return this.LIZLLL;
    }

    @Override // com.bytedance.android.live.browser.jsbridge.base.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
