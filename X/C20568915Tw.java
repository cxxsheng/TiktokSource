package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.15Tw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20568915Tw extends BaseMetricsEvent {
    public static String p = "全部";
    public static final Set<Long> q = new LinkedHashSet();
    public static final String r = "top_tab";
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
    public String k;
    public final String l;

    /* renamed from: m, reason: collision with root package name */
    public String f4178m;
    public final String n;
    public final String o;

    public C20568915Tw() {
        super("comment_card_duration");
        this.a = "";
        this.b = "";
        this.c = "";
        this.d = "";
        this.e = "";
        this.f = "";
        this.g = "";
        this.h = "";
        this.i = "";
        this.j = "";
        this.k = "0";
        this.l = "";
        this.f4178m = "";
        this.n = "";
        this.o = "";
    }

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        InterfaceC330220CqH.LIZ.getClass();
        C330210CqG c330210CqG = C330200CqF.LIZIZ;
        appendParam("page_name", "product_detail", c330210CqG);
        appendParam("source_page", "product_detail", c330210CqG);
        appendParam("enter_method", this.c, c330210CqG);
        appendParam("author_id", this.a, c330210CqG);
        appendParam("group_id", this.b, c330210CqG);
        appendParam("follow_status", this.d, c330210CqG);
        appendParam("commodity_id", this.e, c330210CqG);
        appendParam("product_id", this.f, c330210CqG);
        appendParam("commodity_type", this.g, c330210CqG);
        appendParam("carrier_source", this.h, c330210CqG);
        appendParam("source_method", this.i, c330210CqG);
        appendParam("entrance_info", this.j, c330210CqG);
        appendParam("duration", this.k, c330210CqG);
        appendParam("comment_entrance", this.l, c330210CqG);
        appendParam("comment_tag", this.f4178m, c330210CqG);
        appendParam("search_id", this.n, c330210CqG);
        appendParam("comment_module", this.o, c330210CqG);
        Set<Long> set = q;
        appendParam("comment_show_list", CollectionsKt___CollectionsKt.toList(set).toString(), c330210CqG);
        set.clear();
    }
}
