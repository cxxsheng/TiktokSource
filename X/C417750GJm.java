package X;

import com.ss.android.ugc.aweme.innerpush.api.handler.LocalBaseInnerPushHandler;

/* renamed from: X.0GJm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C417750GJm extends LocalBaseInnerPushHandler {
    public static final C417750GJm a = new C417750GJm();

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.LocalBaseInnerPushHandler
    public final String businessType() {
        return "ai_creation_queue";
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.LocalBaseInnerPushHandler
    public final String imcGroup() {
        return "subscription_reminder";
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.LocalBaseInnerPushHandler
    public final String imcType() {
        return "appointment_remind";
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.LocalBaseInnerPushHandler
    public final long templateID() {
        return 18167L;
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.LocalBaseInnerPushHandler
    public final String templateTag() {
        return "general";
    }
}
