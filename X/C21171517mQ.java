package X;

import com.bytedance.android.live.browser.jsbridge.base.IParamModel;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.17mQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21171517mQ implements IParamModel {

    @SerializedName("exchangeType")
    public Integer LIZ;

    @SerializedName("diamond")
    public Integer LIZIZ;

    @SerializedName("goldAmount")
    public Integer LIZJ;

    @SerializedName("cashAmount")
    public Integer LIZLLL;

    @SerializedName("requestPage")
    public String LJ;

    @SerializedName("chargeScene")
    public String LJFF;

    @SerializedName("chargeReason")
    public String LJI;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public JsonObject LJII;

    @SerializedName("logExtra")
    public JsonObject LJIIIIZZ;

    public final Integer LIZ() {
        return this.LIZLLL;
    }

    public final String LIZIZ() {
        return this.LJI;
    }

    public final String LIZJ() {
        return this.LJFF;
    }

    public final Integer LIZLLL() {
        return this.LIZIZ;
    }

    public final Integer LJ() {
        return this.LIZ;
    }

    public final Integer LJFF() {
        return this.LIZJ;
    }

    public final JsonObject LJI() {
        return this.LJIIIIZZ;
    }

    public final String LJII() {
        return this.LJ;
    }

    @Override // com.bytedance.android.live.browser.jsbridge.base.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
