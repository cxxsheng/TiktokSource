package X;

import com.bytedance.android.live.browser.jsbridge.base.IParamModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0rvs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1611650rvs implements IParamModel {

    @SerializedName("wrdsKey")
    public String LIZ;

    @SerializedName("wrdsSubKey")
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
