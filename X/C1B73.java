package X;

import com.ss.android.ugc.aweme.ml.video.channel.newarch.card.common.cover.BannerPresenter;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.1B73, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1B73 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ BannerPresenter a;
    public final /* synthetic */ int b;

    public C1B73(BannerPresenter bannerPresenter, int i) {
        this.a = bannerPresenter;
        this.b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.LIZ(this.b);
    }
}
