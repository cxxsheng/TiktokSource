package X;

import com.ss.android.ugc.aweme.commerce.sdk.assistant.event.BaseEvent;
import com.xiaomi.mipush.sdk.PushMessageHelper;

/* renamed from: X.1Fsj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2324901Fsj extends BaseEvent {
    public String LIZLLL;
    public String LJ;
    public String LJFF;
    public String LJI;
    public String LJII;
    public String LJIIIIZZ;
    public String LJIIIZ;
    public String LJIIJ;
    public String LJIIJJI;
    public String LJIIL;
    public String LJIILIIL;
    public Long LJIILJJIL;

    public C2324901Fsj() {
        super("show_query_message");
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.assistant.event.BaseEvent
    public final void LIZIZ() {
        LIZ(this.LIZLLL, "session_id");
        LIZ(this.LJ, "sender");
        LIZ(this.LJFF, PushMessageHelper.MESSAGE_TYPE);
        LIZ(this.LJI, "message_id");
        LIZ(this.LJII, "raw_query");
        LIZ(this.LJIIIIZZ, "query_text");
        LIZ(this.LJIIIZ, "query_type");
        LIZ(this.LJIIJ, "query_text_id");
        LIZ(this.LJIIJJI, "search_result_type");
        LIZ(this.LJIIL, "search_result_form");
        LIZ(this.LJIILIIL, "strategy_type");
        LIZ(this.LJIILJJIL, "duration");
    }
}
