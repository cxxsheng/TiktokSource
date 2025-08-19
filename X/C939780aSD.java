package X;

import com.bytedance.android.live.browser.jsbridge.base.IParamModel;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.0aSD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C939780aSD implements IParamModel {

    @SerializedName("eventType")
    public String LIZ;

    @SerializedName("businessType")
    public String LIZIZ;

    @SerializedName("productId")
    public String LIZJ;

    @SerializedName("roomId")
    public String LIZLLL;

    @SerializedName("anchorId")
    public String LJ;

    @SerializedName("index")
    public JsonObject LJFF;

    @SerializedName("metric")
    public JsonObject LJI;

    @SerializedName("category")
    public JsonObject LJII;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public JsonObject LJIIIIZZ;

    @SerializedName("step")
    public String LJIIIZ;

    @SerializedName("traceId")
    public String LJIIJ;

    public final String LIZ() {
        return this.LJ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final JsonObject LIZJ() {
        return this.LJII;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public final JsonObject LJ() {
        return this.LJIIIIZZ;
    }

    public final JsonObject LJFF() {
        return this.LJFF;
    }

    public final JsonObject LJI() {
        return this.LJI;
    }

    public final String LJII() {
        return this.LIZJ;
    }

    public final String LJIIIIZZ() {
        return this.LIZLLL;
    }

    public final String LJIIIZ() {
        return this.LJIIIZ;
    }

    public final String LJIIJ() {
        return this.LJIIJ;
    }

    @Override // com.bytedance.android.live.browser.jsbridge.base.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
