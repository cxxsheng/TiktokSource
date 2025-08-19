package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DIo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C341070DIo extends BaseMetricsEvent {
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
    public final String f1502m;
    public final String n;
    public final String o;
    public final String p;
    public final String q;
    public final String r;
    public final String s;

    /* renamed from: t, reason: collision with root package name */
    public final String f1503t;

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        String str = this.a;
        InterfaceC330220CqH.LIZ.getClass();
        C330210CqG c330210CqG = C330200CqF.LIZIZ;
        appendParam("carrier_source", str, c330210CqG);
        appendParam("page_name", "product_flow_page", c330210CqG);
        appendParam("ecom_type", this.b, c330210CqG);
        appendParam("display_rank", this.c, c330210CqG);
        appendParam("recommend_info", this.d, c330210CqG);
        appendParam("module_label", this.i, c330210CqG);
        appendParam("request_id", this.e, c330210CqG);
        appendParam("page_name", this.f, c330210CqG);
        appendParam("previous_page", this.g, c330210CqG);
        appendParam("group_id", this.h, c330210CqG);
        appendParam("enter_from", this.a, c330210CqG);
        appendParam("chnid", this.j, c330210CqG);
        appendParam("product_id_group", this.k, c330210CqG);
        appendParam("ecom_mall_type", this.l);
        appendParam("inflow_coupon_type", this.f1502m, c330210CqG);
        appendParam("coupon_id", this.n, c330210CqG);
        appendParam("coupon_value", this.o, c330210CqG);
        appendParam("is_category", this.p, c330210CqG);
        appendParam("category_name", this.q, c330210CqG);
        appendParam("resource_id", this.s, c330210CqG);
        appendParam("mall_enter_from", this.f1503t, c330210CqG);
        String str2 = this.r;
        if (str2 != null) {
            appendParam("bsk", str2, c330210CqG);
        }
    }

    public /* synthetic */ C341070DIo(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9) {
        this(str, str2, str3, str4, str5, null, str6, str7, str8, str9, null, null, null, null, null, null, null, null, null, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C341070DIo(String carrierSource, String type, String displayRank, String recommendInfo, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16) {
        super("show_ecom_inflow_card");
        Intrinsics.checkNotNullParameter(carrierSource, "carrierSource");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(displayRank, "displayRank");
        Intrinsics.checkNotNullParameter(recommendInfo, "recommendInfo");
        this.a = carrierSource;
        this.b = type;
        this.c = displayRank;
        this.d = recommendInfo;
        this.e = str;
        this.f = str2;
        this.g = str3;
        this.h = str4;
        this.i = str5;
        this.j = str6;
        this.k = str7;
        this.l = str8;
        this.f1502m = str9;
        this.n = str10;
        this.o = str11;
        this.p = str12;
        this.q = str13;
        this.r = str14;
        this.s = str15;
        this.f1503t = str16;
    }
}
