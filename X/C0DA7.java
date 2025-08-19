package X;

import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0DA7, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DA7 extends AbstractC335680Cz5 {
    public String c;
    public String d;
    public String e;
    public String f;
    public String g;
    public String h;
    public String i;
    public String j;
    public String k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public String f1481m;
    public String n;
    public String o;
    public String p;
    public String q;
    public String r;
    public String s;

    public C0DA7() {
        super("click_add_to_cart");
    }

    @Override // X.AbstractC335680Cz5, com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        super.buildParams();
        InterfaceC330220CqH.LIZ.getClass();
        C330210CqG c330210CqG = C330200CqF.LIZIZ;
        appendParam("product_activity_type", null, c330210CqG);
        appendParam("cash_rebate", this.d, c330210CqG);
        appendParam("cash_rebate_id", this.c, c330210CqG);
        appendParam("page_type", this.e, c330210CqG);
        appendParam("cid", this.f, c330210CqG);
        appendParam("shop_id", this.g, c330210CqG);
        appendParam("base_verified_category", null, c330210CqG);
        appendParam("with_sku", this.h, c330210CqG);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = this.i;
        if (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString == null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject());
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        }
        appendParam("search_params", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, c330210CqG);
        appendParam("previous_page", this.j, c330210CqG);
        appendParam("ecom_group_type", this.k, c330210CqG);
        appendParam("product_id", this.l, c330210CqG);
        String str = this.f1481m;
        if (str != null) {
            appendParam("module_label", str, c330210CqG);
        }
        appendParam("inflow_product_card_mode", this.n);
        appendParam("cost_price", this.o, c330210CqG);
        appendParam("real_price", this.p, c330210CqG);
        appendParam("min_sku_price", this.q, c330210CqG);
        appendParam("max_sku_price", this.r, c330210CqG);
        appendParam("bst_group_type", this.s, c330210CqG);
    }
}
