package X;

import com.ss.android.ugc.aweme.commerce.sdk.assistant.event.BaseEvent;

/* renamed from: X.1Fv9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2326401Fv9 extends BaseEvent {
    public String LIZLLL;
    public String LJ;
    public String LJFF;
    public String LJI;
    public Integer LJII;

    public C2326401Fv9() {
        super("search_sug_word_click");
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.assistant.event.BaseEvent
    public final void LIZIZ() {
        LIZ(this.LJ, "session_id");
        LIZ(this.LIZLLL, "raw_query");
        LIZ(this.LJFF, "sug_text");
        LIZ(this.LJI, "sug_id");
        LIZ(this.LJII, "sug_position");
    }
}
