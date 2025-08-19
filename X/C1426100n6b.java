package X;

import com.bytedance.android.live.browser.jsbridge.base.IParamModel;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.0n6b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1426100n6b implements IParamModel {

    @SerializedName("item_type")
    public String LIZ;

    @SerializedName("schema")
    public String LIZIZ;

    @SerializedName("item_id")
    public String LIZJ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String LIZLLL;

    public final String LIZ() {
        return this.LIZLLL;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.android.live.browser.jsbridge.base.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
