package X;

import android.util.Log;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.monitor.BdpAppMonitor;
import com.bytedance.bdp.appbase.titlebar.BdpTitleBar;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0J7P, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0J7P implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ BdpTitleBar a;

    public C0J7P(BdpTitleBar bdpTitleBar) {
        this.a = bdpTitleBar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        BdpTitleBar bdpTitleBar = this.a;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(bdpTitleBar.i, bdpTitleBar.getFeedbackIcon());
        BdpTitleBar bdpTitleBar2 = this.a;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(bdpTitleBar2.i, bdpTitleBar2.getCapsuleContainer());
        C0J7S c0j7sLIZ = C0J7S.c.LIZ(this.a);
        BdpTitleBar bdpTitleBar3 = this.a;
        if (c0j7sLIZ.a.getChildCount() <= 0) {
            try {
                ImageView view = bdpTitleBar3.getFeedbackIcon();
                Intrinsics.checkNotNullParameter(view, "view");
                c0j7sLIZ.a.addView(view);
                LinearLayout view2 = bdpTitleBar3.getCapsuleContainer();
                Intrinsics.checkNotNullParameter(view2, "view");
                c0j7sLIZ.a.addView(view2);
                if (bdpTitleBar3.getCapsuleContainer().indexOfChild(bdpTitleBar3.getMoreIcon()) == -1) {
                    LinearLayout capsuleContainer = bdpTitleBar3.getCapsuleContainer();
                    capsuleContainer.addView(bdpTitleBar3.getMoreIcon());
                    capsuleContainer.addView(bdpTitleBar3.I);
                    capsuleContainer.addView(bdpTitleBar3.f7430J);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.bd.app.tit.BdpTitleBar$applyCapsuleView$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                BdpLogger.e("BdpTitleBar", "applyCapsuleView, error", th);
                BdpAppMonitor.reportError(null, "applyCapsuleView", Log.getStackTraceString(th), null);
            }
        }
    }
}
