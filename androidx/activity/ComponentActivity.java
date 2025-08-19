package androidx.activity;

import X.C0J1W;
import X.C1254810ieK;
import X.C1272500j6r;
import X.C1ATC;
import X.C1E8X;
import X.C2273171DrU;
import X.C2280531E8a;
import X.C2280621E8j;
import X.C2280651E8m;
import X.C2280661E8n;
import X.C2280701E8r;
import X.C2280711E8s;
import X.C389430F8o;
import X.InterfaceC1303250juS;
import X.InterfaceC2280681E8p;
import X.InterfaceC2280721E8t;
import Y.ARunnableS385S0100000_49;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.BadParcelableException;
import android.os.Build;
import android.os.Bundle;
import android.os.Trace;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import androidx.activity.ComponentActivity;
import androidx.activity.contextaware.ContextAware;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultCaller;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.ActivityResultRegistryOwner;
import androidx.activity.result.IntentSenderRequest;
import androidx.activity.result.contract.ActivityResultContract;
import androidx.core.app.ActivityCompat;
import androidx.core.app.OnMultiWindowModeChangedProvider;
import androidx.core.app.OnNewIntentProvider;
import androidx.core.app.OnPictureInPictureModeChangedProvider;
import androidx.core.content.OnConfigurationChangedProvider;
import androidx.core.content.OnTrimMemoryProvider;
import androidx.core.util.Consumer;
import androidx.core.view.MenuHost;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.SavedStateViewModelFactory;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import androidx.lifecycle.ViewTreeViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.savedstate.SavedStateRegistry;
import androidx.savedstate.SavedStateRegistryController;
import androidx.savedstate.SavedStateRegistryOwner;
import androidx.savedstate.ViewTreeSavedStateRegistryOwner;
import com.GlobalProxyLancet;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.LocationStateOptAB;
import com.ss.android.ugc.aweme.lancet.FixActivityJatoErrExp;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.aweme.legoImp.task.permissionkeeperpagercontainer.ScenePageContainer;
import com.ss.android.ugc.aweme.legoImp.task.permissionkeeperpagercontainer.ScenePageContainerNew;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.LocationStateHelper;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public class ComponentActivity extends androidx.core.app.ComponentActivity implements ContextAware, ViewModelStoreOwner, HasDefaultViewModelProviderFactory, SavedStateRegistryOwner, OnBackPressedDispatcherOwner, ActivityResultRegistryOwner, ActivityResultCaller, OnConfigurationChangedProvider, OnTrimMemoryProvider, OnNewIntentProvider, OnMultiWindowModeChangedProvider, OnPictureInPictureModeChangedProvider, MenuHost {
    public final C1E8X mActivityResultRegistry;
    public int mContentLayoutId;
    public final C2280661E8n mContextAwareHelper;
    public ViewModelProvider.Factory mDefaultFactory;
    public final LifecycleRegistry mLifecycleRegistry;
    public final C2280531E8a mMenuHostHelper;
    public final AtomicInteger mNextLocalRequestCode;
    public final OnBackPressedDispatcher mOnBackPressedDispatcher;
    public final CopyOnWriteArrayList<Consumer<Configuration>> mOnConfigurationChangedListeners;
    public final CopyOnWriteArrayList<Consumer<C2280701E8r>> mOnMultiWindowModeChangedListeners;
    public final CopyOnWriteArrayList<Consumer<Intent>> mOnNewIntentListeners;
    public final CopyOnWriteArrayList<Consumer<C2280711E8s>> mOnPictureInPictureModeChangedListeners;
    public final CopyOnWriteArrayList<Consumer<Integer>> mOnTrimMemoryListeners;
    public final SavedStateRegistryController mSavedStateRegistryController;
    public ViewModelStore mViewModelStore;

    public static void androidx_activity_ComponentActivity_427770538_androidx_core_app_ComponentActivity_onRequestPermissionsResult_super(androidx.core.app.ComponentActivity componentActivity, int i, String[] strArr, int[] iArr) {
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
        extraInfo.setHashTokenValue(427770538);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(102611, "androidx/core/app/ComponentActivity", "onRequestPermissionsResult", componentActivity, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    public static ActivityResultLauncher androidx_activity_ComponentActivity_fork_by_transmit_registerForActivityResult(ComponentActivity componentActivity, ActivityResultContract activityResultContract, C1E8X c1e8x, ActivityResultCallback activityResultCallback) {
        if (activityResultCallback != null) {
            CallbackContextCarrier.captureAndSet(activityResultCallback);
        }
        return componentActivity.registerForActivityResult(activityResultContract, c1e8x, activityResultCallback);
    }

    public void androidx_activity_ComponentActivity__onStop$___twin___() {
        super.onStop();
    }

    public void androidx_activity_ComponentActivity_fork_by_sceneContext_onActivityResult(int i, int i2, Intent intent) {
        androidx_activity_ComponentActivity_com_ss_android_ugc_aweme_lancet_OnActivityResultLancet_onActivityResult(this, i, i2, intent);
    }

    @Override // android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        androidx_activity_ComponentActivity_fork_by_sceneContext_onActivityResult(i, i2, intent);
        SceneContextTracker.pop(zPush);
    }

    @Override // android.app.Activity, androidx.core.app.ActivityCompat.OnRequestPermissionsResultCallback
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        androidx_activity_ComponentActivity_com_ss_android_ugc_aweme_lancet_LocationStateLancet_onRequestPermissionsResultForActivity(this, i, strArr, iArr);
    }

    public Object onRetainCustomNonConfigurationInstance() {
        return null;
    }

    @Override // androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        androidx_activity_ComponentActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(this);
    }

    @Override // android.app.Activity
    public void startActivityForResult(Intent intent, int i, Bundle bundle) {
        androidx_activity_ComponentActivity_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_startActivityForResult(this, intent, i, bundle);
    }

    @Override // androidx.activity.result.ActivityResultRegistryOwner
    public final C1E8X getActivityResultRegistry() {
        return this.mActivityResultRegistry;
    }

    @Override // androidx.core.app.ComponentActivity, androidx.lifecycle.LifecycleOwner
    public Lifecycle getLifecycle() {
        return this.mLifecycleRegistry;
    }

    @Override // androidx.activity.OnBackPressedDispatcherOwner
    public final OnBackPressedDispatcher getOnBackPressedDispatcher() {
        return this.mOnBackPressedDispatcher;
    }

    @Override // androidx.core.view.MenuHost
    public void invalidateMenu() {
        invalidateOptionsMenu();
    }

    @Override // androidx.savedstate.SavedStateRegistryOwner
    public final SavedStateRegistry getSavedStateRegistry() {
        return this.mSavedStateRegistryController.getSavedStateRegistry();
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        this.mOnBackPressedDispatcher.onBackPressed();
    }

    public Context peekAvailableContext() {
        return this.mContextAwareHelper.LIZIZ;
    }

    public Object getLastCustomNonConfigurationInstance() {
        C2280651E8m c2280651E8m = (C2280651E8m) getLastNonConfigurationInstance();
        if (c2280651E8m != null) {
            return c2280651E8m.LIZ;
        }
        return null;
    }

    public void ensureViewModelStore() {
        if (this.mViewModelStore == null) {
            C2280651E8m c2280651E8m = (C2280651E8m) getLastNonConfigurationInstance();
            if (c2280651E8m != null) {
                this.mViewModelStore = c2280651E8m.LIZIZ;
            }
            if (this.mViewModelStore == null) {
                this.mViewModelStore = new ViewModelStore();
            }
        }
    }

    public ViewModelStore getViewModelStore() {
        if (getApplication() != null) {
            ensureViewModelStore();
            return this.mViewModelStore;
        }
        throw new IllegalStateException("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
    }

    @Override // android.app.Activity
    public void reportFullyDrawn() {
        try {
            if (C1272500j6r.LIZ()) {
                Trace.beginSection("reportFullyDrawn() for ComponentActivity");
            }
            super.reportFullyDrawn();
        } finally {
            Trace.endSection();
        }
    }

    private void initViewTreeOwners() {
        ViewTreeLifecycleOwner.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()), this);
        ViewTreeViewModelStoreOwner.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()), this);
        ViewTreeSavedStateRegistryOwner.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()), this);
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow());
        Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "<this>");
        viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.setTag(R.id._4tb_res_0x7f0ac7b5, this);
    }

    @Override // androidx.lifecycle.HasDefaultViewModelProviderFactory
    public CreationExtras getDefaultViewModelCreationExtras() {
        C389430F8o c389430F8o = new C389430F8o(0);
        if (getApplication() != null) {
            c389430F8o.LIZIZ(ViewModelProvider.AndroidViewModelFactory.c, getApplication());
        }
        c389430F8o.LIZIZ(C1ATC.LIZ, this);
        c389430F8o.LIZIZ(C1ATC.LIZIZ, this);
        if (getIntent() != null && getIntent().getExtras() != null) {
            c389430F8o.LIZIZ(C1ATC.LIZJ, getIntent().getExtras());
        }
        return c389430F8o;
    }

    public ViewModelProvider.Factory getDefaultViewModelProviderFactory() {
        Bundle extras;
        if (this.mDefaultFactory == null) {
            Application application = getApplication();
            if (getIntent() != null) {
                extras = getIntent().getExtras();
            } else {
                extras = null;
            }
            this.mDefaultFactory = new SavedStateViewModelFactory(application, this, extras);
        }
        return this.mDefaultFactory;
    }

    @Override // android.app.Activity
    public final Object onRetainNonConfigurationInstance() {
        C2280651E8m c2280651E8m;
        Object objOnRetainCustomNonConfigurationInstance = onRetainCustomNonConfigurationInstance();
        ViewModelStore viewModelStore = this.mViewModelStore;
        if (viewModelStore == null && (((c2280651E8m = (C2280651E8m) getLastNonConfigurationInstance()) == null || (viewModelStore = c2280651E8m.LIZIZ) == null) && objOnRetainCustomNonConfigurationInstance == null)) {
            return null;
        }
        C2280651E8m c2280651E8m2 = new C2280651E8m();
        c2280651E8m2.LIZ = objOnRetainCustomNonConfigurationInstance;
        c2280651E8m2.LIZIZ = viewModelStore;
        return c2280651E8m2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Bundle lambda$new$0() {
        Bundle bundle = new Bundle();
        C1E8X c1e8x = this.mActivityResultRegistry;
        c1e8x.getClass();
        bundle.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList<>(((HashMap) c1e8x.LIZJ).values()));
        bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList<>(((HashMap) c1e8x.LIZJ).keySet()));
        bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList<>(c1e8x.LJ));
        bundle.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", (Bundle) c1e8x.LJII.clone());
        bundle.putSerializable("KEY_COMPONENT_ACTIVITY_RANDOM_OBJECT", c1e8x.LIZ);
        return bundle;
    }

    public ComponentActivity() {
        this.mContextAwareHelper = new C2280661E8n();
        this.mMenuHostHelper = new C2280531E8a(new ARunnableS385S0100000_49(this, 0));
        this.mLifecycleRegistry = new LifecycleRegistry(this);
        SavedStateRegistryController savedStateRegistryControllerCreate = SavedStateRegistryController.create(this);
        this.mSavedStateRegistryController = savedStateRegistryControllerCreate;
        this.mOnBackPressedDispatcher = new OnBackPressedDispatcher(new Runnable() { // from class: X.0jll
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    super/*android.app.Activity*/.onBackPressed();
                } catch (IllegalStateException e) {
                    if (!TextUtils.equals(e.getMessage(), "Can not perform this action after onSaveInstanceState")) {
                        throw e;
                    }
                }
            }
        });
        this.mNextLocalRequestCode = new AtomicInteger();
        this.mActivityResultRegistry = new C1E8X() { // from class: X.1E8Y
            @Override // X.C1E8X
            public final void LIZJ(final int i, ActivityResultContract activityResultContract, Object obj) {
                Bundle bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra;
                ComponentActivity componentActivity = this.LJIIIIZZ;
                final C1781740wMD c1781740wMDLIZIZ = activityResultContract.LIZIZ(componentActivity, obj);
                if (c1781740wMDLIZIZ != null) {
                    TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    QmiHandler.setName2(transmitHandler, "ComponentActivity$2_onLaunch");
                    transmitHandler.post(new Runnable() { // from class: X.1E8d
                        public CallbackRunnable _d_p;

                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.lang.Runnable
                        public final void run() {
                            ActivityResultCallback<O> activityResultCallback;
                            C1E8Y c1e8y = this.c;
                            int i2 = i;
                            T t2 = c1781740wMDLIZIZ.LIZ;
                            String str = (String) ((HashMap) c1e8y.LIZIZ).get(Integer.valueOf(i2));
                            if (str != null) {
                                C2280591E8g c2280591E8g = (C2280591E8g) ((HashMap) c1e8y.LJFF).get(str);
                                if (c2280591E8g != null && (activityResultCallback = c2280591E8g.LIZ) != 0) {
                                    if (c1e8y.LJ.remove(str)) {
                                        activityResultCallback.onActivityResult(t2);
                                    }
                                } else {
                                    c1e8y.LJII.remove(str);
                                    ((HashMap) c1e8y.LJI).put(str, t2);
                                }
                            }
                        }
                    });
                    return;
                }
                Intent intentLIZ = activityResultContract.LIZ(componentActivity, obj);
                if (intentLIZ.getExtras() != null && intentLIZ.getExtras().getClassLoader() == null) {
                    intentLIZ.setExtrasClassLoader(componentActivity.getClassLoader());
                }
                if (intentLIZ.hasExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) {
                    bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra = GlobalProxyLancet.com_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra(intentLIZ, "androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
                    intentLIZ.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
                } else {
                    bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra = null;
                }
                if ("androidx.activity.result.contract.action.REQUEST_PERMISSIONS".equals(intentLIZ.getAction())) {
                    String[] stringArrayExtra = intentLIZ.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
                    if (stringArrayExtra == null) {
                        stringArrayExtra = new String[0];
                    }
                    ActivityCompat.requestPermissions(componentActivity, stringArrayExtra, i);
                    return;
                }
                if ("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST".equals(intentLIZ.getAction())) {
                    IntentSenderRequest intentSenderRequest = (IntentSenderRequest) intentLIZ.getParcelableExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST");
                    try {
                        ActivityCompat.startIntentSenderForResult(componentActivity, intentSenderRequest.a, i, intentSenderRequest.b, intentSenderRequest.c, intentSenderRequest.d, 0, bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra);
                        return;
                    } catch (IntentSender.SendIntentException e) {
                        TransmitHandler transmitHandler2 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                        QmiHandler.setName2(transmitHandler2, "ComponentActivity$2_onLaunch");
                        transmitHandler2.post(new Runnable() { // from class: X.1E8h
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                LIZIZ(i, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", e));
                            }
                        });
                        return;
                    }
                }
                ActivityCompat.startActivityForResult(componentActivity, intentLIZ, i, bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra);
            }
        };
        this.mOnConfigurationChangedListeners = new CopyOnWriteArrayList<>();
        this.mOnTrimMemoryListeners = new CopyOnWriteArrayList<>();
        this.mOnNewIntentListeners = new CopyOnWriteArrayList<>();
        this.mOnMultiWindowModeChangedListeners = new CopyOnWriteArrayList<>();
        this.mOnPictureInPictureModeChangedListeners = new CopyOnWriteArrayList<>();
        if (getLifecycle() != null) {
            int i = Build.VERSION.SDK_INT;
            getLifecycle().addObserver(new LifecycleEventObserver() { // from class: X.1Dwd
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    Window window;
                    View viewPeekDecorView;
                    if (event == Lifecycle.Event.ON_STOP && (window = this.a.getWindow()) != null && (viewPeekDecorView = window.peekDecorView()) != null) {
                        viewPeekDecorView.cancelPendingInputEvents();
                    }
                }
            });
            getLifecycle().addObserver(new LifecycleEventObserver() { // from class: X.1Dwe
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_DESTROY) {
                        this.a.mContextAwareHelper.LIZIZ = null;
                        if (!this.a.isChangingConfigurations()) {
                            this.a.getViewModelStore().clear();
                        }
                    }
                }
            });
            getLifecycle().addObserver(new LifecycleEventObserver() { // from class: X.0llv
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    this.a.ensureViewModelStore();
                    this.a.getLifecycle().removeObserver(this);
                }
            });
            savedStateRegistryControllerCreate.LIZ();
            C1ATC.LIZIZ(this);
            if (i <= 23) {
                getLifecycle().addObserver(new LifecycleEventObserver(this) { // from class: X.0nzO
                    public static int b;
                    public static Field c;
                    public static Field d;
                    public static Field e;
                    public final Activity a;

                    {
                        this.a = this;
                    }

                    @Override // androidx.lifecycle.LifecycleEventObserver
                    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
                        if (event != Lifecycle.Event.ON_DESTROY) {
                            return;
                        }
                        if (b == 0) {
                            try {
                                b = 2;
                                Field declaredField = InputMethodManager.class.getDeclaredField("mServedView");
                                d = declaredField;
                                declaredField.setAccessible(true);
                                Field declaredField2 = InputMethodManager.class.getDeclaredField("mNextServedView");
                                e = declaredField2;
                                declaredField2.setAccessible(true);
                                Field declaredField3 = InputMethodManager.class.getDeclaredField("mH");
                                c = declaredField3;
                                declaredField3.setAccessible(true);
                                b = 1;
                            } catch (NoSuchFieldException unused) {
                            }
                        }
                        if (b == 1) {
                            InputMethodManager inputMethodManager = (InputMethodManager) this.a.getSystemService("input_method");
                            try {
                                Object obj = c.get(inputMethodManager);
                                if (obj == null) {
                                    return;
                                }
                                synchronized (obj) {
                                    try {
                                        try {
                                            View view = (View) d.get(inputMethodManager);
                                            if (view == null) {
                                                return;
                                            }
                                            if (view.isAttachedToWindow()) {
                                                return;
                                            }
                                            try {
                                                e.set(inputMethodManager, null);
                                                inputMethodManager.isActive();
                                            } catch (IllegalAccessException unused2) {
                                            }
                                        } catch (IllegalAccessException unused3) {
                                        }
                                    } catch (ClassCastException unused4) {
                                    }
                                }
                            } catch (IllegalAccessException unused5) {
                            }
                        }
                    }
                });
            }
            getSavedStateRegistry().LIZIZ("android:support:activity-result", new InterfaceC1303250juS() { // from class: X.1E8o
                @Override // X.InterfaceC1303250juS
                public final Bundle saveState() {
                    return this.a.lambda$new$0();
                }
            });
            addOnContextAvailableListener(new InterfaceC2280721E8t() { // from class: X.1E8q
                @Override // X.InterfaceC2280721E8t
                public final void LIZ(Context context) {
                    this.LIZ.lambda$new$1(context);
                }
            });
            return;
        }
        throw new IllegalStateException("getLifecycle() returned null in ComponentActivity's constructor. Please make sure you are lazily constructing your Lifecycle in the first call to getLifecycle() rather than relying on field initialization.");
    }

    public ComponentActivity(int i) {
        this();
        this.mContentLayoutId = i;
    }

    @Override // androidx.core.content.OnConfigurationChangedProvider
    public final void addOnConfigurationChangedListener(Consumer<Configuration> consumer) {
        this.mOnConfigurationChangedListeners.add(consumer);
    }

    @Override // androidx.core.app.OnMultiWindowModeChangedProvider
    public final void addOnMultiWindowModeChangedListener(Consumer<C2280701E8r> consumer) {
        this.mOnMultiWindowModeChangedListeners.add(consumer);
    }

    @Override // androidx.core.app.OnNewIntentProvider
    public final void addOnNewIntentListener(Consumer<Intent> consumer) {
        this.mOnNewIntentListeners.add(consumer);
    }

    @Override // androidx.core.app.OnPictureInPictureModeChangedProvider
    public final void addOnPictureInPictureModeChangedListener(Consumer<C2280711E8s> consumer) {
        this.mOnPictureInPictureModeChangedListeners.add(consumer);
    }

    @Override // androidx.core.content.OnTrimMemoryProvider
    public final void addOnTrimMemoryListener(Consumer<Integer> consumer) {
        this.mOnTrimMemoryListeners.add(consumer);
    }

    @Override // androidx.core.view.MenuHost
    public void removeMenuProvider(InterfaceC2280681E8p interfaceC2280681E8p) {
        this.mMenuHostHelper.LIZ(interfaceC2280681E8p);
    }

    @Override // androidx.core.content.OnConfigurationChangedProvider
    public final void removeOnConfigurationChangedListener(Consumer<Configuration> consumer) {
        this.mOnConfigurationChangedListeners.remove(consumer);
    }

    @Override // androidx.core.app.OnMultiWindowModeChangedProvider
    public final void removeOnMultiWindowModeChangedListener(Consumer<C2280701E8r> consumer) {
        this.mOnMultiWindowModeChangedListeners.remove(consumer);
    }

    @Override // androidx.core.app.OnNewIntentProvider
    public final void removeOnNewIntentListener(Consumer<Intent> consumer) {
        this.mOnNewIntentListeners.remove(consumer);
    }

    @Override // androidx.core.app.OnPictureInPictureModeChangedProvider
    public final void removeOnPictureInPictureModeChangedListener(Consumer<C2280711E8s> consumer) {
        this.mOnPictureInPictureModeChangedListeners.remove(consumer);
    }

    @Override // androidx.core.content.OnTrimMemoryProvider
    public final void removeOnTrimMemoryListener(Consumer<Integer> consumer) {
        this.mOnTrimMemoryListeners.remove(consumer);
    }

    @Override // androidx.core.view.MenuHost
    public void addMenuProvider(InterfaceC2280681E8p interfaceC2280681E8p) {
        C2280531E8a c2280531E8a = this.mMenuHostHelper;
        c2280531E8a.LIZIZ.add(interfaceC2280681E8p);
        c2280531E8a.LIZ.run();
    }

    @Override // androidx.activity.contextaware.ContextAware
    public final void removeOnContextAvailableListener(InterfaceC2280721E8t interfaceC2280721E8t) {
        ((CopyOnWriteArraySet) this.mContextAwareHelper.LIZ).remove(interfaceC2280721E8t);
    }

    @Override // android.app.Activity
    public void setContentView(View view) {
        initViewTreeOwners();
        INVOKESPECIAL_androidx_activity_ComponentActivity_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, view);
    }

    public static void androidx_activity_ComponentActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(ComponentActivity componentActivity) {
        componentActivity.androidx_activity_ComponentActivity__onStop$___twin___();
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(componentActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable unused) {
        }
    }

    @Override // androidx.activity.contextaware.ContextAware
    public final void addOnContextAvailableListener(InterfaceC2280721E8t interfaceC2280721E8t) {
        C2280661E8n c2280661E8n = this.mContextAwareHelper;
        if (c2280661E8n.LIZIZ != null) {
            interfaceC2280721E8t.LIZ(c2280661E8n.LIZIZ);
        }
        ((CopyOnWriteArraySet) c2280661E8n.LIZ).add(interfaceC2280721E8t);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        INVOKESPECIAL_androidx_activity_ComponentActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onConfigurationChanged(this, configuration);
        Iterator<Consumer<Configuration>> it = this.mOnConfigurationChangedListeners.iterator();
        while (it.hasNext()) {
            it.next().accept(configuration);
        }
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        super.onCreateOptionsMenu(menu);
        C2280531E8a c2280531E8a = this.mMenuHostHelper;
        getMenuInflater();
        Iterator<InterfaceC2280681E8p> it = c2280531E8a.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZIZ();
        }
        return true;
    }

    @Override // android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        Iterator<Consumer<Intent>> it = this.mOnNewIntentListeners.iterator();
        while (it.hasNext()) {
            it.next().accept(intent);
        }
    }

    @Override // android.app.Activity
    public boolean onPrepareOptionsMenu(Menu menu) {
        super.onPrepareOptionsMenu(menu);
        Iterator<InterfaceC2280681E8p> it = this.mMenuHostHelper.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZ();
        }
        return true;
    }

    @Override // androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        Lifecycle lifecycle = getLifecycle();
        if (lifecycle instanceof LifecycleRegistry) {
            ((LifecycleRegistry) lifecycle).setCurrentState(Lifecycle.State.CREATED);
        }
        super.onSaveInstanceState(bundle);
        this.mSavedStateRegistryController.performSave(bundle);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks2
    public void onTrimMemory(int i) {
        super.onTrimMemory(i);
        Iterator<Consumer<Integer>> it = this.mOnTrimMemoryListeners.iterator();
        while (it.hasNext()) {
            it.next().accept(Integer.valueOf(i));
        }
    }

    @Override // android.app.Activity
    public void setContentView(int i) {
        initViewTreeOwners();
        INVOKESPECIAL_androidx_activity_ComponentActivity_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$new$1(Context context) {
        Bundle bundleConsumeRestoredStateForKey = getSavedStateRegistry().consumeRestoredStateForKey("android:support:activity-result");
        if (bundleConsumeRestoredStateForKey != null) {
            C1E8X c1e8x = this.mActivityResultRegistry;
            c1e8x.getClass();
            try {
                c1e8x.LIZ(bundleConsumeRestoredStateForKey);
            } catch (BadParcelableException e) {
                if (e.getMessage().contains("ClassNotFoundException when unmarshalling")) {
                    Bundle bundle = bundleConsumeRestoredStateForKey.getBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT");
                    if (bundle != null) {
                        bundle.setClassLoader(bundleConsumeRestoredStateForKey.getClassLoader());
                    }
                    c1e8x.LIZ(bundleConsumeRestoredStateForKey);
                    return;
                }
                throw e;
            }
        }
    }

    @Override // androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        this.mSavedStateRegistryController.performRestore(bundle);
        C2280661E8n c2280661E8n = this.mContextAwareHelper;
        c2280661E8n.LIZIZ = this;
        Iterator it = ((CopyOnWriteArraySet) c2280661E8n.LIZ).iterator();
        while (it.hasNext()) {
            ((InterfaceC2280721E8t) it.next()).LIZ(this);
        }
        super.onCreate(bundle);
        C2273171DrU.LIZIZ(this);
        int i = this.mContentLayoutId;
        if (i != 0) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, i);
        }
    }

    @Override // android.app.Activity
    public void onMultiWindowModeChanged(boolean z) {
        Iterator<Consumer<C2280701E8r>> it = this.mOnMultiWindowModeChangedListeners.iterator();
        while (it.hasNext()) {
            it.next().accept(new C2280701E8r());
        }
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (super.onOptionsItemSelected(menuItem)) {
            return true;
        }
        Iterator<InterfaceC2280681E8p> it = this.mMenuHostHelper.LIZIZ.iterator();
        while (it.hasNext()) {
            if (it.next().LIZJ()) {
                return true;
            }
        }
        return false;
    }

    @Override // android.app.Activity
    public void onPictureInPictureModeChanged(boolean z) {
        Iterator<Consumer<C2280711E8s>> it = this.mOnPictureInPictureModeChangedListeners.iterator();
        while (it.hasNext()) {
            it.next().accept(new C2280711E8s());
        }
    }

    @Override // android.app.Activity
    public void startActivityForResult(Intent intent, int i) {
        INVOKESPECIAL_androidx_activity_ComponentActivity_com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(this, intent, i);
    }

    @Override // android.app.Activity
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        initViewTreeOwners();
        super.addContentView(view, layoutParams);
    }

    @Override // androidx.activity.result.ActivityResultCaller
    public final <I, O> ActivityResultLauncher<I> registerForActivityResult(ActivityResultContract<I, O> activityResultContract, ActivityResultCallback<O> activityResultCallback) {
        return androidx_activity_ComponentActivity_fork_by_transmit_registerForActivityResult(this, activityResultContract, this.mActivityResultRegistry, activityResultCallback);
    }

    @Override // android.app.Activity
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        initViewTreeOwners();
        INVOKESPECIAL_androidx_activity_ComponentActivity_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, view, layoutParams);
    }

    public static void INVOKESPECIAL_androidx_activity_ComponentActivity_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(androidx.core.app.ComponentActivity componentActivity, int i) {
        super.setContentView(i);
        C1254810ieK.LIZ(componentActivity, componentActivity.getWindow().getDecorView());
    }

    public static void INVOKESPECIAL_androidx_activity_ComponentActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onConfigurationChanged(androidx.core.app.ComponentActivity componentActivity, Configuration configuration) {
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

    @Override // android.app.Activity
    public void onMultiWindowModeChanged(boolean z, Configuration configuration) {
        Iterator<Consumer<C2280701E8r>> it = this.mOnMultiWindowModeChangedListeners.iterator();
        while (it.hasNext()) {
            it.next().accept(new C2280701E8r(0));
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i, Menu menu) {
        Iterator<InterfaceC2280681E8p> it = this.mMenuHostHelper.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZLLL();
        }
        super.onPanelClosed(i, menu);
    }

    @Override // android.app.Activity
    public void onPictureInPictureModeChanged(boolean z, Configuration configuration) {
        Iterator<Consumer<C2280711E8s>> it = this.mOnPictureInPictureModeChangedListeners.iterator();
        while (it.hasNext()) {
            it.next().accept(new C2280711E8s(0));
        }
    }

    public static void INVOKESPECIAL_androidx_activity_ComponentActivity_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(androidx.core.app.ComponentActivity componentActivity, View view) {
        super.setContentView(view);
        C1254810ieK.LIZ(componentActivity, componentActivity.getWindow().getDecorView());
    }

    @Override // androidx.core.view.MenuHost
    public void addMenuProvider(final InterfaceC2280681E8p interfaceC2280681E8p, LifecycleOwner lifecycleOwner) {
        final C2280531E8a c2280531E8a = this.mMenuHostHelper;
        c2280531E8a.LIZIZ.add(interfaceC2280681E8p);
        c2280531E8a.LIZ.run();
        Lifecycle lifecycle = lifecycleOwner.getLifecycle();
        C2280621E8j c2280621E8j = (C2280621E8j) ((HashMap) c2280531E8a.LIZJ).remove(interfaceC2280681E8p);
        if (c2280621E8j != null) {
            c2280621E8j.LIZ.removeObserver(c2280621E8j.LIZIZ);
            c2280621E8j.LIZIZ = null;
        }
        LifecycleEventObserver lifecycleEventObserver = new LifecycleEventObserver() { // from class: X.1E8k
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                C2280531E8a c2280531E8a2 = c2280531E8a;
                InterfaceC2280681E8p interfaceC2280681E8p2 = interfaceC2280681E8p;
                c2280531E8a2.getClass();
                if (event == Lifecycle.Event.ON_DESTROY) {
                    c2280531E8a2.LIZ(interfaceC2280681E8p2);
                }
            }
        };
        ((HashMap) c2280531E8a.LIZJ).put(interfaceC2280681E8p, new C2280621E8j(lifecycle, lifecycleEventObserver));
    }

    public void androidx_activity_ComponentActivity__startActivityForResult$___twin___(Intent intent, int i, Bundle bundle) {
        super.startActivityForResult(intent, i, bundle);
    }

    public static void INVOKESPECIAL_androidx_activity_ComponentActivity_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(androidx.core.app.ComponentActivity componentActivity, View view, ViewGroup.LayoutParams layoutParams) {
        super.setContentView(view, layoutParams);
        C1254810ieK.LIZ(componentActivity, componentActivity.getWindow().getDecorView());
    }

    public void androidx_activity_ComponentActivity__onActivityResult$___twin___(int i, int i2, Intent intent) {
        if (!this.mActivityResultRegistry.LIZIZ(i, i2, intent)) {
            super.onActivityResult(i, i2, intent);
        }
    }

    public void androidx_activity_ComponentActivity__onRequestPermissionsResult$___twin___(int i, String[] strArr, int[] iArr) {
        if (!this.mActivityResultRegistry.LIZIZ(i, -1, new Intent().putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr).putExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS", iArr))) {
            androidx_activity_ComponentActivity_427770538_androidx_core_app_ComponentActivity_onRequestPermissionsResult_super(this, i, strArr, iArr);
        }
    }

    @Override // androidx.activity.result.ActivityResultCaller
    public final <I, O> ActivityResultLauncher<I> registerForActivityResult(ActivityResultContract<I, O> activityResultContract, C1E8X c1e8x, ActivityResultCallback<O> activityResultCallback) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("activity_rq#");
        sb.append(this.mNextLocalRequestCode.getAndIncrement());
        return c1e8x.LIZLLL(StringBuilderCache.release(sb), this, activityResultContract, activityResultCallback);
    }

    public static void INVOKESPECIAL_androidx_activity_ComponentActivity_com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(androidx.core.app.ComponentActivity componentActivity, Intent intent, int i) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            super.startActivityForResult(intent, i);
            return;
        }
        if (C0J1W.LIZ) {
            ScenePageContainerNew.tryActiveSceneDialogSupplementAbility(intent, componentActivity);
        } else {
            ScenePageContainer.tryActiveSceneDialogSupplementAbility(intent, componentActivity);
        }
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.LIZLLL(componentActivity, intent);
        }
        super.startActivityForResult(intent, i);
    }

    @Override // androidx.core.view.MenuHost
    public void addMenuProvider(final InterfaceC2280681E8p interfaceC2280681E8p, LifecycleOwner lifecycleOwner, final Lifecycle.State state) {
        final C2280531E8a c2280531E8a = this.mMenuHostHelper;
        c2280531E8a.getClass();
        Lifecycle lifecycle = lifecycleOwner.getLifecycle();
        C2280621E8j c2280621E8j = (C2280621E8j) ((HashMap) c2280531E8a.LIZJ).remove(interfaceC2280681E8p);
        if (c2280621E8j != null) {
            c2280621E8j.LIZ.removeObserver(c2280621E8j.LIZIZ);
            c2280621E8j.LIZIZ = null;
        }
        LifecycleEventObserver lifecycleEventObserver = new LifecycleEventObserver() { // from class: X.1E8e
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                C2280531E8a c2280531E8a2 = c2280531E8a;
                Lifecycle.State state2 = state;
                InterfaceC2280681E8p interfaceC2280681E8p2 = interfaceC2280681E8p;
                c2280531E8a2.getClass();
                if (event == Lifecycle.Event.upTo(state2)) {
                    c2280531E8a2.LIZIZ.add(interfaceC2280681E8p2);
                    c2280531E8a2.LIZ.run();
                } else if (event == Lifecycle.Event.ON_DESTROY) {
                    c2280531E8a2.LIZ(interfaceC2280681E8p2);
                } else {
                    if (event != Lifecycle.Event.downFrom(state2)) {
                        return;
                    }
                    c2280531E8a2.LIZIZ.remove(interfaceC2280681E8p2);
                    c2280531E8a2.LIZ.run();
                }
            }
        };
        ((HashMap) c2280531E8a.LIZJ).put(interfaceC2280681E8p, new C2280621E8j(lifecycle, lifecycleEventObserver));
    }

    public static void androidx_activity_ComponentActivity_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_startActivityForResult(ComponentActivity componentActivity, Intent intent, int i, Bundle bundle) {
        JatoBoostLancet.monitorFps();
        if (FixActivityJatoErrExp.isEnable()) {
            PlayerJatoHelper.onStartActivity();
        }
        componentActivity.androidx_activity_ComponentActivity__startActivityForResult$___twin___(intent, i, bundle);
    }

    public static void androidx_activity_ComponentActivity_com_ss_android_ugc_aweme_lancet_LocationStateLancet_onRequestPermissionsResultForActivity(ComponentActivity componentActivity, int i, String[] strArr, int[] iArr) {
        if (LocationStateOptAB.isCacheEnable()) {
            LocationStateHelper.dispatchStateChanged("permission-activity");
        }
        componentActivity.androidx_activity_ComponentActivity__onRequestPermissionsResult$___twin___(i, strArr, iArr);
    }

    public static void androidx_activity_ComponentActivity_com_ss_android_ugc_aweme_lancet_OnActivityResultLancet_onActivityResult(ComponentActivity componentActivity, int i, int i2, Intent intent) {
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult(componentActivity.getClass().getSimpleName());
        }
        componentActivity.androidx_activity_ComponentActivity__onActivityResult$___twin___(i, i2, intent);
    }

    @Override // android.app.Activity
    public void startIntentSenderForResult(IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4) throws IntentSender.SendIntentException {
        super.startIntentSenderForResult(intentSender, i, intent, i2, i3, i4);
    }

    @Override // android.app.Activity
    public void startIntentSenderForResult(IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4, Bundle bundle) throws IntentSender.SendIntentException {
        super.startIntentSenderForResult(intentSender, i, intent, i2, i3, i4, bundle);
    }
}
