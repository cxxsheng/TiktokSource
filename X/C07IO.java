package X;

import com.bytedance.android.live.browser.jsbridge.base.IParamModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.07IO, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07IO implements IParamModel {

    @SerializedName("episodeId")
    public String LIZ;

    @Override // com.bytedance.android.live.browser.jsbridge.base.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
