package X;

import com.ss.android.ugc.aweme.dislike.presenter.FeedDislikeBasePresenter;
import com.ss.android.ugc.aweme.feed.event.DeleteAwemeEvent;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.086E, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C086E implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ Aweme a;
    public final /* synthetic */ FeedDislikeBasePresenter b;

    public C086E(Aweme aweme, FeedDislikeBasePresenter feedDislikeBasePresenter) {
        this.a = aweme;
        this.b = feedDislikeBasePresenter;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Aweme aweme = this.a;
        String eventType = this.b.LJJIZ().getEventType();
        if (eventType == null) {
            eventType = "";
        }
        EventBusWrapper.post(new DeleteAwemeEvent(aweme, eventType, this.b.LJJJJLL()));
    }
}
