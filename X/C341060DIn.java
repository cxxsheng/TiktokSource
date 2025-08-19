package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DIn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C341060DIn extends BaseMetricsEvent {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final String i;
    public final String j;
    public final String k;
    public final String l;

    /* renamed from: m, reason: collision with root package name */
    public final String f1500m;
    public final String n;
    public final String o;
    public final String p;
    public final String q;
    public final String r;
    public final String s;

    /* renamed from: t, reason: collision with root package name */
    public final String f1501t;
    public final String u;
    public final Integer v;
    public final String w;
    public final String x;

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        String string;
        String str = this.a;
        InterfaceC330220CqH.LIZ.getClass();
        C330210CqG c330210CqG = C330200CqF.LIZIZ;
        appendParam("carrier_source", str, c330210CqG);
        appendParam("page_name", "product_flow_page", c330210CqG);
        appendParam("ecom_type", this.b, c330210CqG);
        appendParam("display_rank", this.c, c330210CqG);
        appendParam("click_area", this.d, c330210CqG);
        appendParam("recommend_info", this.e, c330210CqG);
        appendParam("module_label", this.i, c330210CqG);
        appendParam("request_id", this.f, c330210CqG);
        appendParam("page_name", this.g, c330210CqG);
        appendParam("enter_from", this.a, c330210CqG);
        appendParam("group_id", this.k, c330210CqG);
        appendParam("previous_page", this.h, c330210CqG);
        appendParam("chnid", this.j, c330210CqG);
        appendParam("product_id", this.l, c330210CqG);
        String str2 = this.p;
        if (str2 != null) {
            appendParam("btm_id", str2, c330210CqG);
        }
        appendParam("coupon_id", this.f1500m, c330210CqG);
        appendParam("coupon_value", this.n, c330210CqG);
        appendParam("inflow_coupon_type", this.o, c330210CqG);
        appendParam("ecom_mall_type", this.q);
        appendParam("is_category", this.r, c330210CqG);
        appendParam("category_name", this.s, c330210CqG);
        String str3 = this.f1501t;
        if (str3 != null) {
            appendParam("product_id_group", str3, c330210CqG);
        }
        String str4 = this.u;
        if (str4 != null) {
            appendParam("bsk", str4, c330210CqG);
        }
        Integer num = this.v;
        if (num == null || (string = num.toString()) == null) {
            string = "0";
        }
        appendParam("is_inflow_auto_expand", string);
        appendParam("resource_id", this.w, c330210CqG);
        appendParam("mall_enter_from", this.x, c330210CqG);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C341060DIn(String carrierSource, String ecomType, String displayRank, String clickArea, String recommendInfo, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, Integer num, String str16, String str17, int i) {
        super("click_ecom_inflow_card");
        String str18 = str9;
        String str19 = str8;
        String str20 = str7;
        String str21 = str6;
        String str22 = str5;
        String str23 = str4;
        String str24 = str3;
        String str25 = str2;
        String str26 = str17;
        String str27 = str16;
        Integer num2 = num;
        String str28 = str15;
        String str29 = str14;
        String str30 = str13;
        String str31 = str12;
        String str32 = str11;
        String str33 = str10;
        String str34 = (i & 32) != 0 ? null : str;
        str25 = (i & 128) != 0 ? null : str25;
        str24 = (i & 256) != 0 ? null : str24;
        str23 = (i & 512) != 0 ? null : str23;
        str22 = (i & 1024) != 0 ? null : str22;
        str21 = (i & 2048) != 0 ? null : str21;
        str20 = (i & 4096) != 0 ? null : str20;
        str19 = (i & 8192) != 0 ? null : str19;
        str18 = (i & 16384) != 0 ? null : str18;
        str33 = (32768 & i) != 0 ? null : str33;
        str32 = (65536 & i) != 0 ? null : str32;
        str31 = (131072 & i) != 0 ? null : str31;
        str30 = (262144 & i) != 0 ? null : str30;
        str29 = (524288 & i) != 0 ? null : str29;
        str28 = (1048576 & i) != 0 ? null : str28;
        num2 = (2097152 & i) != 0 ? null : num2;
        str27 = (4194304 & i) != 0 ? null : str27;
        str26 = (i & 8388608) != 0 ? null : str26;
        Intrinsics.checkNotNullParameter(carrierSource, "carrierSource");
        Intrinsics.checkNotNullParameter(ecomType, "ecomType");
        Intrinsics.checkNotNullParameter(displayRank, "displayRank");
        Intrinsics.checkNotNullParameter(clickArea, "clickArea");
        Intrinsics.checkNotNullParameter(recommendInfo, "recommendInfo");
        this.a = carrierSource;
        this.b = ecomType;
        this.c = displayRank;
        this.d = clickArea;
        this.e = recommendInfo;
        this.f = str34;
        this.g = null;
        this.h = str25;
        this.i = str24;
        this.j = str23;
        this.k = str22;
        this.l = str21;
        this.f1500m = str20;
        this.n = str19;
        this.o = str18;
        this.p = str33;
        this.q = str32;
        this.r = str31;
        this.s = str30;
        this.f1501t = str29;
        this.u = str28;
        this.v = num2;
        this.w = str27;
        this.x = str26;
    }
}
