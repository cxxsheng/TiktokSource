package X;

import com.bytedance.android.live.browser.jsbridge.base.IParamModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0sKu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1627170sKu implements IParamModel {

    @SerializedName("id")
    public Integer LIZ;

    @SerializedName("strategy")
    public Integer LIZIZ;

    @SerializedName("showTime")
    public Long LIZJ;

    @SerializedName("type")
    public String LIZLLL;

    public final Long LIZ() {
        return this.LIZJ;
    }

    public final Integer LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZLLL;
    }

    @Override // com.bytedance.android.live.browser.jsbridge.base.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
