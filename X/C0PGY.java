package X;

import com.bytedance.android.live.browser.jsbridge.base.IParamModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0PGY, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PGY implements IParamModel {

    @SerializedName("chainLength")
    public Integer LIZ;

    @SerializedName("isDomainStandard")
    public Boolean LIZIZ;

    public final Integer LIZ() {
        return this.LIZ;
    }

    public final Boolean LIZIZ() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.android.live.browser.jsbridge.base.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
