package X;

import com.bytedance.android.live.browser.jsbridge.base.IParamModel;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.0QHk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C672010QHk implements IParamModel {

    @SerializedName(MiPushMessage.KEY_MESSAGE_TYPE)
    public String LIZ;

    @SerializedName("definition")
    public String LIZIZ;

    @SerializedName("messageMethod")
    public String LIZJ;

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.live.browser.jsbridge.base.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
