package X;

import com.ss.android.ugc.aweme.feed.ui.LiveSkyLightTouchEventFrameLayout;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.08ln, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class RunnableC2255208ln implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ LiveSkyLightTouchEventFrameLayout a;

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a.getNeedIntercept()) {
            CrashlyticsWrapper.log("LiveSkyLightTouchEventFL", "CheckForLongPress");
            this.a.getCallBack().invoke(Float.valueOf(0.0f), Float.valueOf(0.0f));
        }
    }

    public RunnableC2255208ln(LiveSkyLightTouchEventFrameLayout liveSkyLightTouchEventFrameLayout) {
        this.a = liveSkyLightTouchEventFrameLayout;
    }
}
