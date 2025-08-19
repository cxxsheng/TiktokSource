package androidx.fragment.app;

import X.AbstractC2280941E9p;
import X.C1E8N;
import X.C2276501Dwr;
import X.InterfaceC1303250juS;
import X.InterfaceC2280721E8t;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.activity.ComponentActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.app.SharedElementCallback;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentController;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleRegistry;
import com.GlobalProxyLancet;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.experiment.LocationStateOptAB;
import com.ss.android.ugc.aweme.lancet.ActivityLancet;
import com.ss.android.ugc.aweme.lancet.OnRequestPermissionResultLancet;
import com.ss.android.ugc.aweme.lancet.ViewInflateLancet;
import com.ss.android.ugc.aweme.lancet.live.LiveLeakOpt;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.LocationStateHelper;
import java.io.FileDescriptor;
import java.io.PrintStream;
import java.io.PrintWriter;

/* loaded from: classes46.dex */
public class FragmentActivity extends ComponentActivity implements ActivityCompat.OnRequestPermissionsResultCallback, ActivityCompat.RequestPermissionsRequestCodeValidator {
    public boolean mCreated;
    public final LifecycleRegistry mFragmentLifecycleRegistry;
    public final FragmentController mFragments;
    public boolean mResumed;
    public boolean mStopped;

    /* renamed from: androidx_fragment_app_FragmentActivity_-2099125766_androidx_activity_ComponentActivity_onRequestPermissionsResult_super, reason: not valid java name */
    public static void m81xb15d7894(ComponentActivity componentActivity, int i, String[] strArr, int[] iArr) {
        if (HeliosOptimize.shouldSkip(102611, componentActivity)) {
            super.onRequestPermissionsResult(i, strArr, iArr);
            return;
        }
        Object[] objArr = {Integer.valueOf(i), strArr, iArr};
        if (HeliosOptimize.shouldSkip(102611, componentActivity, objArr)) {
            super.onRequestPermissionsResult(i, strArr, iArr);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(I[Ljava/lang/String;[I)V");
        extraInfo.setHashTokenValue(-2099125766);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(102611, "androidx/activity/ComponentActivity", "onRequestPermissionsResult", componentActivity, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    public void androidx_fragment_app_FragmentActivity_fork_by_sceneContext_onActivityResult(int i, int i2, Intent intent) {
        androidx_fragment_app_FragmentActivity_com_ss_android_ugc_aweme_lancet_OnActivityResultLancet_onActivityResult(this, i, i2, intent);
    }

    public final View dispatchFragmentsOnCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        return androidx_fragment_app_FragmentActivity_com_ss_android_ugc_aweme_lancet_ViewInflateLancet_dispatchFragmentsOnCreateView(this, view, str, context, attributeSet);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        androidx_fragment_app_FragmentActivity_fork_by_sceneContext_onActivityResult(i, i2, intent);
        SceneContextTracker.pop(zPush);
    }

    public void onAttachFragment(Fragment fragment) {
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        androidx_fragment_app_FragmentActivity_com_ss_android_ugc_aweme_lancet_ActivityLancet_onCreate(this, bundle);
    }

    @Override // android.app.Activity
    public void onDestroy() {
        androidx_fragment_app_FragmentActivity_com_ss_android_ugc_aweme_lancet_ActivityLancet_onDestroy(this);
    }

    @Override // android.app.Activity
    public void onPause() {
        androidx_fragment_app_FragmentActivity_com_ss_android_ugc_aweme_lancet_ActivityLancet_onPause(this);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity, androidx.core.app.ActivityCompat.OnRequestPermissionsResultCallback
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        androidx_fragment_app_FragmentActivity_com_ss_android_ugc_aweme_lancet_OnRequestPermissionResultLancet_onRequestPermissionsResult(this, i, strArr, iArr);
    }

    @Override // android.app.Activity
    public void onResume() {
        androidx_fragment_app_FragmentActivity_com_ss_android_ugc_aweme_lancet_ActivityLancet_onResume(this);
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        androidx_fragment_app_FragmentActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(this);
    }

    @Override // androidx.core.app.ActivityCompat.RequestPermissionsRequestCodeValidator
    public final void validateRequestPermissionsRequestCode(int i) {
    }

    public void supportFinishAfterTransition() {
        ActivityCompat.finishAfterTransition(this);
    }

    public void supportInvalidateOptionsMenu() {
        invalidateOptionsMenu();
    }

    public void supportPostponeEnterTransition() {
        ActivityCompat.postponeEnterTransition(this);
    }

    public void supportStartPostponedEnterTransition() {
        ActivityCompat.startPostponedEnterTransition(this);
    }

    public FragmentManager getSupportFragmentManager() {
        return this.mFragments.getSupportFragmentManager();
    }

    public AbstractC2280941E9p getSupportLoaderManager() {
        return AbstractC2280941E9p.LIZ(this);
    }

    @Override // android.app.Activity
    public void onPostResume() {
        super.onPostResume();
        onResumeFragments();
    }

    @Override // android.app.Activity
    public void onStateNotSaved() {
        this.mFragments.noteStateNotSaved();
    }

    public void androidx_fragment_app_FragmentActivity__onDestroy$___twin___() {
        super.onDestroy();
        this.mFragments.dispatchDestroy();
        this.mFragmentLifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_DESTROY);
    }

    public void markFragmentsCreated() {
        while (markState(getSupportFragmentManager(), Lifecycle.State.CREATED)) {
        }
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onLowMemory() {
        super.onLowMemory();
        this.mFragments.dispatchLowMemory();
    }

    public void onResumeFragments() {
        this.mFragmentLifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_RESUME);
        this.mFragments.dispatchResume();
    }

    private void init() {
        getSavedStateRegistry().LIZIZ("android:support:fragments", new InterfaceC1303250juS() { // from class: X.1E8M
            @Override // X.InterfaceC1303250juS
            public final Bundle saveState() {
                Bundle bundle = new Bundle();
                this.a.markFragmentsCreated();
                this.a.mFragmentLifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_STOP);
                Parcelable parcelableSaveAllState = this.a.mFragments.saveAllState();
                if (parcelableSaveAllState != null) {
                    bundle.putParcelable("android:support:fragments", parcelableSaveAllState);
                }
                return bundle;
            }
        });
        addOnContextAvailableListener(new InterfaceC2280721E8t() { // from class: X.1E8L
            @Override // X.InterfaceC2280721E8t
            public final void LIZ(Context context) {
                Parcelable parcelable;
                FragmentActivity fragmentActivity = this.LIZ;
                FragmentController fragmentController = fragmentActivity.mFragments;
                fragmentController.attachHost(null);
                Bundle bundleConsumeRestoredStateForKey = fragmentActivity.getSavedStateRegistry().consumeRestoredStateForKey("android:support:fragments");
                if (bundleConsumeRestoredStateForKey != null) {
                    ClassLoader classLoader = bundleConsumeRestoredStateForKey.getClassLoader();
                    ClassLoader classLoader2 = fragmentActivity.getClassLoader();
                    ClassLoader classLoader3 = AppContextManager.INSTANCE.getApplicationContext().getClassLoader();
                    try {
                        PrintStream printStream = System.out;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onContextAvailable use oldCL = ");
                        sb.append(classLoader);
                        sb.append(", newCL = ");
                        sb.append(classLoader2);
                        sb.append(", appCL = ");
                        sb.append(classLoader3);
                        printStream.println(StringBuilderCache.release(sb));
                        parcelable = bundleConsumeRestoredStateForKey.getParcelable("android:support:fragments");
                    } catch (BadParcelableException e) {
                        if (e.getMessage().contains("ClassNotFoundException when unmarshalling")) {
                            bundleConsumeRestoredStateForKey.setClassLoader(classLoader2);
                            PrintStream printStream2 = System.out;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("onContextAvailable oldCL = ");
                            sb2.append(classLoader);
                            sb2.append(", use newCL = ");
                            sb2.append(classLoader2);
                            sb2.append(", appCL = ");
                            sb2.append(classLoader3);
                            printStream2.println(StringBuilderCache.release(sb2));
                            try {
                                parcelable = bundleConsumeRestoredStateForKey.getParcelable("android:support:fragments");
                            } catch (BadParcelableException e2) {
                                if (e2.getMessage().contains("ClassNotFoundException when unmarshalling")) {
                                    bundleConsumeRestoredStateForKey.setClassLoader(classLoader3);
                                    PrintStream printStream3 = System.out;
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("onContextAvailable oldCL = ");
                                    sb3.append(classLoader);
                                    sb3.append(", newCL = ");
                                    sb3.append(classLoader2);
                                    sb3.append(", use appCL = ");
                                    sb3.append(classLoader3);
                                    printStream3.println(StringBuilderCache.release(sb3));
                                    parcelable = bundleConsumeRestoredStateForKey.getParcelable("android:support:fragments");
                                } else {
                                    throw e2;
                                }
                            }
                        } else {
                            throw e;
                        }
                    }
                    fragmentController.restoreSaveState(parcelable);
                }
            }
        });
    }

    public void androidx_fragment_app_FragmentActivity__onPause$___twin___() {
        super.onPause();
        this.mResumed = false;
        this.mFragments.dispatchPause();
        this.mFragmentLifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_PAUSE);
    }

    public void androidx_fragment_app_FragmentActivity__onResume$___twin___() {
        this.mFragments.noteStateNotSaved();
        super.onResume();
        this.mResumed = true;
        this.mFragments.execPendingActions();
    }

    public void androidx_fragment_app_FragmentActivity__onStop$___twin___() {
        super.onStop();
        this.mStopped = true;
        markFragmentsCreated();
        this.mFragments.dispatchStop();
        this.mFragmentLifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_STOP);
    }

    public FragmentActivity() {
        this.mFragments = FragmentController.createController(new C1E8N(this));
        this.mFragmentLifecycleRegistry = new LifecycleRegistry(this);
        this.mStopped = true;
        init();
    }

    @Override // android.app.Activity
    public void onStart() {
        this.mFragments.noteStateNotSaved();
        super.onStart();
        this.mStopped = false;
        if (!this.mCreated) {
            this.mCreated = true;
            this.mFragments.dispatchActivityCreated();
        }
        this.mFragments.execPendingActions();
        this.mFragmentLifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_START);
        this.mFragments.dispatchStart();
    }

    public void setEnterSharedElementCallback(SharedElementCallback sharedElementCallback) {
        ActivityCompat.setEnterSharedElementCallback(this, sharedElementCallback);
    }

    public void setExitSharedElementCallback(SharedElementCallback sharedElementCallback) {
        ActivityCompat.setExitSharedElementCallback(this, sharedElementCallback);
    }

    public static void androidx_fragment_app_FragmentActivity_com_ss_android_ugc_aweme_lancet_ActivityLancet_onPause(FragmentActivity fragmentActivity) {
        ActivityLancet.cleanPermissionMap();
        fragmentActivity.androidx_fragment_app_FragmentActivity__onPause$___twin___();
    }

    public static void androidx_fragment_app_FragmentActivity_com_ss_android_ugc_aweme_lancet_ActivityLancet_onResume(FragmentActivity fragmentActivity) {
        ActivityLancet.cleanPermissionMap();
        fragmentActivity.androidx_fragment_app_FragmentActivity__onResume$___twin___();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onMultiWindowModeChanged(boolean z) {
        this.mFragments.dispatchMultiWindowModeChanged(z);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onPictureInPictureModeChanged(boolean z) {
        this.mFragments.dispatchPictureInPictureModeChanged(z);
    }

    public static void androidx_fragment_app_FragmentActivity_com_ss_android_ugc_aweme_lancet_ActivityLancet_onDestroy(FragmentActivity fragmentActivity) {
        if (fragmentActivity instanceof Activity) {
            LiveLeakOpt.INSTANCE.exit(fragmentActivity);
        }
        fragmentActivity.androidx_fragment_app_FragmentActivity__onDestroy$___twin___();
    }

    public void androidx_fragment_app_FragmentActivity__onCreate$___twin___(Bundle bundle) {
        super.onCreate(bundle);
        this.mFragmentLifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_CREATE);
        this.mFragments.dispatchCreate();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        this.mFragments.noteStateNotSaved();
        INVOKESPECIAL_androidx_fragment_app_FragmentActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onConfigurationChanged(this, configuration);
        this.mFragments.dispatchConfigurationChanged(configuration);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        this.mFragments.noteStateNotSaved();
        super.onNewIntent(intent);
    }

    public FragmentActivity(int i) {
        super(i);
        this.mFragments = FragmentController.createController(new C1E8N(this));
        this.mFragmentLifecycleRegistry = new LifecycleRegistry(this);
        this.mStopped = true;
        init();
    }

    public static void androidx_fragment_app_FragmentActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(FragmentActivity fragmentActivity) {
        fragmentActivity.androidx_fragment_app_FragmentActivity__onStop$___twin___();
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(fragmentActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable unused) {
        }
    }

    public boolean onPrepareOptionsPanel(View view, Menu menu) {
        return super.onPreparePanel(0, view, menu);
    }

    public static void androidx_fragment_app_FragmentActivity_com_ss_android_ugc_aweme_lancet_ActivityLancet_onCreate(FragmentActivity fragmentActivity, Bundle bundle) {
        if (fragmentActivity instanceof Activity) {
            LiveLeakOpt.INSTANCE.enter(fragmentActivity);
        }
        fragmentActivity.androidx_fragment_app_FragmentActivity__onCreate$___twin___(bundle);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i, Menu menu) {
        if (i == 0) {
            this.mFragments.dispatchOptionsMenuClosed(menu);
        }
        super.onPanelClosed(i, menu);
    }

    public static void INVOKESPECIAL_androidx_fragment_app_FragmentActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onConfigurationChanged(ComponentActivity componentActivity, Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            return;
        }
        try {
            PadCommonServiceImpl.LIZJ().setOrientationForBehind(componentActivity, configuration);
        } catch (ClassCastException unused) {
            ALog.e("PadLancet", "setOrientationForBehind error:can't cast to Activity");
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onCreatePanelMenu(int i, Menu menu) {
        if (i == 0) {
            return super.onCreatePanelMenu(i, menu) | this.mFragments.dispatchCreateOptionsMenu(menu, getMenuInflater());
        }
        return super.onCreatePanelMenu(i, menu);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i != 0) {
            if (i != 6) {
                return false;
            }
            return this.mFragments.dispatchContextItemSelected(menuItem);
        }
        return this.mFragments.dispatchOptionsItemSelected(menuItem);
    }

    public static boolean markState(FragmentManager fragmentManager, Lifecycle.State state) {
        boolean zMarkState = false;
        for (Fragment fragment : fragmentManager.getFragments()) {
            if (fragment != null) {
                if (fragment.getHost() != null) {
                    zMarkState |= markState(fragment.getChildFragmentManager(), state);
                }
                C2276501Dwr c2276501Dwr = fragment.mViewLifecycleOwner;
                if (c2276501Dwr != null) {
                    c2276501Dwr.LIZIZ();
                    if (c2276501Dwr.d.getCurrentState().isAtLeast(Lifecycle.State.STARTED)) {
                        fragment.mViewLifecycleOwner.d.setCurrentState(state);
                        zMarkState = true;
                    }
                }
                if (fragment.mLifecycleRegistry.getCurrentState().isAtLeast(Lifecycle.State.STARTED)) {
                    fragment.mLifecycleRegistry.setCurrentState(state);
                    zMarkState = true;
                }
            }
        }
        return zMarkState;
    }

    public void startActivityFromFragment(Fragment fragment, Intent intent, int i) {
        startActivityFromFragment(fragment, intent, i, (Bundle) null);
    }

    public void androidx_fragment_app_FragmentActivity__onActivityResult$___twin___(int i, int i2, Intent intent) {
        this.mFragments.noteStateNotSaved();
        super.onActivityResult(i, i2, intent);
    }

    public void androidx_fragment_app_FragmentActivity__onRequestPermissionsResult$___twin___(int i, String[] strArr, int[] iArr) {
        this.mFragments.noteStateNotSaved();
        m81xb15d7894(this, i, strArr, iArr);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        View viewDispatchFragmentsOnCreateView = dispatchFragmentsOnCreateView(null, str, context, attributeSet);
        if (viewDispatchFragmentsOnCreateView == null) {
            return super.onCreateView(str, context, attributeSet);
        }
        return viewDispatchFragmentsOnCreateView;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onPreparePanel(int i, View view, Menu menu) {
        if (i == 0) {
            return onPrepareOptionsPanel(view, menu) | this.mFragments.dispatchPrepareOptionsMenu(menu);
        }
        return super.onPreparePanel(i, view, menu);
    }

    public static void androidx_fragment_app_FragmentActivity_com_ss_android_ugc_aweme_lancet_ActivityLancet_onRequestPermissionsResult(FragmentActivity fragmentActivity, int i, String[] strArr, int[] iArr) {
        ActivityLancet.updatePermissions(strArr, iArr);
        fragmentActivity.androidx_fragment_app_FragmentActivity__onRequestPermissionsResult$___twin___(i, strArr, iArr);
    }

    public final View androidx_fragment_app_FragmentActivity__dispatchFragmentsOnCreateView$___twin___(View view, String str, Context context, AttributeSet attributeSet) {
        return this.mFragments.onCreateView(view, str, context, attributeSet);
    }

    public static void androidx_fragment_app_FragmentActivity_com_ss_android_ugc_aweme_lancet_LocationStateLancet_onRequestPermissionsResultForActivity(FragmentActivity fragmentActivity, int i, String[] strArr, int[] iArr) {
        if (LocationStateOptAB.isCacheEnable()) {
            LocationStateHelper.dispatchStateChanged("permission-activity");
        }
        androidx_fragment_app_FragmentActivity_com_ss_android_ugc_aweme_lancet_ActivityLancet_onRequestPermissionsResult(fragmentActivity, i, strArr, iArr);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View viewDispatchFragmentsOnCreateView = dispatchFragmentsOnCreateView(view, str, context, attributeSet);
        if (viewDispatchFragmentsOnCreateView == null) {
            return super.onCreateView(view, str, context, attributeSet);
        }
        return viewDispatchFragmentsOnCreateView;
    }

    public void startActivityFromFragment(Fragment fragment, Intent intent, int i, Bundle bundle) {
        if (i == -1) {
            ActivityCompat.startActivityForResult(this, intent, -1, bundle);
        } else {
            fragment.startActivityForResult(intent, i, bundle);
        }
    }

    public static void androidx_fragment_app_FragmentActivity_com_ss_android_ugc_aweme_lancet_OnActivityResultLancet_onActivityResult(FragmentActivity fragmentActivity, int i, int i2, Intent intent) {
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult(fragmentActivity.getClass().getSimpleName());
        }
        fragmentActivity.androidx_fragment_app_FragmentActivity__onActivityResult$___twin___(i, i2, intent);
    }

    public static void androidx_fragment_app_FragmentActivity_com_ss_android_ugc_aweme_lancet_OnRequestPermissionResultLancet_onRequestPermissionsResult(FragmentActivity fragmentActivity, int i, String[] strArr, int[] iArr) {
        if (SettingsManager.getInstance().getBooleanValue("enable_permission_result", false)) {
            OnRequestPermissionResultLancet.monitor(strArr, iArr);
        }
        androidx_fragment_app_FragmentActivity_com_ss_android_ugc_aweme_lancet_LocationStateLancet_onRequestPermissionsResultForActivity(fragmentActivity, i, strArr, iArr);
    }

    @Override // android.app.Activity
    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        printWriter.print(str);
        printWriter.print("Local FragmentActivity ");
        printWriter.print(Integer.toHexString(System.identityHashCode(this)));
        printWriter.println(" State:");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("  ");
        String strRelease = StringBuilderCache.release(sb);
        printWriter.print(strRelease);
        printWriter.print("mCreated=");
        printWriter.print(this.mCreated);
        printWriter.print(" mResumed=");
        printWriter.print(this.mResumed);
        printWriter.print(" mStopped=");
        printWriter.print(this.mStopped);
        if (getApplication() != null) {
            AbstractC2280941E9p.LIZ(this).LIZLLL(strRelease, printWriter);
        }
        this.mFragments.getSupportFragmentManager().dump(str, fileDescriptor, printWriter, strArr);
    }

    public static View androidx_fragment_app_FragmentActivity_com_ss_android_ugc_aweme_lancet_ViewInflateLancet_dispatchFragmentsOnCreateView(FragmentActivity fragmentActivity, View view, String str, Context context, AttributeSet attributeSet) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            return fragmentActivity.androidx_fragment_app_FragmentActivity__dispatchFragmentsOnCreateView$___twin___(view, str, context, attributeSet);
        }
        View viewAndroidx_fragment_app_FragmentActivity__dispatchFragmentsOnCreateView$___twin___ = fragmentActivity.androidx_fragment_app_FragmentActivity__dispatchFragmentsOnCreateView$___twin___(view, str, context, attributeSet);
        if (viewAndroidx_fragment_app_FragmentActivity__dispatchFragmentsOnCreateView$___twin___ == null && "ViewStub".equals(str)) {
            return ViewInflateLancet.createViewStub(context, attributeSet);
        }
        return viewAndroidx_fragment_app_FragmentActivity__dispatchFragmentsOnCreateView$___twin___;
    }

    public void startIntentSenderFromFragment(Fragment fragment, IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4, Bundle bundle) {
        if (i == -1) {
            ActivityCompat.startIntentSenderForResult(this, intentSender, i, intent, i2, i3, i4, bundle);
        } else {
            fragment.startIntentSenderForResult(intentSender, i, intent, i2, i3, i4, bundle);
        }
    }
}
