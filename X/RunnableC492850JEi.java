package X;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpCustomLaunchViewConfig;
import com.bytedance.minigame.merge.app.miniapp.base.helper.MiniAppSchemaParseHelper;
import com.minigame.merge.miniapp.view.LaunchLoadingView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0JEi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class RunnableC492850JEi implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ BdpCustomLaunchViewConfig a;
    public final /* synthetic */ LaunchLoadingView b;

    @Override // java.lang.Runnable
    public final void run() {
        View gameLaunchLoadingView = this.a.getGameLaunchLoadingView();
        if (gameLaunchLoadingView != null) {
            LaunchLoadingView launchLoadingView = this.b;
            launchLoadingView.b = true;
            launchLoadingView.c.setVisibility(4);
            this.b.d.setVisibility(0);
            if (gameLaunchLoadingView.getParent() != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) gameLaunchLoadingView.getParent(), gameLaunchLoadingView);
            }
            this.b.d.addView(gameLaunchLoadingView);
            return;
        }
        LaunchLoadingView launchLoadingView2 = this.b;
        launchLoadingView2.b = false;
        launchLoadingView2.c.setVisibility(0);
        this.b.d.setVisibility(4);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(this.b.i.getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0JEd
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                if (this.a.b.i.getMeasuredHeight() != 0) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(this.a.b.i.getViewTreeObserver(), this);
                    IAppInfo appInfo = this.a.b.r.getAppInfo();
                    int toolbarStyle = MiniAppSchemaParseHelper.INSTANCE.getToolbarStyle(appInfo.getSchemeInfo());
                    LaunchLoadingView launchLoadingView3 = this.a.b;
                    C492880JEl c492880JEl = new C492880JEl(appInfo.getAppName(), appInfo.getIcon(), appInfo.getLoadingBg(), toolbarStyle);
                    if (!launchLoadingView3.b) {
                        C0J9U.LIZLLL(new RunnableC492790JEc(launchLoadingView3, c492880JEl), false);
                    }
                }
            }
        });
    }

    public RunnableC492850JEi(LaunchLoadingView launchLoadingView, BdpCustomLaunchViewConfig bdpCustomLaunchViewConfig) {
        this.b = launchLoadingView;
        this.a = bdpCustomLaunchViewConfig;
    }
}
