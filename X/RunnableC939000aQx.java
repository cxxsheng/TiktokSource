package X;

import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.live.extend.FeedLiveBottomExtendPresenter;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.Disposable;

/* renamed from: X.0aQx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class RunnableC939000aQx implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ FeedLiveBottomExtendPresenter a;

    public RunnableC939000aQx(FeedLiveBottomExtendPresenter feedLiveBottomExtendPresenter) {
        this.a = feedLiveBottomExtendPresenter;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FeedLiveBottomExtendPresenter feedLiveBottomExtendPresenter = this.a;
        feedLiveBottomExtendPresenter.v = null;
        ViewGroup viewGroupLJJJLIIL = feedLiveBottomExtendPresenter.LJJJLIIL();
        if (viewGroupLJJJLIIL != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroupLJJJLIIL);
        }
        ViewGroup viewGroupLJJJLIIL2 = this.a.LJJJLIIL();
        if (viewGroupLJJJLIIL2 != null) {
            viewGroupLJJJLIIL2.setVisibility(8);
        }
        Disposable disposable = this.a.x;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = this.a.y;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        EventBusWrapper.unregister(this.a);
        this.a.f11022t = 0L;
    }
}
