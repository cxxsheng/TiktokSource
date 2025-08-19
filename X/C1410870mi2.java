package X;

import com.bytedance.android.live.browser.jsbridge.base.IParamModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0mi2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1410870mi2 implements IParamModel {

    @SerializedName("newWidth")
    public Integer LIZ;

    @SerializedName("newHeight")
    public Integer LIZIZ;

    public final Integer LIZ() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.live.browser.jsbridge.base.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
