package X;

import com.bytedance.android.live.browser.jsbridge.base.IParamModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0mjL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1411680mjL implements IParamModel {

    @SerializedName("msgContent")
    public String LIZ;

    @SerializedName("pushDetail")
    public String LIZIZ;

    @SerializedName("inviteToken")
    public String LIZJ;

    @SerializedName("userId")
    public String LIZLLL;

    @SerializedName("secUid")
    public String LJ;

    public final String LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZLLL;
    }

    @Override // com.bytedance.android.live.browser.jsbridge.base.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
