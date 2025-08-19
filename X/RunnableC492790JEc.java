package X;

import android.animation.ObjectAnimator;
import android.app.Application;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpCustomUiConfig;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpLoadImageOptions;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService;
import com.bytedance.minigame.merge.appbase.titlebar.AbsBdpTitleBar;
import com.bytedance.minigame.merge.appbase.ui.image.RoundedImageView;
import com.minigame.merge.miniapp.business.ui.BdpTitleBarService;
import com.minigame.merge.miniapp.settings.keys.GameSettings;
import com.minigame.merge.miniapp.view.LaunchLoadingView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0JEc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class RunnableC492790JEc implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C492880JEl a;
    public final /* synthetic */ LaunchLoadingView b;

    @Override // java.lang.Runnable
    public final void run() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-723466);
        LaunchLoadingView launchLoadingView = this.b;
        if (launchLoadingView.y) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) launchLoadingView.i.getLayoutParams();
            this.b.getContext();
            layoutParams.width = (int) C496360JRv.LIZIZ(60.0f);
            this.b.getContext();
            layoutParams.height = (int) C496360JRv.LIZIZ(60.0f);
            this.b.getContext();
            layoutParams.topMargin = (int) C496360JRv.LIZIZ(8.0f);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.b.i, layoutParams);
            RoundedImageView roundedImageView = this.b.i;
            roundedImageView.setCornerRadius(roundedImageView.getHeight() / 2);
            ObjectAnimator objectAnimator = this.b.v.b;
            if (objectAnimator == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mProgressAnimator");
                objectAnimator = null;
            }
            objectAnimator.start();
        } else {
            this.b.i.setCornerRadius((int) (BdpCustomUiConfig.getMicroAppLogoCornerRadiusRatio() * this.b.i.getHeight()));
        }
        if (!TextUtils.isEmpty(this.a.LIZIZ)) {
            BdpLoadImageOptions bdpLoadImageOptions = new BdpLoadImageOptions(this.a.LIZIZ);
            bdpLoadImageOptions.placeholder(gradientDrawable);
            bdpLoadImageOptions.into(this.b.i);
            ((BdpImageService) BdpManager.getInst().getService(BdpImageService.class)).loadImage(this.b.getContext(), bdpLoadImageOptions);
        } else if (this.b.i.getDrawable() == null) {
            this.b.i.setImageDrawable(gradientDrawable);
        }
        if (!TextUtils.isEmpty(this.a.LIZ)) {
            this.b.j.setText(this.a.LIZ);
        }
        BdpTitleBarService.Companion companion = BdpTitleBarService.Companion;
        int i = this.a.LIZLLL;
        boolean zIsGame = this.b.r.getAppInfo().isGame();
        companion.getClass();
        if (i == 1 && zIsGame) {
            this.b.e.setLeftViewState(AbsBdpTitleBar.LeftViewState.BACK2);
            this.b.e.setRightViewVisibility(false);
        }
        LaunchLoadingView launchLoadingView2 = this.b;
        Application applicationContext = launchLoadingView2.r.getApplicationContext();
        JSONObject jSONObjectLIZLLL = C485420Iu1.LIZLLL(GameSettings.BDP_LAUNCH_LOADING_CONFIG, GameSettings.LaunchLoadingConfig.HOST_TIP_ICON);
        if (jSONObjectLIZLLL != null) {
            String strOptString = jSONObjectLIZLLL.optString("micro_game", "");
            if (!TextUtils.isEmpty(strOptString)) {
                BdpLoadImageOptions bdpLoadImageOptions2 = new BdpLoadImageOptions(strOptString);
                bdpLoadImageOptions2.into(launchLoadingView2.n);
                bdpLoadImageOptions2.bitmapLoadCallback(new C492900JEn(launchLoadingView2));
                ((BdpImageService) BdpManager.getInst().getService(BdpImageService.class)).loadImage(applicationContext, bdpLoadImageOptions2);
            }
        }
        LaunchLoadingView launchLoadingView3 = this.b;
        C492880JEl c492880JEl = this.a;
        launchLoadingView3.getClass();
        if (!TextUtils.isEmpty(c492880JEl.LIZJ)) {
            ((BdpImageService) BdpManager.getInst().getService(BdpImageService.class)).getBitmap(c492880JEl.LIZJ, new C492870JEk(launchLoadingView3));
        }
    }

    public RunnableC492790JEc(LaunchLoadingView launchLoadingView, C492880JEl c492880JEl) {
        this.b = launchLoadingView;
        this.a = c492880JEl;
    }
}
