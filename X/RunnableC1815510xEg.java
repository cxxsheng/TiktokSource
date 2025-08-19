package X;

import android.view.ViewGroup;
import com.bytedance.android.xferrari.context.XQContext;
import com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0xEg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class RunnableC1815510xEg implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ ViewGroup a;

    public RunnableC1815510xEg(ViewGroup viewGroup) {
        this.a = viewGroup;
    }

    @Override // java.lang.Runnable
    public final void run() {
        XrFeedShareSceneManager.a.getClass();
        if (!XrFeedShareSceneManager.LJJ() || !XrFeedShareSceneManager.LJJIFFI()) {
            this.a.setContentDescription(XQContext.INSTANCE.getContextSecurity().getResources().getString(R.string.__res_0x7f11b9cd));
        }
        this.a.sendAccessibilityEvent(8);
    }
}
