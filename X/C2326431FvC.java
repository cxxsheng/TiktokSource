package X;

import com.ss.android.ugc.aweme.commerce.sdk.assistant.event.BaseEvent;

/* renamed from: X.1FvC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2326431FvC extends BaseEvent {
    public String LIZLLL;
    public String LJ;
    public Integer LJFF;

    public C2326431FvC() {
        super("search_sug_show");
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.assistant.event.BaseEvent
    public final void LIZIZ() {
        LIZ(this.LJ, "session_id");
        LIZ(this.LIZLLL, "raw_query");
        LIZ(this.LJFF, "sug_words_num");
    }
}
