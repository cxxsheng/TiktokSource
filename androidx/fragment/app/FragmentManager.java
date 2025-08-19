package androidx.fragment.app;

import X.AbstractC2258381DKv;
import X.C0WOW;
import X.C1781740wMD;
import X.C1E8O;
import X.C1E8V;
import X.C1E8X;
import X.C1E92;
import X.C1E93;
import X.C1E98;
import X.C1E9B;
import X.C1E9E;
import X.C1E9J;
import X.C1E9P;
import X.C1EA5;
import X.C1EA6;
import X.C21758219yr;
import X.C2272561DqV;
import X.C2272571DqW;
import X.C2280641E8l;
import X.C2280751E8w;
import X.C2280761E8x;
import X.C2280781E8z;
import X.C2280891E9k;
import X.C567980M9h;
import X.InterfaceC19525711Kq;
import X.InterfaceC2280901E9l;
import X.InterfaceC790590Ut4;
import X.LayoutInflaterFactory2C2280771E8y;
import Y.ARunnableS157S0200000_20;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.activity.ComponentActivity;
import androidx.activity.OnBackPressedCallback;
import androidx.activity.OnBackPressedDispatcher;
import androidx.activity.OnBackPressedDispatcherOwner;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.ActivityResultRegistryOwner;
import androidx.activity.result.IntentSenderRequest;
import androidx.activity.result.contract.ActivityResultContract;
import androidx.activity.result.contract.ActivityResultContracts$StartActivityForResult;
import androidx.collection.RenamedArraySet;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.SpecialEffectsController;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.heytap.mcssdk.constant.MessageConstant;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.xiaomi.mipush.sdk.Constants;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes46.dex */
public abstract class FragmentManager {
    public static boolean DEBUG = false;
    public static boolean USE_STATE_MANAGER = true;
    public ArrayList<C2280761E8x> mBackStack;
    public ArrayList<OnBackStackChangedListener> mBackStackChangeListeners;
    public AbstractC2258381DKv mContainer;
    public ArrayList<Fragment> mCreatedMenus;
    public boolean mDestroyed;
    public boolean mExecutingActions;
    public boolean mHavePendingDeferredStart;
    public C1E92<?> mHost;
    public boolean mNeedMenuInvalidate;
    public C1E8V mNonConfig;
    public OnBackPressedDispatcher mOnBackPressedDispatcher;
    public Fragment mParent;
    public ArrayList<C1E98> mPostponedTransactions;
    public Fragment mPrimaryNav;
    public ActivityResultLauncher<String[]> mRequestPermissions;
    public ActivityResultLauncher<Intent> mStartActivityForResult;
    public ActivityResultLauncher<IntentSenderRequest> mStartIntentSenderForResult;
    public boolean mStateSaved;
    public boolean mStopped;
    public ArrayList<Fragment> mTmpAddedFragments;
    public ArrayList<Boolean> mTmpIsPop;
    public ArrayList<C2280761E8x> mTmpRecords;
    public final ArrayList<InterfaceC2280901E9l> mPendingActions = new ArrayList<>();
    public final C2280781E8z mFragmentStore = new C2280781E8z();
    public final LayoutInflaterFactory2C2280771E8y mLayoutInflaterFactory = new LayoutInflaterFactory2C2280771E8y(this);
    public final OnBackPressedCallback mOnBackPressedCallback = new OnBackPressedCallback() { // from class: X.0lR7
        @Override // androidx.activity.OnBackPressedCallback
        public final void handleOnBackPressed() {
            this.LIZ.handleOnBackPressed();
            try {
                C0XNK.LJII.LJIILIIL("onBackPressed", false, null);
            } catch (Exception unused) {
            }
        }

        {
            super(false);
        }
    };
    public final AtomicInteger mBackStackIndex = new AtomicInteger();
    public final Map<String, Bundle> mResults = Collections.synchronizedMap(new HashMap());
    public final Map<String, C1E9J> mResultListeners = Collections.synchronizedMap(new HashMap());
    public Map<Fragment, HashSet<C567980M9h>> mExitAnimationCancellationSignals = Collections.synchronizedMap(new HashMap());
    public final C1EA6 mFragmentTransitionCallback = new C1EA5(this);
    public final C2272561DqV mLifecycleCallbacksDispatcher = new C2272561DqV(this);
    public final CopyOnWriteArrayList<InterfaceC790590Ut4> mOnAttachListeners = new CopyOnWriteArrayList<>();
    public int mCurState = -1;
    public FragmentFactory mFragmentFactory = null;
    public FragmentFactory mHostFragmentFactory = new FragmentFactory() { // from class: X.1DqX
        @Override // androidx.fragment.app.FragmentFactory
        public final Fragment instantiate(ClassLoader classLoader, String str) {
            C1E92<?> host = this.LIZIZ.getHost();
            Context context = this.LIZIZ.getHost().b;
            host.getClass();
            return Fragment.instantiate(context, str, null);
        }
    };
    public InterfaceC19525711Kq mSpecialEffectsControllerFactory = null;
    public InterfaceC19525711Kq mDefaultSpecialEffectsControllerFactory = new InterfaceC19525711Kq() { // from class: X.1E9q
        @Override // X.InterfaceC19525711Kq
        public final SpecialEffectsController LIZ(ViewGroup viewGroup) {
            return new C1E9Q(viewGroup);
        }
    };
    public ArrayDeque<LaunchedFragmentInfo> mLaunchedFragments = new ArrayDeque<>();
    public Runnable mExecCommit = new Runnable() { // from class: X.1E9y
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            this.a.execPendingActions(true);
        }
    };

    /* loaded from: classes13.dex */
    public interface BackStackEntry {
        int getId();

        String getName();
    }

    public static abstract class FragmentLifecycleCallbacks {
        public void onFragmentActivityCreated(FragmentManager fragmentManager, Fragment fragment, Bundle bundle) {
        }

        public void onFragmentAttached(FragmentManager fragmentManager, Fragment fragment, Context context) {
        }

        public void onFragmentCreated(FragmentManager fragmentManager, Fragment fragment, Bundle bundle) {
        }

        public void onFragmentDestroyed(FragmentManager fragmentManager, Fragment fragment) {
        }

        public void onFragmentDetached(FragmentManager fragmentManager, Fragment fragment) {
        }

        public void onFragmentPaused(FragmentManager fragmentManager, Fragment fragment) {
        }

        public void onFragmentPreAttached(FragmentManager fragmentManager, Fragment fragment, Context context) {
        }

        public void onFragmentPreCreated(FragmentManager fragmentManager, Fragment fragment, Bundle bundle) {
        }

        public void onFragmentResumed(FragmentManager fragmentManager, Fragment fragment) {
        }

        public void onFragmentSaveInstanceState(FragmentManager fragmentManager, Fragment fragment, Bundle bundle) {
        }

        public void onFragmentStarted(FragmentManager fragmentManager, Fragment fragment) {
        }

        public void onFragmentStopped(FragmentManager fragmentManager, Fragment fragment) {
        }

        public void onFragmentViewCreated(FragmentManager fragmentManager, Fragment fragment, View view, Bundle bundle) {
        }

        public void onFragmentViewDestroyed(FragmentManager fragmentManager, Fragment fragment) {
        }
    }

    /* loaded from: classes31.dex */
    public interface OnBackStackChangedListener {
        void onBackStackChanged();
    }

    public static void androidx_fragment_app_Fragment_fork_by_sceneContext_performConfigurationChanged(Fragment fragment, Configuration configuration) {
        boolean zPush = SceneContextTracker.push(fragment, "performConfigurationChanged", "fragment");
        fragment.performConfigurationChanged(configuration);
        SceneContextTracker.pop(zPush);
    }

    public static boolean androidx_fragment_app_Fragment_fork_by_sceneContext_performContextItemSelected(Fragment fragment, MenuItem menuItem) {
        boolean zPush = SceneContextTracker.push(fragment, "performContextItemSelected", "fragment");
        boolean zPerformContextItemSelected = fragment.performContextItemSelected(menuItem);
        SceneContextTracker.pop(zPush);
        return zPerformContextItemSelected;
    }

    public static boolean androidx_fragment_app_Fragment_fork_by_sceneContext_performCreateOptionsMenu(Fragment fragment, Menu menu, MenuInflater menuInflater) {
        boolean zPush = SceneContextTracker.push(fragment, "performCreateOptionsMenu", "fragment");
        boolean zPerformCreateOptionsMenu = fragment.performCreateOptionsMenu(menu, menuInflater);
        SceneContextTracker.pop(zPush);
        return zPerformCreateOptionsMenu;
    }

    public static void androidx_fragment_app_Fragment_fork_by_sceneContext_performDestroyView(Fragment fragment) {
        boolean zPush = SceneContextTracker.push(fragment, "performDestroyView", "fragment");
        fragment.performDestroyView();
        SceneContextTracker.pop(zPush);
    }

    public static void androidx_fragment_app_Fragment_fork_by_sceneContext_performMultiWindowModeChanged(Fragment fragment, boolean z) {
        boolean zPush = SceneContextTracker.push(fragment, "performMultiWindowModeChanged", "fragment");
        fragment.performMultiWindowModeChanged(z);
        SceneContextTracker.pop(zPush);
    }

    public static boolean androidx_fragment_app_Fragment_fork_by_sceneContext_performOptionsItemSelected(Fragment fragment, MenuItem menuItem) {
        boolean zPush = SceneContextTracker.push(fragment, "performOptionsItemSelected", "fragment");
        boolean zPerformOptionsItemSelected = fragment.performOptionsItemSelected(menuItem);
        SceneContextTracker.pop(zPush);
        return zPerformOptionsItemSelected;
    }

    public static void androidx_fragment_app_Fragment_fork_by_sceneContext_performOptionsMenuClosed(Fragment fragment, Menu menu) {
        boolean zPush = SceneContextTracker.push(fragment, "performOptionsMenuClosed", "fragment");
        fragment.performOptionsMenuClosed(menu);
        SceneContextTracker.pop(zPush);
    }

    public static void androidx_fragment_app_Fragment_fork_by_sceneContext_performPictureInPictureModeChanged(Fragment fragment, boolean z) {
        boolean zPush = SceneContextTracker.push(fragment, "performPictureInPictureModeChanged", "fragment");
        fragment.performPictureInPictureModeChanged(z);
        SceneContextTracker.pop(zPush);
    }

    public static boolean androidx_fragment_app_Fragment_fork_by_sceneContext_performPrepareOptionsMenu(Fragment fragment, Menu menu) {
        boolean zPush = SceneContextTracker.push(fragment, "performPrepareOptionsMenu", "fragment");
        boolean zPerformPrepareOptionsMenu = fragment.performPrepareOptionsMenu(menu);
        SceneContextTracker.pop(zPush);
        return zPerformPrepareOptionsMenu;
    }

    public static void androidx_fragment_app_Fragment_fork_by_sceneContext_performPrimaryNavigationFragmentChanged(Fragment fragment) {
        boolean zPush = SceneContextTracker.push(fragment, "performPrimaryNavigationFragmentChanged", "fragment");
        fragment.performPrimaryNavigationFragmentChanged();
        SceneContextTracker.pop(zPush);
    }

    public static int reverseTransit(int i) {
        if (i == 4097) {
            return 8194;
        }
        if (i == 4099) {
            return MessageConstant.MessageType.MESSAGE_P2P;
        }
        if (i != 8194) {
            return 0;
        }
        return MessageConstant.MessageType.MESSAGE_NOTIFICATION;
    }

    public boolean execPendingActions(boolean z) {
        return androidx_fragment_app_FragmentManager_com_bytedance_scalpel_scenemanager_lancet_common_FragmentManagerLancet_execPendingActions(this, z);
    }

    public void moveToState(Fragment fragment, int i) throws Exception {
        androidx_fragment_app_FragmentManager_com_ss_android_ugc_aweme_lancet_TryFixFragmentManagerCrashLancet_moveToState(this, fragment, i);
    }

    public AbstractC2258381DKv getContainer() {
        return this.mContainer;
    }

    public C2280781E8z getFragmentStore() {
        return this.mFragmentStore;
    }

    public C1E92<?> getHost() {
        return this.mHost;
    }

    public LayoutInflater.Factory2 getLayoutInflaterFactory() {
        return this.mLayoutInflaterFactory;
    }

    public C2272561DqV getLifecycleCallbacksDispatcher() {
        return this.mLifecycleCallbacksDispatcher;
    }

    public Fragment getParent() {
        return this.mParent;
    }

    public Fragment getPrimaryNavigationFragment() {
        return this.mPrimaryNav;
    }

    public boolean isDestroyed() {
        return this.mDestroyed;
    }

    public int allocBackStackIndex() {
        return this.mBackStackIndex.getAndIncrement();
    }

    public FragmentTransaction beginTransaction() {
        return new C2280761E8x(this);
    }

    public void dispatchDestroyView() {
        dispatchStateChange(1);
    }

    public void dispatchPause() {
        dispatchStateChange(5);
    }

    public void dispatchViewCreated() {
        dispatchStateChange(2);
    }

    public List<Fragment> getActiveFragments() {
        return this.mFragmentStore.LJ();
    }

    public List<Fragment> getFragments() {
        return this.mFragmentStore.LJFF();
    }

    public FragmentTransaction openTransaction() {
        return beginTransaction();
    }

    public boolean popBackStackImmediate() {
        return popBackStackImmediate(null, -1, 0);
    }

    private void checkStateLoss() {
        if (!isStateSaved()) {
        } else {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
    }

    private void cleanupExec() {
        this.mExecutingActions = false;
        this.mTmpIsPop.clear();
        this.mTmpRecords.clear();
    }

    private void doPendingDeferredStart() {
        if (this.mHavePendingDeferredStart) {
            this.mHavePendingDeferredStart = false;
            startPendingDeferredFragments();
        }
    }

    public void dispatchActivityCreated() {
        this.mStateSaved = false;
        this.mStopped = false;
        this.mNonConfig.g = false;
        dispatchStateChange(4);
    }

    public void dispatchAttach() {
        this.mStateSaved = false;
        this.mStopped = false;
        this.mNonConfig.g = false;
        dispatchStateChange(0);
    }

    public void dispatchCreate() {
        this.mStateSaved = false;
        this.mStopped = false;
        this.mNonConfig.g = false;
        dispatchStateChange(1);
    }

    public void dispatchPrimaryNavigationFragmentChanged() {
        updateOnBackPressedCallbackEnabled();
        dispatchParentPrimaryNavigationFragmentChanged(this.mPrimaryNav);
    }

    public void dispatchResume() {
        this.mStateSaved = false;
        this.mStopped = false;
        this.mNonConfig.g = false;
        dispatchStateChange(7);
    }

    public void dispatchStart() {
        this.mStateSaved = false;
        this.mStopped = false;
        this.mNonConfig.g = false;
        dispatchStateChange(5);
    }

    public void dispatchStop() {
        this.mStopped = true;
        this.mNonConfig.g = true;
        dispatchStateChange(4);
    }

    public boolean executePendingTransactions() {
        boolean zExecPendingActions = execPendingActions(true);
        forcePostponedTransactions();
        return zExecPendingActions;
    }

    public int getActiveFragmentCount() {
        return this.mFragmentStore.LIZIZ.size();
    }

    public int getBackStackEntryCount() {
        ArrayList<C2280761E8x> arrayList = this.mBackStack;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    public boolean isStateSaved() {
        if (!this.mStateSaved && !this.mStopped) {
            return false;
        }
        return true;
    }

    public void popBackStack() {
        enqueueAction(new C1E9E(this, null, -1, 0), false);
    }

    private void reportBackStackChanged() {
        if (this.mBackStackChangeListeners != null) {
            for (int i = 0; i < this.mBackStackChangeListeners.size(); i++) {
                this.mBackStackChangeListeners.get(i).onBackStackChanged();
            }
        }
    }

    private void startPendingDeferredFragments() {
        Iterator it = ((ArrayList) this.mFragmentStore.LIZLLL()).iterator();
        while (it.hasNext()) {
            performPendingDeferredStart((C2280751E8w) it.next());
        }
    }

    public void dispatchLowMemory() {
        for (Fragment fragment : this.mFragmentStore.LJFF()) {
            if (fragment != null) {
                fragment.performLowMemory();
            }
        }
    }

    public FragmentFactory getFragmentFactory() {
        FragmentFactory fragmentFactory = this.mFragmentFactory;
        if (fragmentFactory != null) {
            return fragmentFactory;
        }
        Fragment fragment = this.mParent;
        if (fragment != null) {
            return fragment.mFragmentManager.getFragmentFactory();
        }
        return this.mHostFragmentFactory;
    }

    public InterfaceC19525711Kq getSpecialEffectsControllerFactory() {
        InterfaceC19525711Kq interfaceC19525711Kq = this.mSpecialEffectsControllerFactory;
        if (interfaceC19525711Kq != null) {
            return interfaceC19525711Kq;
        }
        Fragment fragment = this.mParent;
        if (fragment != null) {
            return fragment.mFragmentManager.getSpecialEffectsControllerFactory();
        }
        return this.mDefaultSpecialEffectsControllerFactory;
    }

    public void handleOnBackPressed() {
        execPendingActions(true);
        if (this.mOnBackPressedCallback.isEnabled()) {
            popBackStackImmediate();
        } else {
            this.mOnBackPressedDispatcher.onBackPressed();
        }
    }

    public C1E8O retainNonConfig() {
        if (this.mHost instanceof ViewModelStoreOwner) {
            throwException(new IllegalStateException("You cannot use retainNonConfig when your FragmentHostCallback implements ViewModelStoreOwner."));
        }
        return this.mNonConfig.Zk1();
    }

    private Set<SpecialEffectsController> collectAllSpecialEffectsController() {
        HashSet hashSet = new HashSet();
        Iterator it = ((ArrayList) this.mFragmentStore.LIZLLL()).iterator();
        while (it.hasNext()) {
            ViewGroup viewGroup = ((C2280751E8w) it.next()).LIZJ.mContainer;
            if (viewGroup != null) {
                hashSet.add(SpecialEffectsController.LJI(viewGroup, getSpecialEffectsControllerFactory()));
            }
        }
        return hashSet;
    }

    private void forcePostponedTransactions() {
        if (USE_STATE_MANAGER) {
            for (SpecialEffectsController specialEffectsController : collectAllSpecialEffectsController()) {
                if (specialEffectsController.LJ) {
                    specialEffectsController.LJ = false;
                    specialEffectsController.LIZJ();
                }
            }
            return;
        }
        if (this.mPostponedTransactions != null) {
            while (!this.mPostponedTransactions.isEmpty()) {
                this.mPostponedTransactions.remove(0).LIZ();
            }
        }
    }

    private void updateOnBackPressedCallbackEnabled() {
        synchronized (this.mPendingActions) {
            boolean z = true;
            if (!this.mPendingActions.isEmpty()) {
                this.mOnBackPressedCallback.setEnabled(true);
                return;
            }
            OnBackPressedCallback onBackPressedCallback = this.mOnBackPressedCallback;
            if (getBackStackEntryCount() <= 0 || !isPrimaryNavigation(this.mParent)) {
                z = false;
            }
            onBackPressedCallback.setEnabled(z);
        }
    }

    public boolean checkForMenus() {
        Iterator it = ((ArrayList) this.mFragmentStore.LJ()).iterator();
        while (it.hasNext()) {
            Fragment fragment = (Fragment) it.next();
            if (fragment != null && isMenuAvailable(fragment)) {
                return true;
            }
        }
        return false;
    }

    public void dispatchDestroy() {
        this.mDestroyed = true;
        execPendingActions(true);
        endAnimatingAwayFragments();
        dispatchStateChange(-1);
        this.mHost = null;
        this.mContainer = null;
        this.mParent = null;
        if (this.mOnBackPressedDispatcher != null) {
            this.mOnBackPressedCallback.remove();
            this.mOnBackPressedDispatcher = null;
        }
        ActivityResultLauncher<Intent> activityResultLauncher = this.mStartActivityForResult;
        if (activityResultLauncher != null) {
            activityResultLauncher.unregister();
            this.mStartIntentSenderForResult.unregister();
            this.mRequestPermissions.unregister();
        }
    }

    public void noteStateNotSaved() {
        if (this.mHost == null) {
            return;
        }
        this.mStateSaved = false;
        this.mStopped = false;
        this.mNonConfig.g = false;
        for (Fragment fragment : this.mFragmentStore.LJFF()) {
            if (fragment != null) {
                fragment.noteStateNotSaved();
            }
        }
    }

    public void scheduleCommit() {
        boolean z;
        synchronized (this.mPendingActions) {
            ArrayList<C1E98> arrayList = this.mPostponedTransactions;
            boolean z2 = false;
            if (arrayList != null && !arrayList.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
            if (this.mPendingActions.size() == 1) {
                z2 = true;
            }
            if (z || z2) {
                QmiHandler.removeCallbacks2(this.mHost.c, this.mExecCommit);
                this.mHost.c.post(this.mExecCommit);
                updateOnBackPressedCallbackEnabled();
            }
        }
    }

    private void endAnimatingAwayFragments() throws Exception {
        if (USE_STATE_MANAGER) {
            Iterator<SpecialEffectsController> it = collectAllSpecialEffectsController().iterator();
            while (it.hasNext()) {
                it.next().LJ();
            }
        } else if (!this.mExitAnimationCancellationSignals.isEmpty()) {
            for (Fragment fragment : this.mExitAnimationCancellationSignals.keySet()) {
                cancelExitAnimation(fragment);
                moveToState(fragment);
            }
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        Fragment fragment = this.mParent;
        if (fragment != null) {
            sb.append(fragment.getClass().getSimpleName());
            sb.append("{");
            sb.append(Integer.toHexString(System.identityHashCode(this.mParent)));
            sb.append("}");
        } else {
            C1E92<?> c1e92 = this.mHost;
            if (c1e92 != null) {
                sb.append(c1e92.getClass().getSimpleName());
                sb.append("{");
                sb.append(Integer.toHexString(System.identityHashCode(this.mHost)));
                sb.append("}");
            } else {
                sb.append("null");
            }
        }
        sb.append("}}");
        return sb.toString();
    }

    public Parcelable saveAllState() {
        ArrayList<String> arrayList;
        int size;
        forcePostponedTransactions();
        endAnimatingAwayFragments();
        execPendingActions(true);
        this.mStateSaved = true;
        this.mNonConfig.g = true;
        C2280781E8z c2280781E8z = this.mFragmentStore;
        c2280781E8z.getClass();
        ArrayList<FragmentState> arrayList2 = new ArrayList<>(c2280781E8z.LIZIZ.size());
        for (C2280751E8w c2280751E8w : c2280781E8z.LIZIZ.values()) {
            if (c2280751E8w != null) {
                FragmentState fragmentState = new FragmentState(c2280751E8w.LIZJ);
                Fragment fragment = c2280751E8w.LIZJ;
                if (fragment.mState > -1 && fragmentState.mSavedFragmentState == null) {
                    Bundle bundleLJIILL = c2280751E8w.LJIILL();
                    fragmentState.mSavedFragmentState = bundleLJIILL;
                    if (c2280751E8w.LIZJ.mTargetWho != null) {
                        if (bundleLJIILL == null) {
                            fragmentState.mSavedFragmentState = new Bundle();
                        }
                        fragmentState.mSavedFragmentState.putString("android:target_state", c2280751E8w.LIZJ.mTargetWho);
                        int i = c2280751E8w.LIZJ.mTargetRequestCode;
                        if (i != 0) {
                            fragmentState.mSavedFragmentState.putInt("android:target_req_state", i);
                        }
                    }
                } else {
                    fragmentState.mSavedFragmentState = fragment.mSavedFragmentState;
                }
                arrayList2.add(fragmentState);
                isLoggingEnabled(2);
            }
        }
        BackStackState[] backStackStateArr = null;
        if (arrayList2.isEmpty()) {
            isLoggingEnabled(2);
            return null;
        }
        C2280781E8z c2280781E8z2 = this.mFragmentStore;
        synchronized (c2280781E8z2.LIZ) {
            if (!c2280781E8z2.LIZ.isEmpty()) {
                arrayList = new ArrayList<>(c2280781E8z2.LIZ.size());
                Iterator<Fragment> it = c2280781E8z2.LIZ.iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next().mWho);
                    isLoggingEnabled(2);
                }
            } else {
                arrayList = null;
            }
        }
        ArrayList<C2280761E8x> arrayList3 = this.mBackStack;
        if (arrayList3 != null && (size = arrayList3.size()) > 0) {
            backStackStateArr = new BackStackState[size];
            int i2 = 0;
            do {
                backStackStateArr[i2] = new BackStackState(this.mBackStack.get(i2));
                isLoggingEnabled(2);
                i2++;
            } while (i2 < size);
        }
        FragmentManagerState fragmentManagerState = new FragmentManagerState();
        fragmentManagerState.a = arrayList2;
        fragmentManagerState.b = arrayList;
        fragmentManagerState.c = backStackStateArr;
        fragmentManagerState.d = this.mBackStackIndex.get();
        Fragment fragment2 = this.mPrimaryNav;
        if (fragment2 != null) {
            fragmentManagerState.e = fragment2.mWho;
        }
        fragmentManagerState.f.addAll(this.mResults.keySet());
        fragmentManagerState.g.addAll(this.mResults.values());
        fragmentManagerState.h = new ArrayList<>(this.mLaunchedFragments);
        return fragmentManagerState;
    }

    public static void enableDebugLogging(boolean z) {
        DEBUG = z;
    }

    public static void enableNewStateManager(boolean z) {
        USE_STATE_MANAGER = z;
    }

    public void setFragmentFactory(FragmentFactory fragmentFactory) {
        this.mFragmentFactory = fragmentFactory;
    }

    public void setSpecialEffectsControllerFactory(InterfaceC19525711Kq interfaceC19525711Kq) {
        this.mSpecialEffectsControllerFactory = interfaceC19525711Kq;
    }

    public void addFragmentOnAttachListener(InterfaceC790590Ut4 interfaceC790590Ut4) {
        this.mOnAttachListeners.add(interfaceC790590Ut4);
    }

    public void addRetainedFragment(Fragment fragment) {
        this.mNonConfig.Yk1(fragment);
    }

    public final void clearFragmentResult(String str) {
        this.mResults.remove(str);
    }

    public Fragment findActiveFragment(String str) {
        return this.mFragmentStore.LIZIZ(str);
    }

    public Fragment findFragmentByWho(String str) {
        return this.mFragmentStore.LIZJ(str);
    }

    public boolean isStateAtLeast(int i) {
        if (this.mCurState >= i) {
            return true;
        }
        return false;
    }

    public void moveToState(Fragment fragment) throws Exception {
        moveToState(fragment, this.mCurState);
    }

    public void removeFragmentOnAttachListener(InterfaceC790590Ut4 interfaceC790590Ut4) {
        this.mOnAttachListeners.remove(interfaceC790590Ut4);
    }

    public void removeOnBackStackChangedListener(OnBackStackChangedListener onBackStackChangedListener) {
        ArrayList<OnBackStackChangedListener> arrayList = this.mBackStackChangeListeners;
        if (arrayList != null) {
            arrayList.remove(onBackStackChangedListener);
        }
    }

    public void removeRetainedFragment(Fragment fragment) {
        this.mNonConfig.al1(fragment);
    }

    public static class LaunchedFragmentInfo implements Parcelable {
        public static final Parcelable.Creator<LaunchedFragmentInfo> CREATOR = new Parcelable.Creator<LaunchedFragmentInfo>() { // from class: X.1E9g
            @Override // android.os.Parcelable.Creator
            public final FragmentManager.LaunchedFragmentInfo[] newArray(int i) {
                return new FragmentManager.LaunchedFragmentInfo[i];
            }

            @Override // android.os.Parcelable.Creator
            public final FragmentManager.LaunchedFragmentInfo createFromParcel(Parcel parcel) {
                return new FragmentManager.LaunchedFragmentInfo(parcel);
            }
        };
        public final String a;
        public final int b;

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public LaunchedFragmentInfo(Parcel parcel) {
            this.a = parcel.readString();
            this.b = parcel.readInt();
        }

        public LaunchedFragmentInfo(String str, int i) {
            this.a = str;
            this.b = i;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.writeString(this.a);
            parcel.writeInt(this.b);
        }
    }

    public static Fragment getViewFragment(View view) {
        Object tag = view.getTag(R.id.ji7);
        if (tag instanceof Fragment) {
            return (Fragment) tag;
        }
        return null;
    }

    public static boolean isLoggingEnabled(int i) {
        if (!DEBUG && !Log.isLoggable("FragmentManager", i)) {
            return false;
        }
        return true;
    }

    public BackStackEntry getBackStackEntryAt(int i) {
        return this.mBackStack.get(i);
    }

    public void invalidateMenuForFragment(Fragment fragment) {
        if (fragment.mAdded && isMenuAvailable(fragment)) {
            this.mNeedMenuInvalidate = true;
        }
    }

    public boolean isParentMenuVisible(Fragment fragment) {
        if (fragment == null) {
            return true;
        }
        return fragment.isMenuVisible();
    }

    private void destroyFragmentView(Fragment fragment) {
        androidx_fragment_app_Fragment_fork_by_sceneContext_performDestroyView(fragment);
        this.mLifecycleCallbacksDispatcher.LJIILIIL(fragment, false);
        fragment.mContainer = null;
        fragment.mView = null;
        fragment.mViewLifecycleOwner = null;
        fragment.mViewLifecycleOwnerLiveData.setValue(null);
        fragment.mInLayout = false;
    }

    private void dispatchParentPrimaryNavigationFragmentChanged(Fragment fragment) {
        if (fragment != null && fragment.equals(findActiveFragment(fragment.mWho))) {
            androidx_fragment_app_Fragment_fork_by_sceneContext_performPrimaryNavigationFragmentChanged(fragment);
        }
    }

    public static Fragment findViewFragment(View view) {
        while (view != null) {
            Fragment viewFragment = getViewFragment(view);
            if (viewFragment != null) {
                return viewFragment;
            }
            Object parent = view.getParent();
            if (parent instanceof View) {
                view = (View) parent;
            } else {
                view = null;
            }
        }
        return null;
    }

    private C1E8V getChildNonConfig(Fragment fragment) {
        C1E8V c1e8v = this.mNonConfig;
        C1E8V c1e8v2 = c1e8v.b.get(fragment.mWho);
        if (c1e8v2 == null) {
            C1E8V c1e8v3 = new C1E8V(c1e8v.d);
            c1e8v.b.put(fragment.mWho, c1e8v3);
            return c1e8v3;
        }
        return c1e8v2;
    }

    private boolean isMenuAvailable(Fragment fragment) {
        if ((!fragment.mHasMenu || !fragment.mMenuVisible) && !fragment.mChildFragmentManager.checkForMenus()) {
            return false;
        }
        return true;
    }

    private void throwException(RuntimeException runtimeException) {
        PrintWriter printWriter = new PrintWriter(new C21758219yr());
        C1E92<?> c1e92 = this.mHost;
        try {
            if (c1e92 != null) {
                c1e92.LIZLLL(printWriter, new String[0]);
                throw runtimeException;
            }
            dump("  ", null, printWriter, new String[0]);
            throw runtimeException;
        } catch (Exception unused) {
            throw runtimeException;
        }
    }

    public void addBackStackState(C2280761E8x c2280761E8x) {
        if (this.mBackStack == null) {
            this.mBackStack = new ArrayList<>();
        }
        this.mBackStack.add(c2280761E8x);
    }

    public void addOnBackStackChangedListener(OnBackStackChangedListener onBackStackChangedListener) {
        if (this.mBackStackChangeListeners == null) {
            this.mBackStackChangeListeners = new ArrayList<>();
        }
        this.mBackStackChangeListeners.add(onBackStackChangedListener);
    }

    public final void clearFragmentResultListener(String str) {
        C1E9J c1e9jRemove = this.mResultListeners.remove(str);
        if (c1e9jRemove != null) {
            c1e9jRemove.LIZ.removeObserver(c1e9jRemove.LIZJ);
        }
    }

    public void dispatchConfigurationChanged(Configuration configuration) {
        for (Fragment fragment : this.mFragmentStore.LJFF()) {
            if (fragment != null) {
                androidx_fragment_app_Fragment_fork_by_sceneContext_performConfigurationChanged(fragment, configuration);
            }
        }
    }

    public void dispatchMultiWindowModeChanged(boolean z) {
        for (Fragment fragment : this.mFragmentStore.LJFF()) {
            if (fragment != null) {
                androidx_fragment_app_Fragment_fork_by_sceneContext_performMultiWindowModeChanged(fragment, z);
            }
        }
    }

    public void dispatchOnAttachFragment(Fragment fragment) {
        Iterator<InterfaceC790590Ut4> it = this.mOnAttachListeners.iterator();
        while (it.hasNext()) {
            it.next().LJI(fragment, this);
        }
    }

    public void dispatchPictureInPictureModeChanged(boolean z) {
        for (Fragment fragment : this.mFragmentStore.LJFF()) {
            if (fragment != null) {
                androidx_fragment_app_Fragment_fork_by_sceneContext_performPictureInPictureModeChanged(fragment, z);
            }
        }
    }

    public ViewModelStore getViewModelStore(Fragment fragment) {
        C1E8V c1e8v = this.mNonConfig;
        ViewModelStore viewModelStore = c1e8v.c.get(fragment.mWho);
        if (viewModelStore == null) {
            ViewModelStore viewModelStore2 = new ViewModelStore();
            c1e8v.c.put(fragment.mWho, viewModelStore2);
            return viewModelStore2;
        }
        return viewModelStore;
    }

    public void hideFragment(Fragment fragment) {
        isLoggingEnabled(2);
        if (!fragment.mHidden) {
            fragment.mHidden = true;
            fragment.mHiddenChanged = true ^ fragment.mHiddenChanged;
            setVisibleRemovingFragment(fragment);
        }
    }

    public boolean isPrimaryNavigation(Fragment fragment) {
        if (fragment == null) {
            return true;
        }
        FragmentManager fragmentManager = fragment.mFragmentManager;
        if (fragment.equals(fragmentManager.getPrimaryNavigationFragment()) && isPrimaryNavigation(fragmentManager.mParent)) {
            return true;
        }
        return false;
    }

    public void performPendingDeferredStart(C2280751E8w c2280751E8w) {
        Fragment fragment = c2280751E8w.LIZJ;
        if (fragment.mDeferStart) {
            if (this.mExecutingActions) {
                this.mHavePendingDeferredStart = true;
                return;
            }
            fragment.mDeferStart = false;
            if (USE_STATE_MANAGER) {
                c2280751E8w.LJIIJJI();
            } else {
                moveToState(fragment);
            }
        }
    }

    public void showFragment(Fragment fragment) {
        isLoggingEnabled(2);
        if (fragment.mHidden) {
            fragment.mHidden = false;
            fragment.mHiddenChanged = !fragment.mHiddenChanged;
        }
    }

    private void addAddedFragments(RenamedArraySet<Fragment> renamedArraySet) throws Exception {
        int i = this.mCurState;
        if (i < 1) {
            return;
        }
        int iMin = Math.min(i, 5);
        for (Fragment fragment : this.mFragmentStore.LJFF()) {
            if (fragment.mState < iMin) {
                moveToState(fragment, iMin);
                if (fragment.mView != null && !fragment.mHidden && fragment.mIsNewlyAdded) {
                    renamedArraySet.add(fragment);
                }
            }
        }
    }

    private void cancelExitAnimation(Fragment fragment) {
        HashSet<C567980M9h> hashSet = this.mExitAnimationCancellationSignals.get(fragment);
        if (hashSet != null) {
            Iterator<C567980M9h> it = hashSet.iterator();
            while (it.hasNext()) {
                it.next().LIZ();
            }
            hashSet.clear();
            destroyFragmentView(fragment);
            this.mExitAnimationCancellationSignals.remove(fragment);
        }
    }

    public static <F extends Fragment> F findFragment(View view) {
        F f = (F) findViewFragment(view);
        if (f != null) {
            return f;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("View ");
        sb.append(view);
        sb.append(" does not have a Fragment set");
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }

    private ViewGroup getFragmentContainer(Fragment fragment) {
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (fragment.mContainerId > 0 && this.mContainer.LIZIZ()) {
            View viewLIZ = this.mContainer.LIZ(fragment.mContainerId);
            if (viewLIZ instanceof ViewGroup) {
                return (ViewGroup) viewLIZ;
            }
        }
        return null;
    }

    private void makeRemovedFragmentsInvisible(RenamedArraySet<Fragment> renamedArraySet) {
        int size = renamedArraySet.size();
        for (int i = 0; i < size; i++) {
            Fragment fragmentValueAt = renamedArraySet.valueAt(i);
            if (!fragmentValueAt.mAdded) {
                View viewRequireView = fragmentValueAt.requireView();
                fragmentValueAt.mPostponedAlpha = viewRequireView.getAlpha();
                viewRequireView.setAlpha(0.0f);
            }
        }
    }

    private void setVisibleRemovingFragment(Fragment fragment) {
        ViewGroup fragmentContainer = getFragmentContainer(fragment);
        if (fragmentContainer != null && fragment.getEnterAnim() + fragment.getExitAnim() + fragment.getPopEnterAnim() + fragment.getPopExitAnim() > 0) {
            if (fragmentContainer.getTag(R.id._4vg_res_0x7f0ac80b) == null) {
                fragmentContainer.setTag(R.id._4vg_res_0x7f0ac80b, fragment);
            }
            ((Fragment) fragmentContainer.getTag(R.id._4vg_res_0x7f0ac80b)).setPopDirection(fragment.getPopDirection());
        }
    }

    public C2280751E8w addFragment(Fragment fragment) {
        isLoggingEnabled(2);
        C2280751E8w c2280751E8wCreateOrGetFragmentStateManager = createOrGetFragmentStateManager(fragment);
        fragment.mFragmentManager = this;
        this.mFragmentStore.LJI(c2280751E8wCreateOrGetFragmentStateManager);
        if (!fragment.mDetached) {
            this.mFragmentStore.LIZ(fragment);
            fragment.mRemoving = false;
            if (fragment.mView == null) {
                fragment.mHiddenChanged = false;
            }
            if (isMenuAvailable(fragment)) {
                this.mNeedMenuInvalidate = true;
            }
        }
        return c2280751E8wCreateOrGetFragmentStateManager;
    }

    public boolean androidx_fragment_app_FragmentManager__execPendingActions$___twin___(boolean z) {
        ensureExecReady(z);
        boolean z2 = false;
        while (generateOpsForPendingActions(this.mTmpRecords, this.mTmpIsPop)) {
            z2 = true;
            this.mExecutingActions = true;
            try {
                removeRedundantOperationsAndExecute(this.mTmpRecords, this.mTmpIsPop);
            } finally {
                cleanupExec();
            }
        }
        updateOnBackPressedCallbackEnabled();
        doPendingDeferredStart();
        this.mFragmentStore.LIZIZ.values().removeAll(Collections.singleton(null));
        return z2;
    }

    public void attachFragment(Fragment fragment) {
        isLoggingEnabled(2);
        if (fragment.mDetached) {
            fragment.mDetached = false;
            if (!fragment.mAdded) {
                this.mFragmentStore.LIZ(fragment);
                isLoggingEnabled(2);
                if (isMenuAvailable(fragment)) {
                    this.mNeedMenuInvalidate = true;
                }
            }
        }
    }

    public C2280751E8w createOrGetFragmentStateManager(Fragment fragment) {
        C2280781E8z c2280781E8z = this.mFragmentStore;
        C2280751E8w c2280751E8w = c2280781E8z.LIZIZ.get(fragment.mWho);
        if (c2280751E8w != null) {
            return c2280751E8w;
        }
        C2280751E8w c2280751E8w2 = new C2280751E8w(this.mLifecycleCallbacksDispatcher, this.mFragmentStore, fragment);
        c2280751E8w2.LJIILIIL(this.mHost.b.getClassLoader());
        c2280751E8w2.LJ = this.mCurState;
        return c2280751E8w2;
    }

    public void detachFragment(Fragment fragment) {
        isLoggingEnabled(2);
        if (!fragment.mDetached) {
            fragment.mDetached = true;
            if (fragment.mAdded) {
                isLoggingEnabled(2);
                C2280781E8z c2280781E8z = this.mFragmentStore;
                synchronized (c2280781E8z.LIZ) {
                    c2280781E8z.LIZ.remove(fragment);
                }
                fragment.mAdded = false;
                if (isMenuAvailable(fragment)) {
                    this.mNeedMenuInvalidate = true;
                }
                setVisibleRemovingFragment(fragment);
            }
        }
    }

    public boolean dispatchContextItemSelected(MenuItem menuItem) {
        if (this.mCurState < 1) {
            return false;
        }
        for (Fragment fragment : this.mFragmentStore.LJFF()) {
            if (fragment != null && androidx_fragment_app_Fragment_fork_by_sceneContext_performContextItemSelected(fragment, menuItem)) {
                return true;
            }
        }
        return false;
    }

    public boolean dispatchOptionsItemSelected(MenuItem menuItem) {
        if (this.mCurState < 1) {
            return false;
        }
        for (Fragment fragment : this.mFragmentStore.LJFF()) {
            if (fragment != null && androidx_fragment_app_Fragment_fork_by_sceneContext_performOptionsItemSelected(fragment, menuItem)) {
                return true;
            }
        }
        return false;
    }

    public void dispatchOptionsMenuClosed(Menu menu) {
        if (this.mCurState < 1) {
            return;
        }
        for (Fragment fragment : this.mFragmentStore.LJFF()) {
            if (fragment != null) {
                androidx_fragment_app_Fragment_fork_by_sceneContext_performOptionsMenuClosed(fragment, menu);
            }
        }
    }

    public boolean dispatchPrepareOptionsMenu(Menu menu) {
        boolean z = false;
        if (this.mCurState < 1) {
            return false;
        }
        for (Fragment fragment : this.mFragmentStore.LJFF()) {
            if (fragment != null && isParentMenuVisible(fragment) && androidx_fragment_app_Fragment_fork_by_sceneContext_performPrepareOptionsMenu(fragment, menu)) {
                z = true;
            }
        }
        return z;
    }

    public Fragment findFragmentById(int i) {
        C2280781E8z c2280781E8z = this.mFragmentStore;
        int size = c2280781E8z.LIZ.size();
        while (true) {
            size--;
            if (size >= 0) {
                Fragment fragment = c2280781E8z.LIZ.get(size);
                if (fragment != null && fragment.mFragmentId == i) {
                    return fragment;
                }
            } else {
                for (C2280751E8w c2280751E8w : c2280781E8z.LIZIZ.values()) {
                    if (c2280751E8w != null) {
                        Fragment fragment2 = c2280751E8w.LIZJ;
                        if (fragment2.mFragmentId == i) {
                            return fragment2;
                        }
                    }
                }
                return null;
            }
        }
    }

    public void onContainerAvailable(FragmentContainerView fragmentContainerView) {
        View view;
        Iterator it = ((ArrayList) this.mFragmentStore.LIZLLL()).iterator();
        while (it.hasNext()) {
            C2280751E8w c2280751E8w = (C2280751E8w) it.next();
            Fragment fragment = c2280751E8w.LIZJ;
            if (fragment.mContainerId == fragmentContainerView.getId() && (view = fragment.mView) != null && view.getParent() == null) {
                fragment.mContainer = fragmentContainerView;
                c2280751E8w.LIZIZ();
            }
        }
    }

    public void removeFragment(Fragment fragment) {
        isLoggingEnabled(2);
        boolean z = !fragment.isInBackStack();
        if (!fragment.mDetached || z) {
            C2280781E8z c2280781E8z = this.mFragmentStore;
            synchronized (c2280781E8z.LIZ) {
                c2280781E8z.LIZ.remove(fragment);
            }
            fragment.mAdded = false;
            if (isMenuAvailable(fragment)) {
                this.mNeedMenuInvalidate = true;
            }
            fragment.mRemoving = true;
            setVisibleRemovingFragment(fragment);
        }
    }

    public void unregisterFragmentLifecycleCallbacks(FragmentLifecycleCallbacks fragmentLifecycleCallbacks) {
        C2272561DqV c2272561DqV = this.mLifecycleCallbacksDispatcher;
        synchronized (c2272561DqV.LIZ) {
            int size = c2272561DqV.LIZ.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                if (c2272561DqV.LIZ.get(i).LIZ == fragmentLifecycleCallbacks) {
                    c2272561DqV.LIZ.remove(i);
                    break;
                }
                i++;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void completeShowHideFragment(final androidx.fragment.app.Fragment r7) {
        /*
            r6 = this;
            android.view.View r0 = r7.mView
            r4 = 0
            if (r0 == 0) goto L32
            X.1E92<?> r0 = r6.mHost
            android.content.Context r2 = r0.b
            boolean r0 = r7.mHidden
            r1 = r0 ^ 1
            boolean r0 = r7.getPopDirection()
            X.1E9k r5 = X.C1E93.LIZ(r2, r7, r1, r0)
            if (r5 == 0) goto L61
            android.animation.Animator r1 = r5.LIZIZ
            if (r1 == 0) goto L55
            android.view.View r0 = r7.mView
            r1.setTarget(r0)
            boolean r0 = r7.mHidden
            if (r0 == 0) goto L4f
            boolean r0 = r7.isHideReplaced()
            if (r0 == 0) goto L3d
            r7.setHideReplaced(r4)
        L2d:
            android.animation.Animator r0 = r5.LIZIZ
            r0.start()
        L32:
            r6.invalidateMenuForFragment(r7)
            r7.mHiddenChanged = r4
            boolean r0 = r7.mHidden
            r7.onHiddenChanged(r0)
            return
        L3d:
            android.view.ViewGroup r3 = r7.mContainer
            android.view.View r2 = r7.mView
            r3.startViewTransition(r2)
            android.animation.Animator r1 = r5.LIZIZ
            X.1Dwa r0 = new X.1Dwa
            r0.<init>()
            t.TimonTransmit.android_animation_Animator_addListener(r1, r0)
            goto L2d
        L4f:
            android.view.View r0 = r7.mView
            r0.setVisibility(r4)
            goto L2d
        L55:
            android.view.View r1 = r7.mView
            android.view.animation.Animation r0 = r5.LIZ
            r1.startAnimation(r0)
            android.view.animation.Animation r0 = r5.LIZ
            r0.start()
        L61:
            boolean r0 = r7.mHidden
            if (r0 == 0) goto L7c
            boolean r0 = r7.isHideReplaced()
            if (r0 != 0) goto L7c
            r1 = 8
        L6d:
            android.view.View r0 = r7.mView
            r0.setVisibility(r1)
            boolean r0 = r7.isHideReplaced()
            if (r0 == 0) goto L32
            r7.setHideReplaced(r4)
            goto L32
        L7c:
            r1 = 0
            goto L6d
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.FragmentManager.completeShowHideFragment(androidx.fragment.app.Fragment):void");
    }

    private void dispatchStateChange(int i) {
        try {
            this.mExecutingActions = true;
            for (C2280751E8w c2280751E8w : this.mFragmentStore.LIZIZ.values()) {
                if (c2280751E8w != null) {
                    c2280751E8w.LJ = i;
                }
            }
            moveToState(i, false);
            if (USE_STATE_MANAGER) {
                Iterator<SpecialEffectsController> it = collectAllSpecialEffectsController().iterator();
                while (it.hasNext()) {
                    it.next().LJ();
                }
            }
            this.mExecutingActions = false;
            execPendingActions(true);
        } catch (Throwable th) {
            this.mExecutingActions = false;
            throw th;
        }
    }

    private void ensureExecReady(boolean z) {
        if (!this.mExecutingActions) {
            if (this.mHost == null) {
                if (this.mDestroyed) {
                    throw new IllegalStateException("FragmentManager has been destroyed");
                }
                throw new IllegalStateException("FragmentManager has not been attached to a host.");
            }
            if (Looper.myLooper() == this.mHost.c.getLooper()) {
                if (!z) {
                    checkStateLoss();
                }
                if (this.mTmpRecords == null) {
                    this.mTmpRecords = new ArrayList<>();
                    this.mTmpIsPop = new ArrayList<>();
                }
                this.mExecutingActions = true;
                try {
                    executePostponedTransaction(null, null);
                    return;
                } finally {
                    this.mExecutingActions = false;
                }
            }
            throw new IllegalStateException("Must be called from main thread of fragment host");
        }
        throw new IllegalStateException("FragmentManager is already executing transactions");
    }

    public static FragmentManager findFragmentManager(View view) {
        Fragment fragmentFindViewFragment = findViewFragment(view);
        if (fragmentFindViewFragment != null) {
            if (fragmentFindViewFragment.isAdded()) {
                return fragmentFindViewFragment.getChildFragmentManager();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("The Fragment ");
            sb.append(fragmentFindViewFragment);
            sb.append(" that owns View ");
            sb.append(view);
            sb.append(" has already been destroyed. Nested fragments should always use the child FragmentManager.");
            throw new IllegalStateException(StringBuilderCache.release(sb));
        }
        Context context = view.getContext();
        while (true) {
            if (!(context instanceof ContextWrapper)) {
                break;
            }
            if (context instanceof FragmentActivity) {
                FragmentActivity fragmentActivity = (FragmentActivity) context;
                if (fragmentActivity != null) {
                    return fragmentActivity.getSupportFragmentManager();
                }
            } else {
                context = ((ContextWrapper) context).getBaseContext();
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("View ");
        sb2.append(view);
        sb2.append(" is not within a subclass of FragmentActivity.");
        throw new IllegalStateException(StringBuilderCache.release(sb2));
    }

    public Fragment findFragmentByTag(String str) {
        C2280781E8z c2280781E8z = this.mFragmentStore;
        if (str != null) {
            int size = c2280781E8z.LIZ.size();
            while (true) {
                size--;
                if (size >= 0) {
                    Fragment fragment = c2280781E8z.LIZ.get(size);
                    if (fragment != null && str.equals(fragment.mTag)) {
                        return fragment;
                    }
                } else {
                    for (C2280751E8w c2280751E8w : c2280781E8z.LIZIZ.values()) {
                        if (c2280751E8w != null) {
                            Fragment fragment2 = c2280751E8w.LIZJ;
                            if (str.equals(fragment2.mTag)) {
                                return fragment2;
                            }
                        }
                    }
                    return null;
                }
            }
        } else {
            c2280781E8z.getClass();
            return null;
        }
    }

    public void moveFragmentToExpectedState(Fragment fragment) throws Exception {
        C2280781E8z c2280781E8z = this.mFragmentStore;
        if (c2280781E8z.LIZIZ.get(fragment.mWho) != null) {
            moveToState(fragment);
            View view = fragment.mView;
            if (view != null && fragment.mIsNewlyAdded && fragment.mContainer != null) {
                float f = fragment.mPostponedAlpha;
                if (f > 0.0f) {
                    view.setAlpha(f);
                }
                fragment.mPostponedAlpha = 0.0f;
                fragment.mIsNewlyAdded = false;
                C2280891E9k c2280891E9kLIZ = C1E93.LIZ(this.mHost.b, fragment, true, fragment.getPopDirection());
                if (c2280891E9kLIZ != null) {
                    Animation animation = c2280891E9kLIZ.LIZ;
                    if (animation != null) {
                        fragment.mView.startAnimation(animation);
                    } else {
                        c2280891E9kLIZ.LIZIZ.setTarget(fragment.mView);
                        c2280891E9kLIZ.LIZIZ.start();
                    }
                }
            }
            if (fragment.mHiddenChanged) {
                completeShowHideFragment(fragment);
                return;
            }
            return;
        }
        isLoggingEnabled(3);
    }

    public Fragment.SavedState saveFragmentInstanceState(Fragment fragment) {
        Bundle bundleLJIILL;
        C2280751E8w c2280751E8w = this.mFragmentStore.LIZIZ.get(fragment.mWho);
        if (c2280751E8w == null || !c2280751E8w.LIZJ.equals(fragment)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Fragment ");
            sb.append(fragment);
            sb.append(" is not currently in the FragmentManager");
            throwException(new IllegalStateException(StringBuilderCache.release(sb)));
        }
        if (c2280751E8w.LIZJ.mState > -1 && (bundleLJIILL = c2280751E8w.LJIILL()) != null) {
            return new Fragment.SavedState(bundleLJIILL);
        }
        return null;
    }

    public void setPrimaryNavigationFragment(Fragment fragment) {
        if (fragment == null || (fragment.equals(findActiveFragment(fragment.mWho)) && (fragment.mHost == null || fragment.mFragmentManager == this))) {
            Fragment fragment2 = this.mPrimaryNav;
            this.mPrimaryNav = fragment;
            dispatchParentPrimaryNavigationFragmentChanged(fragment2);
            dispatchParentPrimaryNavigationFragmentChanged(this.mPrimaryNav);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Fragment ");
        sb.append(fragment);
        sb.append(" is not an active fragment of FragmentManager ");
        sb.append(this);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    public void restoreSaveState(Parcelable parcelable) {
        int i;
        C2280751E8w c2280751E8w;
        if (parcelable == null) {
            return;
        }
        FragmentManagerState fragmentManagerState = (FragmentManagerState) parcelable;
        if (fragmentManagerState.a == null) {
            return;
        }
        this.mFragmentStore.LIZIZ.clear();
        Iterator<FragmentState> it = fragmentManagerState.a.iterator();
        while (it.hasNext()) {
            FragmentState next = it.next();
            if (next != null) {
                C1E8V c1e8v = this.mNonConfig;
                Fragment fragment = c1e8v.a.get(next.mWho);
                if (fragment != null) {
                    isLoggingEnabled(2);
                    c2280751E8w = new C2280751E8w(this.mLifecycleCallbacksDispatcher, this.mFragmentStore, fragment, next);
                } else {
                    c2280751E8w = new C2280751E8w(this.mLifecycleCallbacksDispatcher, this.mFragmentStore, this.mHost.b.getClassLoader(), getFragmentFactory(), next);
                }
                c2280751E8w.LIZJ.mFragmentManager = this;
                isLoggingEnabled(2);
                c2280751E8w.LJIILIIL(this.mHost.b.getClassLoader());
                this.mFragmentStore.LJI(c2280751E8w);
                c2280751E8w.LJ = this.mCurState;
            }
        }
        C1E8V c1e8v2 = this.mNonConfig;
        c1e8v2.getClass();
        Iterator it2 = new ArrayList(c1e8v2.a.values()).iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Fragment fragment2 = (Fragment) it2.next();
            C2280781E8z c2280781E8z = this.mFragmentStore;
            if (c2280781E8z.LIZIZ.get(fragment2.mWho) == null) {
                isLoggingEnabled(2);
                this.mNonConfig.al1(fragment2);
                fragment2.mFragmentManager = this;
                C2280751E8w c2280751E8w2 = new C2280751E8w(this.mLifecycleCallbacksDispatcher, this.mFragmentStore, fragment2);
                c2280751E8w2.LJ = 1;
                c2280751E8w2.LJIIJJI();
                fragment2.mRemoving = true;
                c2280751E8w2.LJIIJJI();
            }
        }
        C2280781E8z c2280781E8z2 = this.mFragmentStore;
        ArrayList<String> arrayList = fragmentManagerState.b;
        c2280781E8z2.LIZ.clear();
        if (arrayList != null) {
            Iterator<String> it3 = arrayList.iterator();
            while (it3.hasNext()) {
                String next2 = it3.next();
                Fragment fragmentLIZIZ = c2280781E8z2.LIZIZ(next2);
                if (fragmentLIZIZ != null) {
                    isLoggingEnabled(2);
                    c2280781E8z2.LIZ(fragmentLIZIZ);
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("No instantiated fragment for (");
                    sb.append(next2);
                    sb.append(")");
                    throw new IllegalStateException(StringBuilderCache.release(sb));
                }
            }
        }
        if (fragmentManagerState.c != null) {
            this.mBackStack = new ArrayList<>(fragmentManagerState.c.length);
            int i2 = 0;
            while (true) {
                BackStackState[] backStackStateArr = fragmentManagerState.c;
                if (i2 >= backStackStateArr.length) {
                    break;
                }
                BackStackState backStackState = backStackStateArr[i2];
                backStackState.getClass();
                C2280761E8x c2280761E8x = new C2280761E8x(this);
                int i3 = 0;
                int i4 = 0;
                while (i3 < backStackState.a.length) {
                    C1E9B c1e9b = new C1E9B();
                    int i5 = i3 + 1;
                    c1e9b.LIZ = backStackState.a[i3];
                    isLoggingEnabled(2);
                    String str = backStackState.b.get(i4);
                    if (str != null) {
                        c1e9b.LIZIZ = findActiveFragment(str);
                    } else {
                        c1e9b.LIZIZ = null;
                    }
                    c1e9b.LJI = Lifecycle.State.values()[backStackState.c[i4]];
                    c1e9b.LJII = Lifecycle.State.values()[backStackState.d[i4]];
                    int[] iArr = backStackState.a;
                    int i6 = i5 + 1;
                    int i7 = iArr[i5];
                    c1e9b.LIZJ = i7;
                    int i8 = i6 + 1;
                    int i9 = iArr[i6];
                    c1e9b.LIZLLL = i9;
                    int i10 = i8 + 1;
                    int i11 = iArr[i8];
                    c1e9b.LJ = i11;
                    i3 = i10 + 1;
                    int i12 = iArr[i10];
                    c1e9b.LJFF = i12;
                    c2280761E8x.mEnterAnim = i7;
                    c2280761E8x.mExitAnim = i9;
                    c2280761E8x.mPopEnterAnim = i11;
                    c2280761E8x.mPopExitAnim = i12;
                    c2280761E8x.addOp(c1e9b);
                    i4++;
                }
                c2280761E8x.mTransition = backStackState.e;
                c2280761E8x.mName = backStackState.f;
                c2280761E8x.LIZJ = backStackState.g;
                c2280761E8x.mAddToBackStack = true;
                c2280761E8x.mBreadCrumbTitleRes = backStackState.h;
                c2280761E8x.mBreadCrumbTitleText = backStackState.i;
                c2280761E8x.mBreadCrumbShortTitleRes = backStackState.j;
                c2280761E8x.mBreadCrumbShortTitleText = backStackState.k;
                c2280761E8x.mSharedElementSourceNames = backStackState.l;
                c2280761E8x.mSharedElementTargetNames = backStackState.f5092m;
                c2280761E8x.mReorderingAllowed = backStackState.n;
                c2280761E8x.LIZIZ(1);
                if (isLoggingEnabled(2)) {
                    PrintWriter printWriter = new PrintWriter(new C21758219yr());
                    c2280761E8x.LIZLLL("  ", printWriter, false);
                    printWriter.close();
                }
                this.mBackStack.add(c2280761E8x);
                i2++;
            }
        } else {
            this.mBackStack = null;
        }
        this.mBackStackIndex.set(fragmentManagerState.d);
        String str2 = fragmentManagerState.e;
        if (str2 != null) {
            Fragment fragmentFindActiveFragment = findActiveFragment(str2);
            this.mPrimaryNav = fragmentFindActiveFragment;
            dispatchParentPrimaryNavigationFragmentChanged(fragmentFindActiveFragment);
        }
        ArrayList<String> arrayList2 = fragmentManagerState.f;
        if (arrayList2 != null) {
            for (i = 0; i < arrayList2.size(); i++) {
                Bundle bundle = fragmentManagerState.g.get(i);
                bundle.setClassLoader(this.mHost.b.getClassLoader());
                this.mResults.put(arrayList2.get(i), bundle);
            }
        }
        this.mLaunchedFragments = new ArrayDeque<>(fragmentManagerState.h);
    }

    public boolean popBackStackImmediate(String str, int i) {
        return popBackStackImmediate(str, -1, i);
    }

    public void registerFragmentLifecycleCallbacks(FragmentLifecycleCallbacks fragmentLifecycleCallbacks, boolean z) {
        this.mLifecycleCallbacksDispatcher.LIZ.add(new C2272571DqW(fragmentLifecycleCallbacks, z));
    }

    public void addCancellationSignal(Fragment fragment, C567980M9h c567980M9h) {
        if (this.mExitAnimationCancellationSignals.get(fragment) == null) {
            this.mExitAnimationCancellationSignals.put(fragment, new HashSet<>());
        }
        this.mExitAnimationCancellationSignals.get(fragment).add(c567980M9h);
    }

    public void popBackStack(String str, int i) {
        enqueueAction(new C1E9E(this, str, -1, i), false);
    }

    public boolean popBackStackImmediate(int i, int i2) {
        if (i >= 0) {
            return popBackStackImmediate(null, i, i2);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Bad id: ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    public void restoreAllState(Parcelable parcelable, C1E8O c1e8o) {
        if (this.mHost instanceof ViewModelStoreOwner) {
            throwException(new IllegalStateException("You must use restoreSaveState when your FragmentHostCallback implements ViewModelStoreOwner"));
        }
        this.mNonConfig.bl1(c1e8o);
        restoreSaveState(parcelable);
    }

    public void setExitAnimationOrder(Fragment fragment, boolean z) {
        ViewGroup fragmentContainer = getFragmentContainer(fragment);
        if (fragmentContainer != null && (fragmentContainer instanceof FragmentContainerView)) {
            ((FragmentContainerView) fragmentContainer).setDrawDisappearingViewsLast(!z);
        }
    }

    private boolean generateOpsForPendingActions(ArrayList<C2280761E8x> arrayList, ArrayList<Boolean> arrayList2) {
        synchronized (this.mPendingActions) {
            if (this.mPendingActions.isEmpty()) {
                return false;
            }
            int size = this.mPendingActions.size();
            boolean zLIZ = false;
            for (int i = 0; i < size; i++) {
                zLIZ |= this.mPendingActions.get(i).LIZ(arrayList, arrayList2);
            }
            this.mPendingActions.clear();
            QmiHandler.removeCallbacks2(this.mHost.c, this.mExecCommit);
            return zLIZ;
        }
    }

    public void enqueueAction(InterfaceC2280901E9l interfaceC2280901E9l, boolean z) {
        if (!z) {
            if (this.mHost == null) {
                if (this.mDestroyed) {
                    throw new IllegalStateException("FragmentManager has been destroyed");
                }
                throw new IllegalStateException("FragmentManager has not been attached to a host.");
            }
            checkStateLoss();
        }
        synchronized (this.mPendingActions) {
            if (this.mHost == null) {
                if (z) {
                } else {
                    throw new IllegalStateException("Activity has been destroyed");
                }
            } else {
                this.mPendingActions.add(interfaceC2280901E9l);
                scheduleCommit();
            }
        }
    }

    public Fragment getFragment(Bundle bundle, String str) {
        String string = bundle.getString(str);
        if (string == null) {
            return null;
        }
        Fragment fragmentFindActiveFragment = findActiveFragment(string);
        if (fragmentFindActiveFragment == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Fragment no longer exists for key ");
            sb.append(str);
            sb.append(": unique id ");
            sb.append(string);
            throwException(new IllegalStateException(StringBuilderCache.release(sb)));
        }
        return fragmentFindActiveFragment;
    }

    public void popBackStack(int i, int i2) {
        if (i >= 0) {
            enqueueAction(new C1E9E(this, null, i, i2), false);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Bad id: ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    public void removeCancellationSignal(Fragment fragment, C567980M9h c567980M9h) throws Exception {
        HashSet<C567980M9h> hashSet = this.mExitAnimationCancellationSignals.get(fragment);
        if (hashSet != null && hashSet.remove(c567980M9h) && hashSet.isEmpty()) {
            this.mExitAnimationCancellationSignals.remove(fragment);
            if (fragment.mState < 5) {
                destroyFragmentView(fragment);
                moveToState(fragment);
            }
        }
    }

    public final void setFragmentResult(String str, Bundle bundle) {
        C1E9J c1e9j = this.mResultListeners.get(str);
        if (c1e9j != null) {
            if (c1e9j.LIZ.getCurrentState().isAtLeast(Lifecycle.State.STARTED)) {
                c1e9j.LIZ(bundle, str);
                return;
            }
        }
        this.mResults.put(str, bundle);
    }

    public void setMaxLifecycle(Fragment fragment, Lifecycle.State state) {
        if (fragment.equals(findActiveFragment(fragment.mWho)) && (fragment.mHost == null || fragment.mFragmentManager == this)) {
            fragment.mMaxState = state;
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Fragment ");
        sb.append(fragment);
        sb.append(" is not an active fragment of FragmentManager ");
        sb.append(this);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    public static boolean androidx_fragment_app_FragmentManager_com_bytedance_scalpel_scenemanager_lancet_common_FragmentManagerLancet_execPendingActions(FragmentManager fragmentManager, boolean z) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean zAndroidx_fragment_app_FragmentManager__execPendingActions$___twin___ = false;
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        C0WOW.LIZ(new ARunnableS157S0200000_20(atomicBoolean, fragmentManager, 0));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FragmentManagerLancet#execPendingActions find action cost: ");
        sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
        String msg = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(msg, "msg");
        try {
            zAndroidx_fragment_app_FragmentManager__execPendingActions$___twin___ = fragmentManager.androidx_fragment_app_FragmentManager__execPendingActions$___twin___(z);
        } catch (Throwable th) {
            if (th.getMessage() != null && th.getMessage().contains("android.view.View.getAlpha()")) {
                CrashlyticsWrapper.logException(th);
            } else {
                throw th;
            }
        }
        C0WOW.LIZ(new ARunnableS157S0200000_20(atomicBoolean, fragmentManager, 1));
        return zAndroidx_fragment_app_FragmentManager__execPendingActions$___twin___;
    }

    private void removeRedundantOperationsAndExecute(ArrayList<C2280761E8x> arrayList, ArrayList<Boolean> arrayList2) throws Exception {
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() == arrayList2.size()) {
            executePostponedTransaction(arrayList, arrayList2);
            int size = arrayList.size();
            int i = 0;
            int i2 = 0;
            while (i < size) {
                if (!arrayList.get(i).mReorderingAllowed) {
                    if (i2 != i) {
                        executeOpsTogether(arrayList, arrayList2, i2, i);
                    }
                    i2 = i + 1;
                    if (arrayList2.get(i).booleanValue()) {
                        while (i2 < size && arrayList2.get(i2).booleanValue() && !arrayList.get(i2).mReorderingAllowed) {
                            i2++;
                        }
                    }
                    executeOpsTogether(arrayList, arrayList2, i, i2);
                    i = i2 - 1;
                }
                i++;
            }
            if (i2 != size) {
                executeOpsTogether(arrayList, arrayList2, i2, size);
                return;
            }
            return;
        }
        throw new IllegalStateException("Internal error with the back stack records");
    }

    public boolean dispatchCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        if (this.mCurState < 1) {
            return false;
        }
        ArrayList<Fragment> arrayList = null;
        boolean z = false;
        for (Fragment fragment : this.mFragmentStore.LJFF()) {
            if (fragment != null && isParentMenuVisible(fragment) && androidx_fragment_app_Fragment_fork_by_sceneContext_performCreateOptionsMenu(fragment, menu, menuInflater)) {
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                }
                arrayList.add(fragment);
                z = true;
            }
        }
        if (this.mCreatedMenus != null) {
            for (int i = 0; i < this.mCreatedMenus.size(); i++) {
                Fragment fragment2 = this.mCreatedMenus.get(i);
                if (arrayList == null || !arrayList.contains(fragment2)) {
                    fragment2.onDestroyOptionsMenu();
                }
            }
        }
        this.mCreatedMenus = arrayList;
        return z;
    }

    public void execSingleAction(InterfaceC2280901E9l interfaceC2280901E9l, boolean z) {
        if (z && (this.mHost == null || this.mDestroyed)) {
            return;
        }
        ensureExecReady(z);
        if (interfaceC2280901E9l.LIZ(this.mTmpRecords, this.mTmpIsPop)) {
            this.mExecutingActions = true;
            try {
                removeRedundantOperationsAndExecute(this.mTmpRecords, this.mTmpIsPop);
            } finally {
                cleanupExec();
            }
        }
        updateOnBackPressedCallbackEnabled();
        doPendingDeferredStart();
        this.mFragmentStore.LIZIZ.values().removeAll(Collections.singleton(null));
    }

    private void executePostponedTransaction(ArrayList<C2280761E8x> arrayList, ArrayList<Boolean> arrayList2) throws Exception {
        int iIndexOf;
        int iIndexOf2;
        ArrayList<C1E98> arrayList3 = this.mPostponedTransactions;
        if (arrayList3 != null) {
            int size = arrayList3.size();
            int i = 0;
            while (i < size) {
                C1E98 c1e98 = this.mPostponedTransactions.get(i);
                if (arrayList != null && !c1e98.LIZ && (iIndexOf2 = arrayList.indexOf(c1e98.LIZIZ)) != -1 && arrayList2 != null && arrayList2.get(iIndexOf2).booleanValue()) {
                    this.mPostponedTransactions.remove(i);
                    i--;
                    size--;
                    c1e98.LIZIZ.LIZ.completeExecute(c1e98.LIZIZ, c1e98.LIZ, false, false);
                } else if (c1e98.LIZJ == 0 || (arrayList != null && c1e98.LIZIZ.LJII(arrayList, 0, arrayList.size()))) {
                    this.mPostponedTransactions.remove(i);
                    i--;
                    size--;
                    if (arrayList != null && !c1e98.LIZ && (iIndexOf = arrayList.indexOf(c1e98.LIZIZ)) != -1 && arrayList2 != null && arrayList2.get(iIndexOf).booleanValue()) {
                        c1e98.LIZIZ.LIZ.completeExecute(c1e98.LIZIZ, c1e98.LIZ, false, false);
                    } else {
                        c1e98.LIZ();
                    }
                }
                i++;
            }
        }
    }

    public void moveToState(int i, boolean z) throws Exception {
        C1E92<?> c1e92;
        if (this.mHost == null && i != -1) {
            throw new IllegalStateException("No activity");
        }
        if (!z && i == this.mCurState) {
            return;
        }
        this.mCurState = i;
        if (USE_STATE_MANAGER) {
            C2280781E8z c2280781E8z = this.mFragmentStore;
            Iterator<Fragment> it = c2280781E8z.LIZ.iterator();
            while (it.hasNext()) {
                C2280751E8w c2280751E8w = c2280781E8z.LIZIZ.get(it.next().mWho);
                if (c2280751E8w != null) {
                    c2280751E8w.LJIIJJI();
                }
            }
            for (C2280751E8w c2280751E8w2 : c2280781E8z.LIZIZ.values()) {
                if (c2280751E8w2 != null) {
                    c2280751E8w2.LJIIJJI();
                    Fragment fragment = c2280751E8w2.LIZJ;
                    if (fragment.mRemoving && !fragment.isInBackStack()) {
                        c2280781E8z.LJII(c2280751E8w2);
                    }
                }
            }
        } else {
            Iterator<Fragment> it2 = this.mFragmentStore.LJFF().iterator();
            while (it2.hasNext()) {
                moveFragmentToExpectedState(it2.next());
            }
            Iterator it3 = ((ArrayList) this.mFragmentStore.LIZLLL()).iterator();
            while (it3.hasNext()) {
                C2280751E8w c2280751E8w3 = (C2280751E8w) it3.next();
                Fragment fragment2 = c2280751E8w3.LIZJ;
                if (!fragment2.mIsNewlyAdded) {
                    moveFragmentToExpectedState(fragment2);
                }
                if (fragment2.mRemoving && !fragment2.isInBackStack()) {
                    this.mFragmentStore.LJII(c2280751E8w3);
                }
            }
        }
        startPendingDeferredFragments();
        if (this.mNeedMenuInvalidate && (c1e92 = this.mHost) != null && this.mCurState == 7) {
            c1e92.LJIIIZ();
            this.mNeedMenuInvalidate = false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0170  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void androidx_fragment_app_FragmentManager__moveToState$___twin___(final androidx.fragment.app.Fragment r14, int r15) {
        /*
            Method dump skipped, instructions count: 374
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.FragmentManager.androidx_fragment_app_FragmentManager__moveToState$___twin___(androidx.fragment.app.Fragment, int):void");
    }

    public void launchRequestPermissions(Fragment fragment, String[] strArr, int i) {
        if (this.mRequestPermissions != null) {
            this.mLaunchedFragments.addLast(new LaunchedFragmentInfo(fragment.mWho, i));
            this.mRequestPermissions.launch(strArr);
            return;
        }
        this.mHost.getClass();
    }

    private Set<SpecialEffectsController> collectChangedControllers(ArrayList<C2280761E8x> arrayList, int i, int i2) {
        ViewGroup viewGroup;
        HashSet hashSet = new HashSet();
        while (i < i2) {
            Iterator<C1E9B> it = arrayList.get(i).mOps.iterator();
            while (it.hasNext()) {
                Fragment fragment = it.next().LIZIZ;
                if (fragment != null && (viewGroup = fragment.mContainer) != null) {
                    hashSet.add(SpecialEffectsController.LJI(viewGroup, getSpecialEffectsControllerFactory()));
                }
            }
            i++;
        }
        return hashSet;
    }

    public void putFragment(Bundle bundle, String str, Fragment fragment) {
        if (fragment.mFragmentManager != this) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Fragment ");
            sb.append(fragment);
            sb.append(" is not currently in the FragmentManager");
            throwException(new IllegalStateException(StringBuilderCache.release(sb)));
        }
        bundle.putString(str, fragment.mWho);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.1E99, androidx.lifecycle.LifecycleObserver] */
    public final void setFragmentResultListener(final String str, LifecycleOwner lifecycleOwner, final FragmentResultListener fragmentResultListener) {
        final Lifecycle lifecycle = lifecycleOwner.getLifecycle();
        if (lifecycle.getCurrentState() == Lifecycle.State.DESTROYED) {
            return;
        }
        ?? r2 = new LifecycleEventObserver() { // from class: X.1E99
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                Bundle bundle;
                if (event == Lifecycle.Event.ON_START && (bundle = this.d.mResults.get(str)) != null) {
                    fragmentResultListener.LIZ(bundle, str);
                    this.d.clearFragmentResult(str);
                }
                if (event == Lifecycle.Event.ON_DESTROY) {
                    lifecycle.removeObserver(this);
                    this.d.mResultListeners.remove(str);
                }
            }
        };
        lifecycle.addObserver(r2);
        C1E9J c1e9jPut = this.mResultListeners.put(str, new C1E9J(lifecycle, fragmentResultListener, r2));
        if (c1e9jPut != null) {
            c1e9jPut.LIZ.removeObserver(c1e9jPut.LIZJ);
        }
    }

    private boolean popBackStackImmediate(String str, int i, int i2) {
        execPendingActions(false);
        ensureExecReady(true);
        Fragment fragment = this.mPrimaryNav;
        if (fragment != null && i < 0 && str == null && fragment.getChildFragmentManager().popBackStackImmediate()) {
            return true;
        }
        boolean zPopBackStackState = popBackStackState(this.mTmpRecords, this.mTmpIsPop, str, i, i2);
        if (zPopBackStackState) {
            this.mExecutingActions = true;
            try {
                removeRedundantOperationsAndExecute(this.mTmpRecords, this.mTmpIsPop);
            } finally {
                cleanupExec();
            }
        }
        updateOnBackPressedCallbackEnabled();
        doPendingDeferredStart();
        this.mFragmentStore.LIZIZ.values().removeAll(Collections.singleton(null));
        return zPopBackStackState;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00a5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void androidx_fragment_app_FragmentManager_com_ss_android_ugc_aweme_lancet_TryFixFragmentManagerCrashLancet_moveToState(androidx.fragment.app.FragmentManager r6, androidx.fragment.app.Fragment r7, int r8) throws java.lang.Exception {
        /*
            com.bytedance.ies.abmock.ABManager r4 = com.bytedance.ies.abmock.ABManager.getInstance()     // Catch: java.lang.Exception -> L37
            java.lang.String r3 = "douyin_refined_boost_ab"
            r2 = 31744(0x7c00, float:4.4483E-41)
            r1 = 0
            r0 = 1
            int r0 = r4.getIntValue(r0, r3, r2, r1)     // Catch: java.lang.Exception -> L37
            r0 = r0 & 4
            if (r0 == 0) goto L33
            com.bytedance.ies.abmock.ABManager r0 = com.bytedance.ies.abmock.ABManager.getInstance()     // Catch: java.lang.Exception -> L37
            r1 = 1
            java.lang.String r2 = "douyin_framework_perflock_control_ab"
            r3 = 31744(0x7c00, float:4.4483E-41)
            java.lang.Class<X.1ECV> r4 = X.C1ECV.class
            r5 = 0
            java.lang.Object r1 = r0.getValueSafely(r1, r2, r3, r4, r5)     // Catch: java.lang.Exception -> L37
            X.1ECV r1 = (X.C1ECV) r1     // Catch: java.lang.Exception -> L37
            if (r1 == 0) goto L33
            boolean r0 = r1.LIZ     // Catch: java.lang.Exception -> L37
            if (r0 == 0) goto L33
            int r2 = r1.LIZIZ     // Catch: java.lang.Exception -> L37
            java.lang.String r1 = r1.LIZJ     // Catch: java.lang.Exception -> L37
            r0 = 50
            com.bytedance.sysoptimizer.perflock.PerfLockBooster.boostByFrameworkPerfLock(r5, r2, r1, r0)     // Catch: java.lang.Exception -> L37
        L33:
            r6.androidx_fragment_app_FragmentManager__moveToState$___twin___(r7, r8)     // Catch: java.lang.Exception -> L37
            return
        L37:
            r6 = move-exception
            java.lang.String r4 = ""
            if (r7 == 0) goto L3d
            goto L3f
        L3d:
            r5 = r4
            goto L47
        L3f:
            java.lang.Class r0 = r7.getClass()     // Catch: java.lang.Exception -> L99
            java.lang.String r5 = r0.getName()     // Catch: java.lang.Exception -> L99
        L47:
            com.bytedance.ies.ugc.appcontext.AppMonitor r0 = com.bytedance.ies.ugc.appcontext.AppMonitor.INSTANCE     // Catch: java.lang.Exception -> L99
            android.app.Activity r0 = r0.getCurrentActivity()     // Catch: java.lang.Exception -> L99
            if (r0 == 0) goto L97
            java.lang.Class r0 = r0.getClass()     // Catch: java.lang.Exception -> L99
            java.lang.String r3 = r0.getName()     // Catch: java.lang.Exception -> L99
        L57:
            com.ss.android.ugc.aweme.app.event.EventJsonBuilder r2 = com.ss.android.ugc.aweme.app.event.EventJsonBuilder.newBuilder()     // Catch: java.lang.Exception -> L99
            java.lang.String r0 = "fragmentname"
            r2.addValuePair(r0, r5)     // Catch: java.lang.Exception -> L99
            java.lang.String r1 = "newState"
            java.lang.Integer r0 = java.lang.Integer.valueOf(r8)     // Catch: java.lang.Exception -> L99
            r2.addValuePair(r1, r0)     // Catch: java.lang.Exception -> L99
            java.lang.String r0 = "currentActivity"
            r2.addValuePair(r0, r3)     // Catch: java.lang.Exception -> L99
            java.lang.String r1 = "errorMsg"
            java.lang.String r0 = android.util.Log.getStackTraceString(r6)     // Catch: java.lang.Exception -> L99
            r2.addValuePair(r1, r0)     // Catch: java.lang.Exception -> L99
            org.json.JSONObject r0 = r2.build()     // Catch: java.lang.Exception -> L99
            java.lang.String r3 = "fragment_crash_log"
            com.ss.android.ugc.aweme.app.event.EventJsonBuilder r2 = com.ss.android.ugc.aweme.app.event.EventJsonBuilder.newBuilder()     // Catch: java.lang.Exception -> L99
            java.lang.String r1 = "errorDesc"
            java.lang.String r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r0)     // Catch: java.lang.Exception -> L99
            r2.addValuePair(r1, r0)     // Catch: java.lang.Exception -> L99
            java.lang.String r0 = "fragment_name"
            r2.addValuePair(r0, r5)     // Catch: java.lang.Exception -> L99
            org.json.JSONObject r0 = r2.build()     // Catch: java.lang.Exception -> L99
            X.C1271630j5S.monitorCommonLog(r3, r4, r0)     // Catch: java.lang.Exception -> L99
            goto L99
        L97:
            r3 = r4
            goto L57
        L99:
            java.util.List<java.lang.Class> r0 = com.ss.android.ugc.aweme.lancet.TryFixFragmentManagerCrashLancet.WHITE_LIST
            java.util.Iterator r1 = r0.iterator()
        L9f:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto Lb2
            java.lang.Object r0 = r1.next()
            java.lang.Class r0 = (java.lang.Class) r0
            boolean r0 = r0.isInstance(r7)
            if (r0 == 0) goto L9f
            return
        Lb2:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.FragmentManager.androidx_fragment_app_FragmentManager_com_ss_android_ugc_aweme_lancet_TryFixFragmentManagerCrashLancet_moveToState(androidx.fragment.app.FragmentManager, androidx.fragment.app.Fragment, int):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void attachController(C1E92<?> c1e92, AbstractC2258381DKv abstractC2258381DKv, final Fragment fragment) {
        String strRelease;
        if (this.mHost == null) {
            this.mHost = c1e92;
            this.mContainer = abstractC2258381DKv;
            this.mParent = fragment;
            if (fragment != null) {
                addFragmentOnAttachListener(new InterfaceC790590Ut4() { // from class: X.1E9z
                    @Override // X.InterfaceC790590Ut4
                    public final void LJI(Fragment fragment2, FragmentManager fragmentManager) {
                        fragment.onAttachFragment(fragment2);
                    }
                });
            } else if (c1e92 instanceof InterfaceC790590Ut4) {
                addFragmentOnAttachListener((InterfaceC790590Ut4) c1e92);
            }
            if (this.mParent != null) {
                updateOnBackPressedCallbackEnabled();
            }
            if (c1e92 instanceof OnBackPressedDispatcherOwner) {
                OnBackPressedDispatcherOwner onBackPressedDispatcherOwner = (OnBackPressedDispatcherOwner) c1e92;
                OnBackPressedDispatcher onBackPressedDispatcher = onBackPressedDispatcherOwner.getOnBackPressedDispatcher();
                this.mOnBackPressedDispatcher = onBackPressedDispatcher;
                LifecycleOwner lifecycleOwner = onBackPressedDispatcherOwner;
                if (fragment != null) {
                    lifecycleOwner = fragment;
                }
                onBackPressedDispatcher.addCallback(lifecycleOwner, this.mOnBackPressedCallback);
            }
            if (fragment != null) {
                this.mNonConfig = fragment.mFragmentManager.getChildNonConfig(fragment);
            } else if (c1e92 instanceof ViewModelStoreOwner) {
                this.mNonConfig = (C1E8V) new ViewModelProvider(((ViewModelStoreOwner) c1e92).getViewModelStore(), C1E8V.h).get(C1E8V.class);
            } else {
                this.mNonConfig = new C1E8V(false);
            }
            this.mNonConfig.g = isStateSaved();
            this.mFragmentStore.LIZJ = this.mNonConfig;
            Object obj = this.mHost;
            if (obj instanceof ActivityResultRegistryOwner) {
                C1E8X activityResultRegistry = ((ActivityResultRegistryOwner) obj).getActivityResultRegistry();
                if (fragment != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(fragment.mWho);
                    sb.append(Constants.COLON_SEPARATOR);
                    strRelease = StringBuilderCache.release(sb);
                } else {
                    strRelease = "";
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("FragmentManager:");
                sb2.append(strRelease);
                String strRelease2 = StringBuilderCache.release(sb2);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(strRelease2);
                sb3.append("StartActivityForResult");
                this.mStartActivityForResult = activityResultRegistry.LJ(StringBuilderCache.release(sb3), new ActivityResultContracts$StartActivityForResult(), new ActivityResultCallback<ActivityResult>() { // from class: X.1E97
                    public AsyncContext _async_context;

                    @Override // androidx.activity.result.ActivityResultCallback
                    public final void onActivityResult(ActivityResult activityResult) {
                        ActivityResult activityResult2 = activityResult;
                        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                        try {
                            FragmentManager.LaunchedFragmentInfo launchedFragmentInfoPollFirst = this.LIZ.mLaunchedFragments.pollFirst();
                            if (launchedFragmentInfoPollFirst != null) {
                                String str = launchedFragmentInfoPollFirst.a;
                                int i = launchedFragmentInfoPollFirst.b;
                                Fragment fragmentLIZJ = this.LIZ.mFragmentStore.LIZJ(str);
                                if (fragmentLIZJ != null) {
                                    fragmentLIZJ.onActivityResult(i, activityResult2.getResultCode(), activityResult2.getData());
                                }
                            }
                        } finally {
                            CallbackContextCarrier.restore(zReplay);
                        }
                    }
                });
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(strRelease2);
                sb4.append("StartIntentSenderForResult");
                this.mStartIntentSenderForResult = activityResultRegistry.LJ(StringBuilderCache.release(sb4), new ActivityResultContract<IntentSenderRequest, ActivityResult>() { // from class: X.1E8f
                    @Override // androidx.activity.result.contract.ActivityResultContract
                    public final ActivityResult LIZJ(int i, Intent intent) {
                        return new ActivityResult(i, intent);
                    }

                    @Override // androidx.activity.result.contract.ActivityResultContract
                    public final Intent LIZ(ComponentActivity componentActivity, Object obj2) {
                        Bundle bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra;
                        IntentSenderRequest intentSenderRequest = (IntentSenderRequest) obj2;
                        Intent intent = new Intent("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST");
                        Intent intent2 = intentSenderRequest.b;
                        if (intent2 != null && (bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra = GlobalProxyLancet.com_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra(intent2, "androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) != null) {
                            intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra);
                            intent2.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
                            if (intent2.getBooleanExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", false)) {
                                IntentSender intentSender = intentSenderRequest.a;
                                C2280641E8l c2280641E8l = new C2280641E8l(intentSender);
                                c2280641E8l.LIZ = null;
                                int i = intentSenderRequest.d;
                                int i2 = intentSenderRequest.c;
                                c2280641E8l.LIZJ = i;
                                c2280641E8l.LIZIZ = i2;
                                intentSenderRequest = new IntentSenderRequest(intentSender, c2280641E8l.LIZ, c2280641E8l.LIZIZ, c2280641E8l.LIZJ);
                            }
                        }
                        intent.putExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", intentSenderRequest);
                        FragmentManager.isLoggingEnabled(2);
                        return intent;
                    }
                }, new ActivityResultCallback<ActivityResult>() { // from class: X.1E96
                    public AsyncContext _async_context;

                    @Override // androidx.activity.result.ActivityResultCallback
                    public final void onActivityResult(ActivityResult activityResult) {
                        ActivityResult activityResult2 = activityResult;
                        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                        try {
                            FragmentManager.LaunchedFragmentInfo launchedFragmentInfoPollFirst = this.LIZ.mLaunchedFragments.pollFirst();
                            if (launchedFragmentInfoPollFirst != null) {
                                String str = launchedFragmentInfoPollFirst.a;
                                int i = launchedFragmentInfoPollFirst.b;
                                Fragment fragmentLIZJ = this.LIZ.mFragmentStore.LIZJ(str);
                                if (fragmentLIZJ != null) {
                                    fragmentLIZJ.onActivityResult(i, activityResult2.getResultCode(), activityResult2.getData());
                                }
                            }
                        } finally {
                            CallbackContextCarrier.restore(zReplay);
                        }
                    }
                });
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append(strRelease2);
                sb5.append("RequestPermissions");
                this.mRequestPermissions = activityResultRegistry.LJ(StringBuilderCache.release(sb5), new ActivityResultContract<String[], Map<String, Boolean>>() { // from class: androidx.activity.result.contract.ActivityResultContracts$RequestMultiplePermissions
                    public static final /* synthetic */ int LIZ = 0;

                    @Override // androidx.activity.result.contract.ActivityResultContract
                    public final Intent LIZ(ComponentActivity context, Object obj2) {
                        String[] input = (String[]) obj2;
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(input, "input");
                        Intent intentPutExtra = new Intent("androidx.activity.result.contract.action.REQUEST_PERMISSIONS").putExtra("androidx.activity.result.contract.extra.PERMISSIONS", input);
                        Intrinsics.checkNotNullExpressionValue(intentPutExtra, "Intent(ACTION_REQUEST_PE…EXTRA_PERMISSIONS, input)");
                        return intentPutExtra;
                    }

                    @Override // androidx.activity.result.contract.ActivityResultContract
                    public final C1781740wMD LIZIZ(ComponentActivity context, Object obj2) {
                        String[] input = (String[]) obj2;
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(input, "input");
                        if (input.length == 0) {
                            return new C1781740wMD(MapsKt__MapsKt.emptyMap());
                        }
                        for (String str : input) {
                            if (ContextCompat.checkSelfPermission(context, str) != 0) {
                                return null;
                            }
                        }
                        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(input.length), 16));
                        for (String str2 : input) {
                            Pair pair = TuplesKt.to(str2, Boolean.TRUE);
                            linkedHashMap.put(pair.getFirst(), pair.getSecond());
                        }
                        return new C1781740wMD(linkedHashMap);
                    }

                    @Override // androidx.activity.result.contract.ActivityResultContract
                    public final Map<String, Boolean> LIZJ(int i, Intent intent) {
                        boolean z;
                        if (i != -1) {
                            return MapsKt__MapsKt.emptyMap();
                        }
                        if (intent == null) {
                            return MapsKt__MapsKt.emptyMap();
                        }
                        String[] stringArrayExtra = intent.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
                        int[] intArrayExtra = intent.getIntArrayExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS");
                        if (intArrayExtra != null && stringArrayExtra != null) {
                            ArrayList arrayList = new ArrayList(intArrayExtra.length);
                            for (int i2 : intArrayExtra) {
                                if (i2 == 0) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                arrayList.add(Boolean.valueOf(z));
                            }
                            return MapsKt__MapsKt.toMap(CollectionsKt___CollectionsKt.zip(ArraysKt___ArraysKt.filterNotNull(stringArrayExtra), arrayList));
                        }
                        return MapsKt__MapsKt.emptyMap();
                    }
                }, new ActivityResultCallback<Map<String, Boolean>>() { // from class: X.1E90
                    public AsyncContext _async_context;

                    @Override // androidx.activity.result.ActivityResultCallback
                    public final void onActivityResult(Map<String, Boolean> map) {
                        Map<String, Boolean> map2 = map;
                        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                        try {
                            LIZ(map2);
                        } finally {
                            CallbackContextCarrier.restore(zReplay);
                        }
                    }

                    public final void LIZ(Map<String, Boolean> map) {
                        int i;
                        String[] strArr = (String[]) map.keySet().toArray(new String[0]);
                        ArrayList arrayList = new ArrayList(map.values());
                        int[] iArr = new int[arrayList.size()];
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            if (((Boolean) arrayList.get(i2)).booleanValue()) {
                                i = 0;
                            } else {
                                i = -1;
                            }
                            iArr[i2] = i;
                        }
                        FragmentManager.LaunchedFragmentInfo launchedFragmentInfoPollFirst = this.LIZ.mLaunchedFragments.pollFirst();
                        if (launchedFragmentInfoPollFirst == null) {
                            return;
                        }
                        String str = launchedFragmentInfoPollFirst.a;
                        int i3 = launchedFragmentInfoPollFirst.b;
                        Fragment fragmentLIZJ = this.LIZ.mFragmentStore.LIZJ(str);
                        if (fragmentLIZJ == null) {
                            return;
                        }
                        fragmentLIZJ.onRequestPermissionsResult(i3, strArr, iArr);
                    }
                });
                return;
            }
            return;
        }
        throw new IllegalStateException("Already attached");
    }

    public static void executeOps(ArrayList<C2280761E8x> arrayList, ArrayList<Boolean> arrayList2, int i, int i2) {
        while (i < i2) {
            C2280761E8x c2280761E8x = arrayList.get(i);
            boolean z = true;
            if (arrayList2.get(i).booleanValue()) {
                c2280761E8x.LIZIZ(-1);
                if (i != i2 - 1) {
                    z = false;
                }
                c2280761E8x.LJFF(z);
            } else {
                c2280761E8x.LIZIZ(1);
                c2280761E8x.LJ();
            }
            i++;
        }
    }

    public void launchStartActivityForResult(Fragment fragment, Intent intent, int i, Bundle bundle) {
        if (this.mStartActivityForResult != null) {
            this.mLaunchedFragments.addLast(new LaunchedFragmentInfo(fragment.mWho, i));
            if (intent != null && bundle != null) {
                intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundle);
            }
            this.mStartActivityForResult.launch(intent);
            return;
        }
        C1E92<?> c1e92 = this.mHost;
        if (i == -1) {
            ContextCompat.startActivity(c1e92.b, intent, bundle);
        } else {
            c1e92.getClass();
            throw new IllegalStateException("Starting activity with a requestCode requires a FragmentActivity host");
        }
    }

    public void completeExecute(C2280761E8x c2280761E8x, boolean z, boolean z2, boolean z3) throws Exception {
        if (z) {
            c2280761E8x.LJFF(z3);
        } else {
            c2280761E8x.LJ();
        }
        ArrayList arrayList = new ArrayList(1);
        ArrayList arrayList2 = new ArrayList(1);
        arrayList.add(c2280761E8x);
        arrayList2.add(Boolean.valueOf(z));
        if (z2 && this.mCurState >= 1) {
            C1E9P.LJIIL(this.mHost.b, this.mContainer, arrayList, arrayList2, 0, 1, true, this.mFragmentTransitionCallback);
        }
        if (z3) {
            moveToState(this.mCurState, true);
        }
        Iterator it = ((ArrayList) this.mFragmentStore.LJ()).iterator();
        while (it.hasNext()) {
            Fragment fragment = (Fragment) it.next();
            if (fragment != null && fragment.mView != null && fragment.mIsNewlyAdded && c2280761E8x.LJI(fragment.mContainerId)) {
                float f = fragment.mPostponedAlpha;
                if (f > 0.0f) {
                    fragment.mView.setAlpha(f);
                }
                if (z3) {
                    fragment.mPostponedAlpha = 0.0f;
                } else {
                    fragment.mPostponedAlpha = -1.0f;
                    fragment.mIsNewlyAdded = false;
                }
            }
        }
    }

    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int size;
        int size2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("    ");
        String strRelease = StringBuilderCache.release(sb);
        C2280781E8z c2280781E8z = this.mFragmentStore;
        c2280781E8z.getClass();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str);
        sb2.append("    ");
        String strRelease2 = StringBuilderCache.release(sb2);
        if (!c2280781E8z.LIZIZ.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (C2280751E8w c2280751E8w : c2280781E8z.LIZIZ.values()) {
                printWriter.print(str);
                if (c2280751E8w != null) {
                    Fragment fragment = c2280751E8w.LIZJ;
                    printWriter.println(fragment);
                    fragment.dump(strRelease2, fileDescriptor, printWriter, strArr);
                } else {
                    printWriter.println("null");
                }
            }
        }
        int size3 = c2280781E8z.LIZ.size();
        int i = 0;
        if (size3 > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            int i2 = 0;
            do {
                Fragment fragment2 = c2280781E8z.LIZ.get(i2);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i2);
                printWriter.print(": ");
                printWriter.println(fragment2.toString());
                i2++;
            } while (i2 < size3);
        }
        ArrayList<Fragment> arrayList = this.mCreatedMenus;
        if (arrayList != null && (size2 = arrayList.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            int i3 = 0;
            do {
                Fragment fragment3 = this.mCreatedMenus.get(i3);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i3);
                printWriter.print(": ");
                printWriter.println(fragment3.toString());
                i3++;
            } while (i3 < size2);
        }
        ArrayList<C2280761E8x> arrayList2 = this.mBackStack;
        if (arrayList2 != null && (size = arrayList2.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            int i4 = 0;
            do {
                C2280761E8x c2280761E8x = this.mBackStack.get(i4);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i4);
                printWriter.print(": ");
                printWriter.println(c2280761E8x.toString());
                c2280761E8x.LIZLLL(strRelease, printWriter, true);
                i4++;
            } while (i4 < size);
        }
        printWriter.print(str);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("Back Stack Index: ");
        sb3.append(this.mBackStackIndex.get());
        printWriter.println(StringBuilderCache.release(sb3));
        synchronized (this.mPendingActions) {
            int size4 = this.mPendingActions.size();
            if (size4 > 0) {
                printWriter.print(str);
                printWriter.println("Pending Actions:");
                do {
                    Object obj = (InterfaceC2280901E9l) this.mPendingActions.get(i);
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(i);
                    printWriter.print(": ");
                    printWriter.println(obj);
                    i++;
                } while (i < size4);
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mHost=");
        printWriter.println(this.mHost);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.mContainer);
        if (this.mParent != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.mParent);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.mCurState);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.mStateSaved);
        printWriter.print(" mStopped=");
        printWriter.print(this.mStopped);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.mDestroyed);
        if (this.mNeedMenuInvalidate) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.mNeedMenuInvalidate);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0132  */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void executeOpsTogether(java.util.ArrayList<X.C2280761E8x> r27, java.util.ArrayList<java.lang.Boolean> r28, int r29, int r30) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 706
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.FragmentManager.executeOpsTogether(java.util.ArrayList, java.util.ArrayList, int, int):void");
    }

    private int postponePostponableTransactions(ArrayList<C2280761E8x> arrayList, ArrayList<Boolean> arrayList2, int i, int i2, RenamedArraySet<Fragment> renamedArraySet) throws Exception {
        int i3 = i2;
        for (int i4 = i2 - 1; i4 >= i; i4--) {
            C2280761E8x c2280761E8x = arrayList.get(i4);
            boolean zBooleanValue = arrayList2.get(i4).booleanValue();
            int i5 = 0;
            while (true) {
                if (i5 >= c2280761E8x.mOps.size()) {
                    break;
                }
                if (C2280761E8x.LJIIIIZZ(c2280761E8x.mOps.get(i5))) {
                    if (!c2280761E8x.LJII(arrayList, i4 + 1, i2)) {
                        if (this.mPostponedTransactions == null) {
                            this.mPostponedTransactions = new ArrayList<>();
                        }
                        C1E98 c1e98 = new C1E98(c2280761E8x, zBooleanValue);
                        this.mPostponedTransactions.add(c1e98);
                        for (int i6 = 0; i6 < c2280761E8x.mOps.size(); i6++) {
                            C1E9B c1e9b = c2280761E8x.mOps.get(i6);
                            if (C2280761E8x.LJIIIIZZ(c1e9b)) {
                                c1e9b.LIZIZ.setOnStartEnterTransitionListener(c1e98);
                            }
                        }
                        if (zBooleanValue) {
                            c2280761E8x.LJ();
                        } else {
                            c2280761E8x.LJFF(false);
                        }
                        i3--;
                        if (i4 != i3) {
                            arrayList.remove(i4);
                            arrayList.add(i3, c2280761E8x);
                        }
                        addAddedFragments(renamedArraySet);
                    }
                } else {
                    i5++;
                }
            }
        }
        return i3;
    }

    public boolean popBackStackState(ArrayList<C2280761E8x> arrayList, ArrayList<Boolean> arrayList2, String str, int i, int i2) {
        int size;
        ArrayList<C2280761E8x> arrayList3 = this.mBackStack;
        if (arrayList3 == null) {
            return false;
        }
        if (str == null && i < 0) {
            if ((i2 & 1) == 0) {
                int size2 = arrayList3.size() - 1;
                if (size2 < 0) {
                    return false;
                }
                arrayList.add(this.mBackStack.remove(size2));
                arrayList2.add(Boolean.TRUE);
                return true;
            }
            size = -1;
        } else {
            size = arrayList3.size() - 1;
            while (size >= 0) {
                C2280761E8x c2280761E8x = this.mBackStack.get(size);
                if ((str == null || !str.equals(c2280761E8x.mName)) && (i < 0 || i != c2280761E8x.LIZJ)) {
                    size--;
                } else if ((i2 & 1) != 0) {
                    while (true) {
                        size--;
                        if (size < 0) {
                            break;
                        }
                        C2280761E8x c2280761E8x2 = this.mBackStack.get(size);
                        if (str == null || !str.equals(c2280761E8x2.mName)) {
                            if (i < 0 || i != c2280761E8x2.LIZJ) {
                                break;
                            }
                        }
                    }
                }
            }
            return false;
        }
        if (size == this.mBackStack.size() - 1) {
            return false;
        }
        for (int size3 = this.mBackStack.size() - 1; size3 > size; size3--) {
            arrayList.add(this.mBackStack.remove(size3));
            arrayList2.add(Boolean.TRUE);
        }
        return true;
    }

    public void launchStartIntentSenderForResult(Fragment fragment, IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4, Bundle bundle) {
        Intent intent2 = intent;
        if (this.mStartIntentSenderForResult != null) {
            if (bundle != null) {
                if (intent2 == null) {
                    intent2 = new Intent();
                    intent2.putExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", true);
                }
                isLoggingEnabled(2);
                intent2.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundle);
            }
            C2280641E8l c2280641E8l = new C2280641E8l(intentSender);
            c2280641E8l.LIZ = intent2;
            c2280641E8l.LIZJ = i3;
            c2280641E8l.LIZIZ = i2;
            IntentSenderRequest intentSenderRequest = new IntentSenderRequest(intentSender, c2280641E8l.LIZ, c2280641E8l.LIZIZ, c2280641E8l.LIZJ);
            this.mLaunchedFragments.addLast(new LaunchedFragmentInfo(fragment.mWho, i));
            isLoggingEnabled(2);
            this.mStartIntentSenderForResult.launch(intentSenderRequest);
            return;
        }
        C1E92<?> c1e92 = this.mHost;
        if (i == -1) {
            ActivityCompat.startIntentSenderForResult(c1e92.a, intentSender, i, intent2, i2, i3, i4, bundle);
        } else {
            c1e92.getClass();
            throw new IllegalStateException("Starting intent sender with a requestCode requires a FragmentActivity host");
        }
    }
}
