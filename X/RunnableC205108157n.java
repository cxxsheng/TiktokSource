package X;

import com.ss.android.ugc.aweme.notice.api.bean.FollowTabNoticeEvent;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.greenrobot.eventbus.EventBus;

/* renamed from: X.157n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class RunnableC205108157n implements Runnable {
    public static final RunnableC205108157n a = new RunnableC205108157n();
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        EventBus.getDefault().removeStickyEvent(FollowTabNoticeEvent.class);
    }
}
