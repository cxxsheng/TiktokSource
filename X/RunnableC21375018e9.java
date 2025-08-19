package X;

import com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdLogger;
import com.ss.android.ad.splash.parallax.SplashParallaxStyleView;
import com.ss.android.ugc.aweme.ad.feed.twist.FeedTwistComponent;
import com.ss.android.ugc.aweme.ad.feed.twist.settings.DisableTopViewTwistOptSettings;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.18e9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class RunnableC21375018e9 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ FeedTwistComponent a;

    public RunnableC21375018e9(FeedTwistComponent feedTwistComponent) {
        this.a = feedTwistComponent;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (!DisableTopViewTwistOptSettings.LIZ() && !this.a.LJJLIIIJJIZ()) {
            SplashAdLogger.SHOW.i(this.a.A, "tryShowTwist canResume false");
            return;
        }
        FeedTwistComponent feedTwistComponent = this.a;
        SplashParallaxStyleView splashParallaxStyleView = feedTwistComponent.E;
        if (splashParallaxStyleView != null) {
            SplashAdLogger.SHOW.i(feedTwistComponent.A, "tryShowTwist showRunnable");
            splashParallaxStyleView.LIZJ();
            feedTwistComponent.LJJLJLI();
        }
    }
}
