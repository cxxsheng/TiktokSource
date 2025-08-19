package X;

import com.bytedance.android.live.browser.jsbridge.base.IParamModel;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;

/* renamed from: X.0mpO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1415430mpO implements IParamModel {

    @SerializedName(MiPushMessage.KEY_TOPIC)
    public List<C1415440mpP> LIZ;

    public final List<C1415440mpP> LIZ() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.live.browser.jsbridge.base.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
