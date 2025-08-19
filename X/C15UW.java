package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;
import com.bytedance.common.profilesdk.ProfileManager;

/* renamed from: X.15UW, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15UW extends BaseMetricsEvent {
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public final String g;
    public boolean h;
    public String i;
    public String j;
    public String k;

    public C15UW() {
        super("comment_key_word_show");
        this.a = "";
        this.b = "";
        this.c = "";
        this.d = "";
        this.e = "";
        this.f = "";
        this.g = "";
        this.i = "0";
        this.j = "";
        this.k = "";
    }

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        String str;
        String str2 = this.g;
        InterfaceC330220CqH.LIZ.getClass();
        C330210CqG c330210CqG = C330200CqF.LIZIZ;
        appendParam("comment_entrance", str2, c330210CqG);
        appendParam("page_name", this.a, c330210CqG);
        appendParam("word_name", this.b, c330210CqG);
        appendParam("word_order", this.c, c330210CqG);
        appendParam("comment_num", this.d, c330210CqG);
        appendParam("word_status", this.e, c330210CqG);
        appendParam("tag_type", this.i, c330210CqG);
        appendParam("if_positive", this.f, c330210CqG);
        appendParam("comment_module", null, c330210CqG);
        if (this.h) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        appendParam("is_sku_selected", str);
        appendParam("sku_name", this.j, c330210CqG);
        appendParam("word_id", this.k, c330210CqG);
    }
}
