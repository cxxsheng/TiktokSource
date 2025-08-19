package X;

import com.bytedance.android.live.browser.jsbridge.base.IParamModel;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.0Acf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C270820Acf implements IParamModel {

    @SerializedName("keys")
    public List<Object> LIZ;

    @Override // com.bytedance.android.live.browser.jsbridge.base.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
