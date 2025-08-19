package X;

import android.app.ActionBar;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.app.Dialog;
import android.app.DirectAction;
import android.app.Fragment;
import android.app.FragmentManager;
import android.app.LoaderManager;
import android.app.PendingIntent;
import android.app.PictureInPictureParams;
import android.app.PictureInPictureUiState;
import android.app.ProgressDialog;
import android.app.SharedElementCallback;
import android.app.TaskStackBuilder;
import android.app.VoiceInteractor;
import android.app.assist.AssistContent;
import android.content.AttributionSource;
import android.content.BroadcastReceiver;
import android.content.ComponentCallbacks;
import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.ContextParams;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.IntentSender;
import android.content.LocusId;
import android.content.ServiceConnection;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.database.Cursor;
import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import android.os.PersistableBundle;
import android.text.TextUtils;
import android.transition.Scene;
import android.transition.TransitionManager;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.ContextMenu;
import android.view.Display;
import android.view.DragAndDropPermissions;
import android.view.DragEvent;
import android.view.KeyEvent;
import android.view.KeyboardShortcutGroup;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.SearchEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import android.widget.FrameLayout;
import android.widget.Toolbar;
import androidx.appcompat.app.ActionBarDrawerToggle$Delegate;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.bdp.bdpbase.util.ReflectUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.ies.uikit.base.LifeCycleMonitor;
import com.bytedance.ies.uikit.statusbar.WindowTintManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.sysoptimizer.ReceiverRegisterCrashOptimizer;
import com.bytedance.sysoptimizer.ReceiverRegisterLancet;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.analysis.Analysis;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.activity.ActivityResultListener;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.detail.ui.DetailActivity;
import com.ss.android.ugc.aweme.detail.ui.DetailFragment;
import com.ss.android.ugc.aweme.experiment.LocationStateOptAB;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.horizon.model.HorizonImageLoadParams;
import com.ss.android.ugc.aweme.im.camera.ImEditOutData;
import com.ss.android.ugc.aweme.ipc.IPCLiveOptAB;
import com.ss.android.ugc.aweme.ipc.IPCOpt;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lancet.DecorViewLancet;
import com.ss.android.ugc.aweme.lancet.ipc.FileDirLancet;
import com.ss.android.ugc.aweme.lancet.ipc.OrientationLancet;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.lancet.miuiwidget.MiuiOptLancet;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.aweme.ml.api.MLCommonService;
import com.ss.android.ugc.aweme.opt.DetailActivityOOMAccessStackUpload;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.DeepLinkBackUrlAllowListSetting;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.LocationStateHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.utils.VideoBrightHelper;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.PrintWriter;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.function.Consumer;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1E8W, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1E8W extends DetailActivity {
    public static final C1E8W H1;

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity, X.AnonymousClass1463
    public final FrameLayout C0() {
        e5("getTransitionVideoContainer");
        return this.h;
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity
    public final void H4() {
        e5("initSwipeDismissFrameLayout");
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity
    public final boolean N4() {
        e5("isResume");
        return this.q;
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity
    public final void b5() {
        e5("updatePendantShowScene");
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final void clearWallpaper() {
        e5("clearWallpaper");
    }

    @Override // android.app.Activity
    public final void closeContextMenu() {
        e5("closeContextMenu");
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity
    public final void closeOptionsMenu() {
        e5("closeOptionsMenu");
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity, com.ss.android.ugc.aweme.base.AmeActivity
    public final boolean enableUIRefreshMonitor() {
        e5("enableUIRefreshMonitor");
        return false;
    }

    @Override // android.app.Activity
    public final void enterPictureInPictureMode() {
        e5("enterPictureInPictureMode");
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        e5("finish");
    }

    @Override // android.app.Activity
    public final void finishAffinity() {
        e5("finishAffinity");
    }

    @Override // android.app.Activity
    public final void finishAfterTransition() {
        e5("finishAfterTransition");
    }

    @Override // android.app.Activity
    public final void finishAndRemoveTask() {
        e5("finishAndRemoveTask");
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity, X.C0QLV
    public final /* bridge */ /* synthetic */ InterfaceC1017790cU2 getInflater() {
        return getInflater();
    }

    @Override // android.app.Activity
    public final boolean isDestroyed() {
        e5("isDestroyed");
        return true;
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final boolean isDestroyed2() {
        e5("isDestroyed2");
        return true;
    }

    @Override // android.app.Activity
    public final boolean isFinishing() {
        e5("isFinishing");
        return true;
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.ss.android.ugc.aweme.base.api.IBindEventBus
    public final boolean isRegisterEventBus() {
        e5("isRegisterEventBus");
        return true;
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity
    public final void l4() {
        e5("getActivityLayoutResId");
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onAttachedToWindow() {
        e5("onAttachedToWindow");
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        e5("onBackPressed");
    }

    @Override // android.app.Activity
    public final void onLocalVoiceInteractionStarted() {
        e5("onLocalVoiceInteractionStarted");
    }

    @Override // android.app.Activity
    public final void onLocalVoiceInteractionStopped() {
        e5("onLocalVoiceInteractionStopped");
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStateNotSaved() {
        e5("onStateNotSaved");
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void onUserLeaveHint() {
        e5("onUserLeaveHint");
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity
    public final void openOptionsMenu() {
        e5("openOptionsMenu");
    }

    @Override // android.app.Activity
    public final void postponeEnterTransition() {
        e5("postponeEnterTransition");
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity
    public final C0M3A q4() {
        e5("getExtHelper");
        return this.K;
    }

    @Override // android.app.Activity
    public final void recreate() {
        e5("recreate");
    }

    @Override // android.app.Activity
    public final boolean releaseInstance() {
        e5("releaseInstance");
        return false;
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity, com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        e5("setStatusBarColor");
    }

    @Override // android.app.Activity
    public final void showLockTaskEscapeMessage() {
        e5("showLockTaskEscapeMessage");
    }

    @Override // android.app.Activity
    public final void startLockTask() {
        e5("startLockTask");
    }

    @Override // android.app.Activity
    public final void startPostponedEnterTransition() {
        e5("startPostponedEnterTransition");
    }

    @Override // android.app.Activity
    public final void stopLocalVoiceInteraction() {
        e5("stopLocalVoiceInteraction");
    }

    @Override // android.app.Activity
    public final void stopLockTask() {
        e5("stopLockTask");
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity, X.AnonymousClass1463
    public final FrameLayout u1() {
        e5("getTransitionPicContainer");
        return this.k;
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity, com.ss.android.ugc.aweme.base.AmeActivity
    public final boolean useNewActivitySlideStyle() {
        e5("useNewActivitySlideStyle");
        return false;
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity, X.InterfaceC1296600jjj
    public final String K0() {
        e5("getFinishMethod");
        String str = this.M;
        Intrinsics.checkNotNullExpressionValue(str, "getFinishMethod(...)");
        return str;
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity
    public final Boolean L4() {
        e5("isEnterFromXTab");
        Boolean boolL4 = super.L4();
        Intrinsics.checkNotNullExpressionValue(boolL4, "isEnterFromXTab(...)");
        return boolL4;
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity, X.InterfaceC207641166y
    public final Aweme LJJLIIIJJI() {
        e5("getCurAweme");
        return super.LJJLIIIJJI();
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity, X.AnonymousClass1463
    public final AbstractC1979207iN LLIFFJFJJ() {
        e5("getDetailFragmentPanel");
        return super.LLIFFJFJJ();
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity, X.InterfaceC207641166y
    public final boolean LLZZZIL() {
        e5("getOnFeedPage");
        return super.LLZZZIL();
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity
    public final boolean P4() {
        e5("isSwipeDismissEnableDragDown");
        return super.P4();
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity
    public final boolean a4() {
        e5("canShowFloatOnDylite");
        return super.a4();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity
    public final boolean checkIfCanShowToast() {
        e5("checkIfCanShowToast");
        return super.checkIfCanShowToast();
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity
    public final boolean checkIsMainThread() {
        e5("checkIsMainThread");
        return super.checkIsMainThread();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Context createDeviceProtectedStorageContext() {
        e5("createDeviceProtectedStorageContext");
        return super.createDeviceProtectedStorageContext();
    }

    public final Activity d5() {
        Activity mainActivity = ActivityStack.getMainActivity();
        if (mainActivity == null) {
            return ActivityStack.getTopActivity();
        }
        return mainActivity;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final String[] databaseList() {
        e5("databaseList");
        return super.databaseList();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.bytedance.common.utility.ICustomToast
    public final void dismissCustomToast() {
        e5("dismissCustomToast");
        super.dismissCustomToast();
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity
    public final void dismissProgressDialog() {
        e5("dismissProgressDialog");
        super.dismissProgressDialog();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity
    public final boolean enableAudioFocusIntercept() {
        e5("enableAudioFocusIntercept");
        return super.enableAudioFocusIntercept();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final boolean enableInitHook() {
        e5("enableInitHook");
        return super.enableInitHook();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final boolean enableMobClick() {
        e5("enableMobClick");
        return super.enableMobClick();
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity
    public final void executeEnterAnimation() {
        e5("executeEnterAnimation");
        super.executeEnterAnimation();
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity
    public final void executeExitAnimation() {
        e5("executeExitAnimation");
        super.executeExitAnimation();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final String[] fileList() {
        e5("fileList");
        return super.fileList();
    }

    @Override // android.app.Activity
    public final ActionBar getActionBar() {
        e5("getActionBar");
        return super.getActionBar();
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.ss.android.ugc.aweme.analysis.AnalysisProvider
    public final Analysis getAnalysis() {
        e5("getAnalysis");
        return super.getAnalysis();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Context getApplicationContext() {
        e5("getApplicationContext");
        return AppContextManager.INSTANCE.getApplicationContext();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final ApplicationInfo getApplicationInfo() {
        e5("getApplicationInfo");
        return AppContextManager.INSTANCE.getApplicationContext().getApplicationInfo();
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final AssetManager getAssets() {
        e5("getAssets");
        return super.getAssets();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final AttributionSource getAttributionSource() {
        e5("getAttributionSource");
        AttributionSource attributionSource = super.getAttributionSource();
        Intrinsics.checkNotNullExpressionValue(attributionSource, "getAttributionSource(...)");
        return attributionSource;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final String getAttributionTag() {
        e5("getAttributionTag");
        return super.getAttributionTag();
    }

    @Override // android.content.ContextWrapper
    public final Context getBaseContext() {
        e5("getBaseContext");
        return super.getBaseContext();
    }

    @Override // android.app.Activity
    public final ComponentName getCallingActivity() {
        e5("getCallingActivity");
        return super.getCallingActivity();
    }

    @Override // android.app.Activity
    public final String getCallingPackage() {
        e5("getCallingPackage");
        return super.getCallingPackage();
    }

    @Override // android.app.Activity
    public final int getChangingConfigurations() {
        e5("getChangingConfigurations");
        return super.getChangingConfigurations();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final File getCodeCacheDir() {
        e5("getCodeCacheDir");
        return super.getCodeCacheDir();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final ContentResolver getContentResolver() {
        e5("getContentResolver");
        return super.getContentResolver();
    }

    @Override // android.app.Activity
    public final Scene getContentScene() {
        e5("getContentScene");
        return super.getContentScene();
    }

    @Override // android.app.Activity
    public final TransitionManager getContentTransitionManager() {
        e5("getContentTransitionManager");
        return super.getContentTransitionManager();
    }

    @Override // android.app.Activity
    public final View getCurrentFocus() {
        e5("getCurrentFocus");
        return super.getCurrentFocus();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final File getDataDir() {
        e5("getDataDir");
        return super.getDataDir();
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity, com.ss.android.ugc.aweme.base.AmeActivity
    public final String[] getDeepLinkBackUrlAllowListSetting() {
        e5("getDeepLinkBackUrlAllowListSetting");
        return DeepLinkBackUrlAllowListSetting.getDeepLinkBackUrlAllowListSetting();
    }

    @Override // androidx.activity.ComponentActivity, androidx.lifecycle.HasDefaultViewModelProviderFactory
    public final ViewModelProvider.Factory getDefaultViewModelProviderFactory() {
        e5("getDefaultViewModelProviderFactory");
        ViewModelProvider.Factory defaultViewModelProviderFactory = super.getDefaultViewModelProviderFactory();
        Intrinsics.checkNotNullExpressionValue(defaultViewModelProviderFactory, "<get-defaultViewModelProviderFactory>(...)");
        return defaultViewModelProviderFactory;
    }

    @Override // androidx.appcompat.app.AppCompatActivity
    public final AppCompatDelegate getDelegate() {
        e5("getDelegate");
        AppCompatDelegate delegate = super.getDelegate();
        Intrinsics.checkNotNullExpressionValue(delegate, "getDelegate(...)");
        return delegate;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Display getDisplay() {
        e5("getDisplay");
        return super.getDisplay();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.appcompat.app.ActionBarDrawerToggle$DelegateProvider
    public final ActionBarDrawerToggle$Delegate getDrawerToggleDelegate() {
        e5("getDrawerToggleDelegate");
        return super.getDrawerToggleDelegate();
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity, X.InterfaceC207641166y
    public final String getEnterFrom() {
        e5("getEnterFrom");
        return super.getEnterFrom();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final File[] getExternalCacheDirs() {
        e5("getExternalCacheDirs");
        return super.getExternalCacheDirs();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final File[] getExternalMediaDirs() {
        e5("getExternalMediaDirs");
        return super.getExternalMediaDirs();
    }

    @Override // android.app.Activity
    public final FragmentManager getFragmentManager() {
        e5("getFragmentManager");
        return super.getFragmentManager();
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity, X.C0LNI
    public final InterfaceC1296730jjw getHelper() {
        e5("getHelper");
        return super.getHelper();
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final Intent getIntent() {
        e5("getIntent");
        return ActivityStack.getTopActivity().getIntent();
    }

    @Override // androidx.activity.ComponentActivity
    public final Object getLastCustomNonConfigurationInstance() {
        e5("getLastCustomNonConfigurationInstance");
        return super.getLastCustomNonConfigurationInstance();
    }

    @Override // android.app.Activity
    public final Object getLastNonConfigurationInstance() {
        e5("getLastNonConfigurationInstance");
        return super.getLastNonConfigurationInstance();
    }

    @Override // android.app.Activity
    public final LayoutInflater getLayoutInflater() {
        e5("getLayoutInflater");
        LayoutInflater layoutInflater = super.getLayoutInflater();
        Intrinsics.checkNotNullExpressionValue(layoutInflater, "getLayoutInflater(...)");
        return layoutInflater;
    }

    @Override // android.app.Activity
    public final LoaderManager getLoaderManager() {
        e5("getLoaderManager");
        return super.getLoaderManager();
    }

    @Override // android.app.Activity
    public final String getLocalClassName() {
        e5("getLocalClassName");
        String localClassName = super.getLocalClassName();
        Intrinsics.checkNotNullExpressionValue(localClassName, "getLocalClassName(...)");
        return localClassName;
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity
    public final int getLocalCurrentSkin() {
        e5("getLocalCurrentSkin");
        return super.getLocalCurrentSkin();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Executor getMainExecutor() {
        e5("getMainExecutor");
        return super.getMainExecutor();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Looper getMainLooper() {
        e5("getMainLooper");
        return super.getMainLooper();
    }

    @Override // android.app.Activity
    public final int getMaxNumPictureInPictureActions() {
        e5("getMaxNumPictureInPictureActions");
        return super.getMaxNumPictureInPictureActions();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity
    public final MenuInflater getMenuInflater() {
        e5("getMenuInflater");
        MenuInflater menuInflater = super.getMenuInflater();
        Intrinsics.checkNotNullExpressionValue(menuInflater, "getMenuInflater(...)");
        return menuInflater;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final File getNoBackupFilesDir() {
        e5("getNoBackupFilesDir");
        return super.getNoBackupFilesDir();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final File getObbDir() {
        e5("getObbDir");
        return super.getObbDir();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final File[] getObbDirs() {
        e5("getObbDirs");
        return super.getObbDirs();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final String getOpPackageName() {
        e5("getOpPackageName");
        String opPackageName = super.getOpPackageName();
        Intrinsics.checkNotNullExpressionValue(opPackageName, "getOpPackageName(...)");
        return opPackageName;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final String getPackageCodePath() {
        e5("getPackageCodePath");
        return super.getPackageCodePath();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final PackageManager getPackageManager() {
        e5("getPackageManager");
        return super.getPackageManager();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final String getPackageResourcePath() {
        e5("getPackageResourcePath");
        return super.getPackageResourcePath();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final ContextParams getParams() {
        e5("getParams");
        return super.getParams();
    }

    @Override // android.app.Activity
    public final Intent getParentActivityIntent() {
        e5("getParentActivityIntent");
        return super.getParentActivityIntent();
    }

    @Override // android.app.Activity
    public final Uri getReferrer() {
        e5("getReferrer");
        return super.getReferrer();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final int getRootViewId() {
        e5("getRootViewId");
        return super.getRootViewId();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final int getStatusBarBgColor() {
        e5("getStatusBarBgColor");
        return super.getStatusBarBgColor();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final int getStatusBarColor() {
        e5("getStatusBarColor");
        return super.getStatusBarColor();
    }

    @Override // androidx.appcompat.app.AppCompatActivity
    public final androidx.appcompat.app.ActionBar getSupportActionBar() {
        e5("getSupportActionBar");
        return super.getSupportActionBar();
    }

    @Override // androidx.fragment.app.FragmentActivity
    public final androidx.fragment.app.FragmentManager getSupportFragmentManager() {
        e5("getSupportFragmentManager");
        androidx.fragment.app.FragmentManager supportFragmentManager = super.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        return supportFragmentManager;
    }

    @Override // androidx.fragment.app.FragmentActivity
    public final AbstractC2280941E9p getSupportLoaderManager() {
        e5("getSupportLoaderManager");
        AbstractC2280941E9p supportLoaderManager = super.getSupportLoaderManager();
        Intrinsics.checkNotNullExpressionValue(supportLoaderManager, "getSupportLoaderManager(...)");
        return supportLoaderManager;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.core.app.TaskStackBuilder.SupportParentable
    public final Intent getSupportParentActivityIntent() {
        e5("getSupportParentActivityIntent");
        return super.getSupportParentActivityIntent();
    }

    @Override // android.app.Activity
    public final int getTaskId() {
        e5("getTaskId");
        return super.getTaskId();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final WindowTintManager getTintManager() {
        e5("getTintManager");
        return super.getTintManager();
    }

    @Override // androidx.activity.ComponentActivity, androidx.lifecycle.ViewModelStoreOwner
    public final ViewModelStore getViewModelStore() {
        e5("getViewModelStore");
        ViewModelStore viewModelStore = super.getViewModelStore();
        Intrinsics.checkNotNullExpressionValue(viewModelStore, "<get-viewModelStore>(...)");
        return viewModelStore;
    }

    @Override // android.app.Activity
    public final VoiceInteractor getVoiceInteractor() {
        e5("getVoiceInteractor");
        return super.getVoiceInteractor();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Drawable getWallpaper() {
        e5("getWallpaper");
        return super.getWallpaper();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final int getWallpaperDesiredMinimumHeight() {
        e5("getWallpaperDesiredMinimumHeight");
        return super.getWallpaperDesiredMinimumHeight();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final int getWallpaperDesiredMinimumWidth() {
        e5("getWallpaperDesiredMinimumWidth");
        return super.getWallpaperDesiredMinimumWidth();
    }

    @Override // android.app.Activity
    public final WindowManager getWindowManager() {
        e5("getWindowManager");
        return super.getWindowManager();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final int getWindowsFlags() {
        e5("getWindowsFlags");
        return super.getWindowsFlags();
    }

    public final int hashCode() {
        e5("hashCode");
        return super.hashCode();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity
    public final void hideCustomToastStatusBar() {
        e5("hideCustomToastStatusBar");
        super.hideCustomToastStatusBar();
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity
    public final void initActivitySlide() {
        e5("initActivitySlide");
        super.initActivitySlide();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity
    public final void invalidateOptionsMenu() {
        e5("invalidateOptionsMenu");
        super.invalidateOptionsMenu();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, com.bytedance.ies.uikit.base.IComponent
    public final boolean isActive() {
        e5("isActive");
        return super.isActive();
    }

    @Override // android.app.Activity
    public final boolean isActivityTransitionRunning() {
        e5("isActivityTransitionRunning");
        return super.isActivityTransitionRunning();
    }

    @Override // android.app.Activity
    public final boolean isChangingConfigurations() {
        e5("isChangingConfigurations");
        return super.isChangingConfigurations();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final boolean isDeviceProtectedStorage() {
        e5("isDeviceProtectedStorage");
        return super.isDeviceProtectedStorage();
    }

    @Override // android.app.Activity
    public final boolean isImmersive() {
        e5("isImmersive");
        return super.isImmersive();
    }

    @Override // android.app.Activity
    public final boolean isInMultiWindowMode() {
        e5("isInMultiWindowMode");
        return super.isInMultiWindowMode();
    }

    @Override // android.app.Activity
    public final boolean isInPictureInPictureMode() {
        e5("isInPictureInPictureMode");
        return super.isInPictureInPictureMode();
    }

    @Override // android.app.Activity
    public final boolean isLaunchedFromBubble() {
        e5("isLaunchedFromBubble");
        return super.isLaunchedFromBubble();
    }

    @Override // android.app.Activity
    public final boolean isLocalVoiceInteractionSupported() {
        e5("isLocalVoiceInteractionSupported");
        return super.isLocalVoiceInteractionSupported();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final boolean isRestricted() {
        e5("isRestricted");
        return super.isRestricted();
    }

    @Override // android.app.Activity
    public final boolean isTaskRoot() {
        e5("isTaskRoot");
        return super.isTaskRoot();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final boolean isUiContext() {
        e5("isUiContext");
        return super.isUiContext();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, com.bytedance.ies.uikit.base.IComponent
    public final boolean isViewValid() {
        e5("isViewValid");
        return super.isViewValid();
    }

    @Override // android.app.Activity
    public final boolean isVoiceInteraction() {
        e5("isVoiceInteraction");
        return super.isVoiceInteraction();
    }

    @Override // android.app.Activity
    public final boolean isVoiceInteractionRoot() {
        e5("isVoiceInteractionRoot");
        return super.isVoiceInteractionRoot();
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity
    public final String o4() {
        e5("getEventType");
        return super.o4();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.Window.Callback
    public final void onContentChanged() {
        e5("onContentChanged");
        super.onContentChanged();
    }

    @Override // android.app.Activity
    public final CharSequence onCreateDescription() {
        e5("onCreateDescription");
        return super.onCreateDescription();
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        e5("onDestroy");
        super.onDestroy();
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        e5("onDetachedFromWindow");
        super.onDetachedFromWindow();
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity, android.app.Activity
    public final void onEnterAnimationComplete() {
        boolean zPush = SceneContextTracker.push(this, "onEnterAnimationComplete", "activity");
        e5("onEnterAnimationComplete");
        SceneContextTracker.pop(zPush);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public final void onLowMemory() {
        e5("onLowMemory");
        super.onLowMemory();
    }

    @Override // android.app.Activity
    public final boolean onNavigateUp() {
        e5("onNavigateUp");
        return super.onNavigateUp();
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        e5("onPause");
        super.onPause();
    }

    @Override // android.app.Activity
    public final boolean onPictureInPictureRequested() {
        e5("onPictureInPictureRequested");
        return super.onPictureInPictureRequested();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPostResume() {
        e5("onPostResume");
        super.onPostResume();
    }

    @Override // android.app.Activity
    public final Uri onProvideReferrer() {
        e5("onProvideReferrer");
        return super.onProvideReferrer();
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity, android.app.Activity
    public final void onRestart() {
        e5("onRestart");
        super.onRestart();
    }

    @Override // androidx.fragment.app.FragmentActivity
    public final void onResumeFragments() {
        e5("onResumeFragments");
        super.onResumeFragments();
    }

    @Override // androidx.activity.ComponentActivity
    public final Object onRetainCustomNonConfigurationInstance() {
        e5("onRetainCustomNonConfigurationInstance");
        return super.onRetainCustomNonConfigurationInstance();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity
    public final void onSupportContentChanged() {
        e5("onSupportContentChanged");
        super.onSupportContentChanged();
    }

    @Override // androidx.appcompat.app.AppCompatActivity
    public final boolean onSupportNavigateUp() {
        e5("onSupportNavigateUp");
        return super.onSupportNavigateUp();
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.ss.android.ugc.aweme.base.utils.SwipeBackHelperV2.OnSwipeChangeListener
    public final boolean onSwipePreCancelConfirm() {
        e5("onSwipePreCancelConfirm");
        return super.onSwipePreCancelConfirm();
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void onUserInteraction() {
        e5("onUserInteraction");
        super.onUserInteraction();
    }

    @Override // android.app.Activity
    public final void onVisibleBehindCanceled() {
        e5("onVisibleBehindCanceled");
        super.onVisibleBehindCanceled();
    }

    @Override // androidx.activity.ComponentActivity, androidx.activity.contextaware.ContextAware
    public final Context peekAvailableContext() {
        e5("peekAvailableContext");
        return super.peekAvailableContext();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Drawable peekWallpaper() {
        e5("peekWallpaper");
        return super.peekWallpaper();
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity
    public final String r4() {
        e5("getFromEntrance");
        return super.r4();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void reportFullyDrawn() {
        e5("reportFullyDrawn");
        super.reportFullyDrawn();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final void requestDisableOptimizeViewHierarchy() {
        e5("requestDisableOptimizeViewHierarchy");
        super.requestDisableOptimizeViewHierarchy();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity
    public final void showCustomToastStatusBar() {
        e5("showCustomToastStatusBar");
        super.showCustomToastStatusBar();
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity
    public final int subscriberPriority() {
        e5("subscriberPriority");
        return super.subscriberPriority();
    }

    @Override // androidx.fragment.app.FragmentActivity
    public final void supportFinishAfterTransition() {
        e5("supportFinishAfterTransition");
        super.supportFinishAfterTransition();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity
    public final void supportInvalidateOptionsMenu() {
        e5("supportInvalidateOptionsMenu");
        super.supportInvalidateOptionsMenu();
    }

    @Override // androidx.fragment.app.FragmentActivity
    public final void supportPostponeEnterTransition() {
        e5("supportPostponeEnterTransition");
        super.supportPostponeEnterTransition();
    }

    @Override // androidx.fragment.app.FragmentActivity
    public final void supportStartPostponedEnterTransition() {
        e5("supportStartPostponedEnterTransition");
        super.supportStartPostponedEnterTransition();
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity
    /* renamed from: t4 */
    public final C1180380giH getInflater() {
        e5("getInflater");
        C1180380giH c1180380giHT4 = super.getInflater();
        Intrinsics.checkNotNullExpressionValue(c1180380giHT4, "getInflater(...)");
        return c1180380giHT4;
    }

    public final String toString() {
        e5("toString");
        return super.toString();
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity
    public final void tryRemoveDeeplinkBackView() {
        e5("tryRemoveDeeplinkBackView");
        super.tryRemoveDeeplinkBackView();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final boolean useImmerseMode() {
        e5("useImmerseMode");
        return super.useImmerseMode();
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity
    public final boolean useNewActivityInOutAnimation() {
        e5("useNewActivityInOutAnimation");
        return super.useNewActivityInOutAnimation();
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity
    public final int v4() {
        e5("getPageFragmentLayoutResId");
        return R.layout.__res_0x7f0d0b27;
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity
    public final int[] w4() {
        e5("getPreloadLayoutArray");
        return super.w4();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final ClassLoader getClassLoader() {
        e5("getClassLoader");
        Activity activityD5 = d5();
        if (activityD5 != null) {
            return activityD5.getClassLoader();
        }
        return null;
    }

    @Override // android.app.Activity
    public final ComponentName getComponentName() {
        e5("getComponentName");
        Activity activityD5 = d5();
        if (activityD5 != null) {
            return activityD5.getComponentName();
        }
        return null;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final String getPackageName() {
        e5("getPackageName");
        Activity activityD5 = d5();
        if (activityD5 != null) {
            return activityD5.getPackageName();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity, androidx.appcompat.app.AppCompatActivity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final Resources getResources() {
        e5("getResources");
        Activity activityD5 = d5();
        if (activityD5 != null) {
            return activityD5.getResources();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final Resources.Theme getTheme() {
        e5("getTheme");
        Activity activityD5 = d5();
        if (activityD5 != null) {
            return activityD5.getTheme();
        }
        return null;
    }

    @Override // android.app.Activity
    public final Window getWindow() {
        e5("getWindow");
        Activity activityD5 = d5();
        if (activityD5 != null) {
            return activityD5.getWindow();
        }
        return null;
    }

    @Override // android.app.Activity
    public final boolean hasWindowFocus() {
        Thread threadCurrentThread;
        e5("hasWindowFocus");
        boolean zHasWindowFocus = super.hasWindowFocus();
        if (DecorViewLancet.isEnable && (threadCurrentThread = ThreadMethodProxy.currentThread()) != DecorViewLancet.sMainThread) {
            DecorViewLancet.generateDebugInfo(threadCurrentThread, "hasWindowFocus");
        }
        return zHasWindowFocus;
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity
    public final void onNightModeChanged() {
        e5("onNightModeChanged");
        super.onNightModeChanged();
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        e5("onResume");
        super.onResume();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean onSearchRequested() {
        e5("onSearchRequested");
        return super.onSearchRequested();
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        e5("onStart");
        super.onStart();
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity
    public final ProgressDialog showProgressDialog() {
        e5("showProgressDialog");
        return super.showProgressDialog();
    }

    static {
        C1E8W c1e8w = new C1E8W();
        H1 = c1e8w;
        c1e8w.attachBaseContext(ApplicationHolder.getApplication());
        try {
            ReflectUtil.setFieldOrThrow(c1e8w, "mApplication", AppContextManager.INSTANCE.getApplicationContext());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.op.dum4", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(e);
        }
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        e5("getLifecycle");
        Lifecycle lifecycle = super.getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) && lifecycle.getCurrentState() != Lifecycle.State.DESTROYED) {
            try {
                ((LifecycleRegistry) lifecycle).setCurrentState(Lifecycle.State.DESTROYED);
                return lifecycle;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.op.dum4", "glif1", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.logException(e);
            }
        }
        return lifecycle;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final File getCacheDir() {
        String absolutePath;
        e5("getCacheDir");
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            File cacheDir = super.getCacheDir();
            FileDirLancet.cacheDir = cacheDir;
            return cacheDir;
        }
        if (FileDirLancet.cacheDir != null && IPCOpt.optDir()) {
            if (IPCOpt.needCheck()) {
                File cacheDir2 = super.getCacheDir();
                if (cacheDir2 != null) {
                    absolutePath = cacheDir2.getAbsolutePath();
                } else {
                    absolutePath = null;
                }
                IPCOpt.compareOpt("sm_dir", absolutePath, FileDirLancet.cacheDir.getAbsolutePath());
            }
            return FileDirLancet.cacheDir;
        }
        File cacheDir3 = super.getCacheDir();
        FileDirLancet.cacheDir = cacheDir3;
        return cacheDir3;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final File getExternalCacheDir() {
        String absolutePath;
        e5("getExternalCacheDir");
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            File externalCacheDir = super.getExternalCacheDir();
            FileDirLancet.externalCacheDir = externalCacheDir;
            return externalCacheDir;
        }
        if (FileDirLancet.externalCacheDir != null && IPCOpt.optDir()) {
            if (IPCOpt.needCheck()) {
                File externalCacheDir2 = super.getExternalCacheDir();
                if (externalCacheDir2 != null) {
                    absolutePath = externalCacheDir2.getAbsolutePath();
                } else {
                    absolutePath = null;
                }
                IPCOpt.compareOpt("sm_dir", absolutePath, FileDirLancet.externalCacheDir.getAbsolutePath());
            }
            return FileDirLancet.externalCacheDir;
        }
        File externalCacheDir3 = super.getExternalCacheDir();
        FileDirLancet.externalCacheDir = externalCacheDir3;
        return externalCacheDir3;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final File getFilesDir() {
        String absolutePath;
        e5("getFilesDir");
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            File filesDir = super.getFilesDir();
            FileDirLancet.filesDir = filesDir;
            return filesDir;
        }
        if (FileDirLancet.filesDir != null && IPCOpt.optDir()) {
            if (IPCOpt.needCheck()) {
                File filesDir2 = super.getFilesDir();
                if (filesDir2 != null) {
                    absolutePath = filesDir2.getAbsolutePath();
                } else {
                    absolutePath = null;
                }
                IPCOpt.compareOpt("sm_dir", absolutePath, FileDirLancet.filesDir.getAbsolutePath());
            }
            return FileDirLancet.filesDir;
        }
        File filesDir3 = super.getFilesDir();
        FileDirLancet.filesDir = filesDir3;
        return filesDir3;
    }

    @Override // android.app.Activity
    public final int getRequestedOrientation() {
        e5("getRequestedOrientation");
        if (Build.VERSION.SDK_INT == 26) {
            return super.getRequestedOrientation();
        }
        if (IPCLiveOptAB.INSTANCE.optGetRequestedOrientation()) {
            if (!C1E8W.class.getSimpleName().equals("LivePlayActivity") && !C1E8W.class.getSimpleName().equals("LivePlayActivityV2")) {
                return super.getRequestedOrientation();
            }
            if (OrientationLancet.mOrientation != -1 && hashCode() == OrientationLancet.lastActivityCode) {
                if (IPCOpt.needCheck()) {
                    IPCOpt.compareOpt("orientation", String.valueOf(super.getRequestedOrientation()), String.valueOf(OrientationLancet.mOrientation));
                }
                return OrientationLancet.mOrientation;
            }
            OrientationLancet.mOrientation = super.getRequestedOrientation();
            OrientationLancet.lastActivityCode = hashCode();
        }
        return super.getRequestedOrientation();
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        e5("onStop");
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.op.dum4", "com_ss_android_ugc_aweme_opt_DummyDetailActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.op.dum4", "com_ss_android_ugc_aweme_opt_DummyDetailActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity
    public final void B4(Bundle bundle) {
        e5("init");
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity
    public final void E4(int i) {
        e5("initDetailSlideBack");
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity, X.AnonymousClass1463
    public final void LLLLIILL(FeedParam feedParam) {
        e5("initFragment");
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity
    public final void W4(String str) {
        e5("setExitType");
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity
    public final void X4(String str) {
        e5("setFinishMethod");
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity
    public final void Y4(FeedParam feedParam) {
        e5("tryShowFloatPendantView");
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity
    public final <T extends View> T findViewById(int i) {
        e5("findViewById");
        return null;
    }

    @Override // android.app.Activity
    public final void finishActivity(int i) {
        e5("finishActivity");
    }

    @Override // android.app.Activity
    public final void finishFromChild(Activity activity) {
        e5("finishFromChild");
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity
    public final void onAppMixOpertaion(C20800716La c20800716La) {
        e5("onAppMixOpertaion");
    }

    @Override // android.app.Activity
    public final void onAttachFragment(Fragment fragment) {
        e5("onAttachFragment");
    }

    @Override // android.app.Activity
    public final void onCreateNavigateUpTaskStack(TaskStackBuilder taskStackBuilder) {
        e5("onCreateNavigateUpTaskStack");
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity
    public final void onImShootFinish(ImEditOutData imEditOutData) {
        e5("onImShootFinish");
    }

    @Override // android.app.Activity
    public final void onOptionsMenuClosed(Menu menu) {
        e5("onOptionsMenuClosed");
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity
    public void onPlayerControllerRenderFirstFrameEvent(C1681590tkg c1681590tkg) {
        e5("onPlayerControllerRenderFirstFrameEvent");
    }

    @Override // android.app.Activity
    public final void onPrepareNavigateUpTaskStack(TaskStackBuilder taskStackBuilder) {
        e5("onPrepareNavigateUpTaskStack");
    }

    @Override // android.app.Activity
    public final void onProvideAssistContent(AssistContent assistContent) {
        e5("onProvideAssistContent");
    }

    @Override // android.app.Activity
    public final void onProvideAssistData(Bundle bundle) {
        e5("onProvideAssistData");
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity
    public void onRetrieveMobileDataInfoSuccessEvent(C819630Vyo c819630Vyo) {
        e5("onRetrieveMobileDataInfoSuccessEvent");
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity
    public void onSlidesImageLoadParamsEvent(HorizonImageLoadParams horizonImageLoadParams) {
        e5("onSlidesImageLoadParamsEvent");
    }

    @Override // android.app.Activity
    public final void onTopResumedActivityChanged(boolean z) {
        e5("onTopResumedActivityChanged");
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        e5("onTrimMemory");
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onWindowAttributesChanged(WindowManager.LayoutParams layoutParams) {
        e5("onWindowAttributesChanged");
    }

    @Override // android.app.Activity
    public void openContextMenu(View view) {
        e5("openContextMenu");
    }

    @Override // android.app.Activity, android.content.ContextWrapper, android.content.Context
    public final void registerComponentCallbacks(ComponentCallbacks componentCallbacks) {
        e5("registerComponentCallbacks");
    }

    @Override // android.app.Activity
    public void registerForContextMenu(View view) {
        e5("registerForContextMenu");
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final void sendBroadcast(Intent intent) {
        e5("sendBroadcast");
    }

    @Override // android.app.Activity
    public final void setActionBar(Toolbar toolbar) {
        e5("setActionBar");
    }

    @Override // android.app.Activity
    public final void setContentTransitionManager(TransitionManager transitionManager) {
        e5("setContentTransitionManager");
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(View view) {
        e5("setContentView");
    }

    @Override // android.app.Activity
    public final void setEnterSharedElementCallback(SharedElementCallback sharedElementCallback) {
        e5("setEnterSharedElementCallback");
    }

    @Override // androidx.fragment.app.FragmentActivity
    public final void setExitSharedElementCallback(androidx.core.app.SharedElementCallback sharedElementCallback) {
        e5("setExitSharedElementCallback");
    }

    @Override // android.app.Activity
    public final void setFinishOnTouchOutside(boolean z) {
        e5("setFinishOnTouchOutside");
    }

    @Override // android.app.Activity
    public final void setImmersive(boolean z) {
        e5("setImmersive");
    }

    @Override // android.app.Activity
    public final void setInheritShowWhenLocked(boolean z) {
        e5("setInheritShowWhenLocked");
    }

    @Override // android.app.Activity
    public final void setIntent(Intent intent) {
        e5("setIntent");
    }

    @Override // androidx.core.app.ComponentActivity, android.app.Activity
    public final void setRequestedOrientation(int i) {
        e5("setRequestedOrientation");
    }

    @Override // android.app.Activity
    public final void setShowWhenLocked(boolean z) {
        e5("setShowWhenLocked");
    }

    @Override // android.app.Activity
    public final void setTaskDescription(ActivityManager.TaskDescription taskDescription) {
        e5("setTaskDescription");
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity, android.view.ContextThemeWrapper
    public final void setTheme(Resources.Theme theme) {
        e5("setTheme");
    }

    @Override // android.app.Activity
    public final void setTitle(CharSequence charSequence) {
        e5("setTitle");
    }

    @Override // android.app.Activity
    public final void setTitleColor(int i) {
        e5("setTitleColor");
    }

    @Override // android.app.Activity
    public final void setTurnScreenOn(boolean z) {
        e5("setTurnScreenOn");
    }

    @Override // android.app.Activity
    public final void setVisible(boolean z) {
        e5("setVisible");
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final void setWallpaper(Bitmap bitmap) {
        e5("setWallpaper");
    }

    @Override // android.app.Activity, android.content.ContextWrapper, android.content.Context
    public final void startActivities(Intent[] intentArr) {
        e5("startActivities");
    }

    @Override // android.app.Activity, android.content.ContextWrapper, android.content.Context
    public final void startActivity(Intent intent) {
        e5("startActivity");
    }

    @Override // android.app.Activity
    public final void startLocalVoiceInteraction(Bundle bundle) {
        e5("startLocalVoiceInteraction");
    }

    @Override // android.app.Activity
    public final void startManagingCursor(Cursor cursor) {
        e5("startManagingCursor");
    }

    @Override // android.app.Activity
    public final void stopManagingCursor(Cursor cursor) {
        e5("stopManagingCursor");
    }

    @Override // android.app.Activity
    public final void takeKeyEvents(boolean z) {
        e5("takeKeyEvents");
    }

    @Override // android.app.Activity, android.content.ContextWrapper, android.content.Context
    public final void unregisterComponentCallbacks(ComponentCallbacks componentCallbacks) {
        e5("unregisterComponentCallbacks");
    }

    @Override // android.app.Activity
    public void unregisterForContextMenu(View view) {
        e5("unregisterForContextMenu");
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity
    public final boolean M4(String str) {
        e5("isInProfile");
        return super.M4(str);
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity
    public final void Z3(FragmentTransaction ft) {
        Intrinsics.checkNotNullParameter(ft, "ft");
        e5("afterDetailFragmentAdded");
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity, com.ss.android.ugc.aweme.base.AmeActivity
    public final void addLayoutInflaterFactory(C1301940jsL c1301940jsL) {
        e5("addLayoutInflaterFactory");
        super.addLayoutInflaterFactory(c1301940jsL);
    }

    @Override // android.view.ContextThemeWrapper
    public final void applyOverrideConfiguration(Configuration configuration) {
        e5("applyOverrideConfiguration");
        super.applyOverrideConfiguration(configuration);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final int checkCallingOrSelfPermission(String permission) {
        Intrinsics.checkNotNullParameter(permission, "permission");
        e5("checkCallingOrSelfPermission");
        return super.checkCallingOrSelfPermission(permission);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final int checkCallingPermission(String permission) {
        Intrinsics.checkNotNullParameter(permission, "permission");
        e5("checkCallingPermission");
        return super.checkCallingPermission(permission);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Context createAttributionContext(String str) {
        e5("createAttributionContext");
        Context contextCreateAttributionContext = super.createAttributionContext(str);
        Intrinsics.checkNotNullExpressionValue(contextCreateAttributionContext, "createAttributionContext(...)");
        return contextCreateAttributionContext;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Context createConfigurationContext(Configuration overrideConfiguration) {
        Intrinsics.checkNotNullParameter(overrideConfiguration, "overrideConfiguration");
        e5("createConfigurationContext");
        return super.createConfigurationContext(overrideConfiguration);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Context createContextForSplit(String str) {
        e5("createContextForSplit");
        return super.createContextForSplit(str);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Context createDisplayContext(Display display) {
        Intrinsics.checkNotNullParameter(display, "display");
        e5("createDisplayContext");
        return super.createDisplayContext(display);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final boolean deleteDatabase(String str) {
        e5("deleteDatabase");
        return super.deleteDatabase(str);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final boolean deleteFile(String str) {
        e5("deleteFile");
        return super.deleteFile(str);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final boolean deleteSharedPreferences(String str) {
        e5("deleteSharedPreferences");
        return super.deleteSharedPreferences(str);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        e5("dispatchGenericMotionEvent");
        return super.dispatchGenericMotionEvent(motionEvent);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        e5("dispatchKeyEvent");
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // androidx.core.app.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public final boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        e5("dispatchKeyShortcutEvent");
        return super.dispatchKeyShortcutEvent(keyEvent);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        e5("dispatchPopulateAccessibilityEvent");
        return super.dispatchPopulateAccessibilityEvent(accessibilityEvent);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchTrackballEvent(MotionEvent motionEvent) {
        e5("dispatchTrackballEvent");
        return super.dispatchTrackballEvent(motionEvent);
    }

    @Override // android.app.Activity
    public final boolean enterPictureInPictureMode(PictureInPictureParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        e5("enterPictureInPictureMode");
        return super.enterPictureInPictureMode(params);
    }

    public final boolean equals(Object obj) {
        e5("equals");
        return super.equals(obj);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final File getDatabasePath(String str) {
        e5("getDatabasePath");
        return super.getDatabasePath(str);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final File[] getExternalFilesDirs(String str) {
        e5("getExternalFilesDirs");
        return super.getExternalFilesDirs(str);
    }

    @Override // androidx.core.app.ComponentActivity
    public final <T extends C1DWY> T getExtraData(Class<T> cls) {
        e5("getExtraData");
        return (T) super.getExtraData(cls);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final File getFileStreamPath(String str) {
        e5("getFileStreamPath");
        return super.getFileStreamPath(str);
    }

    @Override // android.app.Activity
    public final SharedPreferences getPreferences(int i) {
        e5("getPreferences");
        return super.getPreferences(i);
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final Object getSystemService(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        e5("getSystemService");
        return super.getSystemService(name);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final String getSystemServiceName(Class<?> serviceClass) {
        Intrinsics.checkNotNullParameter(serviceClass, "serviceClass");
        e5("getSystemServiceName");
        return super.getSystemServiceName(serviceClass);
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity
    public final DetailFragment h4(FeedParam feedParam) {
        e5("createFragment");
        return super.h4(feedParam);
    }

    @Override // android.app.Activity
    public final boolean moveTaskToBack(boolean z) {
        e5("moveTaskToBack");
        return super.moveTaskToBack(z);
    }

    @Override // android.app.Activity
    public final boolean navigateUpTo(Intent intent) {
        e5("navigateUpTo");
        return super.navigateUpTo(intent);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onActionModeFinished(ActionMode actionMode) {
        e5("onActionModeFinished");
        super.onActionModeFinished(actionMode);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onActionModeStarted(ActionMode actionMode) {
        e5("onActionModeStarted");
        super.onActionModeStarted(actionMode);
    }

    @Override // androidx.fragment.app.FragmentActivity
    public final void onAttachFragment(androidx.fragment.app.Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        e5("onAttachFragment");
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity, com.ss.android.ugc.aweme.base.AmeActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        e5("onConfigurationChanged");
    }

    @Override // android.app.Activity
    public final boolean onContextItemSelected(MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        e5("onContextItemSelected");
        return super.onContextItemSelected(item);
    }

    @Override // android.app.Activity
    public final void onContextMenuClosed(Menu menu) {
        Intrinsics.checkNotNullParameter(menu, "menu");
        e5("onContextMenuClosed");
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final boolean onCreateOptionsMenu(Menu menu) {
        Intrinsics.checkNotNullParameter(menu, "menu");
        e5("onCreateOptionsMenu");
        return super.onCreateOptionsMenu(menu);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final View onCreatePanelView(int i) {
        e5("onCreatePanelView");
        return super.onCreatePanelView(i);
    }

    @Override // androidx.appcompat.app.AppCompatActivity
    public final void onCreateSupportNavigateUpTaskStack(androidx.core.app.TaskStackBuilder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        e5("onCreateSupportNavigateUpTaskStack");
        super.onCreateSupportNavigateUpTaskStack(builder);
    }

    @Override // android.app.Activity
    public final boolean onGenericMotionEvent(MotionEvent motionEvent) {
        e5("onGenericMotionEvent");
        return super.onGenericMotionEvent(motionEvent);
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity
    public void onJsBroadCastEvent(C895903Vi c895903Vi) {
        e5("onJsBroadCastEvent");
        super.onJsBroadCastEvent(c895903Vi);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onMultiWindowModeChanged(boolean z) {
        e5("onMultiWindowModeChanged");
        super.onMultiWindowModeChanged(z);
    }

    @Override // android.app.Activity
    public final boolean onNavigateUpFromChild(Activity activity) {
        e5("onNavigateUpFromChild");
        return super.onNavigateUpFromChild(activity);
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity
    public final void onNetworkChanged(C1297560jlH c1297560jlH) {
        e5("onNetworkChanged");
        super.onNetworkChanged(c1297560jlH);
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        e5("onNewIntent");
        super.onNewIntent(intent);
    }

    @Override // androidx.appcompat.app.AppCompatActivity
    public final void onNightModeChanged(int i) {
        e5("onNightModeChanged");
        super.onNightModeChanged(i);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        e5("onOptionsItemSelected");
        return super.onOptionsItemSelected(item);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onPictureInPictureModeChanged(boolean z) {
        e5("onPictureInPictureModeChanged");
        super.onPictureInPictureModeChanged(z);
    }

    @Override // android.app.Activity
    public final void onPictureInPictureUiStateChanged(PictureInPictureUiState pipState) {
        Intrinsics.checkNotNullParameter(pipState, "pipState");
        e5("onPictureInPictureUiStateChanged");
    }

    @Override // android.view.Window.Callback
    public final void onPointerCaptureChanged(boolean z) {
        e5("onPointerCaptureChanged");
        super.onPointerCaptureChanged(z);
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity
    public final void onPostCreate(Bundle bundle) {
        e5("onPostCreate");
        super.onPostCreate(bundle);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final boolean onPrepareOptionsMenu(Menu menu) {
        Intrinsics.checkNotNullParameter(menu, "menu");
        e5("onPrepareOptionsMenu");
        return super.onPrepareOptionsMenu(menu);
    }

    @Override // androidx.appcompat.app.AppCompatActivity
    public final void onPrepareSupportNavigateUpTaskStack(androidx.core.app.TaskStackBuilder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        e5("onPrepareSupportNavigateUpTaskStack");
        super.onPrepareSupportNavigateUpTaskStack(builder);
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, android.app.Activity
    public final void onRestoreInstanceState(Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(savedInstanceState, "savedInstanceState");
        e5("onRestoreInstanceState");
        super.onRestoreInstanceState(savedInstanceState);
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        e5("onSaveInstanceState");
        super.onSaveInstanceState(outState);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean onSearchRequested(SearchEvent searchEvent) {
        e5("onSearchRequested");
        return super.onSearchRequested(searchEvent);
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final void onSetContentView(View view) {
        e5("onSetContentView");
        super.onSetContentView(view);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.appcompat.app.AppCompatCallback
    public final void onSupportActionModeFinished(AbstractC2232801CKl mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        e5("onSupportActionModeFinished");
        super.onSupportActionModeFinished(mode);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.appcompat.app.AppCompatCallback
    public final void onSupportActionModeStarted(AbstractC2232801CKl mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        e5("onSupportActionModeStarted");
        super.onSupportActionModeStarted(mode);
    }

    @Override // android.app.Activity
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        e5("onTouchEvent");
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.app.Activity
    public final boolean onTrackballEvent(MotionEvent motionEvent) {
        e5("onTrackballEvent");
        return super.onTrackballEvent(motionEvent);
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity
    public void onVideoEvent(C21629419e5 c21629419e5) {
        e5("onVideoEvent");
        super.onVideoEvent(c21629419e5);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.appcompat.app.AppCompatCallback
    public final AbstractC2232801CKl onWindowStartingSupportActionMode(InterfaceC2232761CKh callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        e5("onWindowStartingSupportActionMode");
        return super.onWindowStartingSupportActionMode(callback);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final FileInputStream openFileInput(String str) {
        e5("openFileInput");
        return super.openFileInput(str);
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity, X.InterfaceC21599019Yb
    public final boolean preloadView(String action) {
        Intrinsics.checkNotNullParameter(action, "action");
        e5("preloadView");
        return super.preloadView(action);
    }

    @Override // androidx.core.app.ComponentActivity
    public final void putExtraData(C1DWY c1dwy) {
        e5("putExtraData");
        super.putExtraData(c1dwy);
    }

    @Override // android.app.Activity
    public final void registerActivityLifecycleCallbacks(Application.ActivityLifecycleCallbacks callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        e5("registerActivityLifecycleCallbacks");
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity, X.C0XIN
    public final void registerActivityOnKeyDownListener(InterfaceC714370RtQ listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        e5("registerActivityOnKeyDownListener");
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final void registerLifeCycleMonitor(LifeCycleMonitor lifeCycleMonitor) {
        e5("registerLifeCycleMonitor");
        super.registerLifeCycleMonitor(lifeCycleMonitor);
    }

    @Override // android.app.Activity
    public final DragAndDropPermissions requestDragAndDropPermissions(DragEvent dragEvent) {
        e5("requestDragAndDropPermissions");
        return super.requestDragAndDropPermissions(dragEvent);
    }

    @Override // android.app.Activity
    public final boolean requestVisibleBehind(boolean z) {
        e5("requestVisibleBehind");
        return super.requestVisibleBehind(z);
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.ss.android.ugc.aweme.base.activity.IActivityResult
    public final void setActivityResultListener(ActivityResultListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        e5("setActivityResultListener");
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void setContentView(int i) {
        e5("setContentView");
    }

    @Override // androidx.fragment.app.FragmentActivity
    public final void setEnterSharedElementCallback(androidx.core.app.SharedElementCallback sharedElementCallback) {
        e5("setEnterSharedElementCallback");
    }

    @Override // android.app.Activity
    public final void setExitSharedElementCallback(SharedElementCallback sharedElementCallback) {
        e5("setExitSharedElementCallback");
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity
    public final void setOnActivityResultListener(AmeSSActivity.IOnActivityResultListener iOnActivityResultListener) {
        e5("setOnActivityResultListener");
        super.setOnActivityResultListener(iOnActivityResultListener);
    }

    @Override // android.app.Activity
    public final void setPictureInPictureParams(PictureInPictureParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        e5("setPictureInPictureParams");
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarBgColor(int i) {
        e5("setStatusBarBgColor");
        super.setStatusBarBgColor(i);
    }

    @Override // androidx.appcompat.app.AppCompatActivity
    public final void setSupportActionBar(androidx.appcompat.widget.Toolbar toolbar) {
        e5("setSupportActionBar");
        super.setSupportActionBar(toolbar);
    }

    @Override // androidx.appcompat.app.AppCompatActivity
    public final void setSupportProgress(int i) {
        e5("setSupportProgress");
        super.setSupportProgress(i);
    }

    @Override // androidx.appcompat.app.AppCompatActivity
    public final void setSupportProgressBarIndeterminate(boolean z) {
        e5("setSupportProgressBarIndeterminate");
        super.setSupportProgressBarIndeterminate(z);
    }

    @Override // androidx.appcompat.app.AppCompatActivity
    public final void setSupportProgressBarIndeterminateVisibility(boolean z) {
        e5("setSupportProgressBarIndeterminateVisibility");
        super.setSupportProgressBarIndeterminateVisibility(z);
    }

    @Override // androidx.appcompat.app.AppCompatActivity
    public final void setSupportProgressBarVisibility(boolean z) {
        e5("setSupportProgressBarVisibility");
        super.setSupportProgressBarVisibility(z);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final void setTheme(int i) {
        e5("setTheme");
        super.setTheme(i);
    }

    @Override // android.app.Activity
    public final void setTitle(int i) {
        e5("setTitle");
    }

    @Override // android.app.Activity
    public final boolean setTranslucent(boolean z) {
        e5("setTranslucent");
        return super.setTranslucent(z);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final void setWallpaper(InputStream inputStream) {
        e5("setWallpaper");
    }

    @Override // android.app.Activity
    public final boolean shouldUpRecreateTask(Intent intent) {
        e5("shouldUpRecreateTask");
        return super.shouldUpRecreateTask(intent);
    }

    @Override // android.app.Activity
    public final boolean showAssist(Bundle bundle) {
        e5("showAssist");
        return super.showAssist(bundle);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.bytedance.common.utility.ICustomToast
    public final void showCustomToast(String str) {
        e5("showCustomToast");
        super.showCustomToast(str);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity
    public final void showImeOnce(View view) {
        e5("showImeOnce");
        super.showImeOnce(view);
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity
    public final ProgressDialog showProgressDialog(String str) {
        e5("showProgressDialog");
        return super.showProgressDialog(str);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final ComponentName startForegroundService(Intent intent) {
        e5("startForegroundService");
        return super.startForegroundService(intent);
    }

    @Override // android.app.Activity
    public final boolean startNextMatchingActivity(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        e5("startNextMatchingActivity");
        return super.startNextMatchingActivity(intent);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final ComponentName startService(Intent intent) {
        e5("startService");
        return super.startService(intent);
    }

    @Override // androidx.appcompat.app.AppCompatActivity
    public final AbstractC2232801CKl startSupportActionMode(InterfaceC2232761CKh callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        e5("startSupportActionMode");
        return super.startSupportActionMode(callback);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final boolean stopService(Intent intent) {
        e5("stopService");
        return super.stopService(intent);
    }

    @Override // androidx.core.app.ComponentActivity, androidx.core.view.KeyEventDispatcher.Component
    public final boolean superDispatchKeyEvent(KeyEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        e5("superDispatchKeyEvent");
        return super.superDispatchKeyEvent(event);
    }

    @Override // androidx.appcompat.app.AppCompatActivity
    public final void supportNavigateUpTo(Intent upIntent) {
        Intrinsics.checkNotNullParameter(upIntent, "upIntent");
        e5("supportNavigateUpTo");
        super.supportNavigateUpTo(upIntent);
    }

    @Override // androidx.appcompat.app.AppCompatActivity
    public final boolean supportRequestWindowFeature(int i) {
        e5("supportRequestWindowFeature");
        return super.supportRequestWindowFeature(i);
    }

    @Override // androidx.appcompat.app.AppCompatActivity
    public final boolean supportShouldUpRecreateTask(Intent targetIntent) {
        Intrinsics.checkNotNullParameter(targetIntent, "targetIntent");
        e5("supportShouldUpRecreateTask");
        return super.supportShouldUpRecreateTask(targetIntent);
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity, X.C0XIN
    public final void unRegisterActivityOnKeyDownListener(InterfaceC714370RtQ listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        e5("unRegisterActivityOnKeyDownListener");
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final void unbindService(ServiceConnection conn) {
        Intrinsics.checkNotNullParameter(conn, "conn");
        e5("unbindService");
    }

    @Override // android.app.Activity
    public final void unregisterActivityLifecycleCallbacks(Application.ActivityLifecycleCallbacks callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        e5("unregisterActivityLifecycleCallbacks");
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final void unregisterLifeCycleMonitor(LifeCycleMonitor lifeCycleMonitor) {
        e5("unregisterLifeCycleMonitor");
        super.unregisterLifeCycleMonitor(lifeCycleMonitor);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final void unregisterReceiver(BroadcastReceiver broadcastReceiver) {
        e5("unregisterReceiver");
        ReceiverRegisterLancet.loge(broadcastReceiver, false);
        super.unregisterReceiver(broadcastReceiver);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        boolean zPush = SceneContextTracker.push(this, "attachBaseContext", "activity");
        e5("attachBaseContext");
        super.attachBaseContext(context);
        SceneContextTracker.pop(zPush);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Context createContext(ContextParams contextParams) {
        Intrinsics.checkNotNullParameter(contextParams, "contextParams");
        e5("createContext");
        Context contextCreateContext = super.createContext(contextParams);
        Intrinsics.checkNotNullExpressionValue(contextCreateContext, "createContext(...)");
        return contextCreateContext;
    }

    @Override // android.app.Activity
    public final Dialog onCreateDialog(int i) {
        e5("onCreateDialog");
        return super.onCreateDialog(i);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
        e5("onWindowStartingActionMode");
        return super.onWindowStartingActionMode(callback);
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity
    public final boolean removeAmeActivityResultListener(String str) {
        e5("removeAmeActivityResultListener");
        return super.removeAmeActivityResultListener(str);
    }

    @Override // android.app.Activity
    public final ActionMode startActionMode(ActionMode.Callback callback) {
        e5("startActionMode");
        return super.startActionMode(callback);
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, android.app.Activity, android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            Intrinsics.checkNotNullParameter(ev, "ev");
            e5("dispatchTouchEvent");
            return super.dispatchTouchEvent(ev);
        }
        Intrinsics.checkNotNullParameter(ev, "ev");
        e5("dispatchTouchEvent");
        boolean zDispatchTouchEvent = super.dispatchTouchEvent(ev);
        OperateMonitor.LIZJ(ev);
        return zDispatchTouchEvent;
    }

    public final void e5(String str) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("method", str);
        Lazy lazy = DetailActivityOOMAccessStackUpload.LIZ;
        if (DetailActivityOOMAccessStackUpload.LIZIZ) {
            eventMapBuilderNewBuilder.appendParam("stack_trace", ExceptionsKt__ExceptionsKt.stackTraceToString(new Throwable()));
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("recycled_detail_activity_accessed", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.opt.DummyDetailActivity", "com.ss.android.ugc.aweme.opt.DummyDetailActivity", "log", "(Ljava/lang/String;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = C1E8W.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        e5("onCreate");
        super.onCreate(bundle);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final int checkSelfPermission(String permission) {
        Intrinsics.checkNotNullParameter(permission, "permission");
        e5("checkSelfPermission");
        if (!HeliosOptimize.shouldSkip(102608, this)) {
            Object[] objArr = {permission};
            if (!HeliosOptimize.shouldSkip(102608, this, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
                extraInfo.proxyCallerToken = "auto_cert_".concat(String.valueOf(-2002820710));
                extraInfo.setHashTokenValue(-2002820710);
                extraInfo.psm = 0;
                Result resultPreInvoke = heliosApiHook.preInvoke(102608, "com/ss/android/ugc/aweme/detail/ui/DetailActivity", "checkSelfPermission", this, objArr, "int", extraInfo);
                if (resultPreInvoke.isIntercept()) {
                    return ((Integer) resultPreInvoke.getReturnValue()).intValue();
                }
            }
        }
        return super.checkSelfPermission(permission);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final File getExternalFilesDir(String str) {
        String absolutePath;
        e5("getExternalFilesDir");
        if (!TextUtils.isEmpty(str)) {
            return super.getExternalFilesDir(str);
        }
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            File externalFilesDir = super.getExternalFilesDir(str);
            FileDirLancet.externalFilesDir = externalFilesDir;
            return externalFilesDir;
        }
        if (FileDirLancet.externalFilesDir != null && IPCOpt.optDir()) {
            if (IPCOpt.needCheck()) {
                File externalFilesDir2 = super.getExternalFilesDir(str);
                if (externalFilesDir2 != null) {
                    absolutePath = externalFilesDir2.getAbsolutePath();
                } else {
                    absolutePath = null;
                }
                IPCOpt.compareOpt("sm_dir", absolutePath, FileDirLancet.externalFilesDir.getAbsolutePath());
            }
            return FileDirLancet.externalFilesDir;
        }
        File externalFilesDir3 = super.getExternalFilesDir(str);
        FileDirLancet.externalFilesDir = externalFilesDir3;
        return externalFilesDir3;
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, android.app.Activity, android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z) {
        if (LocationStateOptAB.isCacheEnable()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("window-focus: ");
            sb.append(z);
            LocationStateHelper.dispatchStateChanged(StringBuilderCache.release(sb));
        }
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            e5("onWindowFocusChanged");
            return;
        }
        if (PlayerSettingCenter.getHandleBrightOnWindowFocusChanged()) {
            VideoBrightHelper.getInstance().recoverSystemAdjust(this, z);
        }
        MLCommonService.instance().onWindowFocusChanged(this, z);
        SplashAdServices.getSplashServiceV2().onWindowFocusChanged(this, z);
        e5("onWindowFocusChanged");
    }

    @Override // android.app.Activity
    public final boolean shouldShowRequestPermissionRationale(String permission) {
        Intrinsics.checkNotNullParameter(permission, "permission");
        e5("shouldShowRequestPermissionRationale");
        if (!HeliosOptimize.shouldSkip(102609, this)) {
            Object[] objArr = {permission};
            if (!HeliosOptimize.shouldSkip(102609, this, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)Z");
                extraInfo.proxyCallerToken = "auto_cert_".concat(String.valueOf(202333329));
                extraInfo.setHashTokenValue(202333329);
                extraInfo.psm = 0;
                Result resultPreInvoke = heliosApiHook.preInvoke(102609, "com/ss/android/ugc/aweme/detail/ui/DetailActivity", "shouldShowRequestPermissionRationale", this, objArr, "boolean", extraInfo);
                if (resultPreInvoke.isIntercept()) {
                    return ((Boolean) resultPreInvoke.getReturnValue()).booleanValue();
                }
            }
        }
        return super.shouldShowRequestPermissionRationale(permission);
    }

    @Override // android.app.Activity
    public final void onActivityReenter(int i, Intent intent) {
        e5("onActivityReenter");
    }

    @Override // android.app.Activity
    public final void onChildTitleChanged(Activity activity, CharSequence charSequence) {
        e5("onChildTitleChanged");
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle, PersistableBundle persistableBundle) {
        e5("onCreate");
    }

    @Override // android.app.Activity
    public final void onPostCreate(Bundle bundle, PersistableBundle persistableBundle) {
        e5("onPostCreate");
    }

    @Override // android.app.Activity
    public final void onPrepareDialog(int i, Dialog dialog) {
        e5("onPrepareDialog");
    }

    @Override // android.app.Activity
    public final void onRestoreInstanceState(Bundle bundle, PersistableBundle persistableBundle) {
        e5("onRestoreInstanceState");
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity
    public final void onTitleChanged(CharSequence charSequence, int i) {
        e5("onTitleChanged");
    }

    @Override // android.app.Activity
    public final void overridePendingTransition(int i, int i2) {
        e5("overridePendingTransition");
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final void revokeUriPermission(Uri uri, int i) {
        e5("revokeUriPermission");
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final void sendOrderedBroadcast(Intent intent, String str) {
        e5("sendOrderedBroadcast");
    }

    @Override // android.app.Activity
    public final void setLocusContext(LocusId locusId, Bundle bundle) {
        e5("setLocusContext");
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void startActivityForResult(Intent intent, int i) {
        e5("startActivityForResult");
    }

    @Override // android.app.Activity
    public final void triggerSearch(String str, Bundle bundle) {
        e5("triggerSearch");
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        e5("addContentView");
        super.addContentView(view, layoutParams);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final int checkCallingOrSelfUriPermission(Uri uri, int i) {
        e5("checkCallingOrSelfUriPermission");
        return super.checkCallingOrSelfUriPermission(uri, i);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final int checkCallingUriPermission(Uri uri, int i) {
        e5("checkCallingUriPermission");
        return super.checkCallingUriPermission(uri, i);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Context createPackageContext(String str, int i) {
        e5("createPackageContext");
        return super.createPackageContext(str, i);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Context createWindowContext(int i, Bundle bundle) {
        e5("createWindowContext");
        Context contextCreateWindowContext = super.createWindowContext(i, bundle);
        Intrinsics.checkNotNullExpressionValue(contextCreateWindowContext, "createWindowContext(...)");
        return contextCreateWindowContext;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final void enforceCallingOrSelfPermission(String permission, String str) {
        Intrinsics.checkNotNullParameter(permission, "permission");
        e5("enforceCallingOrSelfPermission");
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final void enforceCallingPermission(String permission, String str) {
        Intrinsics.checkNotNullParameter(permission, "permission");
        e5("enforceCallingPermission");
    }

    @Override // android.app.Activity
    public final void finishActivityFromChild(Activity child, int i) {
        Intrinsics.checkNotNullParameter(child, "child");
        e5("finishActivityFromChild");
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final File getDir(String str, int i) {
        e5("getDir");
        return super.getDir(str, i);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final SharedPreferences getSharedPreferences(String str, int i) {
        e5("getSharedPreferences");
        return super.getSharedPreferences(str, i);
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final void immersionWindow(View view, boolean z) {
        e5("immersionWindow");
        super.immersionWindow(view, z);
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final void initImmersion(View view, boolean z) {
        e5("initImmersion");
        super.initImmersion(view, z);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final boolean moveDatabaseFrom(Context context, String str) {
        e5("moveDatabaseFrom");
        return super.moveDatabaseFrom(context, str);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final boolean moveSharedPreferencesFrom(Context context, String str) {
        e5("moveSharedPreferencesFrom");
        return super.moveSharedPreferencesFrom(context, str);
    }

    @Override // android.app.Activity
    public final boolean navigateUpToFromChild(Activity activity, Intent intent) {
        e5("navigateUpToFromChild");
        return super.navigateUpToFromChild(activity, intent);
    }

    @Override // android.app.Activity
    public final Dialog onCreateDialog(int i, Bundle bundle) {
        e5("onCreateDialog");
        return super.onCreateDialog(i, bundle);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity, android.view.Window.Callback
    public final boolean onCreatePanelMenu(int i, Menu menu) {
        Intrinsics.checkNotNullParameter(menu, "menu");
        e5("onCreatePanelMenu");
        return super.onCreatePanelMenu(i, menu);
    }

    @Override // android.app.Activity
    public final boolean onCreateThumbnail(Bitmap bitmap, Canvas canvas) {
        e5("onCreateThumbnail");
        return super.onCreateThumbnail(bitmap, canvas);
    }

    @Override // android.app.Activity
    public final void onGetDirectActions(CancellationSignal cancellationSignal, Consumer<List<DirectAction>> callback) {
        Intrinsics.checkNotNullParameter(cancellationSignal, "cancellationSignal");
        Intrinsics.checkNotNullParameter(callback, "callback");
        e5("onGetDirectActions");
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyLongPress(int i, KeyEvent keyEvent) {
        e5("onKeyLongPress");
        return super.onKeyLongPress(i, keyEvent);
    }

    @Override // android.app.Activity
    public final boolean onKeyShortcut(int i, KeyEvent keyEvent) {
        e5("onKeyShortcut");
        return super.onKeyShortcut(i, keyEvent);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        e5("onKeyUp");
        return super.onKeyUp(i, keyEvent);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.Window.Callback
    public final boolean onMenuOpened(int i, Menu menu) {
        Intrinsics.checkNotNullParameter(menu, "menu");
        e5("onMenuOpened");
        return super.onMenuOpened(i, menu);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public final void onPanelClosed(int i, Menu menu) {
        Intrinsics.checkNotNullParameter(menu, "menu");
        e5("onPanelClosed");
        super.onPanelClosed(i, menu);
    }

    @Override // androidx.fragment.app.FragmentActivity
    public final boolean onPrepareOptionsPanel(View view, Menu menu) {
        Intrinsics.checkNotNullParameter(menu, "menu");
        e5("onPrepareOptionsPanel");
        return super.onPrepareOptionsPanel(view, menu);
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.ss.android.ugc.aweme.base.utils.SwipeBackHelperV2.OnSwipeChangeListener
    public final void onSwipeStateChange(int i, View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        e5("onSwipeStateChange");
        super.onSwipeStateChange(i, view);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i) {
        e5("onWindowStartingActionMode");
        return super.onWindowStartingActionMode(callback, i);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final FileOutputStream openFileOutput(String str, int i) {
        e5("openFileOutput");
        return super.openFileOutput(str, i);
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity
    public final void putAmeActivityResultListener(String str, AmeSSActivity.IOnActivityResultListener iOnActivityResultListener) {
        e5("putAmeActivityResultListener");
        super.putAmeActivityResultListener(str, iOnActivityResultListener);
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity
    public final boolean removeAmeActivityResultListener(String str, AmeSSActivity.IOnActivityResultListener iOnActivityResultListener) {
        e5("removeAmeActivityResultListener");
        return super.removeAmeActivityResultListener(str, iOnActivityResultListener);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final void sendBroadcast(Intent intent, String str) {
        e5("sendBroadcast");
    }

    @Override // android.content.Context
    public final void sendBroadcastWithMultiplePermissions(Intent intent, String[] receiverPermissions) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(receiverPermissions, "receiverPermissions");
        e5("sendBroadcastWithMultiplePermissions");
    }

    @Override // android.app.Activity
    public final void setVrModeEnabled(boolean z, ComponentName requestedComponent) {
        Intrinsics.checkNotNullParameter(requestedComponent, "requestedComponent");
        e5("setVrModeEnabled");
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.bytedance.common.utility.ICustomToast
    public final void showCustomLongToast(int i, String str) {
        e5("showCustomLongToast");
        super.showCustomLongToast(i, str);
    }

    @Override // android.app.Activity
    public final ActionMode startActionMode(ActionMode.Callback callback, int i) {
        e5("startActionMode");
        return super.startActionMode(callback, i);
    }

    @Override // android.app.Activity, android.content.ContextWrapper, android.content.Context
    public final void startActivities(Intent[] intentArr, Bundle bundle) {
        e5("startActivities");
    }

    @Override // android.app.Activity, android.content.ContextWrapper, android.content.Context
    public final void startActivity(Intent intent, Bundle bundle) {
        e5("startActivity");
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity
    public final void superOverridePendingTransition(int i, int i2) {
        e5("superOverridePendingTransition");
        super.superOverridePendingTransition(i, i2);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final int[] checkCallingOrSelfUriPermissions(List<Uri> uris, int i) {
        Intrinsics.checkNotNullParameter(uris, "uris");
        e5("checkCallingOrSelfUriPermissions");
        int[] iArrCheckCallingOrSelfUriPermissions = super.checkCallingOrSelfUriPermissions(uris, i);
        Intrinsics.checkNotNullExpressionValue(iArrCheckCallingOrSelfUriPermissions, "checkCallingOrSelfUriPermissions(...)");
        return iArrCheckCallingOrSelfUriPermissions;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final int[] checkCallingUriPermissions(List<Uri> uris, int i) {
        Intrinsics.checkNotNullParameter(uris, "uris");
        e5("checkCallingUriPermissions");
        int[] iArrCheckCallingUriPermissions = super.checkCallingUriPermissions(uris, i);
        Intrinsics.checkNotNullExpressionValue(iArrCheckCallingUriPermissions, "checkCallingUriPermissions(...)");
        return iArrCheckCallingUriPermissions;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onMultiWindowModeChanged(boolean z, Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        e5("onMultiWindowModeChanged");
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onPictureInPictureModeChanged(boolean z, Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        e5("onPictureInPictureModeChanged");
    }

    @Override // android.app.Activity
    public final void onSaveInstanceState(Bundle outState, PersistableBundle outPersistentState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        Intrinsics.checkNotNullParameter(outPersistentState, "outPersistentState");
        e5("onSaveInstanceState");
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        e5("setContentView");
        super.setContentView(view, layoutParams);
        C1254810ieK.LIZ(this, getWindow().getDecorView());
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity
    public final void setOnActivityResultListener(int i, AmeSSActivity.IOnActivityResultListener iOnActivityResultListener) {
        e5("setOnActivityResultListener");
        super.setOnActivityResultListener(i, iOnActivityResultListener);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.bytedance.common.utility.ICustomToast
    public final void showCustomToast(int i, String str) {
        e5("showCustomToast");
        super.showCustomToast(i, str);
    }

    @Override // android.app.Activity
    public final boolean startActivityIfNeeded(Intent intent, int i) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        e5("startActivityIfNeeded");
        return super.startActivityIfNeeded(intent, i);
    }

    @Override // android.app.Activity
    public final boolean startNextMatchingActivity(Intent intent, Bundle bundle) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        e5("startNextMatchingActivity");
        return super.startNextMatchingActivity(intent, bundle);
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), C1E8W.class.getName(), null);
        }
        e5("onKeyDown");
        return super.onKeyDown(i, keyEvent);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Intent registerReceiver(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) throws Exception {
        e5("registerReceiver");
        if (ReceiverRegisterCrashOptimizer.fixedOpen()) {
            ReceiverRegisterCrashOptimizer.doHWReceiverFix();
        }
        try {
            if (ReceiverRegisterCrashOptimizer.doRegisterHandler()) {
                ReceiverRegisterLancet.initHandler();
                Handler handler = ReceiverRegisterLancet.sReceiverHandler;
                if (broadcastReceiver != null) {
                    CallbackContextCarrier.captureAndSet(broadcastReceiver);
                }
                return registerReceiver(broadcastReceiver, intentFilter, null, handler);
            }
            if (broadcastReceiver != null) {
                CallbackContextCarrier.captureAndSet(broadcastReceiver);
            }
            return super.registerReceiver(broadcastReceiver, intentFilter);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.op.dum4", "INVOKESPECIAL_com_ss_android_ugc_aweme_opt_DummyDetailActivity_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver", "java/lang/Exception", ProfileManager.VERSION);
            if (ReceiverRegisterCrashOptimizer.fixedOpen()) {
                return ReceiverRegisterCrashOptimizer.registerReceiver(broadcastReceiver, intentFilter);
            }
            throw e;
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final void enforceCallingOrSelfUriPermission(Uri uri, int i, String str) {
        e5("enforceCallingOrSelfUriPermission");
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final void enforceCallingUriPermission(Uri uri, int i, String str) {
        e5("enforceCallingUriPermission");
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final void grantUriPermission(String str, Uri uri, int i) {
        e5("grantUriPermission");
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity, android.app.Activity, android.view.ContextThemeWrapper
    public final void onApplyThemeResource(Resources.Theme theme, int i, boolean z) {
        e5("onApplyThemeResource");
    }

    @Override // android.app.Activity, android.view.View.OnCreateContextMenuListener
    public final void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        e5("onCreateContextMenu");
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onProvideKeyboardShortcuts(List<KeyboardShortcutGroup> list, Menu menu, int i) {
        e5("onProvideKeyboardShortcuts");
    }

    @Override // android.app.Activity
    public final PendingIntent createPendingResult(int i, Intent data, int i2) {
        Intrinsics.checkNotNullParameter(data, "data");
        e5("createPendingResult");
        return super.createPendingResult(i, data, i2);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyMultiple(int i, int i2, KeyEvent keyEvent) {
        e5("onKeyMultiple");
        return super.onKeyMultiple(i, i2, keyEvent);
    }

    @Override // android.app.Activity
    public final void onPrepareDialog(int i, Dialog dialog, Bundle bundle) {
        e5("onPrepareDialog");
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity, android.view.Window.Callback
    public final boolean onPreparePanel(int i, View view, Menu menu) {
        Intrinsics.checkNotNullParameter(menu, "menu");
        e5("onPreparePanel");
        return super.onPreparePanel(i, view, menu);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final void revokeUriPermission(String str, Uri uri, int i) {
        e5("revokeUriPermission");
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void startActivityForResult(Intent intent, int i, Bundle bundle) {
        e5("startActivityForResult");
    }

    @Override // androidx.fragment.app.FragmentActivity
    public final void startActivityFromFragment(androidx.fragment.app.Fragment fragment, Intent intent, int i) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        e5("startActivityFromFragment");
    }

    @Override // android.app.Activity
    public final boolean startActivityIfNeeded(Intent intent, int i, Bundle bundle) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        e5("startActivityIfNeeded");
        return super.startActivityIfNeeded(intent, i, bundle);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final boolean startInstrumentation(ComponentName className, String str, Bundle bundle) {
        Intrinsics.checkNotNullParameter(className, "className");
        e5("startInstrumentation");
        return super.startInstrumentation(className, str, bundle);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final void updateServiceGroup(ServiceConnection conn, int i, int i2) {
        Intrinsics.checkNotNullParameter(conn, "conn");
        e5("updateServiceGroup");
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Context createWindowContext(Display display, int i, Bundle bundle) {
        Intrinsics.checkNotNullParameter(display, "display");
        e5("createWindowContext");
        Context contextCreateWindowContext = super.createWindowContext(display, i, bundle);
        Intrinsics.checkNotNullExpressionValue(contextCreateWindowContext, "createWindowContext(...)");
        return contextCreateWindowContext;
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.ss.android.ugc.aweme.base.utils.SwipeBackHelperV2.OnSwipeChangeListener
    public final boolean onPanelSlide(View panel, View leftContentView, float f) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(leftContentView, "leftContentView");
        e5("onPanelSlide");
        return super.onPanelSlide(panel, leftContentView, f);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final SQLiteDatabase openOrCreateDatabase(String str, int i, SQLiteDatabase.CursorFactory cursorFactory) {
        e5("openOrCreateDatabase");
        return super.openOrCreateDatabase(str, i, cursorFactory);
    }

    @Override // android.app.Activity
    public final void startActivityFromChild(Activity child, Intent intent, int i) {
        Intrinsics.checkNotNullParameter(child, "child");
        e5("startActivityFromChild");
    }

    @Override // android.app.Activity
    public final void startActivityFromFragment(Fragment fragment, Intent intent, int i) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        e5("startActivityFromFragment");
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult(C1E8W.class.getSimpleName());
        }
        e5("onActivityResult");
        super.onActivityResult(i, i2, intent);
        SceneContextTracker.pop(zPush);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity, android.view.LayoutInflater.Factory
    public final View onCreateView(String name, Context context, AttributeSet attrs) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        e5("onCreateView");
        return super.onCreateView(name, context, attrs);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.bytedance.common.utility.ICustomToast
    public final void showCustomToast(String str, int i, int i2) {
        e5("showCustomToast");
        super.showCustomToast(str, i, i2);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final boolean bindService(Intent service, ServiceConnection conn, int i) {
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(conn, "conn");
        e5("bindService");
        CallbackContextCarrier.captureAndSet(conn);
        if (!HeliosOptimize.shouldSkip(101401, this)) {
            Object[] objArr = {service, conn, Integer.valueOf(i)};
            if (!HeliosOptimize.shouldSkip(101401, this, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/content/Intent;Landroid/content/ServiceConnection;I)Z");
                extraInfo.setHashTokenValue(1069972488);
                extraInfo.psm = 0;
                Result resultPreInvoke = heliosApiHook.preInvoke(101401, "com/ss/android/ugc/aweme/detail/ui/DetailActivity", "bindService", this, objArr, "boolean", extraInfo);
                if (resultPreInvoke.isIntercept()) {
                    return ((Boolean) resultPreInvoke.getReturnValue()).booleanValue();
                }
            }
        }
        return super.bindService(service, conn, i);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final int checkPermission(String permission, int i, int i2) {
        Intrinsics.checkNotNullParameter(permission, "permission");
        e5("checkPermission");
        if (!HeliosOptimize.shouldSkip(102607, this)) {
            Object[] objArr = {permission, Integer.valueOf(i), Integer.valueOf(i2)};
            if (!HeliosOptimize.shouldSkip(102607, this, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;II)I");
                extraInfo.proxyCallerToken = "auto_cert_".concat(String.valueOf(193140174));
                extraInfo.setHashTokenValue(193140174);
                extraInfo.psm = 0;
                Result resultPreInvoke = heliosApiHook.preInvoke(102607, "com/ss/android/ugc/aweme/detail/ui/DetailActivity", "checkPermission", this, objArr, "int", extraInfo);
                if (resultPreInvoke.isIntercept()) {
                    return ((Integer) resultPreInvoke.getReturnValue()).intValue();
                }
            }
        }
        return super.checkPermission(permission, i, i2);
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity, com.ss.android.ugc.aweme.base.AmeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity, androidx.core.app.ActivityCompat.OnRequestPermissionsResultCallback
    public final void onRequestPermissionsResult(int i, String[] permissions, int[] grantResults) {
        if (LocationStateOptAB.isCacheEnable()) {
            LocationStateHelper.dispatchStateChanged("permission-activity");
        }
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        e5("onRequestPermissionsResult");
        if (!HeliosOptimize.shouldSkip(102611, this)) {
            Object[] objArr = {Integer.valueOf(i), permissions, grantResults};
            if (!HeliosOptimize.shouldSkip(102611, this, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(I[Ljava/lang/String;[I)V");
                extraInfo.setHashTokenValue(1284530186);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(102611, "com/ss/android/ugc/aweme/detail/ui/DetailActivity", "onRequestPermissionsResult", this, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
            }
        }
        super.onRequestPermissionsResult(i, permissions, grantResults);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Intent registerReceiver(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, int i) throws Exception {
        e5("registerReceiver");
        if (ReceiverRegisterCrashOptimizer.fixedOpen()) {
            ReceiverRegisterCrashOptimizer.doHWReceiverFix();
        }
        try {
            if (ReceiverRegisterCrashOptimizer.doRegisterHandler()) {
                ReceiverRegisterLancet.initHandler();
                Handler handler = ReceiverRegisterLancet.sReceiverHandler;
                if (broadcastReceiver != null) {
                    CallbackContextCarrier.captureAndSet(broadcastReceiver);
                }
                return registerReceiver(broadcastReceiver, intentFilter, null, handler);
            }
            if (broadcastReceiver != null) {
                CallbackContextCarrier.captureAndSet(broadcastReceiver);
            }
            return super.registerReceiver(broadcastReceiver, intentFilter, i);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.op.dum4", "INVOKESPECIAL_com_ss_android_ugc_aweme_opt_DummyDetailActivity_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver", "java/lang/Exception", ProfileManager.VERSION);
            if (ReceiverRegisterCrashOptimizer.fixedOpen()) {
                return ReceiverRegisterCrashOptimizer.registerReceiver(broadcastReceiver, intentFilter, i);
            }
            throw e;
        }
    }

    @Override // android.app.Activity
    public final void startSearch(String str, boolean z, Bundle bundle, boolean z2) {
        e5("startSearch");
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final int checkUriPermission(Uri uri, int i, int i2, int i3) {
        e5("checkUriPermission");
        return super.checkUriPermission(uri, i, i2, i3);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void dump(String prefix, FileDescriptor fileDescriptor, PrintWriter writer, String[] strArr) {
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        Intrinsics.checkNotNullParameter(writer, "writer");
        e5("dump");
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final void enforcePermission(String permission, int i, int i2, String str) {
        Intrinsics.checkNotNullParameter(permission, "permission");
        e5("enforcePermission");
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final SQLiteDatabase openOrCreateDatabase(String str, int i, SQLiteDatabase.CursorFactory cursorFactory, DatabaseErrorHandler databaseErrorHandler) {
        e5("openOrCreateDatabase");
        return super.openOrCreateDatabase(str, i, cursorFactory, databaseErrorHandler);
    }

    @Override // android.app.Activity
    public final void startActivityFromChild(Activity child, Intent intent, int i, Bundle bundle) {
        Intrinsics.checkNotNullParameter(child, "child");
        e5("startActivityFromChild");
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final int[] checkUriPermissions(List<Uri> uris, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(uris, "uris");
        e5("checkUriPermissions");
        int[] iArrCheckUriPermissions = super.checkUriPermissions(uris, i, i2, i3);
        Intrinsics.checkNotNullExpressionValue(iArrCheckUriPermissions, "checkUriPermissions(...)");
        return iArrCheckUriPermissions;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity, android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String name, Context context, AttributeSet attrs) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        e5("onCreateView");
        return super.onCreateView(view, name, context, attrs);
    }

    @Override // android.app.Activity
    public final void onPerformDirectAction(String actionId, Bundle arguments, CancellationSignal cancellationSignal, Consumer<Bundle> resultListener) {
        Intrinsics.checkNotNullParameter(actionId, "actionId");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        Intrinsics.checkNotNullParameter(cancellationSignal, "cancellationSignal");
        Intrinsics.checkNotNullParameter(resultListener, "resultListener");
        e5("onPerformDirectAction");
    }

    @Override // android.app.Activity
    public final void startActivityFromFragment(Fragment fragment, Intent intent, int i, Bundle bundle) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        e5("startActivityFromFragment");
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.bytedance.common.utility.ICustomToast
    public final void showCustomToast(int i, String str, int i2, int i3) {
        e5("showCustomToast");
        super.showCustomToast(i, str, i2, i3);
    }

    @Override // androidx.fragment.app.FragmentActivity
    public final void startActivityFromFragment(androidx.fragment.app.Fragment fragment, Intent intent, int i, Bundle bundle) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        e5("startActivityFromFragment");
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final boolean bindService(Intent service, int i, Executor executor, ServiceConnection conn) {
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(executor, "executor");
        Intrinsics.checkNotNullParameter(conn, "conn");
        e5("bindService");
        if (!HeliosOptimize.shouldSkip(101401, this)) {
            Object[] objArr = {service, Integer.valueOf(i), executor, conn};
            if (!HeliosOptimize.shouldSkip(101401, this, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/content/Intent;ILjava/util/concurrent/Executor;Landroid/content/ServiceConnection;)Z");
                extraInfo.setHashTokenValue(1314089408);
                extraInfo.psm = 0;
                Result resultPreInvoke = heliosApiHook.preInvoke(101401, "com/ss/android/ugc/aweme/detail/ui/DetailActivity", "bindService", this, objArr, "boolean", extraInfo);
                if (resultPreInvoke.isIntercept()) {
                    return ((Boolean) resultPreInvoke.getReturnValue()).booleanValue();
                }
            }
        }
        return super.bindService(service, i, executor, conn);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Intent registerReceiver(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, String str, Handler handler) throws Exception {
        e5("registerReceiver");
        if (ReceiverRegisterCrashOptimizer.fixedOpen()) {
            ReceiverRegisterCrashOptimizer.doHWReceiverFix();
        }
        if (broadcastReceiver != null) {
            try {
                CallbackContextCarrier.captureAndSet(broadcastReceiver);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.op.dum4", "INVOKESPECIAL_com_ss_android_ugc_aweme_opt_DummyDetailActivity_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver", "java/lang/Exception", ProfileManager.VERSION);
                if (ReceiverRegisterCrashOptimizer.fixedOpen()) {
                    return ReceiverRegisterCrashOptimizer.registerReceiver(broadcastReceiver, intentFilter, str, handler);
                }
                throw e;
            }
        }
        return super.registerReceiver(broadcastReceiver, intentFilter, str, handler);
    }

    @Override // android.app.Activity, android.content.ContextWrapper, android.content.Context
    public final void startIntentSender(IntentSender intentSender, Intent intent, int i, int i2, int i3) {
        e5("startIntentSender");
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final void enforceUriPermission(Uri uri, int i, int i2, int i3, String str) {
        e5("enforceUriPermission");
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final boolean bindIsolatedService(Intent service, int i, String instanceName, Executor executor, ServiceConnection conn) {
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(instanceName, "instanceName");
        Intrinsics.checkNotNullParameter(executor, "executor");
        Intrinsics.checkNotNullParameter(conn, "conn");
        e5("bindIsolatedService");
        return super.bindIsolatedService(service, i, instanceName, executor, conn);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Intent registerReceiver(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, String str, Handler handler, int i) throws Exception {
        e5("registerReceiver");
        if (ReceiverRegisterCrashOptimizer.fixedOpen()) {
            ReceiverRegisterCrashOptimizer.doHWReceiverFix();
        }
        if (broadcastReceiver != null) {
            try {
                CallbackContextCarrier.captureAndSet(broadcastReceiver);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.op.dum4", "INVOKESPECIAL_com_ss_android_ugc_aweme_opt_DummyDetailActivity_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver", "java/lang/Exception", ProfileManager.VERSION);
                if (ReceiverRegisterCrashOptimizer.fixedOpen()) {
                    return ReceiverRegisterCrashOptimizer.registerReceiver(broadcastReceiver, intentFilter, str, handler, i);
                }
                throw e;
            }
        }
        return super.registerReceiver(broadcastReceiver, intentFilter, str, handler, i);
    }

    @Override // android.app.Activity, android.content.ContextWrapper, android.content.Context
    public final void startIntentSender(IntentSender intentSender, Intent intent, int i, int i2, int i3, Bundle bundle) {
        e5("startIntentSender");
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void startIntentSenderForResult(IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4) throws IntentSender.SendIntentException {
        e5("startIntentSenderForResult");
        super.startIntentSenderForResult(intentSender, i, intent, i2, i3, i4);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final int checkUriPermission(Uri uri, String str, String str2, int i, int i2, int i3) {
        e5("checkUriPermission");
        return super.checkUriPermission(uri, str, str2, i, i2, i3);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final void enforceUriPermission(Uri uri, String str, String str2, int i, int i2, int i3, String str3) {
        e5("enforceUriPermission");
    }

    @Override // android.app.Activity
    public final void startIntentSenderFromChild(Activity activity, IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4) {
        e5("startIntentSenderFromChild");
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void startIntentSenderForResult(IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4, Bundle bundle) throws IntentSender.SendIntentException {
        e5("startIntentSenderForResult");
        super.startIntentSenderForResult(intentSender, i, intent, i2, i3, i4, bundle);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final void sendOrderedBroadcast(Intent intent, String str, BroadcastReceiver broadcastReceiver, Handler handler, int i, String str2, Bundle bundle) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        e5("sendOrderedBroadcast");
    }

    @Override // android.app.Activity
    public final void startIntentSenderFromChild(Activity activity, IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4, Bundle bundle) {
        e5("startIntentSenderFromChild");
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final void sendOrderedBroadcast(Intent intent, String str, String str2, BroadcastReceiver broadcastReceiver, Handler handler, int i, String str3, Bundle bundle) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        e5("sendOrderedBroadcast");
    }

    @Override // androidx.fragment.app.FragmentActivity
    public final void startIntentSenderFromFragment(androidx.fragment.app.Fragment fragment, IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4, Bundle bundle) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        e5("startIntentSenderFromFragment");
        super.startIntentSenderFromFragment(fragment, intentSender, i, intent, i2, i3, i4, bundle);
    }

    @Override // android.content.ContextWrapper
    public final void sendOrderedBroadcast(Intent intent, int i, String str, String str2, BroadcastReceiver broadcastReceiver, Handler handler, String str3, Bundle bundle, Bundle bundle2) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        e5("sendOrderedBroadcast");
    }
}
