package X;

import com.ss.android.ugc.aweme.innerpush.api.handler.LocalBaseInnerPushHandler;

/* renamed from: X.1CqM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2246991CqM implements InterfaceC2247051CqS {
    public static final C2246991CqM LIZIZ = new C2246991CqM();

    /* JADX WARN: Type inference failed for: r0v2, types: [X.1CqN] */
    public final C2247001CqN LIZ() {
        if ("share_fission_inner_feed".length() == 0) {
            return null;
        }
        return new LocalBaseInnerPushHandler() { // from class: X.1CqN
            public final String a = "share_fission_inner_feed";

            @Override // com.ss.android.ugc.aweme.innerpush.api.handler.LocalBaseInnerPushHandler
            public final String imcGroup() {
                return "extraordinary";
            }

            @Override // com.ss.android.ugc.aweme.innerpush.api.handler.LocalBaseInnerPushHandler
            public final String imcType() {
                return "activity_page_exclusive";
            }

            @Override // com.ss.android.ugc.aweme.innerpush.api.handler.LocalBaseInnerPushHandler
            public final long templateID() {
                return 20089L;
            }

            @Override // com.ss.android.ugc.aweme.innerpush.api.handler.LocalBaseInnerPushHandler
            public final String templateTag() {
                return "general";
            }

            @Override // com.ss.android.ugc.aweme.innerpush.api.handler.LocalBaseInnerPushHandler
            public final String businessType() {
                return this.a;
            }
        };
    }
}
