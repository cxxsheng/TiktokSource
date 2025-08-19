package X;

import com.bytedance.android.live.browser.jsbridge.base.IParamModel;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.0aSL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C939860aSL implements IParamModel {

    @SerializedName("keys")
    public List<String> LIZ;

    public final List<String> LIZ() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.live.browser.jsbridge.base.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
