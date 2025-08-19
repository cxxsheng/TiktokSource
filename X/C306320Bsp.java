package X;

import com.bytedance.android.live.browser.jsbridge.base.IParamModel;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.0Bsp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C306320Bsp implements IParamModel {

    @SerializedName("alogs")
    public List<C306330Bsq> LIZ;

    public final List<C306330Bsq> LIZ() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.live.browser.jsbridge.base.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
