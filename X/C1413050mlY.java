package X;

import com.bytedance.android.live.browser.jsbridge.base.IParamModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0mlY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1413050mlY implements IParamModel {

    @SerializedName("closeAfterSchema")
    public String LIZ;

    public final String LIZ() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.live.browser.jsbridge.base.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
