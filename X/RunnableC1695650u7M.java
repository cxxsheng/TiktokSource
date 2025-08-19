package X;

import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.playlet.commonfeed.PlaySelectPresenter;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0u7M, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class RunnableC1695650u7M implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ PlaySelectPresenter a;
    public final /* synthetic */ VideoItemParams b;

    public RunnableC1695650u7M(PlaySelectPresenter playSelectPresenter, VideoItemParams videoItemParams) {
        this.a = playSelectPresenter;
        this.b = videoItemParams;
    }

    @Override // java.lang.Runnable
    public final void run() {
        PlaySelectPresenter playSelectPresenter = this.a;
        if (playSelectPresenter.e) {
            return;
        }
        playSelectPresenter.e = true;
        C1693410u3k.LIZ(this.b);
    }
}
