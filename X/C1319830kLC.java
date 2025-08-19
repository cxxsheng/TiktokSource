package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;

/* renamed from: X.0kLC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1319830kLC implements InterfaceC1319850kLE, InterfaceC1319840kLD {
    public final /* synthetic */ C1319820kLB LIZ;

    @Override // X.InterfaceC2178708Ys
    public final int getPageType() {
        return 0;
    }

    @Override // X.InterfaceC2178708Ys
    public final Aweme getAweme() {
        Aweme aweme = this.LIZ.a.getAweme();
        if (aweme == null) {
            return new Aweme();
        }
        return aweme;
    }

    @Override // X.InterfaceC2178708Ys
    public final String getEnterFrom() {
        String eventType = this.LIZ.c.getEventType();
        if (eventType == null) {
            return "trending_page";
        }
        return eventType;
    }

    public C1319830kLC(C1319820kLB c1319820kLB) {
        this.LIZ = c1319820kLB;
    }
}
