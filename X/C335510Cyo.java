package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;
import java.util.List;

/* renamed from: X.0Cyo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C335510Cyo extends BaseMetricsEvent {
    public List<Long> a;
    public String b;
    public String c;

    public C335510Cyo() {
        super("click_comment_research");
    }

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        String strValueOf = String.valueOf(this.a);
        InterfaceC330220CqH.LIZ.getClass();
        C330210CqG c330210CqG = C330200CqF.LIZIZ;
        appendParam("comment_show_list", strValueOf, c330210CqG);
        appendParam("result", this.b, c330210CqG);
        appendParam("comment_module", this.c, c330210CqG);
    }
}
