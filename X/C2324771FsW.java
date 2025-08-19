package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.event.BaseEvent;

/* renamed from: X.1FsW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2324771FsW extends BaseEvent {
    public String LIZLLL;

    @Override // com.ss.android.ugc.aweme.commerce.sdk.assistant.event.BaseEvent
    public final void LIZIZ() {
        LIZ(this.LIZLLL, "session_id");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C2324771FsW(boolean z) {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ecom_guide_user_agreement_");
        if (z) {
            str = "click";
        } else {
            str = "show";
        }
        sb.append(str);
        super(StringBuilderCache.release(sb));
    }
}
