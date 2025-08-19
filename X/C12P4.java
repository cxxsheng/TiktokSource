package X;

import android.content.Intent;
import android.content.pm.PackageInstaller;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.dsp.common.utils.MusicKVUtils;
import com.ss.android.ugc.aweme.dsp.download.LunaAPKDownloadStatus;
import com.ss.android.ugc.aweme.dsp.download.LunaDownloadDelegate;
import com.ss.android.ugc.aweme.dsp.download.LunaDownloadUtils;
import com.ss.android.ugc.aweme.dsp.luna.install.page.LunaCustomInstallActivity;
import com.ss.android.ugc.aweme.dsp.luna.install.session.LunaSessionInstallManager;
import com.ss.android.ugc.aweme.dsp.luna.install.session.LunaSessionInstaller;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import org.json.JSONException;

/* renamed from: X.12P4, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12P4 extends PackageInstaller.SessionCallback {
    public final int LIZ;
    public final String LIZIZ;
    public boolean LIZJ;

    @Override // android.content.pm.PackageInstaller.SessionCallback
    public final void onActiveChanged(int i, boolean z) {
    }

    @Override // android.content.pm.PackageInstaller.SessionCallback
    public final void onBadgingChanged(int i) {
    }

    @Override // android.content.pm.PackageInstaller.SessionCallback
    public final void onCreated(int i) {
    }

    public C12P4(int i, String str) {
        this.LIZ = i;
        this.LIZIZ = str;
    }

    @Override // android.content.pm.PackageInstaller.SessionCallback
    public final void onFinished(int i, boolean z) {
        Object objValueOf;
        C12OV c12ov;
        C2196311Aqo c2196311Aqo;
        if (i == this.LIZ) {
            try {
                AppContextManager appContextManager = AppContextManager.INSTANCE;
                final Intent intent = new Intent(appContextManager.getApplicationContext(), (Class<?>) LunaCustomInstallActivity.class);
                intent.addFlags(268435456);
                LunaDownloadUtils lunaDownloadUtils = LunaDownloadUtils.LIZ;
                LunaDownloadDelegate lunaDownloadDelegate = LunaDownloadUtils.LJI;
                if (lunaDownloadDelegate != null && (c12ov = lunaDownloadDelegate.LJFF) != null && (c2196311Aqo = c12ov.LIZ) != null) {
                    intent.putExtra("custom_install_log_extra", C2196301Aqn.LIZ(c2196311Aqo));
                }
                if (!z) {
                    TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    QmiHandler.setName2(transmitHandler, "InstallSessionCallback_onFinished");
                    objValueOf = Boolean.valueOf(transmitHandler.postDelayed(new Runnable() { // from class: X.12P5
                        public CallbackRunnable _d_p;

                        /* JADX WARN: Code restructure failed: missing block: B:10:0x0027, code lost:
                        
                            if (kotlin.jvm.internal.Intrinsics.areEqual(r1, r0) != false) goto L11;
                         */
                        @Override // java.lang.Runnable
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final void run() throws org.json.JSONException {
                            /*
                                r11 = this;
                                android.content.Intent r2 = r1
                                java.lang.String r1 = "custom_install_status"
                                r0 = 2
                                r2.putExtra(r1, r0)
                                X.12P4 r1 = r2
                                boolean r0 = r1.LIZJ
                                java.lang.String r3 = " currActivity:"
                                java.lang.String r4 = " lastActivity:"
                                r9 = 0
                                if (r0 != 0) goto L29
                                java.lang.String r1 = r1.LIZIZ
                                if (r1 == 0) goto L6e
                                com.bytedance.ies.ugc.appcontext.AppMonitor r0 = com.bytedance.ies.ugc.appcontext.AppMonitor.INSTANCE
                                android.app.Activity r0 = r0.getTopResumeActivity()
                                if (r0 == 0) goto L6c
                                java.lang.String r0 = r0.getLocalClassName()
                            L23:
                                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                                if (r0 == 0) goto L6e
                            L29:
                                X.12PO r2 = X.C12PO.LIZIZ
                                java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                                java.lang.String r0 = "SessionInstall-callable,page:error show,hasInstalling:"
                                r1.append(r0)
                                X.12P4 r0 = r2
                                boolean r0 = r0.LIZJ
                                r1.append(r0)
                                r1.append(r4)
                                X.12P4 r0 = r2
                                java.lang.String r0 = r0.LIZIZ
                                r1.append(r0)
                                r1.append(r3)
                                com.bytedance.ies.ugc.appcontext.AppMonitor r0 = com.bytedance.ies.ugc.appcontext.AppMonitor.INSTANCE
                                android.app.Activity r0 = r0.getTopResumeActivity()
                                if (r0 == 0) goto L6a
                                java.lang.String r0 = r0.getLocalClassName()
                            L54:
                                r1.append(r0)
                                java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                                r2.d(r0, r9)
                                com.bytedance.ies.ugc.appcontext.AppContextManager r0 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE
                                android.content.Context r1 = r0.getApplicationContext()
                                android.content.Intent r0 = r1
                                com.GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(r1, r0)
                                return
                            L6a:
                                r0 = r9
                                goto L54
                            L6c:
                                r0 = r9
                                goto L23
                            L6e:
                                com.ss.android.ugc.aweme.dsp.download.LunaAPKDownloadStatus r5 = com.ss.android.ugc.aweme.dsp.download.LunaAPKDownloadStatus.MarketInstall
                                com.ss.android.ugc.aweme.dsp.download.LunaDownloadUtils r0 = com.ss.android.ugc.aweme.dsp.download.LunaDownloadUtils.LIZ
                                com.ss.android.ugc.aweme.dsp.download.LunaDownloadDelegate r0 = com.ss.android.ugc.aweme.dsp.download.LunaDownloadUtils.LJI
                                if (r0 == 0) goto Lbe
                                com.ss.android.socialbase.downloader.model.DownloadInfo r6 = r0.LIZIZ()
                            L7a:
                                com.ss.android.ugc.aweme.utils.LunaAPKInstallScene r0 = X.C12P9.LJ
                                X.12OH r7 = X.C12P9.LIZ(r0)
                                com.ss.android.ugc.aweme.dsp.luna.LunaApkInfo r8 = com.ss.android.ugc.aweme.dsp.download.LunaDownloadUtils.LJIIIZ
                                r10 = r9
                                X.C12OC.LJIIJ(r5, r6, r7, r8, r9, r10)
                                X.12PO r2 = X.C12PO.LIZIZ
                                java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                                java.lang.String r0 = "SessionInstall-callable,page:error not show,hasInstalling:"
                                r1.append(r0)
                                X.12P4 r0 = r2
                                boolean r0 = r0.LIZJ
                                r1.append(r0)
                                r1.append(r4)
                                X.12P4 r0 = r2
                                java.lang.String r0 = r0.LIZIZ
                                r1.append(r0)
                                r1.append(r3)
                                com.bytedance.ies.ugc.appcontext.AppMonitor r0 = com.bytedance.ies.ugc.appcontext.AppMonitor.INSTANCE
                                android.app.Activity r0 = r0.getTopResumeActivity()
                                if (r0 == 0) goto Lbc
                                java.lang.String r0 = r0.getLocalClassName()
                            Lb1:
                                r1.append(r0)
                                java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                                r2.d(r0, r9)
                                return
                            Lbc:
                                r0 = r9
                                goto Lb1
                            Lbe:
                                r6 = r9
                                goto L7a
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C12P5.run():void");
                        }
                    }, 100L));
                } else {
                    C12PO.LIZIZ.d("SessionInstall-callable,page:success", null);
                    intent.putExtra("custom_install_status", 1);
                    intent.putExtra("custom_install_success_time", System.currentTimeMillis() + C684750Qmk.LIZ().LIZIZ());
                    PthreadTimer pthreadTimer = LunaSessionInstallManager.LIZ;
                    Lazy lazy = MusicKVUtils.LIZ;
                    MusicKVUtils.LJI(Boolean.FALSE, LunaSessionInstallManager.LIZIZ());
                    GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(appContextManager.getApplicationContext(), intent);
                    objValueOf = Unit.INSTANCE;
                }
                Result.m1866constructorimpl(objValueOf);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ds.lun.ins.ses.ins14", "ofin2", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            LunaSessionInstaller.LIZJ(this);
        }
    }

    @Override // android.content.pm.PackageInstaller.SessionCallback
    public final void onProgressChanged(int i, float f) throws JSONException {
        C12OV c12ov;
        C2196311Aqo c2196311Aqo;
        if (i == this.LIZ) {
            C12PO c12po = C12PO.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SessionInstall-callable , page：installing progress:");
            sb.append(f);
            DownloadInfo downloadInfoLIZIZ = null;
            c12po.d(StringBuilderCache.release(sb), null);
            if (f > 0.8f) {
                this.LIZJ = true;
                try {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("SessionInstall-callable,page：installing progress:");
                    sb2.append(f);
                    c12po.d(StringBuilderCache.release(sb2), null);
                    AppContextManager appContextManager = AppContextManager.INSTANCE;
                    Intent intent = new Intent(appContextManager.getApplicationContext(), (Class<?>) LunaCustomInstallActivity.class);
                    intent.putExtra("custom_install_status", 0);
                    LunaDownloadUtils lunaDownloadUtils = LunaDownloadUtils.LIZ;
                    LunaDownloadDelegate lunaDownloadDelegate = LunaDownloadUtils.LJI;
                    if (lunaDownloadDelegate != null && (c12ov = lunaDownloadDelegate.LJFF) != null && (c2196311Aqo = c12ov.LIZ) != null) {
                        intent.putExtra("custom_install_log_extra", C2196301Aqn.LIZ(c2196311Aqo));
                    }
                    intent.addFlags(268435456);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(appContextManager.getApplicationContext(), intent);
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ds.lun.ins.ses.ins14", "opro2cha1", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
                C12P9.LIZLLL = System.currentTimeMillis();
                LunaAPKDownloadStatus lunaAPKDownloadStatus = LunaAPKDownloadStatus.Installing;
                LunaDownloadUtils lunaDownloadUtils2 = LunaDownloadUtils.LIZ;
                LunaDownloadDelegate lunaDownloadDelegate2 = LunaDownloadUtils.LJI;
                if (lunaDownloadDelegate2 != null) {
                    downloadInfoLIZIZ = lunaDownloadDelegate2.LIZIZ();
                }
                C12OC.LJIIJ(lunaAPKDownloadStatus, downloadInfoLIZIZ, C12P9.LIZ(C12P9.LJ), LunaDownloadUtils.LJIIIZ, null, null);
            }
        }
    }
}
