package X;

import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.watchlater.quick.presenter.WatchLaterPageAnimationPresenter;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0LzF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC565100LzF implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ WatchLaterPageAnimationPresenter a;

    public RunnableC565100LzF(WatchLaterPageAnimationPresenter watchLaterPageAnimationPresenter) {
        this.a = watchLaterPageAnimationPresenter;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NextLiveData<Integer> nextLiveData;
        C1499105n8 c1499105n8U = this.a.U();
        if (c1499105n8U != null && (nextLiveData = c1499105n8U.n) != null) {
            nextLiveData.setValue(1);
        }
        this.a.l = null;
    }
}
