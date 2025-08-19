package X;

import com.bytedance.android.live.browser.jsbridge.base.IParamModel;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.0mkH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1412260mkH implements IParamModel {

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public JsonObject LIZ;

    @SerializedName("trackID")
    public String LIZIZ;

    public final JsonObject LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.android.live.browser.jsbridge.base.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
