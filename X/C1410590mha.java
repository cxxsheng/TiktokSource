package X;

import com.bytedance.android.live.browser.jsbridge.base.IParamModel;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.0mha, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1410590mha implements IParamModel {

    @SerializedName("key")
    public List<String> LIZ;

    @SerializedName("value")
    public List<String> LIZIZ;

    public final List<String> LIZ() {
        return this.LIZ;
    }

    public final List<String> LIZIZ() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.android.live.browser.jsbridge.base.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
