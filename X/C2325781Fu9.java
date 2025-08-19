package X;

import com.ss.android.ugc.aweme.commerce.sdk.assistant.event.BaseEvent;

/* renamed from: X.1Fu9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2325781Fu9 extends BaseEvent {
    public String LIZLLL;
    public String LJ;
    public String LJFF;
    public String LJI;
    public String LJII;
    public String LJIIIIZZ;
    public String LJIIIZ;
    public String LJIIJ;

    public C2325781Fu9() {
        super("send_llm_success");
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.assistant.event.BaseEvent
    public final void LIZIZ() {
        LIZ(this.LIZLLL, "session_id");
        LIZ(this.LJ, "message_id");
        LIZ(this.LJFF, "raw_query");
        LIZ(this.LJI, "query_text");
        LIZ(this.LJII, "query_type");
        LIZ(this.LJIIIIZZ, "query_text_id");
        LIZ(this.LJIIIZ, "search_result_type");
        LIZ(this.LJIIJ, "search_result_form");
    }
}
