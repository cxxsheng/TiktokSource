package X;

import com.ss.android.ugc.aweme.commerce.sdk.assistant.event.BaseEvent;

/* renamed from: X.1Ftw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2325651Ftw extends BaseEvent {
    public String LIZLLL;
    public String LJ;
    public String LJFF;
    public String LJI;
    public String LJII;
    public String LJIIIIZZ;
    public String LJIIIZ;
    public String LJIIJ;
    public String LJIIJJI;
    public Integer LJIIL;
    public Long LJIILIIL;

    public C2325651Ftw() {
        super("receive_llm_text_success");
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.assistant.event.BaseEvent
    public final void LIZIZ() {
        LIZ(this.LJ, "session_id");
        LIZ(this.LJFF, "message_id");
        LIZ(this.LJI, "raw_query");
        LIZ(this.LJII, "query_text");
        LIZ(this.LJIIIIZZ, "query_type");
        LIZ(this.LJIIIZ, "query_text_id");
        LIZ(this.LJIIJ, "search_result_type");
        LIZ(this.LJIIJJI, "search_result_form");
        LIZ(this.LJIIL, "text_length");
        LIZ(this.LJIILIIL, "text_duration");
        LIZ(this.LIZLLL, "card_id");
    }
}
