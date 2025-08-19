package X;

import Y.ACListenerS48S0100000_11;
import android.content.res.Resources;
import android.view.View;
import android.widget.ImageView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.ILifecycleObserver;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback;
import com.bytedance.minigame.merge.appbase.base.thread.ThreadPools;
import com.bytedance.minigame.merge.appbase.helper.SettingsHelper;
import com.bytedance.scene.Scene;
import com.minigame.merge.miniapp.game.more.MoreGameManager;
import com.minigame.merge.miniapp.game.more.common.MGDataManager;
import com.minigame.merge.miniapp.game.more.v2.PreloadBoxMiniAppABHelper;
import com.minigame.merge.miniapp.titlemenu.MoreMenuHelperService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapphost.AppBrandLogger;

/* renamed from: X.0J4F, reason: invalid class name */
/* loaded from: classes4.dex */
public class C0J4F implements BdpBitmapLoadCallback {
    public final /* synthetic */ ImageView LIZ;
    public final /* synthetic */ C0J4H LIZIZ;
    public final /* synthetic */ C0J4I LIZJ;

    @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback
    public final void onSuccess() {
        Boolean bool = Boolean.TRUE;
        if (bool.equals(this.LIZ.getTag(R.layout.__res_0x7f0d257c))) {
            return;
        }
        this.LIZ.setTag(R.layout.__res_0x7f0d257c, bool);
        if (!((MoreGameManager) this.LIZJ.LIZJ.getService(MoreGameManager.class)).isMGOnlyDialog() && !((MGDataManager) this.LIZJ.LIZJ.getService(MGDataManager.class)).isFixedEntranceHidden()) {
            this.LIZ.setVisibility(0);
            ACListenerS48S0100000_11 aCListenerS48S0100000_11 = new ACListenerS48S0100000_11(this, 33);
            Object parent = this.LIZ.getParent();
            if (parent instanceof View) {
                View view = (View) parent;
                if (view.getTag() == null) {
                    view.setVisibility(0);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, aCListenerS48S0100000_11);
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LIZ, aCListenerS48S0100000_11);
            }
            ((MoreGameManager) this.LIZJ.LIZJ.getService(MoreGameManager.class)).refreshBoxGuide(false);
            C0J4I c0j4i = this.LIZJ;
            C0J4H c0j4h = this.LIZIZ;
            c0j4i.getClass();
            int i = 2;
            if (((Boolean) PreloadBoxMiniAppABHelper.LIZIZ.getValue()).booleanValue()) {
                String str = c0j4h.LJII;
                String str2 = c0j4h.LJIIIIZZ;
                if (!"microgame".equals(str2)) {
                    i = 1;
                }
                C483820IrR.LIZIZ().hostPreloadBoxMiniApp(str, str2, i);
            } else if (c0j4h.LJIIZILJ) {
                String str3 = c0j4h.LJII;
                String str4 = c0j4h.LJIIIIZZ;
                if (!"microgame".equals(str4)) {
                    i = 1;
                }
                C483820IrR.LIZIZ().hostPreloadMiniApp(str3, str4, i);
            }
            if (!this.LIZJ.LIZLLL) {
                this.LIZJ.LIZLLL = true;
                BdpAppContext bdpAppContext = this.LIZJ.LIZJ;
                C482310Ip0.LJJJJL(bdpAppContext, bdpAppContext.getAppInfo().getAppId(), this.LIZJ.LIZJ.getAppInfo().getTtId(), this.LIZJ.LIZJ.getAppInfo().getAppName(), "small_house");
                final BdpAppContext bdpAppContext2 = this.LIZJ.LIZJ;
                C0J4H c0j4h2 = this.LIZIZ;
                final String str5 = c0j4h2.LJII;
                final String str6 = c0j4h2.LJIILL;
                final String hostSettingsScene = SettingsHelper.INSTANCE.getHostSettingsScene("in_mp");
                C0J9U.LJFF(new Runnable() { // from class: X.0IzB
                    public CallbackRunnable _d_p;
                    public final /* synthetic */ String b = "micro_app";
                    public final /* synthetic */ String e = "in_mp";
                    public final /* synthetic */ String f = "fixed";

                    @Override // java.lang.Runnable
                    public final void run() {
                        C473260IaP c473260IaPLIZ = C0IZ9.LIZ("mp_show", bdpAppContext2, null, null);
                        c473260IaPLIZ.LIZ.kv("_param_for_special", this.b);
                        c473260IaPLIZ.LIZ.kv("mp_id", str5);
                        c473260IaPLIZ.LIZ.kv("mp_name", str6);
                        c473260IaPLIZ.LIZ.kv("launch_from", this.e);
                        c473260IaPLIZ.LIZ.kv("location", this.f);
                        c473260IaPLIZ.LIZ.kv(Scene.SCENE_SERVICE, hostSettingsScene);
                        c473260IaPLIZ.LIZ();
                    }
                }, ThreadPools.backGround(), true);
            }
            this.LIZJ.LIZJ.addLifeObserver(new ILifecycleObserver() { // from class: X.0J4G
                @Override // com.bytedance.bdp.appbase.base.bdptask.ILifecycleObserver
                public final void stateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_RESUME) {
                        C0J4I c0j4i2 = this.a.LIZJ;
                        if (c0j4i2.LJ) {
                            c0j4i2.LJ = false;
                        } else {
                            BdpAppContext bdpAppContext3 = c0j4i2.LIZJ;
                            C482310Ip0.LJJJJL(bdpAppContext3, bdpAppContext3.getAppInfo().getAppId(), this.a.LIZJ.LIZJ.getAppInfo().getTtId(), this.a.LIZJ.LIZJ.getAppInfo().getAppName(), "small_house");
                        }
                    }
                }
            });
            ((MoreMenuHelperService) this.LIZJ.LIZJ.getService(MoreMenuHelperService.class)).preloadFollowAwemeModel();
            BdpLogger.i("_MG_B.Helper", "trySetupFixedView: viewShow");
        }
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback
    public final void onFail(Exception exc) throws Resources.NotFoundException {
        if (this.LIZ.getTag(R.layout.__res_0x7f0d257c) == null) {
            this.LIZ.setTag(R.layout.__res_0x7f0d257c, Boolean.FALSE);
            this.LIZJ.LIZ(this.LIZ);
        } else {
            AppBrandLogger.w("_MG_B.Helper", "trySetupFixedView: onFail");
        }
    }

    public C0J4F(C0J4I c0j4i, ImageView imageView, C0J4H c0j4h) {
        this.LIZJ = c0j4i;
        this.LIZ = imageView;
        this.LIZIZ = c0j4h;
    }
}
