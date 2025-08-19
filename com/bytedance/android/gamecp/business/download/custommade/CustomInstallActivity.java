package com.bytedance.android.gamecp.business.download.custommade;

import X.C11T2;
import X.C11TX;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1278770jGy;
import X.C19549711Tw;
import X.C19593011eP;
import X.C19594111ea;
import X.C19595611ep;
import X.C846970X4i;
import X.RunnableC19593211eR;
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
import com.bytedance.android.gamecp.business.download.custommade.CustomInstallActivity;
import com.bytedance.android.gamecp.business.download.custommade.CustomInstaller;
import com.bytedance.android.gamecp.business.download.custommade.InstallerStep;
import com.bytedance.android.gamecp.business.download.custommade.bean.CustomInstallInfo;
import com.bytedance.android.gamecp.business.download.custommade.bean.InstallFailReason;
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
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class CustomInstallActivity extends AppCompatActivity {
    public static final /* synthetic */ int o = 0;
    public String a;
    public String b;
    public CustomInstallInfo c;
    public Fragment e;
    public boolean f;
    public int g;
    public int i;

    /* renamed from: m, reason: collision with root package name */
    public final TransmitHandler f5394m;
    public final RunnableC19593211eR n;
    public InstallerStep d = InstallerStep.INIT;
    public boolean h = true;
    public final Map<String, String> j = new LinkedHashMap();
    public final Map<String, String> k = new LinkedHashMap();
    public final C19593011eP l = new DownloadCompletedListener() { // from class: X.11eP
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
                this.LIZ.X3(false);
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

    /* JADX WARN: Type inference failed for: r0v4, types: [X.11eP] */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.11eR] */
    public CustomInstallActivity() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "CustomInstallActivity_<init>_handler");
        this.f5394m = transmitHandler;
        this.n = new Runnable() { // from class: X.11eR
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int iIntValue;
                Integer versionCode;
                CustomInstallActivity customInstallActivity = this.a;
                if (customInstallActivity.d == InstallerStep.INSTALLING) {
                    String str = customInstallActivity.a;
                    CustomInstallInfo customInstallInfo = customInstallActivity.c;
                    if (customInstallInfo != null && (versionCode = customInstallInfo.getVersionCode()) != null) {
                        iIntValue = versionCode.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    if (C1278770jGy.LIZIZ(iIntValue, customInstallActivity, str)) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("check installed pkgName:");
                        sb.append(this.a.a);
                        GameCPLogger.LIZ("CustomInstaller", StringBuilderCache.release(sb));
                        this.a.X3(false);
                        return;
                    }
                    this.a.f5394m.postDelayed(this, C19594111ea.LIZ.getValue().LIZLLL());
                }
            }
        };
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        String pkgName;
        Fragment fragment = this.e;
        if (fragment != null && (fragment instanceof C19595611ep)) {
            Intrinsics.checkNotNull(fragment, "null cannot be cast to non-null type com.bytedance.android.gamecp.business.download.custommade.fragment.CustomInstallPrepareFragment");
            if (((C19595611ep) fragment).handleBackPressed()) {
                return;
            }
            ConcurrentHashMap<String, Intent> concurrentHashMap = CustomInstaller.LIZ;
            CustomInstallInfo customInstallInfo = this.c;
            if (customInstallInfo != null) {
                pkgName = customInstallInfo.getPkgName();
            } else {
                pkgName = null;
            }
            InstallFailReason installFailReason = InstallFailReason.STATUS_FAILURE_PREPARE_RETURN;
            CustomInstaller.LJ(installFailReason, pkgName);
            C19549711Tw.LIZ.onCustomInstallFailedEvent(this.j, installFailReason);
        }
        super.onBackPressed();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        ConcurrentHashMap<String, Intent> concurrentHashMap = CustomInstaller.LIZ;
        String str = this.a;
        if (str == null) {
            str = "";
        }
        CustomInstaller.LIZ.remove(str);
        GameCPLogger.LIZ("CustomInstaller", "onDestroy");
        this.f = false;
        TTDownloader.inst(getApplicationContext()).removeDownloadCompletedListener(this.l);
        QmiHandler.removeCallbacks2(this.f5394m, this.n);
        CustomInstaller.LIZIZ().LJ(this.i, this, false);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        Integer versionCode;
        super.onStop();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStop installerStep state:");
        sb.append(this.d.getState());
        sb.append(", versionCode:");
        CustomInstallInfo customInstallInfo = this.c;
        if (customInstallInfo != null) {
            versionCode = customInstallInfo.getVersionCode();
        } else {
            versionCode = null;
        }
        sb.append(versionCode);
        GameCPLogger.LIZ("CustomInstaller", StringBuilderCache.release(sb));
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.g.bu.do.cus.cus20", "com_bytedance_android_gamecp_business_download_custommade_CustomInstallActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.g.bu.do.cus.cus20", "com_bytedance_android_gamecp_business_download_custommade_CustomInstallActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        GameCPLogger.LIZ("CustomInstaller", "onResume isUserConfirmInstall}");
        final boolean z = this.f;
        this.f5394m.postDelayed(new Runnable() { // from class: X.11eT
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (z) {
                    CustomInstallActivity customInstallActivity = this;
                    if (customInstallActivity.d == InstallerStep.PREPARING) {
                        System.currentTimeMillis();
                        customInstallActivity.d = InstallerStep.INSTALLING;
                        GameCPLogger.LIZ("CustomInstaller", "跳转到安装中页面..");
                        customInstallActivity.Y3(UserPublishActiveness.INVALID_VALUE, "page_installing", "");
                    }
                }
            }
        }, 1000L);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onResume(), installerStep ");
        sb.append(this.d);
        sb.append(", switchSuc");
        sb.append(this.h);
        GameCPLogger.LIZ("CustomInstaller", StringBuilderCache.release(sb));
        if (this.d == InstallerStep.PREPARING) {
            if (C1278770jGy.LIZIZ(this.g, this, this.a)) {
                GameCPLogger.LIZ("CustomInstaller", "已经展示过安装完成页面，直接销毁自定义的页面");
                X3(false);
                finish();
            }
        }
        if (this.d == InstallerStep.SUCCESS && !this.h) {
            if (C1278770jGy.LIZIZ(this.g, this, this.a)) {
                GameCPLogger.LIZ("CustomInstaller", "已经展示过安装完成页面，直接销毁自定义的页面");
                finish();
            }
        }
        if (this.d == InstallerStep.INSTALLING && this.g > 0) {
            GameCPLogger.LIZ("CustomInstaller", "安装中，检测是否安装完成");
            QmiHandler.removeCallbacks2(this.f5394m, this.n);
            this.f5394m.postDelayed(this.n, C19594111ea.LIZ.getValue().LJ());
        }
    }

    public final void X3(boolean z) {
        InstallerStep installerStep = this.d;
        InstallerStep installerStep2 = InstallerStep.SUCCESS;
        if (installerStep == installerStep2) {
            GameCPLogger.LIZ("CustomInstaller", "已在安装中，return");
        } else if (!z && !C11TX.LIZ()) {
            GameCPLogger.LIZ("CustomInstaller", "在后台，不切换为成功页面");
        } else {
            this.d = installerStep2;
            Y3(UserPublishActiveness.INVALID_VALUE, "page_installed", "");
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
                            this.f5394m.postDelayed(new Runnable() { // from class: X.11ed
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    this.a.f = true;
                                }
                            }, C19594111ea.LIZ.getValue().LJIILJJIL());
                            break;
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.do.cus.cus20", "uscon13ins2", "java/lang/Throwable", ProfileManager.VERSION);
                            GameCPLogger.LIZIZ("CustomInstaller", "exception:" + Log.getStackTraceString(th));
                            InstallFailReason installFailReason2 = InstallFailReason.STATUS_FAILURE_START_ACTIVITY;
                            String message = th.getMessage();
                            if (message == null) {
                                message = "user action fail";
                            }
                            W3(installFailReason2, message);
                            return;
                        }
                    } else {
                        W3(InstallFailReason.STATUS_FAILURE_CONFIRM_ERROR, "confirm error");
                        break;
                    }
                    break;
                case 0:
                    this.f5394m.postDelayed(new Runnable() { // from class: X.11ev
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            CustomInstallActivity customInstallActivity = this.a;
                            customInstallActivity.getClass();
                            C19596511ey c19596511eyLIZ = C19596411ex.LIZ(customInstallActivity.getTaskId(), customInstallActivity);
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("topPackage:");
                            sb3.append(c19596511eyLIZ.LIZ);
                            GameCPLogger.LIZ("CustomInstaller", StringBuilderCache.release(sb3));
                            customInstallActivity.h = Intrinsics.areEqual(c19596511eyLIZ.LIZ, customInstallActivity.getPackageName());
                        }
                    }, 500L);
                    X3(true);
                    break;
                case 1:
                    W3(InstallFailReason.STATUS_FAILURE, "");
                    break;
                case 2:
                    W3(InstallFailReason.STATUS_FAILURE_BLOCKED, "");
                    break;
                case 3:
                    this.d = InstallerStep.CANCEL;
                    GameCPLogger.LIZ("CustomInstaller", "处理安装取消");
                    if (AhUtils.isUnknownSourceEnabled(this)) {
                        installFailReason = InstallFailReason.STATUS_FAILURE_ABORTED_HAS_PERMISSION;
                    } else {
                        installFailReason = InstallFailReason.STATUS_FAILURE_ABORTED_NO_PERMISSION;
                    }
                    ConcurrentHashMap<String, Intent> concurrentHashMap = CustomInstaller.LIZ;
                    CustomInstallInfo customInstallInfo = this.c;
                    if (customInstallInfo != null) {
                        pkgName = customInstallInfo.getPkgName();
                    }
                    CustomInstaller.LJ(installFailReason, pkgName);
                    C19549711Tw.LIZ.onCustomInstallFailedEvent(this.j, installFailReason);
                    finish();
                    break;
                case 4:
                    W3(InstallFailReason.STATUS_FAILURE_INVALID, "");
                    break;
                case 5:
                    W3(InstallFailReason.STATUS_FAILURE_CONFLICT, "");
                    break;
                case 6:
                    W3(InstallFailReason.STATUS_FAILURE_STORAGE, "");
                    break;
                case 7:
                    W3(InstallFailReason.STATUS_FAILURE_INCOMPATIBLE, "");
                    break;
                default:
                    W3(InstallFailReason.OTHER, "");
                    break;
            }
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String stringExtra;
        Serializable serializableExtra;
        String str;
        CharSequence applicationLabel;
        int iIntValue;
        boolean z;
        String str2;
        Integer numIsFromOrder;
        Iterator<String> itKeys;
        String string;
        String versionName;
        Integer versionCode;
        String stringExtra2;
        String name = CustomInstallActivity.class.getName();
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
        Integer versionCode2 = null;
        if (intent3 != null) {
            serializableExtra = intent3.getSerializableExtra("gamecp_custom_install_info");
        } else {
            serializableExtra = null;
        }
        CustomInstallInfo customInstallInfo = (CustomInstallInfo) serializableExtra;
        this.c = customInstallInfo;
        if (customInstallInfo != null) {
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
                CatcherTrace.reportThrowable(e, "c.b.a.g.bu.do.cus.cus20", "gapp2na", "java/lang/Exception", ProfileManager.VERSION);
            }
            if (applicationLabel instanceof String) {
                str = (String) applicationLabel;
            } else {
                str = null;
            }
            customInstallInfo.setAppName(str);
        }
        CustomInstallInfo customInstallInfo2 = this.c;
        if (customInstallInfo2 != null && (versionCode = customInstallInfo2.getVersionCode()) != null) {
            iIntValue = versionCode.intValue();
        } else {
            iIntValue = 0;
        }
        this.g = iIntValue;
        String str4 = this.a;
        if (str4 != null && str4.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z && (str2 = this.b) != null && str2.length() != 0 && this.c != null) {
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
                                this.j.put(next, string);
                                this.k.put(next, string);
                            }
                        }
                    }
                    CustomInstallInfo customInstallInfo3 = this.c;
                    if (customInstallInfo3 != null && (numIsFromOrder = customInstallInfo3.isFromOrder()) != null && numIsFromOrder.intValue() == 1) {
                        String strOptString = jSONObjectLIZ.optString("unified_game_id");
                        if (UtilsKt.LIZIZ(strOptString)) {
                            this.j.put("game_id", strOptString);
                            this.k.put("game_id", strOptString);
                        }
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.a.g.bu.do.cus.cus20", "buema", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            DownloadComponentManager.getInstance().submitIOTask(new Runnable() { // from class: X.11eK
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String routeOutCertData;
                    GameCPLogger.LIZ("CustomInstaller", "安装准备..");
                    CustomInstallActivity customInstallActivity = this.a;
                    customInstallActivity.d = InstallerStep.PREPARING;
                    customInstallActivity.Y3(UserPublishActiveness.INVALID_VALUE, "page_ready", "");
                    InterfaceC19530911Mq hostRouteOutCertDataService = HostProxy.getHostService().getHostRouteOutCertDataService();
                    CustomInstallInfo customInstallInfo4 = this.a.c;
                    if (customInstallInfo4 != null) {
                        routeOutCertData = customInstallInfo4.getRouteOutCertData();
                    } else {
                        routeOutCertData = null;
                    }
                    hostRouteOutCertDataService.LJIJ(hostRouteOutCertDataService.LJIJI(routeOutCertData, "install_apk"), null);
                    ConcurrentHashMap<String, Intent> concurrentHashMap = CustomInstaller.LIZ;
                    CustomInstallActivity customInstallActivity2 = this.a;
                    CustomInstallInfo customInstallInfo5 = customInstallActivity2.c;
                    Intrinsics.checkNotNull(customInstallInfo5);
                    String str5 = this.a.b;
                    Intrinsics.checkNotNull(str5);
                    File file = new File(str5);
                    final CustomInstallActivity customInstallActivity3 = this.a;
                    InterfaceC19595411en interfaceC19595411en = new InterfaceC19595411en() { // from class: X.11eL
                        @Override // X.InterfaceC19595411en
                        public final void LIZ(int i, boolean z2) {
                        }

                        @Override // X.InterfaceC19595411en
                        public final void LIZJ(int i) {
                        }

                        @Override // X.InterfaceC19595411en
                        public final void LIZLLL(int i) {
                        }

                        @Override // X.InterfaceC19595411en
                        public final void LIZIZ(int i, String failMsg, boolean z2) {
                            Intrinsics.checkNotNullParameter(failMsg, "failMsg");
                            CustomInstallActivity customInstallActivity4 = customInstallActivity3;
                            customInstallActivity4.i = i;
                            if (!z2) {
                                ConcurrentHashMap<String, Intent> concurrentHashMap2 = CustomInstaller.LIZ;
                                String str6 = customInstallActivity4.a;
                                if (str6 != null) {
                                    CustomInstaller.LIZIZ.put(str6, "CustomInstaller");
                                }
                                GameCPLogger.LIZ("CustomInstaller", "安装准备fail，跳转到安装失败页面");
                                customInstallActivity3.W3(InstallFailReason.STATUS_FAILURE_SESSION_ERROR, failMsg);
                            }
                        }
                    };
                    Intrinsics.checkNotNullParameter(customInstallInfo5, "customInstallInfo");
                    CustomInstaller.LIZIZ().LIZJ(customInstallActivity2, customInstallInfo5, file, interfaceC19595411en);
                }
            });
            TTDownloader.inst(getApplicationContext()).addDownloadCompletedListener(this.l);
            String name2 = RomUtils.getName();
            String version = RomUtils.getVersion();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("rom name:");
            sb.append(name2);
            sb.append(" rom version:");
            sb.append(version);
            sb.append(" deviceBrand:");
            sb.append(Build.BRAND);
            sb.append(",deviceModel:");
            sb.append(Build.MODEL);
            sb.append(" VERSION:");
            sb.append(Build.VERSION.RELEASE);
            sb.append("versionName:");
            CustomInstallInfo customInstallInfo4 = this.c;
            if (customInstallInfo4 != null) {
                versionName = customInstallInfo4.getVersionName();
            } else {
                versionName = null;
            }
            sb.append(versionName);
            sb.append(",versionCode");
            CustomInstallInfo customInstallInfo5 = this.c;
            if (customInstallInfo5 != null) {
                versionCode2 = customInstallInfo5.getVersionCode();
            }
            sb.append(versionCode2);
            GameCPLogger.LIZ("CustomInstaller", StringBuilderCache.release(sb));
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("pkgName filePath is null return ");
        sb2.append(this.a);
        sb2.append(", ");
        sb2.append(this.b);
        GameCPLogger.LIZ("CustomInstaller", StringBuilderCache.release(sb2));
        finish();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), CustomInstallActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    public final void W3(InstallFailReason installFailReason, String str) {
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
        Y3(installFailReason.failureCode, "page_fail", str);
        C19549711Tw.LIZ.onCustomInstallFailedEvent(this.j, installFailReason);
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
    public final void Y3(final int r5, final java.lang.String r6, final java.lang.String r7) {
        /*
            r4 = this;
            android.os.Looper r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()
            android.os.Looper r0 = android.os.Looper.myLooper()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L25
            com.ss.android.ugc.bytex.async.stack.TransmitHandler r1 = new com.ss.android.ugc.bytex.async.stack.TransmitHandler
            android.os.Looper r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()
            r1.<init>(r0)
            java.lang.String r0 = "CustomInstallActivity_switchTo"
            com.bytedance.qmi.handler.base.QmiHandler.setName2(r1, r0)
            X.11eb r0 = new X.11eb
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
                case -1336021558: goto L6f;
                case 883453646: goto L7d;
                case 1533008919: goto L94;
                case 1628452851: goto La2;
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
            r1.setArguments(r3)
            androidx.fragment.app.FragmentManager r0 = r4.getSupportFragmentManager()
            androidx.fragment.app.FragmentTransaction r2 = r0.beginTransaction()
            java.lang.String r0 = "beginTransaction(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            r0 = 2131371357(0x7f0a255d, float:1.8362746E38)
            r2.replace(r0, r1, r6)
            r2.commitNowAllowingStateLoss()
            return
        L6f:
            java.lang.String r0 = "page_installed"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L37
            X.11eA r1 = new X.11eA
            r1.<init>()
            goto L3c
        L7d:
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
        L94:
            java.lang.String r0 = "page_installing"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L37
            X.11eq r1 = new X.11eq
            r1.<init>()
            goto L3c
        La2:
            java.lang.String r0 = "page_ready"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L37
            X.11ep r1 = new X.11ep
            r1.<init>()
            goto L3c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.download.custommade.CustomInstallActivity.Y3(int, java.lang.String, java.lang.String):void");
    }
}
