package X;

import com.bytedance.android.live.browser.jsbridge.base.IParamModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0mj2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1411490mj2 implements IParamModel {

    @SerializedName("commonInteraction")
    public C1411510mj4 LIZ;

    public final C1411510mj4 LIZ() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.live.browser.jsbridge.base.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
