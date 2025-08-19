package androidx.appcompat.app;

import X.AbstractC2232801CKl;
import X.C0H7H;
import X.C1275970jCS;
import X.C1E8F;
import X.C1E8G;
import X.C1E8H;
import X.C1E8I;
import X.C1E8K;
import X.InterfaceC1303250juS;
import X.InterfaceC2232761CKh;
import X.InterfaceC2280721E8t;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.appcompat.widget.Toolbar;
import androidx.core.app.ActivityCompat;
import androidx.core.app.TaskStackBuilder;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import androidx.lifecycle.ViewTreeViewModelStoreOwner;
import androidx.savedstate.ViewTreeSavedStateRegistryOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.jato.view.InflateType;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.experiment.ResourceOptExp;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.lancet.ActivityLancet;
import com.ss.android.ugc.aweme.lancet.JXDarkModeFixExperiment;
import com.ss.android.ugc.aweme.lancet.ViewInflateLancet;
import com.ss.android.ugc.aweme.ml.video.channel.api.IMLVideoChannelService;
import com.ss.android.ugc.aweme.mute.mutebusiness.serviceimpl.MuteModeServiceImpl;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.plugin.OldPluginService;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.DyLiteThemeAdapter;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import java.lang.ref.WeakReference;

/* loaded from: classes46.dex */
public class AppCompatActivity extends FragmentActivity implements AppCompatCallback, TaskStackBuilder.SupportParentable, ActionBarDrawerToggle$DelegateProvider {
    public AppCompatDelegate mDelegate;
    public Resources mResources;

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        boolean zPush = SceneContextTracker.push(this, "attachBaseContext", "activity");
        androidx_appcompat_app_AppCompatActivity_fork_by_sceneContext_attachBaseContext(context);
        SceneContextTracker.pop(zPush);
    }

    @Override // androidx.core.app.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return androidx_appcompat_app_AppCompatActivity_com_ss_android_ugc_aweme_lancet_ActivityLancet_dispatchKeyEvent(this, keyEvent);
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return androidx_appcompat_app_AppCompatActivity_com_ss_android_ugc_aweme_lancet_ActivityLancet_getResources(this);
    }

    public void onNightModeChanged(int i) {
    }

    public void onPrepareSupportNavigateUpTaskStack(TaskStackBuilder taskStackBuilder) {
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        androidx_appcompat_app_AppCompatActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(this);
    }

    public void onSupportActionModeFinished(AbstractC2232801CKl abstractC2232801CKl) {
    }

    public void onSupportActionModeStarted(AbstractC2232801CKl abstractC2232801CKl) {
    }

    public void onSupportContentChanged() {
    }

    public AbstractC2232801CKl onWindowStartingSupportActionMode(InterfaceC2232761CKh interfaceC2232761CKh) {
        return null;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(int i) {
        androidx_appcompat_app_AppCompatActivity_com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setContentView(this, i);
    }

    public void setSupportProgress(int i) {
    }

    public void setSupportProgressBarIndeterminate(boolean z) {
    }

    public void setSupportProgressBarIndeterminateVisibility(boolean z) {
    }

    public void setSupportProgressBarVisibility(boolean z) {
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onContentChanged() {
        onSupportContentChanged();
    }

    public Intent getSupportParentActivityIntent() {
        return C0H7H.LIZ(this);
    }

    @Override // android.app.Activity
    public void invalidateOptionsMenu() {
        getDelegate().invalidateOptionsMenu();
    }

    @Override // androidx.fragment.app.FragmentActivity
    public void supportInvalidateOptionsMenu() {
        getDelegate().invalidateOptionsMenu();
    }

    public AppCompatActivity() {
        initDelegate();
    }

    public Resources androidx_appcompat_app_AppCompatActivity__getResources$___twin___() {
        Resources resources = this.mResources;
        if (resources == null) {
            return super.getResources();
        }
        return resources;
    }

    public void androidx_appcompat_app_AppCompatActivity__onStop$___twin___() {
        super.onStop();
        getDelegate().onStop();
    }

    public AppCompatDelegate getDelegate() {
        if (this.mDelegate == null) {
            this.mDelegate = AppCompatDelegate.create(this, this);
        }
        return this.mDelegate;
    }

    public ActionBarDrawerToggle$Delegate getDrawerToggleDelegate() {
        return getDelegate().getDrawerToggleDelegate();
    }

    @Override // android.app.Activity
    public MenuInflater getMenuInflater() {
        return getDelegate().getMenuInflater();
    }

    public ActionBar getSupportActionBar() {
        return getDelegate().getSupportActionBar();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        getDelegate().onDestroy();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPostResume() {
        super.onPostResume();
        getDelegate().onPostResume();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        getDelegate().onStart();
    }

    private void initDelegate() {
        getSavedStateRegistry().LIZIZ("androidx:appcompat", new InterfaceC1303250juS() { // from class: X.0juj
            @Override // X.InterfaceC1303250juS
            public final Bundle saveState() {
                Bundle bundle = new Bundle();
                this.a.getDelegate().onSaveInstanceState(bundle);
                return bundle;
            }
        });
        addOnContextAvailableListener(new InterfaceC2280721E8t() { // from class: X.1E8J
            @Override // X.InterfaceC2280721E8t
            public final void LIZ(Context context) {
                AppCompatDelegate delegate = this.LIZ.getDelegate();
                delegate.installViewFactory();
                delegate.onCreate(this.LIZ.getSavedStateRegistry().consumeRestoredStateForKey("androidx:appcompat"));
            }
        });
    }

    @Override // android.app.Activity
    public void closeOptionsMenu() {
        ActionBar supportActionBar = getSupportActionBar();
        if (getWindow().hasFeature(0)) {
            if (supportActionBar == null || !supportActionBar.LIZ()) {
                super.closeOptionsMenu();
            }
        }
    }

    @Override // android.app.Activity
    public void openOptionsMenu() {
        ActionBar supportActionBar = getSupportActionBar();
        if (getWindow().hasFeature(0)) {
            if (supportActionBar == null || !supportActionBar.LJIIJ()) {
                super.openOptionsMenu();
            }
        }
    }

    private void initViewTreeOwners() {
        ViewTreeLifecycleOwner.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()), this);
        ViewTreeViewModelStoreOwner.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()), this);
        ViewTreeSavedStateRegistryOwner.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()), this);
    }

    public boolean onSupportNavigateUp() {
        Intent supportParentActivityIntent = getSupportParentActivityIntent();
        if (supportParentActivityIntent != null) {
            if (supportShouldUpRecreateTask(supportParentActivityIntent)) {
                TaskStackBuilder taskStackBuilderCreate = TaskStackBuilder.create(this);
                onCreateSupportNavigateUpTaskStack(taskStackBuilderCreate);
                onPrepareSupportNavigateUpTaskStack(taskStackBuilderCreate);
                taskStackBuilderCreate.startActivities();
                try {
                    ActivityCompat.finishAffinity(this);
                    return true;
                } catch (IllegalStateException unused) {
                    finish();
                    return true;
                }
            }
            supportNavigateUpTo(supportParentActivityIntent);
            return true;
        }
        return false;
    }

    public void supportNavigateUpTo(Intent intent) {
        C1E8K.LIZIZ(this, intent);
    }

    public AppCompatActivity(int i) {
        super(i);
        initDelegate();
    }

    public void setSupportActionBar(Toolbar toolbar) {
        getDelegate().setSupportActionBar(toolbar);
    }

    public boolean supportShouldUpRecreateTask(Intent intent) {
        return C1E8K.LIZJ(this, intent);
    }

    public void androidx_appcompat_app_AppCompatActivity__setContentView$___twin___(int i) {
        initViewTreeOwners();
        getDelegate().setContentView(i);
    }

    public void androidx_appcompat_app_AppCompatActivity_fork_by_sceneContext_attachBaseContext(Context context) {
        super.attachBaseContext(getDelegate().attachBaseContext2(context));
    }

    @Override // android.app.Activity
    public <T extends View> T findViewById(int i) {
        return (T) getDelegate().findViewById(i);
    }

    @Override // android.app.Activity
    public void onPostCreate(Bundle bundle) {
        super.onPostCreate(bundle);
        getDelegate().onPostCreate(bundle);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(View view) {
        initViewTreeOwners();
        getDelegate().setContentView(view);
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public void setTheme(int i) {
        super.setTheme(i);
        getDelegate().setTheme(i);
    }

    public AbstractC2232801CKl startSupportActionMode(InterfaceC2232761CKh interfaceC2232761CKh) {
        return getDelegate().startSupportActionMode(interfaceC2232761CKh);
    }

    public boolean supportRequestWindowFeature(int i) {
        return getDelegate().requestWindowFeature(i);
    }

    public static void androidx_appcompat_app_AppCompatActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(AppCompatActivity appCompatActivity) {
        appCompatActivity.androidx_appcompat_app_AppCompatActivity__onStop$___twin___();
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(appCompatActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable unused) {
        }
    }

    public boolean androidx_appcompat_app_AppCompatActivity__dispatchKeyEvent$___twin___(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        ActionBar supportActionBar = getSupportActionBar();
        if (keyCode == 82 && supportActionBar != null && supportActionBar.LJIIIZ(keyEvent)) {
            return true;
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        INVOKESPECIAL_androidx_appcompat_app_AppCompatActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onConfigurationChanged(this, configuration);
        if (this.mResources != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_updateConfiguration(this.mResources, configuration, super.getResources().getDisplayMetrics());
        }
        getDelegate().onConfigurationChanged(configuration);
    }

    private boolean performMenuItemShortcut(KeyEvent keyEvent) {
        Window window;
        if (Build.VERSION.SDK_INT < 26 && !keyEvent.isCtrlPressed() && !KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState()) && keyEvent.getRepeatCount() == 0 && !KeyEvent.isModifierKey(keyEvent.getKeyCode()) && (window = getWindow()) != null && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window) != null && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window).dispatchKeyShortcutEvent(keyEvent)) {
            return true;
        }
        return false;
    }

    public void onCreateSupportNavigateUpTaskStack(TaskStackBuilder taskStackBuilder) {
        taskStackBuilder.getClass();
        Intent supportParentActivityIntent = getSupportParentActivityIntent();
        if (supportParentActivityIntent != null || (supportParentActivityIntent = C0H7H.LIZ(this)) != null) {
            ComponentName component = supportParentActivityIntent.getComponent();
            if (component == null) {
                component = supportParentActivityIntent.resolveActivity(taskStackBuilder.b.getPackageManager());
            }
            taskStackBuilder.LIZ(component);
            taskStackBuilder.a.add(supportParentActivityIntent);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Resources androidx_appcompat_app_AppCompatActivity_com_ss_android_ugc_aweme_lancet_ActivityLancet_getResources(AppCompatActivity appCompatActivity) throws NoSuchFieldException, NoSuchMethodException, SecurityException {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            return appCompatActivity.androidx_appcompat_app_AppCompatActivity__getResources$___twin___();
        }
        Resources resourcesAndroidx_appcompat_app_AppCompatActivity__getResources$___twin___ = appCompatActivity.androidx_appcompat_app_AppCompatActivity__getResources$___twin___();
        Class<?> cls = appCompatActivity.getClass();
        WeakReference<Resources> weakReference = ActivityLancet.lastHasUpdateResourcesRef;
        if (weakReference != null && ActivityLancet.lastActivityCls == cls && weakReference.get() == resourcesAndroidx_appcompat_app_AppCompatActivity__getResources$___twin___ && ActivityLancet.lastActivityCls == cls) {
            return resourcesAndroidx_appcompat_app_AppCompatActivity__getResources$___twin___;
        }
        if (appCompatActivity instanceof C1E8I) {
            ((C1E8I) appCompatActivity).LJIIL();
        } else if (appCompatActivity instanceof C1E8F) {
            ((C1E8F) appCompatActivity).LJIIL();
        } else if (appCompatActivity instanceof C1E8G) {
            ((C1E8G) appCompatActivity).LJIIL();
        } else if (appCompatActivity instanceof C1E8H) {
            ((C1E8H) appCompatActivity).LJIIL();
        } else {
            TiktokSkinHelper.supportResourceNightMode(resourcesAndroidx_appcompat_app_AppCompatActivity__getResources$___twin___);
        }
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        if (appContextManager.isDouyinLite() && Build.VERSION.SDK_INT >= 30) {
            DyLiteThemeAdapter dyLiteThemeAdapter = DyLiteThemeAdapter.INSTANCE;
            if (!dyLiteThemeAdapter.getHasAdapted().booleanValue() && AccountProxyService.userService().isLogin()) {
                Resources realResources = OldPluginService.createIPluginServicebyMonsterPlugin(false).getRealResources(resourcesAndroidx_appcompat_app_AppCompatActivity__getResources$___twin___);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_updateConfiguration(realResources, realResources.getConfiguration(), realResources.getDisplayMetrics());
                dyLiteThemeAdapter.setHasAdapted(Boolean.TRUE);
            }
        }
        if (appContextManager.isJingXuan() && Build.VERSION.SDK_INT >= 31 && JXDarkModeFixExperiment.INSTANCE.isEnabled()) {
            Resources realResources2 = OldPluginService.createIPluginServicebyMonsterPlugin(false).getRealResources(resourcesAndroidx_appcompat_app_AppCompatActivity__getResources$___twin___);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_updateConfiguration(realResources2, realResources2.getConfiguration(), realResources2.getDisplayMetrics());
        }
        C1275970jCS.LIZIZ(appCompatActivity, resourcesAndroidx_appcompat_app_AppCompatActivity__getResources$___twin___);
        if (((Boolean) ResourceOptExp.LIZ.getValue()).booleanValue()) {
            ActivityLancet.lastHasUpdateResourcesRef = new WeakReference<>(resourcesAndroidx_appcompat_app_AppCompatActivity__getResources$___twin___);
            ActivityLancet.lastActivityCls = cls;
            if (!ActivityLancet.hasRegisterListener && appCompatActivity.getApplication() != null) {
                appCompatActivity.getApplication().registerComponentCallbacks(ActivityLancet.configurationChangedListener);
                ActivityLancet.hasRegisterListener = true;
            }
        }
        return resourcesAndroidx_appcompat_app_AppCompatActivity__getResources$___twin___;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i, Menu menu) {
        super.onPanelClosed(i, menu);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuOpened(int i, Menu menu) {
        return super.onMenuOpened(i, menu);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        initViewTreeOwners();
        getDelegate().addContentView(view, layoutParams);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (performMenuItemShortcut(keyEvent)) {
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // android.app.Activity
    public void onTitleChanged(CharSequence charSequence, int i) {
        super.onTitleChanged(charSequence, i);
        getDelegate().setTitle(charSequence);
    }

    public static void INVOKESPECIAL_androidx_appcompat_app_AppCompatActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onConfigurationChanged(FragmentActivity fragmentActivity, Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            return;
        }
        try {
            PadCommonServiceImpl.LIZJ().setOrientationForBehind(fragmentActivity, configuration);
        } catch (ClassCastException unused) {
            ALog.e("PadLancet", "setOrientationForBehind error:can't cast to Activity");
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        initViewTreeOwners();
        getDelegate().setContentView(view, layoutParams);
    }

    public static boolean androidx_appcompat_app_AppCompatActivity_com_ss_android_ugc_aweme_lancet_ActivityLancet_dispatchKeyEvent(AppCompatActivity appCompatActivity, KeyEvent keyEvent) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dispatch key event: ");
        sb.append(keyEvent.getKeyCode());
        CrashlyticsWrapper.log("mute_open_douyin", StringBuilderCache.release(sb));
        if (!MuteModeServiceImpl.LJJ().LJ(keyEvent.getKeyCode())) {
            IMLVideoChannelService.CC.get().LJ(keyEvent.getKeyCode());
            if (!appCompatActivity.androidx_appcompat_app_AppCompatActivity__dispatchKeyEvent$___twin___(keyEvent)) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static void androidx_appcompat_app_AppCompatActivity_com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setContentView(AppCompatActivity appCompatActivity, int i) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            appCompatActivity.androidx_appcompat_app_AppCompatActivity__setContentView$___twin___(i);
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        InflateType inflateType = InflateType.set;
        ViewInflateLancet.onInflateStart(i, inflateType);
        try {
            appCompatActivity.androidx_appcompat_app_AppCompatActivity__setContentView$___twin___(i);
            long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
            ViewInflateLancet.onInfateEnd(null, i, inflateType, jElapsedRealtime2, appCompatActivity);
            ViewInflateLancet.report("set", i, jElapsedRealtime2, appCompatActivity);
        } catch (Throwable th) {
            ViewInflateLancet.onInfateEnd(null, i, InflateType.set, SystemClock.elapsedRealtime() - jElapsedRealtime, appCompatActivity);
            throw th;
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity, android.view.Window.Callback
    public final boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        ActionBar supportActionBar = getSupportActionBar();
        if (menuItem.getItemId() == 16908332 && supportActionBar != null && (supportActionBar.LIZLLL() & 4) != 0) {
            return onSupportNavigateUp();
        }
        return false;
    }
}
