package X;

import Y.ACallableS398S0100000_11;
import Y.ACallableS49S0300000_11;
import Y.AObjectS302S0100000_11;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.PersistableBundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.RelativeLayout;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.ui.BdpGameHostBaseUIService;
import com.bytedance.bdp.app.miniapp.core.AppContextManager;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.log.BlockALog;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.errorcode.ErrorCode;
import com.bytedance.bdp.appbase.exit.ExitReason;
import com.bytedance.bdp.appbase.service.protocol.event.MpTimeLineReporterService;
import com.bytedance.bdp.bdpbase.event.PreloadEntryType;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.util.DevicesUtil;
import com.bytedance.bdp.bdpbase.util.MiniGameAppInfoUtil;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.bdp.serviceapi.defaults.event.LoadFailedType;
import com.bytedance.bdp.serviceapi.hostimpl.devtool.BdpDevToolService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.security.lancet.ContextLancet;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.miniapp.base.helper.MiniAppSchemaParseHelper;
import com.bytedance.minigame.merge.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LaunchScheduler;
import com.bytedance.minigame.merge.app.miniapp.core.MiniGameContextCreator;
import com.bytedance.minigame.merge.app.miniapp.core.MiniGameInitMgr;
import com.bytedance.minigame.merge.app.miniapp.core.launch.MiniGamePreload;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.minigame.merge.appbase.base.thread.ThreadPools;
import com.bytedance.minigame.merge.appbase.core.GameAppInfo;
import com.bytedance.minigame.merge.appbase.titlebar.AbsBdpTitleBar;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.minigame.merge.launch.ui.MiniGameLaunchViewService;
import com.minigame.merge.miniapp.fold.service.IMglFoldScreenService;
import com.minigame.merge.miniapp.game.PlayableMiniGameService;
import com.minigame.merge.miniapp.game.directplay.FeedDirectPlayCardService;
import com.minigame.merge.miniapp.game.directplay.MiniGameActivityProxyHelper;
import com.minigame.merge.miniapp.game.directplay.MiniGameViewService;
import com.minigame.merge.miniapp.preload.PreloadManager;
import com.minigame.merge.miniapp.process.manager.MiniGameLaunchInfoPool;
import com.minigame.merge.miniapp.report.TimeLogger;
import com.minigame.merge.miniapp.report.gametimeline.GameTimeline;
import com.minigame.merge.miniapphost.game.IGameModuleManagerService;
import com.minigame.merge.miniapphost.game.IUnityGameManagerService;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.LocationStateOptAB;
import com.ss.android.ugc.aweme.ipc.IPCLiveOptAB;
import com.ss.android.ugc.aweme.ipc.IPCOpt;
import com.ss.android.ugc.aweme.lancet.ipc.FileDirLancet;
import com.ss.android.ugc.aweme.lancet.ipc.OrientationLancet;
import com.ss.android.ugc.aweme.lancet.miuiwidget.MiuiOptLancet;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.aweme.legoImp.task.permissionkeeperpagercontainer.ScenePageContainer;
import com.ss.android.ugc.aweme.legoImp.task.permissionkeeperpagercontainer.ScenePageContainerNew;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.ml.api.MLCommonService;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.splash.hook.StartLaunchActivityLancet;
import com.ss.android.ugc.aweme.utils.LocationStateHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.utils.VideoBrightHelper;
import com.tt.SafeBundle;
import com.tt.miniapp.container.LaunchData;
import com.tt.miniapp.cpu.JatoController;
import com.tt.miniapp.process.manager.base.LaunchInfo;
import com.tt.miniapp.process.manager.base.StartProcessKey;
import com.tt.miniapp.util.ProcessUtils;
import com.tt.miniapphost.AppBrandLogger;
import java.io.File;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0J1n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public class ActivityC489520J1n extends AbstractActivityC494880JMd {
    public InterfaceC489530J1o c;
    public boolean d;
    public C484670Iso e;
    public String f;
    public C0H09 g;
    public C0H0A h;

    public boolean isInHostStack() {
        return false;
    }

    @Override // X.AbstractActivityC494880JMd, android.app.Activity
    public final void finish() {
        super.finish();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final ApplicationInfo getApplicationInfo() {
        ApplicationInfo applicationInfo;
        InterfaceC489530J1o interfaceC489530J1o = this.c;
        if (interfaceC489530J1o != null && (applicationInfo = interfaceC489530J1o.getApplicationInfo()) != null) {
            return applicationInfo;
        }
        return super.getApplicationInfo();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final String getPackageCodePath() {
        String packageCodePath;
        InterfaceC489530J1o interfaceC489530J1o = this.c;
        if (interfaceC489530J1o != null && (packageCodePath = interfaceC489530J1o.getPackageCodePath()) != null) {
            return packageCodePath;
        }
        return super.getPackageCodePath();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        InterfaceC489530J1o interfaceC489530J1o = this.c;
        if (interfaceC489530J1o != null) {
            interfaceC489530J1o.onAttachedToWindow();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public final void onLowMemory() {
        super.onLowMemory();
        InterfaceC489530J1o interfaceC489530J1o = this.c;
        if (interfaceC489530J1o != null) {
            interfaceC489530J1o.onLowMemory();
        }
    }

    @Override // android.app.Activity
    public final void onUserInteraction() {
        InterfaceC489530J1o interfaceC489530J1o = this.c;
        if (interfaceC489530J1o != null) {
            interfaceC489530J1o.onUserInteraction();
        }
        super.onUserInteraction();
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final Resources.Theme getTheme() {
        Resources.Theme theme;
        InterfaceC489530J1o interfaceC489530J1o = this.c;
        if (interfaceC489530J1o != null && (theme = interfaceC489530J1o.getTheme(super.getTheme())) != null) {
            return theme;
        }
        return super.getTheme();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        AppBrandLogger.d("MiniGameContainerActivity", "onBackPressed");
        InterfaceC489530J1o interfaceC489530J1o = this.c;
        if (interfaceC489530J1o != null) {
            interfaceC489530J1o.onBackPressed();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        AppBrandLogger.d("MiniGameContainerActivity", "onPause");
        InterfaceC489530J1o interfaceC489530J1o = this.c;
        if (interfaceC489530J1o != null) {
            interfaceC489530J1o.onPause();
        }
    }

    @Override // android.app.Activity
    public final void onRestart() {
        super.onRestart();
        AppBrandLogger.d("MiniGameContainerActivity", "onRestart");
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        AppBrandLogger.d("MiniGameContainerActivity", "onResume");
        InterfaceC489530J1o interfaceC489530J1o = this.c;
        if (interfaceC489530J1o != null) {
            interfaceC489530J1o.onResume();
        }
    }

    @Override // X.AbstractActivityC494880JMd, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        AppBrandLogger.d("MiniGameContainerActivity", "onStart");
        C491500J9d.LIZ();
        InterfaceC489530J1o interfaceC489530J1o = this.c;
        if (interfaceC489530J1o != null) {
            interfaceC489530J1o.onStart();
        }
    }

    @Override // X.AbstractActivityC494880JMd, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        AppBrandLogger.d("MiniGameContainerActivity", "onStop");
        InterfaceC489530J1o interfaceC489530J1o = this.c;
        if (interfaceC489530J1o != null) {
            interfaceC489530J1o.onStop();
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.mi.me.min1.MiniGameContainerActivity", "com_minigame_merge_miniapphost_MiniGameContainerActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final File getCacheDir() {
        String absolutePath;
        File cacheDir;
        InterfaceC489530J1o interfaceC489530J1o = this.c;
        if (interfaceC489530J1o != null && (cacheDir = interfaceC489530J1o.getCacheDir()) != null) {
            return cacheDir;
        }
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            File cacheDir2 = super.getCacheDir();
            FileDirLancet.cacheDir = cacheDir2;
            return cacheDir2;
        }
        if (FileDirLancet.cacheDir != null && IPCOpt.optDir()) {
            if (IPCOpt.needCheck()) {
                File cacheDir3 = super.getCacheDir();
                if (cacheDir3 != null) {
                    absolutePath = cacheDir3.getAbsolutePath();
                } else {
                    absolutePath = null;
                }
                IPCOpt.compareOpt("sm_dir", absolutePath, FileDirLancet.cacheDir.getAbsolutePath());
            }
            return FileDirLancet.cacheDir;
        }
        File cacheDir4 = super.getCacheDir();
        FileDirLancet.cacheDir = cacheDir4;
        return cacheDir4;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final File getExternalCacheDir() {
        String absolutePath;
        File externalCacheDir;
        InterfaceC489530J1o interfaceC489530J1o = this.c;
        if (interfaceC489530J1o != null && (externalCacheDir = interfaceC489530J1o.getExternalCacheDir()) != null) {
            return externalCacheDir;
        }
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            File externalCacheDir2 = super.getExternalCacheDir();
            FileDirLancet.externalCacheDir = externalCacheDir2;
            return externalCacheDir2;
        }
        if (FileDirLancet.externalCacheDir != null && IPCOpt.optDir()) {
            if (IPCOpt.needCheck()) {
                File externalCacheDir3 = super.getExternalCacheDir();
                if (externalCacheDir3 != null) {
                    absolutePath = externalCacheDir3.getAbsolutePath();
                } else {
                    absolutePath = null;
                }
                IPCOpt.compareOpt("sm_dir", absolutePath, FileDirLancet.externalCacheDir.getAbsolutePath());
            }
            return FileDirLancet.externalCacheDir;
        }
        File externalCacheDir4 = super.getExternalCacheDir();
        FileDirLancet.externalCacheDir = externalCacheDir4;
        return externalCacheDir4;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final File getFilesDir() {
        String absolutePath;
        File filesDir;
        InterfaceC489530J1o interfaceC489530J1o = this.c;
        if (interfaceC489530J1o != null && (filesDir = interfaceC489530J1o.getFilesDir()) != null) {
            return filesDir;
        }
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            File filesDir2 = super.getFilesDir();
            FileDirLancet.filesDir = filesDir2;
            return filesDir2;
        }
        if (FileDirLancet.filesDir != null && IPCOpt.optDir()) {
            if (IPCOpt.needCheck()) {
                File filesDir3 = super.getFilesDir();
                if (filesDir3 != null) {
                    absolutePath = filesDir3.getAbsolutePath();
                } else {
                    absolutePath = null;
                }
                IPCOpt.compareOpt("sm_dir", absolutePath, FileDirLancet.filesDir.getAbsolutePath());
            }
            return FileDirLancet.filesDir;
        }
        File filesDir4 = super.getFilesDir();
        FileDirLancet.filesDir = filesDir4;
        return filesDir4;
    }

    @Override // X.AbstractActivityC494880JMd, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        BdpLogger.d("MiniGameContainerActivity", "onDestroy");
        InterfaceC489530J1o interfaceC489530J1o = this.c;
        if (interfaceC489530J1o != null) {
            interfaceC489530J1o.onDestroy();
        }
        C0H09 c0h09 = this.g;
        if (c0h09 != null) {
            GlobalProxyLancet.com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(this, c0h09);
        }
        C0H0A c0h0a = this.h;
        if (c0h0a != null) {
            GlobalProxyLancet.com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(this, c0h0a);
        }
        C484670Iso c484670Iso = this.e;
        if (c484670Iso != null) {
            ((PlayableMiniGameService) c484670Iso.getService(PlayableMiniGameService.class)).onActivityDestroy();
            if (!this.d && ((MiniGameViewService) this.e.getService(MiniGameViewService.class)).dispatchBdpContextDestroy(isInHostStack())) {
                BdpLogger.d("MiniGameContainerActivity", "skipAppContextRecycle, only unBindActivity");
                UIUtils.removeParentView(((MiniGameViewService) this.e.getService(MiniGameViewService.class)).getMiniGameView());
                FeedDirectPlayCardService feedDirectPlayCardService = (FeedDirectPlayCardService) c484670Iso.getService(FeedDirectPlayCardService.class);
                if (feedDirectPlayCardService.launchFromFeedDirectPlay()) {
                    feedDirectPlayCardService.exitActivity();
                    feedDirectPlayCardService.recordExitReason(ExitReason.OTHERS);
                    feedDirectPlayCardService.onActivityDestroy();
                }
                ((MiniGameViewService) c484670Iso.getService(MiniGameViewService.class)).unBindActivity();
                this.c = null;
                this.e = null;
                return;
            }
            AppContextManager.finishAppContext(c484670Iso, 1);
            ((MiniAppStatusService) c484670Iso.getService(MiniAppStatusService.class)).finish();
        }
        ProcessUtils.killCurrentMiniAppProcess();
    }

    @Override // X.AbstractActivityC494880JMd, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        boolean zPush = SceneContextTracker.push(this, "attachBaseContext", "activity");
        super.attachBaseContext(context);
        SceneContextTracker.pop(zPush);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity
    public final void onPostCreate(Bundle bundle) {
        super.onPostCreate(bundle);
        InterfaceC489530J1o interfaceC489530J1o = this.c;
        if (interfaceC489530J1o != null) {
            interfaceC489530J1o.onPostCreate(bundle);
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        super.onTrimMemory(i);
        InterfaceC489530J1o interfaceC489530J1o = this.c;
        if (interfaceC489530J1o != null) {
            interfaceC489530J1o.onTrimMemory(i);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        Boolean boolDispatchKeyEvent;
        InterfaceC489530J1o interfaceC489530J1o = this.c;
        if (interfaceC489530J1o != null && (boolDispatchKeyEvent = interfaceC489530J1o.dispatchKeyEvent(keyEvent)) != null) {
            return boolDispatchKeyEvent.booleanValue();
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Activity
    public final boolean onGenericMotionEvent(MotionEvent motionEvent) {
        Boolean boolOnGenericMotionEvent;
        InterfaceC489530J1o interfaceC489530J1o = this.c;
        if (interfaceC489530J1o != null && (boolOnGenericMotionEvent = interfaceC489530J1o.onGenericMotionEvent(motionEvent)) != null) {
            return boolOnGenericMotionEvent.booleanValue();
        }
        return super.onGenericMotionEvent(motionEvent);
    }

    @Override // android.app.Activity
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolOnTouchEvent;
        InterfaceC489530J1o interfaceC489530J1o = this.c;
        if (interfaceC489530J1o != null && (boolOnTouchEvent = interfaceC489530J1o.onTouchEvent(motionEvent)) != null) {
            return boolOnTouchEvent.booleanValue();
        }
        return super.onTouchEvent(motionEvent);
    }

    public final void X3(boolean z) {
        if (((FeedDirectPlayCardService) this.e.getService(FeedDirectPlayCardService.class)).useLandscapeRotationAnimation()) {
            if (z) {
                C491450J8y.LIZJ(this);
                return;
            } else if (getWindowManager().getDefaultDisplay().getRotation() == 3) {
                overridePendingTransition(R.anim.__res_0x7f010438, R.anim.__res_0x7f01043a);
                return;
            } else {
                overridePendingTransition(R.anim.__res_0x7f010437, R.anim.__res_0x7f010439);
                return;
            }
        }
        C491450J8y.LIZ(this);
    }

    @Override // X.AbstractActivityC494880JMd, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            try {
                PadCommonServiceImpl.LIZJ().setOrientationForBehind(this, configuration);
            } catch (ClassCastException e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.min1.MiniGameContainerActivity", "INVOKESPECIAL_com_minigame_merge_miniapphost_MiniGameContainerActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onConfigurationChanged", "java/lang/ClassCastException", ProfileManager.VERSION);
                ALog.e("PadLancet", "setOrientationForBehind error:can't cast to Activity");
            }
        }
        InterfaceC489530J1o interfaceC489530J1o = this.c;
        if (interfaceC489530J1o != null) {
            interfaceC489530J1o.onConfigurationChanged(configuration);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        AppBrandLogger.d("MiniGameContainerActivity", "onNewIntent");
        C484670Iso c484670Iso = this.e;
        if (c484670Iso != null) {
            ((MpTimeLineReporterService) c484670Iso.getService(MpTimeLineReporterService.class)).addPoint("activity_on_create_begin", new Callable<JSONObject>() { // from class: X.0IpH
                @Override // java.util.concurrent.Callable
                public final JSONObject call() {
                    MpTimeLineReporterService.ExtraBuilder extraBuilder = new MpTimeLineReporterService.ExtraBuilder();
                    extraBuilder.kv("start_type", 2);
                    return extraBuilder.build();
                }
            });
        }
        InterfaceC489530J1o interfaceC489530J1o = this.c;
        if (interfaceC489530J1o != null) {
            interfaceC489530J1o.onNewIntent(intent);
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final File getExternalFilesDir(String str) {
        String absolutePath;
        File externalFilesDir;
        InterfaceC489530J1o interfaceC489530J1o = this.c;
        if (interfaceC489530J1o != null && (externalFilesDir = interfaceC489530J1o.getExternalFilesDir(str)) != null) {
            return externalFilesDir;
        }
        if (!TextUtils.isEmpty(str)) {
            return super.getExternalFilesDir(str);
        }
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            File externalFilesDir2 = super.getExternalFilesDir(str);
            FileDirLancet.externalFilesDir = externalFilesDir2;
            return externalFilesDir2;
        }
        if (FileDirLancet.externalFilesDir != null && IPCOpt.optDir()) {
            if (IPCOpt.needCheck()) {
                File externalFilesDir3 = super.getExternalFilesDir(str);
                if (externalFilesDir3 != null) {
                    absolutePath = externalFilesDir3.getAbsolutePath();
                } else {
                    absolutePath = null;
                }
                IPCOpt.compareOpt("sm_dir", absolutePath, FileDirLancet.externalFilesDir.getAbsolutePath());
            }
            return FileDirLancet.externalFilesDir;
        }
        File externalFilesDir4 = super.getExternalFilesDir(str);
        FileDirLancet.externalFilesDir = externalFilesDir4;
        return externalFilesDir4;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z) {
        if (LocationStateOptAB.isCacheEnable()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("window-focus: ");
            sb.append(z);
            LocationStateHelper.dispatchStateChanged(StringBuilderCache.release(sb));
        }
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            InterfaceC489530J1o interfaceC489530J1o = this.c;
            if (interfaceC489530J1o != null) {
                interfaceC489530J1o.onWindowFocusChanged(z);
            }
            super.onWindowFocusChanged(z);
            return;
        }
        if (PlayerSettingCenter.getHandleBrightOnWindowFocusChanged()) {
            VideoBrightHelper.getInstance().recoverSystemAdjust(this, z);
        }
        MLCommonService.instance().onWindowFocusChanged(this, z);
        SplashAdServices.getSplashServiceV2().onWindowFocusChanged(this, z);
        InterfaceC489530J1o interfaceC489530J1o2 = this.c;
        if (interfaceC489530J1o2 != null) {
            interfaceC489530J1o2.onWindowFocusChanged(z);
        }
        super.onWindowFocusChanged(z);
    }

    @Override // androidx.core.app.ComponentActivity, android.app.Activity
    public final void setRequestedOrientation(int i) {
        InterfaceC489530J1o interfaceC489530J1o = this.c;
        if (interfaceC489530J1o != null && interfaceC489530J1o.setRequestedOrientation(i).booleanValue()) {
            return;
        }
        if (Build.VERSION.SDK_INT == 26) {
            super.setRequestedOrientation(i);
            return;
        }
        if (IPCLiveOptAB.INSTANCE.optGetRequestedOrientation() && (getClass().getSimpleName().equals("LivePlayActivity") || getClass().getSimpleName().equals("LivePlayActivityV2"))) {
            OrientationLancet.mOrientation = i;
        }
        super.setRequestedOrientation(i);
    }

    @Override // X.AbstractActivityC494880JMd, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) throws Exception {
        boolean z;
        boolean zSdkInitFromActivity;
        SchemaInfo fromUriWithoutCheck;
        int i;
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(null);
        JSONObject jSONObjectLIZ = C472780IZd.LIZ("mgl_opt_block_alog_ab");
        boolean z2 = false;
        if (jSONObjectLIZ != null && jSONObjectLIZ.optBoolean("enable", false)) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            BlockALog.startBlock();
            BdpLogger.i("MiniGameContainerActivity", "start block");
        }
        BdpLogger.i("MiniGameContainerActivity", "MiniGameContainerActivity onCreate");
        if (DevicesUtil.hasNotchInScreen(this)) {
            DevicesUtil.setFullScreenWindowLayoutInDisplayCutout(getWindow());
        }
        if (Build.VERSION.SDK_INT >= 28) {
            WindowManager.LayoutParams attributes = getWindow().getAttributes();
            attributes.layoutInDisplayCutoutMode = 1;
            getWindow().setAttributes(attributes);
        }
        requestWindowFeature(1);
        C489540J1p.LIZ(this, this.e);
        getWindow().setSoftInputMode(16);
        getWindow().setBackgroundDrawable(new ColorDrawable(0));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).setBackgroundDrawable(null);
        long longExtra = getIntent().getLongExtra(StartProcessKey.StartTime.key, 0L);
        int intExtra = getIntent().getIntExtra(StartProcessKey.TriggerProcessId.key, 0);
        if (C482810Ipo.LJI()) {
            if (MiniGamePreload.activityOnCreateInit(longExtra, intExtra) == null) {
                zSdkInitFromActivity = true;
            } else {
                zSdkInitFromActivity = false;
            }
        } else {
            MiniGameInitMgr miniGameInitMgr = MiniGameInitMgr.INSTANCE;
            PreloadEntryType.ActivityLaunch activityLaunch = PreloadEntryType.ActivityLaunch.INSTANCE;
            Class<?> activity = getClass();
            Object obj = MiniGameLaunchInfoPool.LIZ;
            Intrinsics.checkNotNullParameter(activity, "activity");
            String name2 = activity.getName();
            Intrinsics.checkNotNullExpressionValue(name2, "activity.name");
            zSdkInitFromActivity = miniGameInitMgr.sdkInitFromActivity(activityLaunch, longExtra, intExtra, MiniGameLaunchInfoPool.LJIIIZ(name2));
        }
        Uri uri = (Uri) getIntent().getParcelableExtra("schema_entity");
        Bundle bundle2 = (Bundle) getIntent().getParcelableExtra("mp_launch_extra");
        SafeBundle safeBundle = new SafeBundle(bundle2);
        if (uri != null) {
            fromUriWithoutCheck = SchemaInfo.parseFromUriWithoutCheck(uri);
        } else {
            fromUriWithoutCheck = null;
        }
        String string = safeBundle.getString("bdp_open_route_id", null);
        if (string != null && fromUriWithoutCheck != null) {
            if (!AppContextManager.checkStartupValid(fromUriWithoutCheck, safeBundle)) {
                this.d = true;
                finish();
                return;
            }
            C484670Iso c484670Iso = (C484670Iso) AppContextManager.bindAppContext(fromUriWithoutCheck, MiniGameContextCreator.getInstance(), getClass());
            if (c484670Iso == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("#onCreate bindAppContext failed routeId=");
                sb.append(string);
                sb.append(" schema=");
                sb.append(fromUriWithoutCheck);
                BdpLogger.e("MiniGameContainerActivity", StringBuilderCache.release(sb));
                this.d = true;
                finish();
                return;
            }
            ((GameTimeline) c484670Iso.getService(GameTimeline.class)).setRouteId(string, fromUriWithoutCheck.getAppId());
            if (zSdkInitFromActivity && bundle2 != null) {
                JatoController.bindBigCore();
                W3(bundle, c484670Iso, fromUriWithoutCheck, safeBundle, false);
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("#onCreate error routeId=");
            sb2.append(string);
            sb2.append(" initResult=");
            sb2.append(zSdkInitFromActivity);
            sb2.append(" schema=");
            sb2.append(fromUriWithoutCheck);
            sb2.append(" ext=");
            sb2.append(bundle2);
            BdpLogger.e("MiniGameContainerActivity", StringBuilderCache.release(sb2));
            C484090Irs.LIZ = "others";
            C484090Irs.LIZIZ = true;
            C482950Iq2.LIZLLL(fromUriWithoutCheck, null, null, null, null, 0L, "fail", "error intent");
            C481550Inm.LIZLLL(null, "7100", "start up error null game");
            try {
                i = Integer.parseInt(ErrorCode.MAIN.ACTIVITY_CONTAINER_MINIGAMEINIT_FAILED.getCode());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.min1.MiniGameContainerActivity", "com_minigame_merge_miniapphost_MiniGameContainerActivity__onCreate$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("#onCreate parseInt error_code ex: ");
                sb3.append(e.getMessage());
                BdpLogger.e("MiniGameContainerActivity", StringBuilderCache.release(sb3));
                i = -1;
            }
            GameTimeline gameTimeline = (GameTimeline) c484670Iso.getService(GameTimeline.class);
            LoadFailedType.MiniGameInitError miniGameInitError = LoadFailedType.MiniGameInitError.INSTANCE;
            StringBuilder sb4 = new StringBuilder("minigameInit:");
            sb4.append(zSdkInitFromActivity);
            sb4.append(" bundle:");
            if (bundle2 == null) {
                z2 = true;
            }
            sb4.append(z2);
            gameTimeline.loadFailed(string, miniGameInitError, sb4.toString(), i);
            this.d = true;
            finish();
            return;
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("#onCreate (start up error null) routeId routeId=");
        sb5.append(string);
        sb5.append(" schema=");
        sb5.append(fromUriWithoutCheck);
        BdpLogger.e("MiniGameContainerActivity", StringBuilderCache.release(sb5));
        this.d = true;
        finish();
    }

    @Override // android.app.Activity, android.content.ContextWrapper, android.content.Context
    public final void startActivity(Intent intent) {
        InterfaceC489530J1o interfaceC489530J1o = this.c;
        if (interfaceC489530J1o != null && interfaceC489530J1o.interceptIntentData(intent, this.e)) {
            return;
        }
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            super.startActivity(intent);
                            return;
                        } else {
                            ContextLancet.startActivityDelegate(intent, this, "startActivitySelf1");
                            super.startActivity(intent);
                            return;
                        }
                    }
                    com.ss.android.ugc.aweme.app.tea.deeplink_track.ContextLancet.startActivityDelegate(intent, this, "startActivity1");
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        super.startActivity(intent);
                        return;
                    } else {
                        ContextLancet.startActivityDelegate(intent, this, "startActivitySelf1");
                        super.startActivity(intent);
                        return;
                    }
                }
                com.ss.android.ugc.aweme.lancet.ContextLancet.checkRouteCid(intent);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        super.startActivity(intent);
                        return;
                    } else {
                        ContextLancet.startActivityDelegate(intent, this, "startActivitySelf1");
                        super.startActivity(intent);
                        return;
                    }
                }
                com.ss.android.ugc.aweme.app.tea.deeplink_track.ContextLancet.startActivityDelegate(intent, this, "startActivity1");
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    super.startActivity(intent);
                    return;
                } else {
                    ContextLancet.startActivityDelegate(intent, this, "startActivitySelf1");
                    super.startActivity(intent);
                    return;
                }
            }
            StartLaunchActivityLancet.fixLauncherIntent(intent);
            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        super.startActivity(intent);
                        return;
                    } else {
                        ContextLancet.startActivityDelegate(intent, this, "startActivitySelf1");
                        super.startActivity(intent);
                        return;
                    }
                }
                com.ss.android.ugc.aweme.app.tea.deeplink_track.ContextLancet.startActivityDelegate(intent, this, "startActivity1");
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    super.startActivity(intent);
                    return;
                } else {
                    ContextLancet.startActivityDelegate(intent, this, "startActivitySelf1");
                    super.startActivity(intent);
                    return;
                }
            }
            com.ss.android.ugc.aweme.lancet.ContextLancet.checkRouteCid(intent);
            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    super.startActivity(intent);
                    return;
                } else {
                    ContextLancet.startActivityDelegate(intent, this, "startActivitySelf1");
                    super.startActivity(intent);
                    return;
                }
            }
            com.ss.android.ugc.aweme.app.tea.deeplink_track.ContextLancet.startActivityDelegate(intent, this, "startActivity1");
            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                super.startActivity(intent);
                return;
            } else {
                ContextLancet.startActivityDelegate(intent, this, "startActivitySelf1");
                super.startActivity(intent);
                return;
            }
        }
        if (C0J1W.LIZ) {
            ScenePageContainerNew.tryActiveSceneDialogSupplementAbility(intent, this);
        } else {
            ScenePageContainer.tryActiveSceneDialogSupplementAbility(intent, this);
        }
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.LIZLLL(this, intent);
        }
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        super.startActivity(intent);
                        return;
                    } else {
                        ContextLancet.startActivityDelegate(intent, this, "startActivitySelf1");
                        super.startActivity(intent);
                        return;
                    }
                }
                com.ss.android.ugc.aweme.app.tea.deeplink_track.ContextLancet.startActivityDelegate(intent, this, "startActivity1");
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    super.startActivity(intent);
                    return;
                } else {
                    ContextLancet.startActivityDelegate(intent, this, "startActivitySelf1");
                    super.startActivity(intent);
                    return;
                }
            }
            com.ss.android.ugc.aweme.lancet.ContextLancet.checkRouteCid(intent);
            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    super.startActivity(intent);
                    return;
                } else {
                    ContextLancet.startActivityDelegate(intent, this, "startActivitySelf1");
                    super.startActivity(intent);
                    return;
                }
            }
            com.ss.android.ugc.aweme.app.tea.deeplink_track.ContextLancet.startActivityDelegate(intent, this, "startActivity1");
            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                super.startActivity(intent);
                return;
            } else {
                ContextLancet.startActivityDelegate(intent, this, "startActivitySelf1");
                super.startActivity(intent);
                return;
            }
        }
        StartLaunchActivityLancet.fixLauncherIntent(intent);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    super.startActivity(intent);
                    return;
                } else {
                    ContextLancet.startActivityDelegate(intent, this, "startActivitySelf1");
                    super.startActivity(intent);
                    return;
                }
            }
            com.ss.android.ugc.aweme.app.tea.deeplink_track.ContextLancet.startActivityDelegate(intent, this, "startActivity1");
            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                super.startActivity(intent);
                return;
            } else {
                ContextLancet.startActivityDelegate(intent, this, "startActivitySelf1");
                super.startActivity(intent);
                return;
            }
        }
        com.ss.android.ugc.aweme.lancet.ContextLancet.checkRouteCid(intent);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                super.startActivity(intent);
                return;
            } else {
                ContextLancet.startActivityDelegate(intent, this, "startActivitySelf1");
                super.startActivity(intent);
                return;
            }
        }
        com.ss.android.ugc.aweme.app.tea.deeplink_track.ContextLancet.startActivityDelegate(intent, this, "startActivity1");
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            super.startActivity(intent);
        } else {
            ContextLancet.startActivityDelegate(intent, this, "startActivitySelf1");
            super.startActivity(intent);
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final SharedPreferences getSharedPreferences(String str, int i) {
        InterfaceC489530J1o interfaceC489530J1o = this.c;
        if (interfaceC489530J1o != null) {
            String sharedPreferencesName = interfaceC489530J1o.getSharedPreferencesName(str);
            if (!TextUtils.isEmpty(sharedPreferencesName)) {
                return super.getSharedPreferences(sharedPreferencesName, i);
            }
        }
        return super.getSharedPreferences(str, i);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        InterfaceC489530J1o interfaceC489530J1o = this.c;
        if (interfaceC489530J1o != null && interfaceC489530J1o.onKeyDown(i, keyEvent)) {
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        Boolean boolOnKeyUp;
        InterfaceC489530J1o interfaceC489530J1o = this.c;
        if (interfaceC489530J1o != null && (boolOnKeyUp = interfaceC489530J1o.onKeyUp(i, keyEvent)) != null) {
            return boolOnKeyUp.booleanValue();
        }
        return super.onKeyUp(i, keyEvent);
    }

    @Override // android.app.Activity
    public final void onSaveInstanceState(Bundle bundle, PersistableBundle persistableBundle) {
        ((TimeLogger) this.e.getService(TimeLogger.class)).logTimeDuration("MiniGameContainerActivity_onSaveInstanceState");
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void startActivityForResult(Intent intent, int i) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            super.startActivityForResult(intent, i);
        } else {
            if (C0J1W.LIZ) {
                ScenePageContainerNew.tryActiveSceneDialogSupplementAbility(intent, this);
            } else {
                ScenePageContainer.tryActiveSceneDialogSupplementAbility(intent, this);
            }
            if (EnableUIActionAddFeMsgSetting.enable) {
                UIActionUtil.INSTANCE.LIZLLL(this, intent);
            }
            super.startActivityForResult(intent, i);
        }
        InterfaceC489530J1o interfaceC489530J1o = this.c;
        if (interfaceC489530J1o != null) {
            interfaceC489530J1o.onStartActivityForResult(intent, i);
        }
    }

    public final void overrideActivityInAnimation(boolean z, boolean z2) {
        int i;
        if (((FeedDirectPlayCardService) this.e.getService(FeedDirectPlayCardService.class)).launchFromFeedDirectPlay()) {
            X3(true);
            return;
        }
        if (!z) {
            if (((MiniAppStatusService) this.e.getService(MiniAppStatusService.class)).getMiniAppLaunchConfig().isLaunchWithFloatStyle()) {
                if (z2) {
                    C0J50 miniAppContainerView = this.c.getMiniAppContainerView();
                    if (miniAppContainerView != null) {
                        C491450J8y.LIZ(this);
                        miniAppContainerView.LJIIIZ();
                        return;
                    } else {
                        ((BdpGameHostBaseUIService) BdpManager.getInst().getService(BdpGameHostBaseUIService.class)).overridePendingTransition(this, R.anim.mgl_i_slide_in_top, R.anim.mgl_i_slide_none, 3, "game");
                        return;
                    }
                }
                C491450J8y.LIZ(this);
                return;
            }
            BdpGameHostBaseUIService bdpGameHostBaseUIService = (BdpGameHostBaseUIService) BdpManager.getInst().getService(BdpGameHostBaseUIService.class);
            if (!TextUtils.isEmpty(this.f) && this.f.equals(SchemaInfo.Animation.LEVEL.getValue())) {
                i = R.anim.minigame_microapp_i_slide_in_right;
            } else {
                i = R.anim.mgl_i_slide_in_top;
            }
            bdpGameHostBaseUIService.overridePendingTransition(this, i, R.anim.mgl_i_slide_none, 1, "game");
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult(getClass().getSimpleName());
        }
        InterfaceC489530J1o interfaceC489530J1o = this.c;
        if (interfaceC489530J1o == null || !interfaceC489530J1o.onActivityResult(i, i2, intent)) {
            super.onActivityResult(i, i2, intent);
        }
        SceneContextTracker.pop(zPush);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x005b  */
    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity, androidx.core.app.ActivityCompat.OnRequestPermissionsResultCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onRequestPermissionsResult(int r11, java.lang.String[] r12, int[] r13) {
        /*
            r10 = this;
            boolean r0 = com.ss.android.ugc.aweme.experiment.LocationStateOptAB.isCacheEnable()
            if (r0 == 0) goto Lb
            java.lang.String r0 = "permission-activity"
            com.ss.android.ugc.aweme.utils.LocationStateHelper.dispatchStateChanged(r0)
        Lb:
            r2 = 102611(0x190d3, float:1.43789E-40)
            r6 = r10
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r6)
            if (r0 != 0) goto L5b
            r0 = 3
            java.lang.Object[] r7 = new java.lang.Object[r0]
            java.lang.Integer r0 = java.lang.Integer.valueOf(r11)
            r1 = 0
            r7[r1] = r0
            r0 = 1
            r7[r0] = r12
            r0 = 2
            r7[r0] = r13
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r6, r7)
            if (r0 != 0) goto L5b
            com.bytedance.helios.statichook.api.HeliosApiHook r2 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r2.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r9 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(I[Ljava/lang/String;[I)V"
            r9.<init>(r1, r0)
            r0 = -880560406(0xffffffffcb83b6ea, float:-1.7264084E7)
            r9.setHashTokenValue(r0)
            r9.psm = r1
            r3 = 102611(0x190d3, float:1.43789E-40)
            java.lang.String r4 = "com/minigame/merge/miniapphost/view/BaseActivity"
            java.lang.String r5 = "onRequestPermissionsResult"
            java.lang.String r8 = "void"
            com.bytedance.helios.statichook.api.Result r0 = r2.preInvoke(r3, r4, r5, r6, r7, r8, r9)
            boolean r0 = r0.isIntercept()
            if (r0 == 0) goto L5b
        L53:
            X.0J1o r0 = r6.c
            if (r0 == 0) goto L5a
            r0.onRequestPermissionsResult(r11, r12, r13)
        L5a:
            return
        L5b:
            super.onRequestPermissionsResult(r11, r12, r13)
            goto L53
        */
        throw new UnsupportedOperationException("Method not decompiled: X.ActivityC489520J1n.onRequestPermissionsResult(int, java.lang.String[], int[]):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0, types: [X.0H09, android.content.BroadcastReceiver] */
    /* JADX WARN: Type inference failed for: r13v1, types: [X.0H0A, android.content.BroadcastReceiver] */
    public final void W3(Bundle bundle, C484670Iso c484670Iso, SchemaInfo schemaInfo, SafeBundle safeBundle, boolean z) throws Exception {
        boolean z2;
        InterfaceC489530J1o gameActivity;
        if (bundle == null && (getIntent().getFlags() & 1048576) == 0 && (getIntent().getFlags() & 2097152) == 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        LaunchData launchDataCreateLaunchData = LaunchData.createLaunchData(z2, safeBundle);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#onCreate launchId=");
        sb.append(launchDataCreateLaunchData.routeId);
        sb.append(" savedInstanceState=");
        sb.append(bundle);
        sb.append(" isRecreate=");
        sb.append(launchDataCreateLaunchData.getFromHistory());
        sb.append(" restart=");
        sb.append(z);
        sb.append(" launchExtra=");
        sb.append(safeBundle.toBundle());
        sb.append(" schema=");
        sb.append(schemaInfo);
        BdpLogger.i("MiniGameContainerActivity", StringBuilderCache.release(sb));
        if (!launchDataCreateLaunchData.getLaunchFromFeedDirectPlay()) {
            ((GameTimeline) c484670Iso.getService(GameTimeline.class)).containerCreateBegin(launchDataCreateLaunchData.routeId);
        }
        LaunchInfo launchInfoLJIIIIZZ = MiniGameLaunchInfoPool.LJIIIIZZ(schemaInfo.getAppId());
        if (launchInfoLJIIIIZZ == 0) {
            BdpLogger.e("MiniGameContainerActivity", "#onCreate launchInfo == null");
        } else {
            launchInfoLJIIIIZZ.bindActivity(getClass());
        }
        this.e = c484670Iso;
        c484670Iso.f = c484670Iso.e.isSCGame();
        MiniGameAppInfoUtil.getInstance().setAppId(schemaInfo.getAppId());
        ((TimeLogger) c484670Iso.getService(TimeLogger.class)).logTimeDuration("MiniGameContainerActivity_onCreate");
        IMglFoldScreenService iMglFoldScreenService = (IMglFoldScreenService) BdpManager.getInst().getService(IMglFoldScreenService.class);
        Boolean bool = Boolean.FALSE;
        iMglFoldScreenService.setIsFoldDevice(safeBundle.getBoolean("params_is_fold_devices", bool));
        this.f = schemaInfo.getAnimation();
        if (((MiniGameViewService) this.e.getService(MiniGameViewService.class)).useActivityProxyHelper(isInHostStack())) {
            MiniGameViewService miniGameViewService = (MiniGameViewService) c484670Iso.getService(MiniGameViewService.class);
            boolean hasBoundActivity = miniGameViewService.getHasBoundActivity();
            miniGameViewService.bindActivity(this);
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, (View) BdpPool.directRun("MiniGameContainerActivity onCreateContentView", new ACallableS398S0100000_11(c484670Iso, 7)), new ViewGroup.LayoutParams(-1, -1));
            ((MiniAppStatusService) this.e.getService(MiniAppStatusService.class)).setCurrentActivity(this);
            if (launchDataCreateLaunchData.getLaunchFromFeedDirectPlay()) {
                ((FeedDirectPlayCardService) this.e.getService(FeedDirectPlayCardService.class)).onCreateContainerActivity(schemaInfo, launchDataCreateLaunchData, z);
                ((PlayableMiniGameService) this.e.getService(PlayableMiniGameService.class)).onCreateContainerActivity(launchDataCreateLaunchData);
            }
            MiniGameActivityProxyHelper miniGameActivityProxy = miniGameViewService.getMiniGameActivityProxy();
            if (miniGameActivityProxy instanceof InterfaceC489530J1o) {
                this.c = miniGameActivityProxy;
            }
            if (hasBoundActivity) {
                c484670Iso.getLog().i("MiniGameContainerActivity", "#onCreate hasBoundActivity == true");
                BdpPool.directRun("MiniGameContainerActivity dispatchHotLaunch", new ACallableS49S0300000_11(schemaInfo, launchDataCreateLaunchData, this, 4));
            } else {
                c484670Iso.getLog().i("MiniGameContainerActivity", "#onCreate hasBoundActivity == false");
                miniGameViewService.startLaunch(schemaInfo, launchDataCreateLaunchData, "activity");
            }
        } else {
            C484670Iso c484670Iso2 = this.e;
            boolean z3 = safeBundle.getBoolean("use_mix_unity_container", bool);
            if (C489550J1q.LIZ[schemaInfo.getHost().ordinal()] == 1) {
                if (schemaInfo.getMpType().equals("sc_game")) {
                    BdpLogger.i("MiniGameContainerActivity", "is sc game");
                    gameActivity = ((IUnityGameManagerService) c484670Iso2.getService(IUnityGameManagerService.class)).createUnityGameActivityProxy(this);
                } else {
                    BdpLogger.i("MiniGameContainerActivity", "is tmg game");
                    gameActivity = ((IGameModuleManagerService) c484670Iso2.getService(IGameModuleManagerService.class)).getGameActivity(this, schemaInfo.getAppId(), z3);
                }
                if (gameActivity == null) {
                    gameActivity = new AbstractC484000Irj(this) { // from class: X.0J1r
                        @Override // X.C1CDR
                        public final ViewGroup getBannerAdContainer() {
                            return null;
                        }

                        @Override // X.C1CDR
                        public final ViewGroup getVideoAdContainer() {
                            return null;
                        }

                        @Override // X.InterfaceC482120Ioh
                        public final void miniAppDownloadInstallProgress(int i) {
                        }

                        @Override // X.InterfaceC482120Ioh
                        public final void miniAppInstallSuccess() {
                        }

                        @Override // X.InterfaceC489530J1o
                        public final boolean onActivityResult(int i, int i2, Intent intent) {
                            return false;
                        }

                        @Override // X.InterfaceC489530J1o
                        public final void onAttachedToWindow() {
                        }

                        @Override // X.C1CDR
                        public final void onCloseVideoAd() {
                        }

                        @Override // X.InterfaceC482120Ioh
                        public final void onDOMReady() {
                        }

                        @Override // X.InterfaceC482120Ioh
                        public final void onEnvironmentReady() {
                        }

                        @Override // X.InterfaceC482120Ioh
                        public final void onFirstContentfulPaint(long j) {
                        }

                        @Override // X.InterfaceC482120Ioh
                        public final void onFirstScreenPaint(long j) {
                        }

                        @Override // X.AbstractC484000Irj, X.InterfaceC489530J1o
                        public final boolean onKeyDown(int i, KeyEvent keyEvent) {
                            return false;
                        }

                        @Override // X.InterfaceC482120Ioh
                        public final void onProgressChanged(int i) {
                        }

                        @Override // X.C1CDR
                        public final void onShowVideoAd() {
                        }

                        @Override // X.InterfaceC482120Ioh
                        public final void onStartLaunch(boolean z4) {
                        }

                        @Override // X.InterfaceC482120Ioh
                        public final void onUpdateMiniAppLaunchConfig() {
                        }

                        @Override // X.InterfaceC489530J1o
                        public final void onUserInteraction() {
                        }

                        @Override // X.InterfaceC482120Ioh
                        public final void postError(String str) {
                        }

                        @Override // X.InterfaceC489530J1o
                        public final void onBackPressed() {
                            ((LaunchScheduler) getAppContext().getService(LaunchScheduler.class)).tryFinishApp(100, ExitReason.ANDROID_PHYSICAL_BACK_BTN, " GameNotReady");
                        }

                        @Override // X.InterfaceC489530J1o
                        public final void onConfigurationChanged(Configuration configuration) {
                            MiniGameLaunchViewService miniGameLaunchViewService = this.mMiniGameLaunchViewService;
                            if (miniGameLaunchViewService != null) {
                                miniGameLaunchViewService.onConfigurationChanged(configuration);
                            }
                        }

                        @Override // X.AbstractC484000Irj, X.InterfaceC489530J1o
                        public final void onCreate(SchemaInfo schemaInfo2, LaunchData launchData) {
                            View preloadedLoadingView = ((PreloadManager) getMiniAppContext().getService(PreloadManager.class)).getPreloadedLoadingView(2);
                            if (preloadedLoadingView == null) {
                                try {
                                    GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this.mActivity, LayoutInflater.from(HostAppInfoUtil.getHostApplication()).inflate(R.layout.__res_0x7f0d2589, (ViewGroup) null));
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.mi.me.min1.gam.gam100", "oc", "java/lang/Throwable", ProfileManager.VERSION);
                                }
                            } else {
                                C496360JRv.LJIIZILJ(preloadedLoadingView);
                                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this.mActivity, preloadedLoadingView);
                            }
                            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
                            RelativeLayout relativeLayout = new RelativeLayout(getActivity());
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(relativeLayout, layoutParams);
                            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this.mActivity, relativeLayout);
                            this.mMiniGameLaunchViewService.addLaunchLoadingView(relativeLayout);
                            GameAppInfo gameAppInfo = getMiniAppContext().e;
                            this.mMiniGameLaunchViewService.updateGameInfo(new C492880JEl(gameAppInfo.getAppName(), gameAppInfo.getIcon(), gameAppInfo.getLoadingBg(), MiniAppSchemaParseHelper.INSTANCE.getToolbarStyle(gameAppInfo.getSchemeInfo())));
                            AbsBdpTitleBar bdpTitleBar = this.mMiniGameLaunchViewService.getBdpTitleBar();
                            if (bdpTitleBar != null) {
                                bdpTitleBar.setConfig(new AbsBdpTitleBar.TitleBarConfig(bdpTitleBar.getConfig().getOnClickHome(), bdpTitleBar.getConfig().getOnClickBack(), bdpTitleBar.getConfig().getOnClickMore(), new AObjectS302S0100000_11(this, 16), bdpTitleBar.getConfig().getOnClickXScreenSlide(), bdpTitleBar.getConfig().getOnLightStatusBar(), bdpTitleBar.getConfig().getReparentForCustom(), bdpTitleBar.getConfig().getNativizeTitleBar(), bdpTitleBar.getConfig().getOnRightViewVisibilityChanged()));
                            }
                        }
                    };
                    C481550Inm.LIZIZ(this.e, ErrorCode.MAIN.GAME_MODULE_NOT_READY.getCode());
                }
                this.c = gameActivity;
                gameActivity.onCreate(schemaInfo, launchDataCreateLaunchData);
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("should not use TTAppBrandTabUI ");
                sb2.append(schemaInfo.toString());
                throw new RuntimeException(StringBuilderCache.release(sb2));
            }
        }
        if (DebugUtil.isLocalTest() && !z) {
            ((BdpDevToolService) BdpManager.getInst().getService(BdpDevToolService.class)).initCoverage();
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("com.bytedance.starktest.precise.MINI_GAME_START");
            ?? r13 = new BroadcastReceiver() { // from class: X.0H09
                public AsyncContext _async_context;

                /* JADX WARN: Removed duplicated region for block: B:16:0x003d A[Catch: all -> 0x0047, TRY_LEAVE, TryCatch #0 {all -> 0x0047, blocks: (B:3:0x0006, B:9:0x001a, B:11:0x0026, B:13:0x002e, B:14:0x0031, B:16:0x003d), top: B:22:0x0006 }] */
                @Override // android.content.BroadcastReceiver
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onReceive(android.content.Context r4, android.content.Intent r5) {
                    /*
                        r3 = this;
                        com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext r0 = r3._async_context
                        boolean r2 = com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier.replay(r0)
                        com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet.dealWithVolumeChangedActionReceive(r5)     // Catch: java.lang.Throwable -> L47
                        com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet.dealWithLocationEnableChanged(r5)     // Catch: java.lang.Throwable -> L47
                        com.bytedance.ies.ugc.appcontext.AppMonitor r0 = com.bytedance.ies.ugc.appcontext.AppMonitor.INSTANCE     // Catch: java.lang.Throwable -> L47
                        boolean r0 = r0.isAppBackground()     // Catch: java.lang.Throwable -> L47
                        if (r0 != 0) goto L17
                        if (r5 == 0) goto L43
                        goto L1a
                    L17:
                        if (r5 == 0) goto L43
                        goto L31
                    L1a:
                        java.util.List<java.lang.String> r1 = com.ss.android.ugc.aweme.lancet.JatoBoostLancet.ignoreActionList     // Catch: java.lang.Throwable -> L47
                        java.lang.String r0 = r5.getAction()     // Catch: java.lang.Throwable -> L47
                        boolean r0 = r1.contains(r0)     // Catch: java.lang.Throwable -> L47
                        if (r0 != 0) goto L31
                        java.lang.String r0 = "onBroadcastReceiverReceive"
                        boolean r0 = com.ss.android.ugc.aweme.lancet.JatoBoostLancet.isEnable(r0)     // Catch: java.lang.Throwable -> L47
                        if (r0 == 0) goto L31
                        com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper.onReceiverReceive()     // Catch: java.lang.Throwable -> L47
                    L31:
                        java.lang.String r1 = r5.getAction()     // Catch: java.lang.Throwable -> L47
                        java.lang.String r0 = "com.bytedance.starktest.precise.MINI_GAME_START"
                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)     // Catch: java.lang.Throwable -> L47
                        if (r0 == 0) goto L43
                        com.bytedance.minigame.merge.cpapi.impl.handler.innerability.reflect.ReflectHelper r1 = com.bytedance.minigame.merge.cpapi.impl.handler.innerability.reflect.ReflectHelper.INSTANCE     // Catch: java.lang.Throwable -> L47
                        r0 = 0
                        r1.reflectByCaches(r0)     // Catch: java.lang.Throwable -> L47
                    L43:
                        com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier.restore(r2)
                        return
                    L47:
                        r0 = move-exception
                        com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier.restore(r2)
                        throw r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C0H09.onReceive(android.content.Context, android.content.Intent):void");
                }
            };
            this.g = r13;
            int i = Build.VERSION.SDK_INT;
            if (i > 33) {
                GlobalProxyLancet.com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(this, r13, intentFilter, null, null, 2);
            } else {
                GlobalProxyLancet.com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(this, r13, intentFilter, null, null);
            }
            IntentFilter intentFilter2 = new IntentFilter();
            intentFilter2.addAction("com.bytedance.starktest.precise.MINI_GAME_FINISH");
            ?? r132 = new BroadcastReceiver() { // from class: X.0H0A
                public AsyncContext _async_context;

                /* JADX WARN: Removed duplicated region for block: B:16:0x003d A[Catch: all -> 0x0047, TRY_LEAVE, TryCatch #0 {all -> 0x0047, blocks: (B:3:0x0006, B:9:0x001a, B:11:0x0026, B:13:0x002e, B:14:0x0031, B:16:0x003d), top: B:22:0x0006 }] */
                @Override // android.content.BroadcastReceiver
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onReceive(android.content.Context r4, android.content.Intent r5) {
                    /*
                        r3 = this;
                        com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext r0 = r3._async_context
                        boolean r2 = com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier.replay(r0)
                        com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet.dealWithVolumeChangedActionReceive(r5)     // Catch: java.lang.Throwable -> L47
                        com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet.dealWithLocationEnableChanged(r5)     // Catch: java.lang.Throwable -> L47
                        com.bytedance.ies.ugc.appcontext.AppMonitor r0 = com.bytedance.ies.ugc.appcontext.AppMonitor.INSTANCE     // Catch: java.lang.Throwable -> L47
                        boolean r0 = r0.isAppBackground()     // Catch: java.lang.Throwable -> L47
                        if (r0 != 0) goto L17
                        if (r5 == 0) goto L43
                        goto L1a
                    L17:
                        if (r5 == 0) goto L43
                        goto L31
                    L1a:
                        java.util.List<java.lang.String> r1 = com.ss.android.ugc.aweme.lancet.JatoBoostLancet.ignoreActionList     // Catch: java.lang.Throwable -> L47
                        java.lang.String r0 = r5.getAction()     // Catch: java.lang.Throwable -> L47
                        boolean r0 = r1.contains(r0)     // Catch: java.lang.Throwable -> L47
                        if (r0 != 0) goto L31
                        java.lang.String r0 = "onBroadcastReceiverReceive"
                        boolean r0 = com.ss.android.ugc.aweme.lancet.JatoBoostLancet.isEnable(r0)     // Catch: java.lang.Throwable -> L47
                        if (r0 == 0) goto L31
                        com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper.onReceiverReceive()     // Catch: java.lang.Throwable -> L47
                    L31:
                        java.lang.String r1 = r5.getAction()     // Catch: java.lang.Throwable -> L47
                        java.lang.String r0 = "com.bytedance.starktest.precise.MINI_GAME_FINISH"
                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)     // Catch: java.lang.Throwable -> L47
                        if (r0 == 0) goto L43
                        com.bytedance.minigame.merge.cpapi.impl.handler.innerability.reflect.ReflectHelper r1 = com.bytedance.minigame.merge.cpapi.impl.handler.innerability.reflect.ReflectHelper.INSTANCE     // Catch: java.lang.Throwable -> L47
                        r0 = 1
                        r1.reflectByCaches(r0)     // Catch: java.lang.Throwable -> L47
                    L43:
                        com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier.restore(r2)
                        return
                    L47:
                        r0 = move-exception
                        com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier.restore(r2)
                        throw r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C0H0A.onReceive(android.content.Context, android.content.Intent):void");
                }
            };
            this.h = r132;
            if (i > 33) {
                GlobalProxyLancet.com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(this, r132, intentFilter2, null, null, 2);
            } else {
                GlobalProxyLancet.com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(this, r132, intentFilter2, null, null);
            }
        }
        if (!this.e.e.isPlayableGame()) {
            C0J9U.LJFF(new Runnable() { // from class: X.0IsB
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C485620IuL.LIZIZ();
                    C485620IuL.LJ();
                    C485620IuL.LJI();
                    C483820IrR.LIZJ(this.a.e.e.getAppId());
                    C485620IuL.LIZJ();
                }
            }, ThreadPools.defaults(), true);
        }
        if (!launchDataCreateLaunchData.getLaunchFromFeedDirectPlay()) {
            ((GameTimeline) c484670Iso.getService(GameTimeline.class)).containerCreateEnd(launchDataCreateLaunchData.routeId);
        }
    }
}
