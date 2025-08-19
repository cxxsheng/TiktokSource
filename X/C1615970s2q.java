package X;

import com.bytedance.android.live.browser.jsbridge.base.IParamModel;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.0s2q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1615970s2q implements IParamModel {

    @SerializedName("keys")
    public List<String> LIZ;

    @SerializedName("request_from")
    public String LIZIZ;

    public final List<String> LIZ() {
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
