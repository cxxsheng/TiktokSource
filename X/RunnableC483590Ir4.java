package X;

import android.app.Application;
import android.app.Dialog;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.event.EcoCoreEvent;
import com.bytedance.bdp.appbase.network.BdpNetworkManager;
import com.bytedance.bdp.appbase.service.protocol.launch.LaunchAppService;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.bdp.bdpbase.util.ProcessUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapphost.game.IUnityGameManagerService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.base.path.PathUtil;
import com.tt.miniapp.util.ProcessUtils;

/* renamed from: X.0Ir4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class RunnableC483590Ir4 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ Dialog a;
    public final /* synthetic */ C0J0G b;

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        C483600Ir5.LIZ(this.b.getAppContext(), "mp_cache_clear_click");
        if (C483280IqZ.LIZIZ == null) {
            C483280IqZ.LIZIZ = new C483430Iqo();
        }
        C483430Iqo c483430Iqo = C483280IqZ.LIZIZ;
        String appId = this.b.getAppContext().getAppInfo().getAppId();
        if (appId != null) {
            try {
                c483430Iqo.LIZJ(this.b.applicationContext, appId);
                BdpNetworkManager.with(this.b.applicationContext).clean(appId);
                IOUtils.clearDir(PathUtil.getAppCookieDir(this.b.applicationContext, appId));
                c483430Iqo.LIZLLL(this.b.applicationContext, appId);
                c483430Iqo.LIZIZ(appId);
                if (this.b.getAppContext().getAppInfo().isSCGame()) {
                    ((IUnityGameManagerService) this.b.getAppContext().getService(IUnityGameManagerService.class)).clearUnityGameCache();
                }
                str = "success";
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.m.tit2.it.ClearCacheMenuItem$2", "ru", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e("ClearCacheMenuItem", e);
            }
        } else {
            str = "fail";
        }
        EcoCoreEvent.Builder builder = EcoCoreEvent.builder("mp_cache_clear_result", this.b.getAppContext(), null, null);
        builder.kv("result", str);
        builder.flush();
        BdpPool.runOnMainQuickly(new Runnable() { // from class: X.0Ir6
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.a.dismiss();
            }
        });
        Application hostApplication = HostAppInfoUtil.getHostApplication();
        if (ProcessUtil.checkProcessExist(hostApplication, hostApplication.getPackageName())) {
            ((LaunchAppService) this.b.getAppContext().getService(LaunchAppService.class)).restartApp(false, "v-console");
            this.b.dismissMenuDialog();
        } else {
            ProcessUtils.killCurrentMiniAppProcess();
        }
    }

    public RunnableC483590Ir4(C0J0G c0j0g, Dialog dialog) {
        this.b = c0j0g;
        this.a = dialog;
    }
}
