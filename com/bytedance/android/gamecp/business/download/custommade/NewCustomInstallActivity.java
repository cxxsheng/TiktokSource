package com.bytedance.android.gamecp.business.download.custommade;

import X.C11T2;
import X.C11T5;
import X.C11TX;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1278770jGy;
import X.C19549711Tw;
import X.C19592811eN;
import X.C19592911eO;
import X.C19594111ea;
import X.C19595611ep;
import X.C846970X4i;
import X.InterfaceC19595411en;
import X.RunnableC19593311eS;
import X.RunnableC19596311ew;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.KeyEvent;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.business.download.custommade.CustomInstaller;
import com.bytedance.android.gamecp.business.download.custommade.InstallerStep;
import com.bytedance.android.gamecp.business.download.custommade.NewCustomInstallActivity;
import com.bytedance.android.gamecp.business.download.custommade.bean.CustomInstallInfo;
import com.bytedance.android.gamecp.business.download.custommade.bean.InstallFailReason;
import com.bytedance.android.gamecp.common.utils.NetworkUtils;
import com.bytedance.android.gamecp.common.utils.UtilsKt;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.download.api.download.DownloadController;
import com.ss.android.download.api.download.DownloadEventConfig;
import com.ss.android.download.api.download.DownloadModel;
import com.ss.android.download.api.download.extend.DownloadCompletedListener;
import com.ss.android.downloadlib.DownloadComponentManager;
import com.ss.android.downloadlib.TTDownloader;
import com.ss.android.downloadlib.addownload.GlobalInfo;
import com.ss.android.socialbase.appdownloader.AhUtils;
import com.ss.android.socialbase.appdownloader.util.RomUtils;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.io.Serializable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Deprecated;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class NewCustomInstallActivity extends AppCompatActivity {
    public static final /* synthetic */ int w = 0;
    public String a;
    public String b;
    public CustomInstallInfo c;
    public Fragment e;
    public boolean f;
    public int g;
    public int i;
    public boolean j;
    public int k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f5395m;
    public boolean n;
    public Function1<? super Integer, Unit> o;
    public boolean p;

    /* renamed from: t, reason: collision with root package name */
    public final TransmitHandler f5396t;
    public final RunnableC19593311eS u;
    public C19592811eN v;
    public InstallerStep d = InstallerStep.INIT;
    public boolean h = true;
    public final Map<String, String> q = new LinkedHashMap();
    public final Map<String, String> r = new LinkedHashMap();
    public final C19592911eO s = new DownloadCompletedListener() { // from class: X.11eO
        @Override // com.ss.android.download.api.download.extend.DownloadCompletedListener
        public final void onCanceled(DownloadInfo downloadInfo) {
            Intrinsics.checkNotNullParameter(downloadInfo, "downloadInfo");
        }

        @Override // com.ss.android.download.api.download.extend.DownloadCompletedListener
        public final void onDownloadFinished(DownloadInfo downloadInfo, String str) {
            Intrinsics.checkNotNullParameter(downloadInfo, "downloadInfo");
        }

        @Override // com.ss.android.download.api.download.extend.DownloadCompletedListener
        public final void onInstalled(DownloadInfo downloadInfo, String str) {
            if (Intrinsics.areEqual(str, this.LIZ.a)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("pkgName installed ");
                sb.append(this.LIZ.a);
                GameCPLogger.LIZ("CustomInstaller", StringBuilderCache.release(sb));
                this.LIZ.Z3(false);
            }
        }

        @Override // com.ss.android.download.api.download.extend.DownloadCompletedListener
        public final void onDownloadFailed(DownloadInfo downloadInfo, BaseException baseException, String str) {
            Intrinsics.checkNotNullParameter(downloadInfo, "downloadInfo");
        }

        @Override // com.ss.android.download.api.download.extend.DownloadCompletedListener
        public final void onDownloadStart(DownloadModel downloadModel, DownloadController downloadController, DownloadEventConfig downloadEventConfig) {
            Intrinsics.checkNotNullParameter(downloadModel, "downloadModel");
        }
    };

    public final void X3() {
        if (CustomInstaller.LIZJ()) {
            CustomInstaller.LIZLLL = null;
        }
        finish();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        this.p = false;
        GameCPLogger.LIZ("CustomInstaller", "onPause");
    }

    @Override // android.app.Activity
    public final void onRestart() {
        super.onRestart();
        GameCPLogger.LIZ("CustomInstaller", "onRestart");
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
        GameCPLogger.LIZ("CustomInstaller", "onStart");
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.11eO] */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.11eS] */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.11eN] */
    public NewCustomInstallActivity() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "NewCustomInstallActivity_<init>_handler");
        this.f5396t = transmitHandler;
        this.u = new Runnable() { // from class: X.11eS
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int iIntValue;
                Integer versionCode;
                NewCustomInstallActivity newCustomInstallActivity = this.a;
                if (newCustomInstallActivity.d == InstallerStep.INSTALLING) {
                    String str = newCustomInstallActivity.a;
                    CustomInstallInfo customInstallInfo = newCustomInstallActivity.c;
                    if (customInstallInfo != null && (versionCode = customInstallInfo.getVersionCode()) != null) {
                        iIntValue = versionCode.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    if (C1278770jGy.LIZIZ(iIntValue, newCustomInstallActivity, str)) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("check installed pkgName:");
                        sb.append(this.a.a);
                        GameCPLogger.LIZ("CustomInstaller", StringBuilderCache.release(sb));
                        this.a.Z3(false);
                        return;
                    }
                    this.a.f5396t.postDelayed(this, C19594111ea.LIZ.getValue().LIZLLL());
                }
            }
        };
        this.v = new InterfaceC19595411en() { // from class: X.11eN
            @Override // X.InterfaceC19595411en
            public final void LIZJ(int i) {
                NewCustomInstallActivity newCustomInstallActivity = this.LIZ;
                if (newCustomInstallActivity.k != i) {
                    Function1<? super Integer, Unit> function1 = newCustomInstallActivity.o;
                    if (function1 != null) {
                        function1.invoke(Integer.valueOf(i));
                    }
                    newCustomInstallActivity.k = i;
                }
            }

            @Override // X.InterfaceC19595411en
            public final void LIZLLL(int i) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onSessionCreated sessionId:");
                sb.append(i);
                GameCPLogger.LIZ("CustomInstaller", StringBuilderCache.release(sb));
                this.LIZ.i = i;
            }

            @Override // X.InterfaceC19595411en
            public final void LIZ(int i, boolean z) {
                NewCustomInstallActivity newCustomInstallActivity = this.LIZ;
                if (i == newCustomInstallActivity.i && z) {
                    newCustomInstallActivity.f5396t.postDelayed(new RunnableC19596311ew(newCustomInstallActivity), 500L);
                    newCustomInstallActivity.Z3(true);
                }
            }

            @Override // X.InterfaceC19595411en
            public final void LIZIZ(int i, String failMsg, boolean z) {
                Intrinsics.checkNotNullParameter(failMsg, "failMsg");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onSessionInstall sessionId:");
                sb.append(i);
                GameCPLogger.LIZ("CustomInstaller", StringBuilderCache.release(sb));
                NewCustomInstallActivity newCustomInstallActivity = this.LIZ;
                newCustomInstallActivity.l = true;
                if (!z) {
                    CustomInstaller.LIZLLL = null;
                    String str = newCustomInstallActivity.a;
                    if (str != null) {
                        CustomInstaller.LIZIZ.put(str, "CustomInstaller");
                    }
                    GameCPLogger.LIZ("CustomInstaller", "安装准备fail，跳转到安装失败页面");
                    this.LIZ.Y3(InstallFailReason.STATUS_FAILURE_SESSION_ERROR, failMsg);
                }
            }
        };
    }

    public final void W3() {
        String pkgName;
        GameCPLogger.LIZ("CustomInstaller", "处理取消授权，使用兼容方案判断");
        this.j = true;
        ConcurrentHashMap<String, Intent> concurrentHashMap = CustomInstaller.LIZ;
        CustomInstallInfo customInstallInfo = this.c;
        if (customInstallInfo != null) {
            pkgName = customInstallInfo.getPkgName();
        } else {
            pkgName = null;
        }
        InstallFailReason installFailReason = InstallFailReason.STATUS_FAILURE_PREPARE_CHECK_RETURN;
        CustomInstaller.LJ(installFailReason, pkgName);
        C19549711Tw.LIZ.onCustomInstallFailedEvent(this.q, installFailReason);
        X3();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDestroy InstallParams:");
        sb.append(CustomInstaller.LIZLLL);
        sb.append(" sessionId:");
        sb.append(this.i);
        sb.append(" session准备是否完成：");
        sb.append(this.l);
        sb.append("， isClearCurSession:");
        sb.append(this.j);
        GameCPLogger.LIZ("CustomInstaller", StringBuilderCache.release(sb));
        this.f = false;
        TTDownloader.inst(getApplicationContext()).removeDownloadCompletedListener(this.s);
        QmiHandler.removeCallbacks2(this.f5396t, this.u);
        this.v = null;
        int i = this.i;
        boolean z = this.j;
        String str = this.a;
        if (str == null) {
            str = "";
        }
        CustomInstaller.LIZ(this, i, z, str);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (this.f5395m) {
            this.n = true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStop installerStep state:");
        sb.append(this.d.getState());
        sb.append(", startConfirmActivity:");
        sb.append(this.f5395m);
        GameCPLogger.LIZ("CustomInstaller", StringBuilderCache.release(sb));
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.g.bu.do.cus.new31", "com_bytedance_android_gamecp_business_download_custommade_NewCustomInstallActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.g.bu.do.cus.new31", "com_bytedance_android_gamecp_business_download_custommade_NewCustomInstallActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    @Deprecated(message = "Deprecated in Java")
    public final void onBackPressed() {
        String pkgName;
        int i;
        Fragment fragment = this.e;
        if (fragment != null && (fragment instanceof C19595611ep)) {
            if (!this.l) {
                Intrinsics.checkNotNull(fragment, "null cannot be cast to non-null type com.bytedance.android.gamecp.business.download.custommade.fragment.CustomInstallPrepareFragment");
                if (((C19595611ep) fragment).handleBackPressed()) {
                    GameCPLogger.LIZ("CustomInstaller", "安装准备没有完成，需要两次点击可取消");
                    return;
                }
            }
            ConcurrentHashMap<String, Intent> concurrentHashMap = CustomInstaller.LIZ;
            CustomInstallInfo customInstallInfo = this.c;
            if (customInstallInfo != null) {
                pkgName = customInstallInfo.getPkgName();
            } else {
                pkgName = null;
            }
            CustomInstaller.LJ(InstallFailReason.STATUS_FAILURE_PREPARE_RETURN, pkgName);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("点击返回，sessionId ");
            sb.append(this.i);
            sb.append(" 安装准备是否完成:");
            sb.append(this.l);
            GameCPLogger.LIZ("CustomInstaller", StringBuilderCache.release(sb));
            if (CustomInstaller.LIZJ() && !this.l) {
                GameCPLogger.LIZ("CustomInstaller", "showBackPressedToast, 进入后台执行安装准备");
                try {
                    if (NetworkUtils.LJFF(GlobalInfo.getContext())) {
                        i = R.string.__res_0x7f113521;
                    } else {
                        i = R.string.__res_0x7f113520;
                    }
                    HostProxy.getHostService().getHostAppService().makeShowCustomToast(this, getResources().getString(i), 0);
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.g.bu.do.cus.new31", "sbacpre6toa", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
                ConcurrentHashMap<String, Intent> concurrentHashMap2 = CustomInstaller.LIZ;
                String str = this.a;
                Intrinsics.checkNotNull(str);
                String str2 = this.b;
                Intrinsics.checkNotNull(str2);
                CustomInstaller.LIZLLL = new C11T5(str, str2, this.c, this.k, this.i);
                this.q.put("g_install_prepare_in_bg", ProfileManager.VERSION);
            } else {
                this.j = true;
            }
            C19549711Tw.LIZ.onCustomInstallFailedEvent(this.q, InstallFailReason.STATUS_FAILURE_PREPARE_RETURN);
        }
        super.onBackPressed();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        long jLIZJ;
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onResume 检测用户是否取消||安装中 confirmInstall ");
        sb.append(this.f);
        sb.append(" is oppo: ");
        sb.append(RomUtils.isOppo());
        sb.append(" sessionId:");
        sb.append(this.i);
        GameCPLogger.LIZ("CustomInstaller", StringBuilderCache.release(sb));
        this.p = true;
        final boolean z = this.f;
        if (RomUtils.isOppo() && !CustomInstaller.LIZIZ().LJI()) {
            jLIZJ = C19594111ea.LIZ.getValue().LJII();
        } else {
            jLIZJ = C19594111ea.LIZ.getValue().LIZJ();
        }
        this.f5396t.postDelayed(new Runnable() { // from class: X.11eQ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onResume checkUserCancelOrContinueInstall ");
                sb2.append(this.a.f);
                sb2.append(" installerStep: ");
                sb2.append(this.a.d);
                GameCPLogger.LIZ("CustomInstaller", StringBuilderCache.release(sb2));
                NewCustomInstallActivity newCustomInstallActivity = this.a;
                if (z) {
                    if (newCustomInstallActivity.d == InstallerStep.PREPARING) {
                        if (!C19594111ea.LIZ.getValue().LJIIZILJ() || !AhUtils.isUnknownSourceEnabled(newCustomInstallActivity)) {
                            ConcurrentHashMap<String, Intent> concurrentHashMap = CustomInstaller.LIZ;
                            int i = newCustomInstallActivity.i;
                            if (CustomInstaller.LIZJ() && CustomInstaller.LIZIZ().LIZLLL(i)) {
                                newCustomInstallActivity.W3();
                                return;
                            }
                        }
                        newCustomInstallActivity.d = InstallerStep.INSTALLING;
                        GameCPLogger.LIZ("CustomInstaller", "跳转到安装中页面..");
                        newCustomInstallActivity.a4(UserPublishActiveness.INVALID_VALUE, "page_installing", "");
                        return;
                    }
                    return;
                }
                newCustomInstallActivity.getClass();
            }
        }, jLIZJ);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onResume(), installerStep ");
        sb2.append(this.d);
        sb2.append(", switchSuc");
        sb2.append(this.h);
        GameCPLogger.LIZ("CustomInstaller", StringBuilderCache.release(sb2));
        if (this.d == InstallerStep.PREPARING) {
            if (C1278770jGy.LIZIZ(this.g, this, this.a)) {
                GameCPLogger.LIZ("CustomInstaller", "已经展示过安装完成页面，直接销毁自定义的页面");
                Z3(false);
                X3();
            }
        }
        if (this.d == InstallerStep.SUCCESS && !this.h) {
            if (C1278770jGy.LIZIZ(this.g, this, this.a)) {
                GameCPLogger.LIZ("CustomInstaller", "已经展示过安装完成页面，直接销毁自定义的页面");
                X3();
            }
        }
        if (this.d == InstallerStep.INSTALLING && this.g > 0) {
            GameCPLogger.LIZ("CustomInstaller", "安装中，检测是否安装完成");
            QmiHandler.removeCallbacks2(this.f5396t, this.u);
            this.f5396t.postDelayed(this.u, C19594111ea.LIZ.getValue().LJ());
        }
    }

    public final void Z3(boolean z) {
        InstallerStep installerStep = this.d;
        InstallerStep installerStep2 = InstallerStep.SUCCESS;
        if (installerStep == installerStep2) {
            GameCPLogger.LIZ("CustomInstaller", "已在安装中，return");
        } else if (!z && !C11TX.LIZ()) {
            GameCPLogger.LIZ("CustomInstaller", "在后台，不切换为成功页面");
        } else {
            this.d = installerStep2;
            a4(UserPublishActiveness.INVALID_VALUE, "page_installed", "");
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        Bundle extras;
        Bundle extras2;
        InstallFailReason installFailReason;
        Intent intent2;
        super.onNewIntent(intent);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onNewIntent，extra:");
        String pkgName = null;
        if (intent != null) {
            extras = intent.getExtras();
        } else {
            extras = null;
        }
        sb.append(extras);
        GameCPLogger.LIZ("CustomInstaller", StringBuilderCache.release(sb));
        if (intent != null && (extras2 = intent.getExtras()) != null) {
            if (!extras2.containsKey("android.content.pm.extra.STATUS")) {
                GameCPLogger.LIZIZ("CustomInstaller", "没有status信息，return");
            }
            ConcurrentHashMap<String, Intent> concurrentHashMap = CustomInstaller.LIZ;
            CustomInstaller.LIZIZ().LJFF(this.i);
            if (CustomInstaller.LIZJ()) {
                CustomInstaller.LIZLLL = null;
            }
            int i = extras2.getInt("android.content.pm.extra.STATUS", 0);
            String string = extras2.getString("android.content.pm.extra.STATUS_MESSAGE", "");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onNewIntent status:");
            sb2.append(i);
            sb2.append(", msg:");
            sb2.append(string);
            sb2.append(", extra:");
            sb2.append(extras2);
            sb2.append(' ');
            GameCPLogger.LIZ("CustomInstaller", StringBuilderCache.release(sb2));
            switch (i) {
                case -1:
                    Object obj = extras2.get("android.intent.extra.INTENT");
                    if ((obj instanceof Intent) && (intent2 = (Intent) obj) != null) {
                        try {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(this, intent2);
                            this.f5395m = true;
                            this.f5396t.postDelayed(new Runnable() { // from class: X.11eU
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    final NewCustomInstallActivity newCustomInstallActivity = this.a;
                                    newCustomInstallActivity.f = true;
                                    newCustomInstallActivity.f5396t.postDelayed(new Runnable() { // from class: X.11eM
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            StringBuilder sb3 = StringBuilderCache.get();
                                            sb3.append("confirmInstall checkUserCancel  isOnResume:");
                                            sb3.append(newCustomInstallActivity.p);
                                            sb3.append(" isStartConfirmActivitySuc:");
                                            sb3.append(newCustomInstallActivity.n);
                                            GameCPLogger.LIZ("CustomInstaller", StringBuilderCache.release(sb3));
                                            NewCustomInstallActivity newCustomInstallActivity2 = newCustomInstallActivity;
                                            if (newCustomInstallActivity2.p && newCustomInstallActivity2.n && newCustomInstallActivity2.d == InstallerStep.PREPARING) {
                                                ConcurrentHashMap<String, Intent> concurrentHashMap2 = CustomInstaller.LIZ;
                                                int i2 = newCustomInstallActivity2.i;
                                                if (CustomInstaller.LIZJ() && CustomInstaller.LIZIZ().LIZLLL(i2)) {
                                                    newCustomInstallActivity.W3();
                                                }
                                            }
                                        }
                                    }, C19594111ea.LIZ.getValue().LJIILIIL());
                                }
                            }, C19594111ea.LIZ.getValue().LJIILJJIL());
                            break;
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.do.cus.new31", "uscon13ins2", "java/lang/Throwable", ProfileManager.VERSION);
                            GameCPLogger.LIZIZ("CustomInstaller", "exception:" + Log.getStackTraceString(th));
                            InstallFailReason installFailReason2 = InstallFailReason.STATUS_FAILURE_START_ACTIVITY;
                            String message = th.getMessage();
                            if (message == null) {
                                message = "user action fail";
                            }
                            Y3(installFailReason2, message);
                            return;
                        }
                    } else {
                        Y3(InstallFailReason.STATUS_FAILURE_CONFIRM_ERROR, "confirm error");
                        break;
                    }
                    break;
                case 0:
                    this.f5396t.postDelayed(new RunnableC19596311ew(this), 500L);
                    Z3(true);
                    break;
                case 1:
                    Y3(InstallFailReason.STATUS_FAILURE, "");
                    break;
                case 2:
                    Y3(InstallFailReason.STATUS_FAILURE_BLOCKED, "");
                    break;
                case 3:
                    this.d = InstallerStep.CANCEL;
                    GameCPLogger.LIZ("CustomInstaller", "处理安装取消, 系统回调");
                    if (AhUtils.isUnknownSourceEnabled(this)) {
                        installFailReason = InstallFailReason.STATUS_FAILURE_ABORTED_HAS_PERMISSION;
                    } else {
                        installFailReason = InstallFailReason.STATUS_FAILURE_ABORTED_NO_PERMISSION;
                    }
                    CustomInstallInfo customInstallInfo = this.c;
                    if (customInstallInfo != null) {
                        pkgName = customInstallInfo.getPkgName();
                    }
                    CustomInstaller.LJ(installFailReason, pkgName);
                    C19549711Tw.LIZ.onCustomInstallFailedEvent(this.q, installFailReason);
                    X3();
                    break;
                case 4:
                    Y3(InstallFailReason.STATUS_FAILURE_INVALID, "");
                    break;
                case 5:
                    Y3(InstallFailReason.STATUS_FAILURE_CONFLICT, "");
                    break;
                case 6:
                    Y3(InstallFailReason.STATUS_FAILURE_STORAGE, "");
                    break;
                case 7:
                    Y3(InstallFailReason.STATUS_FAILURE_INCOMPATIBLE, "");
                    break;
                default:
                    Y3(InstallFailReason.OTHER, "");
                    break;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String stringExtra;
        Serializable serializableExtra;
        int i;
        int i2;
        Bundle extras;
        Bundle extras2;
        String str;
        CharSequence applicationLabel;
        int iIntValue;
        String str2;
        CustomInstallInfo customInstallInfo;
        Iterator<String> itKeys;
        String string;
        int i3;
        Integer versionCode;
        Bundle extras3;
        String versionName;
        Integer versionCode2;
        String stringExtra2;
        String name = NewCustomInstallActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d1422);
        C846970X4i.LJ(getWindow());
        C846970X4i.LIZ(getWindow());
        Intent intent = getIntent();
        String str3 = "";
        if (intent == null || (stringExtra = intent.getStringExtra("extra_pkg_name")) == null) {
            stringExtra = "";
        }
        this.a = stringExtra;
        Intent intent2 = getIntent();
        if (intent2 != null && (stringExtra2 = intent2.getStringExtra("extra_file_path")) != null) {
            str3 = stringExtra2;
        }
        this.b = str3;
        Intent intent3 = getIntent();
        if (intent3 != null) {
            serializableExtra = intent3.getSerializableExtra("gamecp_custom_install_info");
        } else {
            serializableExtra = null;
        }
        this.c = (CustomInstallInfo) serializableExtra;
        final boolean z = false;
        if (!CustomInstaller.LIZJ()) {
            GameCPLogger.LIZ("CustomInstaller", "buildContinueParams 未命中安装准备优化实验 return");
        } else if (UtilsKt.LIZIZ(this.a) && UtilsKt.LIZIZ(this.b) && this.c != null) {
            GameCPLogger.LIZ("CustomInstaller", "buildContinueParams, params not null, return");
        } else {
            Intent intent4 = getIntent();
            if (intent4 != null && (extras2 = intent4.getExtras()) != null) {
                i = extras2.getInt("android.content.pm.extra.STATUS", 0);
            } else {
                i = 0;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("buildContinueParams status ");
            sb.append(i);
            GameCPLogger.LIZ("CustomInstaller", StringBuilderCache.release(sb));
            if (i == -1) {
                Intent intent5 = getIntent();
                if (intent5 != null && (extras = intent5.getExtras()) != null) {
                    i2 = extras.getInt("android.content.pm.extra.SESSION_ID", 0);
                } else {
                    i2 = 0;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("buildContinueParams sessionId ");
                sb2.append(i2);
                GameCPLogger.LIZ("CustomInstaller", StringBuilderCache.release(sb2));
                if (i2 > 0) {
                    this.i = i2;
                    C11T5 c11t5 = CustomInstaller.LIZLLL;
                    if (c11t5 != null) {
                        this.a = c11t5.LIZ;
                        this.b = c11t5.LIZIZ;
                        this.c = c11t5.LIZJ;
                        this.k = c11t5.LIZLLL;
                    }
                }
            }
        }
        CustomInstallInfo customInstallInfo2 = this.c;
        if (customInstallInfo2 != null) {
            try {
                PackageManager packageManager = getApplicationContext().getPackageManager();
                ApplicationInfo applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo(packageManager, getPackageName(), 0);
                Intrinsics.checkNotNullExpressionValue(applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo, "getApplicationInfo(...)");
                if (packageManager == null) {
                    applicationLabel = null;
                } else {
                    applicationLabel = packageManager.getApplicationLabel(applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.bu.do.cus.new31", "gapp2na", "java/lang/Exception", ProfileManager.VERSION);
            }
            if (applicationLabel instanceof String) {
                str = (String) applicationLabel;
            } else {
                str = null;
            }
            customInstallInfo2.setAppName(str);
        }
        CustomInstallInfo customInstallInfo3 = this.c;
        if (customInstallInfo3 != null && (versionCode2 = customInstallInfo3.getVersionCode()) != null) {
            iIntValue = versionCode2.intValue();
        } else {
            iIntValue = 0;
        }
        this.g = iIntValue;
        this.l = false;
        String str4 = this.a;
        if (str4 != null && str4.length() != 0 && (str2 = this.b) != null && str2.length() != 0 && (customInstallInfo = this.c) != null) {
            JSONObject jSONObjectLIZ = C11T2.LIZ(this.b);
            if (jSONObjectLIZ != null) {
                try {
                    JSONObject jSONObjectOptJSONObject = jSONObjectLIZ.optJSONObject("dygame_info");
                    if (jSONObjectOptJSONObject != null && (itKeys = jSONObjectOptJSONObject.keys()) != null) {
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            if (!Intrinsics.areEqual(next, "attr") && !Intrinsics.areEqual(next, "fresh_extra") && !Intrinsics.areEqual(next, "action_type") && !Intrinsics.areEqual(next, "module_name")) {
                                Object objOpt = jSONObjectOptJSONObject.opt(next);
                                if (objOpt != null) {
                                    string = objOpt.toString();
                                } else {
                                    string = null;
                                }
                                this.q.put(next, string);
                                this.r.put(next, string);
                            }
                        }
                    }
                    Integer numIsFromOrder = customInstallInfo.isFromOrder();
                    if (numIsFromOrder != null && numIsFromOrder.intValue() == 1) {
                        String strOptString = jSONObjectLIZ.optString("unified_game_id");
                        if (UtilsKt.LIZIZ(strOptString)) {
                            this.q.put("game_id", strOptString);
                            this.r.put("game_id", strOptString);
                        }
                    }
                    C19549711Tw.LIZ(this, jSONObjectLIZ);
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.a.g.bu.do.cus.cus15", "bucomema", "java/lang/Exception", ProfileManager.VERSION);
                    GameCPLogger.LIZ("CustomInstaller", "buildCommonEventMap exception: " + e2);
                }
            }
            if (!CustomInstaller.LIZJ()) {
                versionCode = null;
            } else {
                Intent intent6 = getIntent();
                if (intent6 != null && (extras3 = intent6.getExtras()) != null) {
                    i3 = extras3.getInt("android.content.pm.extra.STATUS", 0);
                } else {
                    i3 = 0;
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("getExtraStatus ");
                sb3.append(i3);
                GameCPLogger.LIZ("CustomInstaller", StringBuilderCache.release(sb3));
                if (i3 == -1) {
                    GameCPLogger.LIZ("CustomInstaller", "onNewIntent 后台准备完成，触发授权流程");
                    this.l = true;
                    onNewIntent(getIntent());
                    versionCode = null;
                    CustomInstaller.LIZLLL = null;
                    this.q.put("g_start_action", "start_auth");
                    C19549711Tw.LIZ.onPrepareResumeEvent(this.q);
                } else {
                    versionCode = null;
                    C11T5 c11t52 = CustomInstaller.LIZLLL;
                    if (c11t52 != null) {
                        if (this.i == 0) {
                            this.i = c11t52.LJ;
                        }
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("进入后台后，又重新回到准备页面 it.sessionId:");
                        sb4.append(c11t52.LJ);
                        sb4.append(",sessionId: ");
                        sb4.append(this.i);
                        GameCPLogger.LIZ("CustomInstaller", StringBuilderCache.release(sb4));
                        this.k = c11t52.LIZLLL;
                        this.q.put("g_start_action", "continue_prepare");
                        C19549711Tw.LIZ.onPrepareResumeEvent(this.q);
                    }
                }
                z = true;
            }
            DownloadComponentManager.getInstance().submitIOTask(new Runnable() { // from class: X.11eJ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String routeOutCertData;
                    GameCPLogger.LIZ("CustomInstaller", "安装准备..");
                    NewCustomInstallActivity newCustomInstallActivity = this.a;
                    newCustomInstallActivity.d = InstallerStep.PREPARING;
                    newCustomInstallActivity.a4(UserPublishActiveness.INVALID_VALUE, "page_ready", "");
                    ConcurrentHashMap<String, Intent> concurrentHashMap = CustomInstaller.LIZ;
                    CustomInstaller.LIZIZ().LJII(this.a.v);
                    if (!z) {
                        NewCustomInstallActivity newCustomInstallActivity2 = this.a;
                        newCustomInstallActivity2.getClass();
                        InterfaceC19530911Mq hostRouteOutCertDataService = HostProxy.getHostService().getHostRouteOutCertDataService();
                        CustomInstallInfo customInstallInfo4 = newCustomInstallActivity2.c;
                        if (customInstallInfo4 != null) {
                            routeOutCertData = customInstallInfo4.getRouteOutCertData();
                        } else {
                            routeOutCertData = null;
                        }
                        hostRouteOutCertDataService.LJIJ(hostRouteOutCertDataService.LJIJI(routeOutCertData, "install_apk"), null);
                        CustomInstallInfo customInstallInfo5 = newCustomInstallActivity2.c;
                        Intrinsics.checkNotNull(customInstallInfo5);
                        String str5 = newCustomInstallActivity2.b;
                        Intrinsics.checkNotNull(str5);
                        File file = new File(str5);
                        C19592811eN c19592811eN = newCustomInstallActivity2.v;
                        Intrinsics.checkNotNullParameter(customInstallInfo5, "customInstallInfo");
                        CustomInstaller.LIZIZ().LIZJ(newCustomInstallActivity2, customInstallInfo5, file, c19592811eN);
                    }
                }
            });
            TTDownloader.inst(getApplicationContext()).addDownloadCompletedListener(this.s);
            String name2 = RomUtils.getName();
            String version = RomUtils.getVersion();
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("rom name:");
            sb5.append(name2);
            sb5.append(" rom version:");
            sb5.append(version);
            sb5.append(" deviceBrand:");
            sb5.append(Build.BRAND);
            sb5.append(",deviceModel:");
            sb5.append(Build.MODEL);
            sb5.append(" VERSION:");
            sb5.append(Build.VERSION.RELEASE);
            sb5.append("versionName:");
            CustomInstallInfo customInstallInfo4 = this.c;
            if (customInstallInfo4 != null) {
                versionName = customInstallInfo4.getVersionName();
            } else {
                versionName = versionCode;
            }
            sb5.append(versionName);
            sb5.append(",versionCode");
            CustomInstallInfo customInstallInfo5 = this.c;
            if (customInstallInfo5 != null) {
                versionCode = customInstallInfo5.getVersionCode();
            }
            sb5.append(versionCode);
            GameCPLogger.LIZ("CustomInstaller", StringBuilderCache.release(sb5));
            return;
        }
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("pkgName filePath is null return ");
        sb6.append(this.a);
        sb6.append(", ");
        sb6.append(this.b);
        GameCPLogger.LIZ("CustomInstaller", StringBuilderCache.release(sb6));
        X3();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), NewCustomInstallActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    public final void Y3(InstallFailReason installFailReason, String str) {
        String pkgName;
        this.d = InstallerStep.FAIL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("failCode:");
        sb.append(installFailReason.failureCode);
        sb.append(" failMsg:");
        sb.append(str);
        GameCPLogger.LIZ("CustomInstaller", StringBuilderCache.release(sb));
        ConcurrentHashMap<String, Intent> concurrentHashMap = CustomInstaller.LIZ;
        CustomInstallInfo customInstallInfo = this.c;
        if (customInstallInfo != null) {
            pkgName = customInstallInfo.getPkgName();
        } else {
            pkgName = null;
        }
        CustomInstaller.LJ(installFailReason, pkgName);
        a4(installFailReason.failureCode, "page_fail", str);
        C19549711Tw.LIZ.onCustomInstallFailedEvent(this.q, installFailReason);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a4(final int r5, final java.lang.String r6, final java.lang.String r7) {
        /*
            r4 = this;
            android.os.Looper r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()
            android.os.Looper r0 = android.os.Looper.myLooper()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L25
            com.ss.android.ugc.bytex.async.stack.TransmitHandler r1 = new com.ss.android.ugc.bytex.async.stack.TransmitHandler
            android.os.Looper r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()
            r1.<init>(r0)
            java.lang.String r0 = "NewCustomInstallActivity_switchTo"
            com.bytedance.qmi.handler.base.QmiHandler.setName2(r1, r0)
            X.11ec r0 = new X.11ec
            r0.<init>()
            r1.post(r0)
            return
        L25:
            androidx.fragment.app.FragmentManager r0 = r4.getSupportFragmentManager()
            androidx.fragment.app.Fragment r0 = r0.findFragmentByTag(r6)
            if (r0 == 0) goto L30
            return
        L30:
            int r0 = r6.hashCode()
            switch(r0) {
                case -1336021558: goto L76;
                case 883453646: goto L84;
                case 1533008919: goto L9b;
                case 1628452851: goto La9;
                default: goto L37;
            }
        L37:
            androidx.fragment.app.Fragment r1 = new androidx.fragment.app.Fragment
            r1.<init>()
        L3c:
            r4.e = r1
            android.os.Bundle r3 = new android.os.Bundle
            r3.<init>()
            com.bytedance.android.gamecp.business.download.custommade.bean.CustomInstallInfo r2 = r4.c
            if (r2 == 0) goto L4c
            java.lang.String r0 = "gamecp_custom_install_info"
            r3.putSerializable(r0, r2)
        L4c:
            java.lang.String r2 = r4.b
            if (r2 == 0) goto L55
            java.lang.String r0 = "gamecp_custom_install_filepath"
            r3.putString(r0, r2)
        L55:
            java.lang.String r2 = "gamecp_progress"
            int r0 = r4.k
            r3.putInt(r2, r0)
            r1.setArguments(r3)
            androidx.fragment.app.FragmentManager r0 = r4.getSupportFragmentManager()
            androidx.fragment.app.FragmentTransaction r2 = r0.beginTransaction()
            java.lang.String r0 = "beginTransaction(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            r0 = 2131371357(0x7f0a255d, float:1.8362746E38)
            r2.replace(r0, r1, r6)
            r2.commitNowAllowingStateLoss()
            return
        L76:
            java.lang.String r0 = "page_installed"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L37
            X.11eA r1 = new X.11eA
            r1.<init>()
            goto L3c
        L84:
            java.lang.String r0 = "page_fail"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L37
            X.11eB r1 = new X.11eB
            r1.<init>()
            java.lang.String r0 = "failMsg"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            r1.f3979m = r5
            r1.n = r7
            goto L3c
        L9b:
            java.lang.String r0 = "page_installing"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L37
            X.11eq r1 = new X.11eq
            r1.<init>()
            goto L3c
        La9:
            java.lang.String r0 = "page_ready"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L37
            X.11ep r1 = new X.11ep
            r1.<init>()
            goto L3c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.download.custommade.NewCustomInstallActivity.a4(int, java.lang.String, java.lang.String):void");
    }
}
