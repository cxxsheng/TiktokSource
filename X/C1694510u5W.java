package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.payment.feedrefresh.base.TicketEntrance;
import com.ss.android.ugc.aweme.payment.util.PaymentTeaPerformanceEntBillTimeOutSettings;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;

/* renamed from: X.0u5W, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1694510u5W {
    public final String LIZ;
    public final TicketEntrance LIZIZ;
    public final Aweme LIZJ;
    public final FeedParam LIZLLL;
    public final String LJ;
    public final boolean LJFF;
    public final long LJI;
    public long LJII;
    public int LJIIIIZZ;
    public Job LJIIIZ;

    public final EventMapBuilder LIZ() {
        String eventType;
        String previousPage;
        String playletFromGroupId;
        C03O8 c03o8 = new C03O8();
        Aweme aweme = this.LIZJ;
        if (aweme != null) {
            c03o8.LIZ(new C1692920u2x(aweme, "EntBillVisitReportTask"));
            c03o8.LIZ(new C1692870u2s(this.LIZJ, "EntBillVisitReportTask"));
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam(c03o8.LIZIZ());
        FeedParam feedParam = this.LIZLLL;
        String fromGroupId = null;
        if (feedParam != null) {
            eventType = feedParam.getEventType();
        } else {
            eventType = null;
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", eventType);
        FeedParam feedParam2 = this.LIZLLL;
        if (feedParam2 != null) {
            previousPage = feedParam2.getPreviousPage();
        } else {
            previousPage = null;
        }
        eventMapBuilderNewBuilder.appendParam("previous_page", previousPage);
        Aweme aweme2 = this.LIZJ;
        if (aweme2 != null && (playletFromGroupId = aweme2.getPlayletFromGroupId()) != null) {
            fromGroupId = playletFromGroupId;
        } else {
            FeedParam feedParam3 = this.LIZLLL;
            if (feedParam3 != null) {
                fromGroupId = feedParam3.getFromGroupId();
            }
        }
        eventMapBuilderNewBuilder.appendParam("from_group_id", fromGroupId);
        eventMapBuilderNewBuilder.appendParam("is_have_coupon", C1692800u2l.LIZ(this.LIZJ) ? 1 : 0);
        return eventMapBuilderNewBuilder;
    }

    public final void LIZIZ(int i, String str) {
        String eventType;
        FeedParam feedParam = this.LIZLLL;
        if (feedParam != null) {
            eventType = feedParam.getEventType();
        } else {
            eventType = null;
        }
        EventMapBuilder eventMapBuilderLIZ = LIZ();
        eventMapBuilderLIZ.appendParam("ticket_entrance", this.LIZIZ.getType());
        eventMapBuilderLIZ.appendParam("client_session_id", this.LIZ);
        eventMapBuilderLIZ.appendParam("show_status", 0);
        eventMapBuilderLIZ.appendParam("error_code", i);
        eventMapBuilderLIZ.appendParam("error_msg", str);
        eventMapBuilderLIZ.appendParam("is_live_init", Boolean.valueOf(this.LJFF));
        eventMapBuilderLIZ.appendParam("page_name", this.LJ);
        C1697090u9g.LJIILJJIL(eventType, "ce_paidcontent_click_orderpage_status", eventMapBuilderLIZ.builder(), this.LIZJ, null);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reportBillVisitFail[");
        sb.append(this.LIZ);
        sb.append("] code=");
        sb.append(i);
        sb.append(", msg=");
        sb.append(str);
        ALog.e("PaymentTeaPerformance", StringBuilderCache.release(sb));
    }

    public C1694510u5W(String clientSessionId, TicketEntrance ticketEntrance, Aweme aweme, FeedParam feedParam, String str, boolean z) {
        Intrinsics.checkNotNullParameter(clientSessionId, "clientSessionId");
        Intrinsics.checkNotNullParameter(ticketEntrance, "ticketEntrance");
        this.LIZ = clientSessionId;
        this.LIZIZ = ticketEntrance;
        this.LIZJ = aweme;
        this.LIZLLL = feedParam;
        this.LJ = str;
        this.LJFF = z;
        this.LJI = ((Number) PaymentTeaPerformanceEntBillTimeOutSettings.LIZ.getValue()).longValue();
    }
}
