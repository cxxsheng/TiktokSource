package X;

import com.bytedance.android.live.browser.jsbridge.base.IParamModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0mi3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1410880mi3 implements IParamModel {

    @SerializedName("episodeProcess")
    public Integer LIZ;

    public final Integer LIZ() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.live.browser.jsbridge.base.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
