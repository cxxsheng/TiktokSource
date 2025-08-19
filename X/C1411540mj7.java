package X;

import com.bytedance.android.live.browser.jsbridge.base.IParamModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0mj7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1411540mj7 implements IParamModel {

    @SerializedName("errorMsg")
    public String LIZ;

    @SerializedName("trackID")
    public String LIZIZ;

    public final String LIZ() {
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
