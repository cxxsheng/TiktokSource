package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.groot.questionnaire.c2feed.C2FeedQuestionnaireComponent;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.13DU, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13DU implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C2FeedQuestionnaireComponent a;

    public C13DU(C2FeedQuestionnaireComponent c2FeedQuestionnaireComponent) {
        this.a = c2FeedQuestionnaireComponent;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C2FeedQuestionnaireComponent c2FeedQuestionnaireComponent = this.a;
        Aweme aweme = c2FeedQuestionnaireComponent.e;
        if (aweme != null) {
            c2FeedQuestionnaireComponent.LJJIIJZLJL(aweme);
        }
    }
}
