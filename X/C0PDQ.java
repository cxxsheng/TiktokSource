package X;

import com.bytedance.android.live.browser.jsbridge.base.IParamModel;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.0PDQ, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PDQ implements IParamModel {

    @SerializedName("container_id")
    public String LIZ;

    @SerializedName("url")
    public String LIZIZ;

    @SerializedName("position")
    public String LIZJ;

    @SerializedName("payload")
    public String LIZLLL;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String LJ;

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LJ;
    }

    public final String LIZJ() {
        return this.LIZLLL;
    }

    public final String LIZLLL() {
        return this.LIZJ;
    }

    public final String LJ() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.android.live.browser.jsbridge.base.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
