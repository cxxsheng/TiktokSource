package X;

import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.vmsdk.VmSdkSetting;

/* renamed from: X.0DHg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C340730DHg extends C340680DHb {
    public String C1;
    public String C2;
    public Integer G2;
    public String H2;
    public String L1;
    public String P1;
    public String P2;
    public String T1;
    public String V1;
    public String b2;
    public String g2;
    public String p2;
    public String u2;
    public String v2;
    public final String x1;
    public String x2;
    public String y1;
    public String y2;
    public String H1 = "0";
    public final String T2 = "click_product";

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final String getCheckScene() {
        return this.T2;
    }

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final String getCheckScriptPath() {
        return VmSdkSetting.getECOM_VMSDK_RESOURCES_CONFIG().LJIILIIL();
    }

    @Override // X.C340680DHb, com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        String string;
        super.buildParams();
        String str = this.x1;
        InterfaceC330220CqH.LIZ.getClass();
        C330210CqG c330210CqG = C330200CqF.LIZIZ;
        appendParam("ecom_type", str, c330210CqG);
        String str2 = this.C1;
        if (str2 != null) {
            appendParam("share_content", str2, c330210CqG);
        }
        String str3 = this.y1;
        if (str3 != null) {
            appendParam("share_object", str3, c330210CqG);
        }
        appendParam("is_show_inflow_video", this.H1, c330210CqG);
        appendParam("inflow_recommend_type", this.L1, c330210CqG);
        appendParam("inflow_product_card_mode", this.P1);
        appendParam("module_label", this.v, c330210CqG);
        appendParam("cost_price", this.T1, c330210CqG);
        appendParam("real_price", this.V1, c330210CqG);
        appendParam("min_sku_price", this.b2, c330210CqG);
        appendParam("max_sku_price", this.g2, c330210CqG);
        appendParam("display_rank", this.w, c330210CqG);
        appendParam("user_type", this.p2, c330210CqG);
        appendParam("coupon_name", this.u2, c330210CqG);
        appendParam("new_gift_type", this.v2, c330210CqG);
        appendParam("discount_activity_type", this.x2, c330210CqG);
        appendParam("discount_activity_id", this.y2, c330210CqG);
        appendParam("price_type", this.C2, c330210CqG);
        Integer num = this.G2;
        if (num == null || (string = num.toString()) == null) {
            string = "0";
        }
        appendParam("is_inflow_auto_expand", string);
        if (ECSettingKeys.getENABLE_STANDARD_TRACK_PARAMS_REFACTOR()) {
            appendParam("standard_track_param", this.H2, c330210CqG);
            appendParam("standard_product_marketing_param", this.P2, c330210CqG);
        }
    }

    public C340730DHg(String str) {
        this.x1 = str;
    }
}
