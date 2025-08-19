package X;

import com.bytedance.android.live.browser.jsbridge.base.IParamModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0mkV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1412400mkV implements IParamModel {

    @SerializedName("schema")
    public String LIZ;

    @SerializedName("params")
    public C1412410mkW LIZIZ;

    public final C1412410mkW LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.live.browser.jsbridge.base.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
