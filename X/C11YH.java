package X;

import android.content.Intent;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.download.activity.TTDelegateActivity;
import com.bytedance.android.gamecp.download.event.AdEventHandler;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.socialbase.appdownloader.depend.AbsBeforeAppInstallInterceptor;
import com.ss.android.socialbase.appdownloader.depend.IAppInstallInterceptCallback;
import com.ss.android.socialbase.downloader.common.AppStatusManager;
import com.ss.android.socialbase.downloader.model.DownloadInfo;

/* renamed from: X.11YH, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11YH extends AbsBeforeAppInstallInterceptor {
    @Override // com.ss.android.socialbase.appdownloader.depend.AbsBeforeAppInstallInterceptor, com.ss.android.socialbase.downloader.depend.IBizCallback
    public final String getMonitorScene() {
        return "game_promote_download";
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.11YM, X.11YP] */
    @Override // com.ss.android.socialbase.appdownloader.depend.IBeforeAppInstallInterceptor
    public final void intercept(final DownloadInfo downloadInfo, final IAppInstallInterceptCallback iAppInstallInterceptCallback) {
        final ?? r1 = new C11YP() { // from class: X.11YM
            @Override // X.C11YP
            public final void onInstallApp() {
                iAppInstallInterceptCallback.onInterceptFinish();
            }
        };
        C11XA c11xaLJI = C11MF.LIZ.LJI(downloadInfo);
        if (c11xaLJI != null && C11YK.LIZ(c11xaLJI)) {
            C11YP c11yp = new C11YP() { // from class: X.11YL
                @Override // X.C11YP
                public final void onInstallApp() {
                    C11YH c11yh = this.LIZJ;
                    DownloadInfo downloadInfo2 = downloadInfo;
                    C11YP c11yp2 = r1;
                    c11yh.getClass();
                    C11YH.LIZ(downloadInfo2, c11yp2);
                }
            };
            Intent intentLIZ = TTDelegateActivity.LIZ(null);
            intentLIZ.addFlags(268435456);
            intentLIZ.putExtra("type", 9);
            TTDelegateActivity.d = c11yp;
            if (C11XO.LIZ() != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(C11XO.LIZ(), intentLIZ);
                return;
            }
            return;
        }
        LIZ(downloadInfo, r1);
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [X.11YN] */
    public static void LIZ(DownloadInfo downloadInfo, final C11YP c11yp) {
        boolean z;
        final C11XA c11xaLJI = C11MF.LIZ.LJI(downloadInfo);
        int i = C19530111Mi.LIZ;
        boolean z2 = false;
        if (C11X4.LJIILIIL(c11xaLJI).optInt("app_link_opt_switch") != 1) {
            z = false;
        } else {
            z = true;
        }
        if (C11X4.LJIILIIL(c11xaLJI).optInt("app_link_opt_install_switch") == 1) {
            z2 = true;
        }
        if (z && z2) {
            final ?? r4 = new C11YP() { // from class: X.11YN
                @Override // X.C11YP
                public final void onInstallApp() {
                    c11yp.onInstallApp();
                }
            };
            boolean zIsAppForeground = AppStatusManager.getInstance().isAppForeground();
            if (!zIsAppForeground && Build.VERSION.SDK_INT >= 29) {
                C11ZL.LJJIIJZLJL();
            }
            boolean zIsAppForeground2 = AppStatusManager.getInstance().isAppForeground();
            if (!zIsAppForeground && zIsAppForeground2 && c11xaLJI != null) {
                c11xaLJI.LJJJLIIL = true;
            }
            r4.onInstallApp();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AppInstallOptimiseHelper-->isAppForegroundSecond:::");
            sb.append(zIsAppForeground2);
            C11W1.LJ("AppInstallOptimiseHelper", "invoke", StringBuilderCache.release(sb));
            if (!zIsAppForeground2) {
                AppStatusManager.getInstance().registerAppSwitchListener(new AppStatusManager.AppStatusChangeListener() { // from class: X.11YI
                    @Override // com.ss.android.socialbase.downloader.common.AppStatusManager.AppStatusChangeListener
                    public final void onAppBackground() {
                    }

                    @Override // com.ss.android.socialbase.downloader.common.AppStatusManager.AppStatusChangeListener
                    public final void onAppForeground() {
                        C11W1.LJ("AppInstallOptimiseHelper", "invoke", "AppInstallOptimiseHelper-->onAppForeground");
                        AppStatusManager.getInstance().unregisterAppSwitchListener(this);
                        if (!C11ZL.LJJII(c11xaLJI)) {
                            C11XA c11xa = c11xaLJI;
                            c11xa.LJJJJZI = true;
                            C19531211Mt.LIZ.getClass();
                            AdEventHandler.LJIILL(c11xa, "install_delay_invoke");
                            r4.onInstallApp();
                        }
                    }
                });
                return;
            }
            return;
        }
        c11yp.onInstallApp();
    }
}
