package X;

import com.bytedance.android.live.browser.jsbridge.base.IParamModel;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.0mlw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1413290mlw implements IParamModel {

    @SerializedName("eventName")
    public String LIZ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public JsonObject LIZIZ;

    @SerializedName("params")
    public JsonObject LIZJ;

    public final String LIZ() {
        return this.LIZ;
    }

    public final JsonObject LIZIZ() {
        return this.LIZIZ;
    }

    public final JsonObject LIZJ() {
        return this.LIZJ;
    }

    @Override // com.bytedance.android.live.browser.jsbridge.base.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
