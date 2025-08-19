package X;

import Y.AObjectS302S0100000_11;
import android.graphics.Bitmap;
import android.view.animation.AlphaAnimation;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LoadStateManager;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.minigame.merge.miniapp.view.LaunchLoadingView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;

/* renamed from: X.0JEe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public class RunnableC492810JEe implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ Bitmap a;
    public final /* synthetic */ C492870JEk b;

    @Override // java.lang.Runnable
    public final void run() {
        if (this.b.LIZ.getVisibility() != 0) {
            return;
        }
        this.b.LIZ.g.setImageBitmap(this.a);
        BdpLogger.i("LaunchLoadingView", "showLoadingBgIfNeed start 2");
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
        alphaAnimation.setDuration(500L);
        this.b.LIZ.g.startAnimation(alphaAnimation);
        this.b.LIZ.g.setVisibility(0);
        this.b.LIZ.j.setTextColor(-1);
        LaunchLoadingView launchLoadingView = this.b.LIZ;
        launchLoadingView.h.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(launchLoadingView.r.getApplicationContext().getResources(), R.color.__res_0x7f06137b));
        this.b.LIZ.k.setImageResource(R.drawable.__res_0x7f084827);
        LaunchLoadingView launchLoadingView2 = this.b.LIZ;
        launchLoadingView2.o.setBackground(launchLoadingView2.r.getApplicationContext().getDrawable(R.drawable.__res_0x7f0845e7));
        this.b.LIZ.o.setTextColor(-1);
        if (HostAppInfoUtil.getInstance().isDyBasedApp()) {
            AwemePaasTargetUtilsKt.call(new AObjectS302S0100000_11(this, 15));
        }
        this.b.LIZ.l.setImageResource(R.drawable.__res_0x7f084818);
        LaunchLoadingView launchLoadingView3 = this.b.LIZ;
        if (!launchLoadingView3.y) {
            launchLoadingView3.h.setTextColor(-1);
        }
        ((LoadStateManager) this.b.LIZ.r.getService(LoadStateManager.class)).setLoadingBgState("define");
    }

    public RunnableC492810JEe(C492870JEk c492870JEk, Bitmap bitmap) {
        this.b = c492870JEk;
        this.a = bitmap;
    }
}
