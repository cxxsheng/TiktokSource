package X;

import com.bytedance.android.live.browser.jsbridge.base.IParamModel;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.0o0B, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1460560o0B implements IParamModel {

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String LIZ;

    @SerializedName("color")
    public String LIZIZ;

    @SerializedName("isFold")
    public Boolean LIZJ;

    @SerializedName("isSkipWait")
    public Boolean LIZLLL;

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final Boolean LIZJ() {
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
