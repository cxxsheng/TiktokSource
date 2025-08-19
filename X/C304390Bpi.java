package X;

import com.bytedance.android.live.browser.jsbridge.base.IParamModel;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;

/* renamed from: X.0Bpi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C304390Bpi implements IParamModel {

    @SerializedName("mode")
    public Integer LIZ;

    @SerializedName("position")
    public Integer LIZIZ;

    @SerializedName("after_follow")
    public Boolean LIZJ;

    @SerializedName("source_page")
    public String LIZLLL;

    @SerializedName("apply_source")
    public Integer LJ;

    @SerializedName("click_source")
    public String LJFF;

    @SerializedName("paid_count")
    public Integer LJI;

    @SerializedName("limit_time")
    public Integer LJII;

    @SerializedName(MiPushCommandMessage.KEY_REASON)
    public String LJIIIIZZ;

    @SerializedName("use_member_benefits")
    public Boolean LJIIIZ;

    @SerializedName("member_discount_amount")
    public Integer LJIIJ;

    public final Integer LIZ() {
        return this.LJII;
    }

    public final Integer LIZIZ() {
        return this.LJIIJ;
    }

    public final Integer LIZJ() {
        return this.LJI;
    }

    public final String LIZLLL() {
        return this.LJIIIIZZ;
    }

    public final Boolean LJ() {
        return this.LJIIIZ;
    }

    @Override // com.bytedance.android.live.browser.jsbridge.base.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
