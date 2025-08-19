package X;

import com.bytedance.android.live.browser.jsbridge.base.IParamModel;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0PFS, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PFS implements IParamModel {

    @SerializedName("eventName")
    public String LIZ;

    @SerializedName("params")
    public JsonObject LIZIZ;

    @SerializedName("btm")
    public String LIZJ;

    @SerializedName("enter_new_page")
    public Boolean LIZLLL;

    @SerializedName("add_btm_chain")
    public Boolean LJ;

    @SerializedName("chain_length")
    public Integer LJFF;

    public final Boolean LIZ() {
        return this.LJ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final Integer LIZJ() {
        return this.LJFF;
    }

    public final Boolean LIZLLL() {
        return this.LIZLLL;
    }

    public final String LJ() {
        return this.LIZ;
    }

    public final JsonObject LJFF() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.android.live.browser.jsbridge.base.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
