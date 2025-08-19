package androidx.fragment.app;

import X.AbstractC2258381DKv;
import X.AbstractC2280941E9p;
import X.C0J1W;
import X.C0WOW;
import X.C1249320iVT;
import X.C1261570ipE;
import X.C1261610ipI;
import X.C1E8X;
import X.C1E91;
import X.C1E92;
import X.C1E98;
import X.C1EA4;
import X.C219000m9;
import X.C2276501Dwr;
import X.C389440F8p;
import X.C567490M7k;
import X.InterfaceC2269311DlG;
import Y.ARunnableS16S0110000_20;
import android.animation.Animator;
import android.app.Activity;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultCaller;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.ActivityResultRegistryOwner;
import androidx.activity.result.contract.ActivityResultContract;
import androidx.arch.core.util.Function;
import androidx.core.app.SharedElementCallback;
import androidx.core.content.ContextCompat;
import androidx.core.view.LayoutInflaterCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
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
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.service.popup.ui.AbsPopupFragment;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.legoImp.task.permissionkeeperpagercontainer.ScenePageContainer;
import com.ss.android.ugc.aweme.legoImp.task.permissionkeeperpagercontainer.ScenePageContainerNew;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes46.dex */
public class Fragment implements ComponentCallbacks, View.OnCreateContextMenuListener, LifecycleOwner, ViewModelStoreOwner, HasDefaultViewModelProviderFactory, SavedStateRegistryOwner, ActivityResultCaller {
    public static final Object USE_DEFAULT_TRANSITION = new Object();
    public boolean mAdded;
    public C1E91 mAnimationInfo;
    public Bundle mArguments;
    public int mBackStackNesting;
    public boolean mCalled;
    public FragmentManager mChildFragmentManager;
    public ViewGroup mContainer;
    public int mContainerId;
    public int mContentLayoutId;
    public ViewModelProvider.Factory mDefaultFactory;
    public boolean mDeferStart;
    public boolean mDetached;
    public int mFragmentId;
    public FragmentManager mFragmentManager;
    public boolean mFromLayout;
    public boolean mHasMenu;
    public boolean mHidden;
    public boolean mHiddenChanged;
    public C1E92<?> mHost;
    public boolean mInLayout;
    public boolean mIsCreated;
    public boolean mIsNewlyAdded;
    public Boolean mIsPrimaryNavigationFragment;
    public LayoutInflater mLayoutInflater;
    public LifecycleRegistry mLifecycleRegistry;
    public Lifecycle.State mMaxState;
    public boolean mMenuVisible;
    public final AtomicInteger mNextLocalRequestCode;
    public final ArrayList<C1EA4> mOnPreAttachedListeners;
    public Fragment mParentFragment;
    public boolean mPerformedCreateView;
    public float mPostponedAlpha;
    public Runnable mPostponedDurationRunnable;
    public boolean mRemoving;
    public boolean mRestored;
    public boolean mRetainInstance;
    public boolean mRetainInstanceChangedWhileDetached;
    public Bundle mSavedFragmentState;
    public SavedStateRegistryController mSavedStateRegistryController;
    public Boolean mSavedUserVisibleHint;
    public Bundle mSavedViewRegistryState;
    public SparseArray<Parcelable> mSavedViewState;
    public int mState;
    public String mTag;
    public Fragment mTarget;
    public int mTargetRequestCode;
    public String mTargetWho;
    public boolean mUserVisibleHint;
    public View mView;
    public C2276501Dwr mViewLifecycleOwner;
    public MutableLiveData<LifecycleOwner> mViewLifecycleOwnerLiveData;
    public String mWho;

    public void androidx_fragment_app_Fragment__onDestroy$___twin___() {
        this.mCalled = true;
    }

    public void androidx_fragment_app_Fragment__onDestroyView$___twin___() {
        this.mCalled = true;
    }

    public void androidx_fragment_app_Fragment__onHiddenChanged$___twin___(boolean z) {
    }

    public void androidx_fragment_app_Fragment__onPause$___twin___() {
        this.mCalled = true;
    }

    public void androidx_fragment_app_Fragment__onResume$___twin___() {
        this.mCalled = true;
    }

    @Override // androidx.lifecycle.HasDefaultViewModelProviderFactory
    public final /* synthetic */ CreationExtras getDefaultViewModelCreationExtras() {
        return C389440F8p.LIZIZ;
    }

    public void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "fragment");
        androidx_fragment_app_Fragment_fork_by_sceneContext_onActivityResult(i, i2, intent);
        SceneContextTracker.pop(zPush);
    }

    public void onAttachFragment(Fragment fragment) {
    }

    public boolean onContextItemSelected(MenuItem menuItem) {
        return false;
    }

    public void onCreate(Bundle bundle) {
        androidx_fragment_app_Fragment_com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_onCreate(this, bundle);
    }

    public Animation onCreateAnimation(int i, boolean z, int i2) {
        return null;
    }

    public Animator onCreateAnimator(int i, boolean z, int i2) {
        return null;
    }

    public void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
    }

    public void onDestroy() {
        androidx_fragment_app_Fragment_com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_onDestroy(this);
    }

    public void onDestroyOptionsMenu() {
    }

    public void onDestroyView() {
        androidx_fragment_app_Fragment_com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_onDestroyView(this);
    }

    public void onDetach() {
        this.mCalled = true;
    }

    public void onHiddenChanged(boolean z) {
        androidx_fragment_app_Fragment_com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_onHiddenChanged(this, z);
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        this.mCalled = true;
    }

    public void onMultiWindowModeChanged(boolean z) {
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        return false;
    }

    public void onOptionsMenuClosed(Menu menu) {
    }

    public void onPause() throws NoSuchMethodException, SecurityException {
        androidx_fragment_app_Fragment_com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_onPause(this);
    }

    public void onPictureInPictureModeChanged(boolean z) {
    }

    public void onPrepareOptionsMenu(Menu menu) {
    }

    public void onPrimaryNavigationFragmentChanged(boolean z) {
    }

    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
    }

    public void onResume() throws NoSuchMethodException, SecurityException {
        androidx_fragment_app_Fragment_com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_onResume(this);
    }

    public void onSaveInstanceState(Bundle bundle) {
    }

    public void onStart() {
        this.mCalled = true;
    }

    public void onStop() {
        this.mCalled = true;
    }

    public void onViewCreated(View view, Bundle bundle) {
    }

    public void setUserVisibleHint(boolean z) {
        androidx_fragment_app_Fragment_com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_setUserVisibleHint(this, z);
    }

    public final Bundle getArguments() {
        return this.mArguments;
    }

    public final FragmentManager getFragmentManager() {
        return this.mFragmentManager;
    }

    public final int getId() {
        return this.mFragmentId;
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public Lifecycle getLifecycle() {
        return this.mLifecycleRegistry;
    }

    public final Fragment getParentFragment() {
        return this.mParentFragment;
    }

    public final boolean getRetainInstance() {
        return this.mRetainInstance;
    }

    public final String getTag() {
        return this.mTag;
    }

    public final int getTargetRequestCode() {
        return this.mTargetRequestCode;
    }

    public boolean getUserVisibleHint() {
        return this.mUserVisibleHint;
    }

    public View getView() {
        return this.mView;
    }

    public LiveData<LifecycleOwner> getViewLifecycleOwnerLiveData() {
        return this.mViewLifecycleOwnerLiveData;
    }

    public final boolean hasOptionsMenu() {
        return this.mHasMenu;
    }

    public final boolean isDetached() {
        return this.mDetached;
    }

    public final boolean isHidden() {
        return this.mHidden;
    }

    public final boolean isInLayout() {
        return this.mInLayout;
    }

    public final boolean isRemoving() {
        return this.mRemoving;
    }

    public AbstractC2258381DKv createFragmentContainer() {
        return new AbstractC2258381DKv() { // from class: X.1DKw
            @Override // X.AbstractC2258381DKv
            public final boolean LIZIZ() {
                if (this.a.mView != null) {
                    return true;
                }
                return false;
            }

            @Override // X.AbstractC2258381DKv
            public final View LIZ(int i) {
                View view = this.a.mView;
                if (view != null) {
                    return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Fragment ");
                sb.append(this.a);
                sb.append(" does not have a view");
                throw new IllegalStateException(StringBuilderCache.release(sb));
            }
        };
    }

    public AbstractC2280941E9p getLoaderManager() {
        return AbstractC2280941E9p.LIZ(this);
    }

    @Override // androidx.savedstate.SavedStateRegistryOwner
    public final SavedStateRegistry getSavedStateRegistry() {
        return this.mSavedStateRegistryController.getSavedStateRegistry();
    }

    public final int hashCode() {
        return super.hashCode();
    }

    public final boolean isInBackStack() {
        if (this.mBackStackNesting > 0) {
            return true;
        }
        return false;
    }

    public void noteStateNotSaved() {
        this.mChildFragmentManager.noteStateNotSaved();
    }

    public void postponeEnterTransition() {
        ensureAnimationInfo().LJIL = true;
    }

    public final FragmentManager requireFragmentManager() {
        return getParentFragmentManager();
    }

    private C1E91 ensureAnimationInfo() {
        if (this.mAnimationInfo == null) {
            this.mAnimationInfo = new C1E91();
        }
        return this.mAnimationInfo;
    }

    @Override // 
    public final FragmentActivity getActivity() {
        C1E92<?> c1e92 = this.mHost;
        if (c1e92 == null) {
            return null;
        }
        return (FragmentActivity) c1e92.a;
    }

    public boolean getAllowEnterTransitionOverlap() {
        Boolean bool;
        C1E91 c1e91 = this.mAnimationInfo;
        if (c1e91 != null && (bool = c1e91.LJIIZILJ) != null) {
            return bool.booleanValue();
        }
        return true;
    }

    public boolean getAllowReturnTransitionOverlap() {
        Boolean bool;
        C1E91 c1e91 = this.mAnimationInfo;
        if (c1e91 != null && (bool = c1e91.LJIILLIIL) != null) {
            return bool.booleanValue();
        }
        return true;
    }

    public View getAnimatingAway() {
        C1E91 c1e91 = this.mAnimationInfo;
        if (c1e91 == null) {
            return null;
        }
        return c1e91.LIZ;
    }

    public Animator getAnimator() {
        C1E91 c1e91 = this.mAnimationInfo;
        if (c1e91 == null) {
            return null;
        }
        return c1e91.LIZIZ;
    }

    public Context getContext() {
        C1E92<?> c1e92 = this.mHost;
        if (c1e92 == null) {
            return null;
        }
        return c1e92.b;
    }

    public int getEnterAnim() {
        C1E91 c1e91 = this.mAnimationInfo;
        if (c1e91 == null) {
            return 0;
        }
        return c1e91.LIZLLL;
    }

    public Object getEnterTransition() {
        C1E91 c1e91 = this.mAnimationInfo;
        if (c1e91 == null) {
            return null;
        }
        return c1e91.LJIIJ;
    }

    public SharedElementCallback getEnterTransitionCallback() {
        C1E91 c1e91 = this.mAnimationInfo;
        if (c1e91 == null) {
            return null;
        }
        return c1e91.LJIJ;
    }

    public int getExitAnim() {
        C1E91 c1e91 = this.mAnimationInfo;
        if (c1e91 == null) {
            return 0;
        }
        return c1e91.LJ;
    }

    public Object getExitTransition() {
        C1E91 c1e91 = this.mAnimationInfo;
        if (c1e91 == null) {
            return null;
        }
        return c1e91.LJIIL;
    }

    public SharedElementCallback getExitTransitionCallback() {
        C1E91 c1e91 = this.mAnimationInfo;
        if (c1e91 == null) {
            return null;
        }
        return c1e91.LJIJI;
    }

    public View getFocusedView() {
        C1E91 c1e91 = this.mAnimationInfo;
        if (c1e91 == null) {
            return null;
        }
        return c1e91.LJIJJLI;
    }

    public final Object getHost() {
        C1E92<?> c1e92 = this.mHost;
        if (c1e92 == null) {
            return null;
        }
        return c1e92.LJ();
    }

    public final LayoutInflater getLayoutInflater() {
        LayoutInflater layoutInflater = this.mLayoutInflater;
        if (layoutInflater == null) {
            return performGetLayoutInflater(null);
        }
        return layoutInflater;
    }

    public int getNextTransition() {
        C1E91 c1e91 = this.mAnimationInfo;
        if (c1e91 == null) {
            return 0;
        }
        return c1e91.LJII;
    }

    public boolean getPopDirection() {
        C1E91 c1e91 = this.mAnimationInfo;
        if (c1e91 == null) {
            return false;
        }
        return c1e91.LIZJ;
    }

    public int getPopEnterAnim() {
        C1E91 c1e91 = this.mAnimationInfo;
        if (c1e91 == null) {
            return 0;
        }
        return c1e91.LJFF;
    }

    public int getPopExitAnim() {
        C1E91 c1e91 = this.mAnimationInfo;
        if (c1e91 == null) {
            return 0;
        }
        return c1e91.LJI;
    }

    public float getPostOnViewCreatedAlpha() {
        C1E91 c1e91 = this.mAnimationInfo;
        if (c1e91 == null) {
            return 1.0f;
        }
        return c1e91.LJIJJ;
    }

    public final Resources getResources() {
        return requireContext().getResources();
    }

    public Object getSharedElementEnterTransition() {
        C1E91 c1e91 = this.mAnimationInfo;
        if (c1e91 == null) {
            return null;
        }
        return c1e91.LJIILJJIL;
    }

    public ArrayList<String> getSharedElementSourceNames() {
        ArrayList<String> arrayList;
        C1E91 c1e91 = this.mAnimationInfo;
        if (c1e91 != null && (arrayList = c1e91.LJIIIIZZ) != null) {
            return arrayList;
        }
        return new ArrayList<>();
    }

    public ArrayList<String> getSharedElementTargetNames() {
        ArrayList<String> arrayList;
        C1E91 c1e91 = this.mAnimationInfo;
        if (c1e91 != null && (arrayList = c1e91.LJIIIZ) != null) {
            return arrayList;
        }
        return new ArrayList<>();
    }

    public LifecycleOwner getViewLifecycleOwner() {
        C2276501Dwr c2276501Dwr = this.mViewLifecycleOwner;
        if (c2276501Dwr != null) {
            return c2276501Dwr;
        }
        throw new IllegalStateException("Can't access the Fragment View's LifecycleOwner when getView() is null i.e., before onCreateView() or after onDestroyView()");
    }

    public final boolean isAdded() {
        if (this.mHost != null && this.mAdded) {
            return true;
        }
        return false;
    }

    public boolean isHideReplaced() {
        C1E91 c1e91 = this.mAnimationInfo;
        if (c1e91 == null) {
            return false;
        }
        return c1e91.LJJI;
    }

    public boolean isPostponed() {
        C1E91 c1e91 = this.mAnimationInfo;
        if (c1e91 == null) {
            return false;
        }
        return c1e91.LJIL;
    }

    public final boolean isResumed() {
        if (this.mState >= 7) {
            return true;
        }
        return false;
    }

    public final boolean isStateSaved() {
        FragmentManager fragmentManager = this.mFragmentManager;
        if (fragmentManager == null) {
            return false;
        }
        return fragmentManager.isStateSaved();
    }

    public void performLowMemory() {
        onLowMemory();
        this.mChildFragmentManager.dispatchLowMemory();
    }

    public void performViewCreated() {
        onViewCreated(this.mView, this.mSavedFragmentState);
        this.mChildFragmentManager.dispatchViewCreated();
    }

    private int getMinimumMaxLifecycleState() {
        Lifecycle.State state = this.mMaxState;
        if (state != Lifecycle.State.INITIALIZED && this.mParentFragment != null) {
            return Math.min(state.ordinal(), this.mParentFragment.getMinimumMaxLifecycleState());
        }
        return state.ordinal();
    }

    private void initLifecycle() {
        this.mLifecycleRegistry = new LifecycleRegistry(this);
        this.mSavedStateRegistryController = SavedStateRegistryController.create(this);
        this.mDefaultFactory = null;
    }

    private void restoreViewState() {
        FragmentManager.isLoggingEnabled(3);
        if (this.mView != null) {
            restoreViewState(this.mSavedFragmentState);
        }
        this.mSavedFragmentState = null;
    }

    public final FragmentManager getParentFragmentManager() {
        FragmentManager fragmentManager = this.mFragmentManager;
        if (fragmentManager != null) {
            return fragmentManager;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Fragment ");
        sb.append(this);
        sb.append(" not associated with a fragment manager.");
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }

    public Object getReenterTransition() {
        C1E91 c1e91 = this.mAnimationInfo;
        if (c1e91 == null) {
            return null;
        }
        Object obj = c1e91.LJIILIIL;
        if (obj == USE_DEFAULT_TRANSITION) {
            return getExitTransition();
        }
        return obj;
    }

    public Object getReturnTransition() {
        C1E91 c1e91 = this.mAnimationInfo;
        if (c1e91 == null) {
            return null;
        }
        Object obj = c1e91.LJIIJJI;
        if (obj == USE_DEFAULT_TRANSITION) {
            return getEnterTransition();
        }
        return obj;
    }

    public Object getSharedElementReturnTransition() {
        C1E91 c1e91 = this.mAnimationInfo;
        if (c1e91 == null) {
            return null;
        }
        Object obj = c1e91.LJIILL;
        if (obj == USE_DEFAULT_TRANSITION) {
            return getSharedElementEnterTransition();
        }
        return obj;
    }

    public final Fragment getTargetFragment() {
        String str;
        Fragment fragment = this.mTarget;
        if (fragment != null) {
            return fragment;
        }
        FragmentManager fragmentManager = this.mFragmentManager;
        if (fragmentManager != null && (str = this.mTargetWho) != null) {
            return fragmentManager.findActiveFragment(str);
        }
        return null;
    }

    public final boolean isMenuVisible() {
        if (this.mMenuVisible) {
            FragmentManager fragmentManager = this.mFragmentManager;
            if (fragmentManager == null || fragmentManager.isParentMenuVisible(this.mParentFragment)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean isRemovingParent() {
        Fragment parentFragment = getParentFragment();
        if (parentFragment != null) {
            if (parentFragment.isRemoving() || parentFragment.isRemovingParent()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public void performPrimaryNavigationFragmentChanged() {
        boolean zIsPrimaryNavigation = this.mFragmentManager.isPrimaryNavigation(this);
        Boolean bool = this.mIsPrimaryNavigationFragment;
        if (bool == null || bool.booleanValue() != zIsPrimaryNavigation) {
            this.mIsPrimaryNavigationFragment = Boolean.valueOf(zIsPrimaryNavigation);
            onPrimaryNavigationFragmentChanged(zIsPrimaryNavigation);
            this.mChildFragmentManager.dispatchPrimaryNavigationFragmentChanged();
        }
    }

    public String generateActivityResultKey() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fragment_");
        sb.append(this.mWho);
        sb.append("_rq#");
        sb.append(this.mNextLocalRequestCode.getAndIncrement());
        return StringBuilderCache.release(sb);
    }

    public final FragmentManager getChildFragmentManager() {
        if (this.mHost != null) {
            return this.mChildFragmentManager;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Fragment ");
        sb.append(this);
        sb.append(" has not been attached yet.");
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x001c, code lost:
    
        androidx.fragment.app.FragmentManager.isLoggingEnabled(3);
     */
    @Override // androidx.lifecycle.HasDefaultViewModelProviderFactory
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public androidx.lifecycle.ViewModelProvider.Factory getDefaultViewModelProviderFactory() {
        /*
            r3 = this;
            androidx.fragment.app.FragmentManager r0 = r3.mFragmentManager
            if (r0 == 0) goto L37
            androidx.lifecycle.ViewModelProvider$Factory r0 = r3.mDefaultFactory
            if (r0 != 0) goto L2b
            android.content.Context r0 = r3.requireContext()
            android.content.Context r2 = r0.getApplicationContext()
        L10:
            boolean r0 = r2 instanceof android.content.ContextWrapper
            if (r0 == 0) goto L35
            boolean r0 = r2 instanceof android.app.Application
            if (r0 == 0) goto L2e
            android.app.Application r2 = (android.app.Application) r2
            if (r2 != 0) goto L20
        L1c:
            r0 = 3
            androidx.fragment.app.FragmentManager.isLoggingEnabled(r0)
        L20:
            androidx.lifecycle.SavedStateViewModelFactory r1 = new androidx.lifecycle.SavedStateViewModelFactory
            android.os.Bundle r0 = r3.getArguments()
            r1.<init>(r2, r3, r0)
            r3.mDefaultFactory = r1
        L2b:
            androidx.lifecycle.ViewModelProvider$Factory r0 = r3.mDefaultFactory
            return r0
        L2e:
            android.content.ContextWrapper r2 = (android.content.ContextWrapper) r2
            android.content.Context r2 = r2.getBaseContext()
            goto L10
        L35:
            r2 = 0
            goto L1c
        L37:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "Can't access ViewModels from detached fragment"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.Fragment.getDefaultViewModelProviderFactory():androidx.lifecycle.ViewModelProvider$Factory");
    }

    @Override // androidx.lifecycle.ViewModelStoreOwner
    public ViewModelStore getViewModelStore() {
        if (this.mFragmentManager != null) {
            if (getMinimumMaxLifecycleState() != Lifecycle.State.INITIALIZED.ordinal()) {
                return this.mFragmentManager.getViewModelStore(this);
            }
            throw new IllegalStateException("Calling getViewModelStore() before a Fragment reaches onCreate() when using setMaxLifecycle(INITIALIZED) is not supported");
        }
        throw new IllegalStateException("Can't access ViewModels from detached fragment");
    }

    public void initState() {
        initLifecycle();
        this.mWho = UUID.randomUUID().toString();
        this.mAdded = false;
        this.mRemoving = false;
        this.mFromLayout = false;
        this.mInLayout = false;
        this.mRestored = false;
        this.mBackStackNesting = 0;
        this.mFragmentManager = null;
        this.mChildFragmentManager = new FragmentManagerImpl();
        this.mHost = null;
        this.mFragmentId = 0;
        this.mContainerId = 0;
        this.mTag = null;
        this.mHidden = false;
        this.mDetached = false;
    }

    public final boolean isVisible() {
        View view;
        if (isAdded() && !isHidden() && (view = this.mView) != null && view.getWindowToken() != null && this.mView.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public void performDestroy() {
        this.mChildFragmentManager.dispatchDestroy();
        this.mLifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_DESTROY);
        this.mState = 0;
        this.mCalled = false;
        this.mIsCreated = false;
        onDestroy();
        if (this.mCalled) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Fragment ");
        sb.append(this);
        sb.append(" did not call through to super.onDestroy()");
        throw new SuperNotCalledException(StringBuilderCache.release(sb));
    }

    public void performDetach() {
        this.mState = -1;
        this.mCalled = false;
        onDetach();
        this.mLayoutInflater = null;
        if (this.mCalled) {
            if (!this.mChildFragmentManager.isDestroyed()) {
                this.mChildFragmentManager.dispatchDestroy();
                this.mChildFragmentManager = new FragmentManagerImpl();
                return;
            }
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Fragment ");
        sb.append(this);
        sb.append(" did not call through to super.onDetach()");
        throw new SuperNotCalledException(StringBuilderCache.release(sb));
    }

    public void performPause() throws NoSuchMethodException, SecurityException {
        this.mChildFragmentManager.dispatchPause();
        if (this.mView != null) {
            this.mViewLifecycleOwner.LIZ(Lifecycle.Event.ON_PAUSE);
        }
        this.mLifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_PAUSE);
        this.mState = 6;
        this.mCalled = false;
        onPause();
        if (this.mCalled) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Fragment ");
        sb.append(this);
        sb.append(" did not call through to super.onPause()");
        throw new SuperNotCalledException(StringBuilderCache.release(sb));
    }

    public void performStop() {
        this.mChildFragmentManager.dispatchStop();
        if (this.mView != null) {
            this.mViewLifecycleOwner.LIZ(Lifecycle.Event.ON_STOP);
        }
        this.mLifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_STOP);
        this.mState = 4;
        this.mCalled = false;
        onStop();
        if (this.mCalled) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Fragment ");
        sb.append(this);
        sb.append(" did not call through to super.onStop()");
        throw new SuperNotCalledException(StringBuilderCache.release(sb));
    }

    public final FragmentActivity requireActivity() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            return activity;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Fragment ");
        sb.append(this);
        sb.append(" not attached to an activity.");
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }

    public final Bundle requireArguments() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            return arguments;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Fragment ");
        sb.append(this);
        sb.append(" does not have any arguments.");
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }

    public final Context requireContext() {
        Context context = getContext();
        if (context != null) {
            return context;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Fragment ");
        sb.append(this);
        sb.append(" not attached to a context.");
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }

    public final Object requireHost() {
        Object host = getHost();
        if (host != null) {
            return host;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Fragment ");
        sb.append(this);
        sb.append(" not attached to a host.");
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }

    public final View requireView() {
        View view = getView();
        if (view != null) {
            return view;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Fragment ");
        sb.append(this);
        sb.append(" did not return a View from onCreateView() or this was called before onCreateView().");
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }

    public void startPostponedEnterTransition() {
        if (this.mAnimationInfo != null && ensureAnimationInfo().LJIL) {
            if (this.mHost == null) {
                ensureAnimationInfo().LJIL = false;
            } else if (Looper.myLooper() != this.mHost.c.getLooper()) {
                AsyncStackHandler.postAtFrontOfQueue(this.mHost.c, new Runnable() { // from class: X.1E9w
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.callStartTransitionListener(false);
                    }
                });
            } else {
                callStartTransitionListener(true);
            }
        }
    }

    public Fragment() {
        this.mState = -1;
        this.mWho = UUID.randomUUID().toString();
        this.mTargetWho = null;
        this.mIsPrimaryNavigationFragment = null;
        this.mChildFragmentManager = new FragmentManagerImpl();
        this.mMenuVisible = true;
        this.mUserVisibleHint = true;
        this.mPostponedDurationRunnable = new Runnable() { // from class: X.1E9v
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.startPostponedEnterTransition();
            }
        };
        this.mMaxState = Lifecycle.State.RESUMED;
        this.mViewLifecycleOwnerLiveData = new MutableLiveData<>();
        this.mNextLocalRequestCode = new AtomicInteger();
        this.mOnPreAttachedListeners = new ArrayList<>();
        initLifecycle();
    }

    public void performAttach() {
        Iterator<C1EA4> it = this.mOnPreAttachedListeners.iterator();
        while (it.hasNext()) {
            it.next().LIZ();
        }
        this.mOnPreAttachedListeners.clear();
        this.mChildFragmentManager.attachController(this.mHost, createFragmentContainer(), this);
        this.mState = 0;
        this.mCalled = false;
        onAttach(this.mHost.b);
        if (this.mCalled) {
            this.mFragmentManager.dispatchOnAttachFragment(this);
            this.mChildFragmentManager.dispatchAttach();
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Fragment ");
            sb.append(this);
            sb.append(" did not call through to super.onAttach()");
            throw new SuperNotCalledException(StringBuilderCache.release(sb));
        }
    }

    public void performDestroyView() {
        this.mChildFragmentManager.dispatchDestroyView();
        if (this.mView != null) {
            C2276501Dwr c2276501Dwr = this.mViewLifecycleOwner;
            c2276501Dwr.LIZIZ();
            if (c2276501Dwr.d.getCurrentState().isAtLeast(Lifecycle.State.CREATED)) {
                this.mViewLifecycleOwner.LIZ(Lifecycle.Event.ON_DESTROY);
            }
        }
        this.mState = 1;
        this.mCalled = false;
        onDestroyView();
        if (this.mCalled) {
            C567490M7k c567490M7k = AbstractC2280941E9p.LIZ(this).LIZIZ;
            int size = c567490M7k.a.size();
            for (int i = 0; i < size; i++) {
                c567490M7k.a.valueAt(i).LIZIZ();
            }
            this.mPerformedCreateView = false;
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Fragment ");
        sb.append(this);
        sb.append(" did not call through to super.onDestroyView()");
        throw new SuperNotCalledException(StringBuilderCache.release(sb));
    }

    public void performResume() throws NoSuchMethodException, SecurityException {
        this.mChildFragmentManager.noteStateNotSaved();
        this.mChildFragmentManager.execPendingActions(true);
        this.mState = 7;
        this.mCalled = false;
        onResume();
        if (this.mCalled) {
            this.mLifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_RESUME);
            if (this.mView != null) {
                this.mViewLifecycleOwner.LIZ(Lifecycle.Event.ON_RESUME);
            }
            this.mChildFragmentManager.dispatchResume();
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Fragment ");
        sb.append(this);
        sb.append(" did not call through to super.onResume()");
        throw new SuperNotCalledException(StringBuilderCache.release(sb));
    }

    public void performStart() {
        this.mChildFragmentManager.noteStateNotSaved();
        this.mChildFragmentManager.execPendingActions(true);
        this.mState = 5;
        this.mCalled = false;
        onStart();
        if (this.mCalled) {
            this.mLifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_START);
            if (this.mView != null) {
                this.mViewLifecycleOwner.LIZ(Lifecycle.Event.ON_START);
            }
            this.mChildFragmentManager.dispatchStart();
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Fragment ");
        sb.append(this);
        sb.append(" did not call through to super.onStart()");
        throw new SuperNotCalledException(StringBuilderCache.release(sb));
    }

    public final Fragment requireParentFragment() {
        Fragment parentFragment = getParentFragment();
        if (parentFragment == null) {
            if (getContext() == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Fragment ");
                sb.append(this);
                sb.append(" is not attached to any Fragment or host");
                throw new IllegalStateException(StringBuilderCache.release(sb));
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Fragment ");
            sb2.append(this);
            sb2.append(" is not a child Fragment, it is directly attached to ");
            sb2.append(getContext());
            throw new IllegalStateException(StringBuilderCache.release(sb2));
        }
        return parentFragment;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append(getClass().getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} (");
        sb.append(this.mWho);
        if (this.mFragmentId != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(this.mFragmentId));
        }
        if (this.mTag != null) {
            sb.append(" tag=");
            sb.append(this.mTag);
        }
        sb.append(")");
        return sb.toString();
    }

    public void onActivityCreated(Bundle bundle) {
        this.mCalled = true;
    }

    public void onAttach(Activity activity) {
        this.mCalled = true;
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        this.mCalled = true;
    }

    public void onViewStateRestored(Bundle bundle) {
        this.mCalled = true;
    }

    public void registerForContextMenu(View view) {
        view.setOnCreateContextMenuListener(this);
    }

    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() { // from class: X.1Dxp
            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i) {
                return new Fragment.SavedState[i];
            }

            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                return new Fragment.SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public final Fragment.SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new Fragment.SavedState(parcel, classLoader);
            }
        };
        public final Bundle mState;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public SavedState(Bundle bundle) {
            this.mState = bundle;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeBundle(this.mState);
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            Bundle bundle = parcel.readBundle();
            this.mState = bundle;
            if (classLoader != null && bundle != null) {
                bundle.setClassLoader(classLoader);
            }
        }
    }

    public Fragment(int i) {
        this();
        this.mContentLayoutId = i;
    }

    public final boolean equals(Object obj) {
        return super.equals(obj);
    }

    public LayoutInflater onGetLayoutInflater(Bundle bundle) {
        return getLayoutInflater(bundle);
    }

    public LayoutInflater performGetLayoutInflater(Bundle bundle) {
        LayoutInflater layoutInflaterOnGetLayoutInflater = onGetLayoutInflater(bundle);
        this.mLayoutInflater = layoutInflaterOnGetLayoutInflater;
        return layoutInflaterOnGetLayoutInflater;
    }

    public void setAnimatingAway(View view) {
        ensureAnimationInfo().LIZ = view;
    }

    public void setAnimator(Animator animator) {
        ensureAnimationInfo().LIZIZ = animator;
    }

    public void setEnterSharedElementCallback(SharedElementCallback sharedElementCallback) {
        ensureAnimationInfo().LJIJ = sharedElementCallback;
    }

    public void setEnterTransition(Object obj) {
        ensureAnimationInfo().LJIIJ = obj;
    }

    public void setExitSharedElementCallback(SharedElementCallback sharedElementCallback) {
        ensureAnimationInfo().LJIJI = sharedElementCallback;
    }

    public void setExitTransition(Object obj) {
        ensureAnimationInfo().LJIIL = obj;
    }

    public void setFocusedView(View view) {
        ensureAnimationInfo().LJIJJLI = view;
    }

    public void setHideReplaced(boolean z) {
        ensureAnimationInfo().LJJI = z;
    }

    public void setPostOnViewCreatedAlpha(float f) {
        ensureAnimationInfo().LJIJJ = f;
    }

    public void setReenterTransition(Object obj) {
        ensureAnimationInfo().LJIILIIL = obj;
    }

    public void setReturnTransition(Object obj) {
        ensureAnimationInfo().LJIIJJI = obj;
    }

    public void setSharedElementEnterTransition(Object obj) {
        ensureAnimationInfo().LJIILJJIL = obj;
    }

    public void setSharedElementReturnTransition(Object obj) {
        ensureAnimationInfo().LJIILL = obj;
    }

    public void startActivity(Intent intent) {
        startActivity(intent, null);
    }

    public void unregisterForContextMenu(View view) {
        view.setOnCreateContextMenuListener(null);
    }

    private void registerOnPreAttachListener(C1EA4 c1ea4) {
        if (this.mState >= 0) {
            c1ea4.LIZ();
        } else {
            this.mOnPreAttachedListeners.add(c1ea4);
        }
    }

    public Fragment findFragmentByWho(String str) {
        if (str.equals(this.mWho)) {
            return this;
        }
        return this.mChildFragmentManager.findFragmentByWho(str);
    }

    public final CharSequence getText(int i) {
        return getResources().getText(i);
    }

    public void performConfigurationChanged(Configuration configuration) {
        onConfigurationChanged(configuration);
        this.mChildFragmentManager.dispatchConfigurationChanged(configuration);
    }

    public void performMultiWindowModeChanged(boolean z) {
        onMultiWindowModeChanged(z);
        this.mChildFragmentManager.dispatchMultiWindowModeChanged(z);
    }

    public void performPictureInPictureModeChanged(boolean z) {
        onPictureInPictureModeChanged(z);
        this.mChildFragmentManager.dispatchPictureInPictureModeChanged(z);
    }

    public void setAllowEnterTransitionOverlap(boolean z) {
        ensureAnimationInfo().LJIIZILJ = Boolean.valueOf(z);
    }

    public void setAllowReturnTransitionOverlap(boolean z) {
        ensureAnimationInfo().LJIILLIIL = Boolean.valueOf(z);
    }

    public void setNextTransition(int i) {
        if (this.mAnimationInfo == null && i == 0) {
            return;
        }
        ensureAnimationInfo();
        this.mAnimationInfo.LJII = i;
    }

    public void setPopDirection(boolean z) {
        if (this.mAnimationInfo == null) {
            return;
        }
        ensureAnimationInfo().LIZJ = z;
    }

    public boolean shouldShowRequestPermissionRationale(String str) {
        C1E92<?> c1e92 = this.mHost;
        if (c1e92 != null) {
            return c1e92.LJIIIIZZ(str);
        }
        return false;
    }

    public void androidx_fragment_app_Fragment__onCreate$___twin___(Bundle bundle) {
        this.mCalled = true;
        restoreChildFragmentState(bundle);
        if (!this.mChildFragmentManager.isStateAtLeast(1)) {
            this.mChildFragmentManager.dispatchCreate();
        }
    }

    public LayoutInflater getLayoutInflater(Bundle bundle) {
        C1E92<?> c1e92 = this.mHost;
        if (c1e92 != null) {
            LayoutInflater layoutInflaterLJFF = c1e92.LJFF();
            LayoutInflaterCompat.setFactory2(layoutInflaterLJFF, this.mChildFragmentManager.getLayoutInflaterFactory());
            return layoutInflaterLJFF;
        }
        throw new IllegalStateException("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
    }

    public final String getString(int i) {
        return getResources().getString(i);
    }

    public void onAttach(Context context) {
        Activity activity;
        this.mCalled = true;
        C1E92<?> c1e92 = this.mHost;
        if (c1e92 != null && (activity = c1e92.a) != null) {
            this.mCalled = false;
            onAttach(activity);
        }
    }

    public boolean performContextItemSelected(MenuItem menuItem) {
        if (!this.mHidden) {
            if (onContextItemSelected(menuItem)) {
                return true;
            }
            return this.mChildFragmentManager.dispatchContextItemSelected(menuItem);
        }
        return false;
    }

    public boolean performOptionsItemSelected(MenuItem menuItem) {
        if (!this.mHidden) {
            if (this.mHasMenu && this.mMenuVisible && onOptionsItemSelected(menuItem)) {
                return true;
            }
            return this.mChildFragmentManager.dispatchOptionsItemSelected(menuItem);
        }
        return false;
    }

    public void performOptionsMenuClosed(Menu menu) {
        if (!this.mHidden) {
            if (this.mHasMenu && this.mMenuVisible) {
                onOptionsMenuClosed(menu);
            }
            this.mChildFragmentManager.dispatchOptionsMenuClosed(menu);
        }
    }

    public boolean performPrepareOptionsMenu(Menu menu) {
        boolean z = false;
        if (this.mHidden) {
            return false;
        }
        if (this.mHasMenu && this.mMenuVisible) {
            onPrepareOptionsMenu(menu);
            z = true;
        }
        return z | this.mChildFragmentManager.dispatchPrepareOptionsMenu(menu);
    }

    public void performSaveInstanceState(Bundle bundle) {
        onSaveInstanceState(bundle);
        this.mSavedStateRegistryController.performSave(bundle);
        Parcelable parcelableSaveAllState = this.mChildFragmentManager.saveAllState();
        if (parcelableSaveAllState != null) {
            bundle.putParcelable("android:support:fragments", parcelableSaveAllState);
        }
    }

    public void restoreChildFragmentState(Bundle bundle) {
        Parcelable parcelable;
        if (bundle != null && (parcelable = bundle.getParcelable("android:support:fragments")) != null) {
            this.mChildFragmentManager.restoreSaveState(parcelable);
            this.mChildFragmentManager.dispatchCreate();
        }
    }

    public void setArguments(Bundle bundle) {
        if (this.mFragmentManager != null && isStateSaved()) {
            throw new IllegalStateException("Fragment already added and state has been saved");
        }
        this.mArguments = bundle;
    }

    public void setHasOptionsMenu(boolean z) {
        if (this.mHasMenu != z) {
            this.mHasMenu = z;
            if (isAdded() && !isHidden()) {
                this.mHost.LJIIIZ();
            }
        }
    }

    public void setInitialSavedState(SavedState savedState) {
        Bundle bundle;
        if (this.mFragmentManager == null) {
            if (savedState == null || (bundle = savedState.mState) == null) {
                bundle = null;
            }
            this.mSavedFragmentState = bundle;
            return;
        }
        throw new IllegalStateException("Fragment already added");
    }

    public void setMenuVisibility(boolean z) {
        if (this.mMenuVisible != z) {
            this.mMenuVisible = z;
            if (this.mHasMenu && isAdded() && !isHidden()) {
                this.mHost.LJIIIZ();
            }
        }
    }

    public void setRetainInstance(boolean z) {
        this.mRetainInstance = z;
        FragmentManager fragmentManager = this.mFragmentManager;
        if (fragmentManager != null) {
            if (z) {
                fragmentManager.addRetainedFragment(this);
                return;
            } else {
                fragmentManager.removeRetainedFragment(this);
                return;
            }
        }
        this.mRetainInstanceChangedWhileDetached = true;
    }

    public void androidx_fragment_app_Fragment__setUserVisibleHint$___twin___(boolean z) {
        boolean z2;
        if (!this.mUserVisibleHint && z && this.mState < 5 && this.mFragmentManager != null && isAdded() && this.mIsCreated) {
            FragmentManager fragmentManager = this.mFragmentManager;
            fragmentManager.performPendingDeferredStart(fragmentManager.createOrGetFragmentStateManager(this));
        }
        this.mUserVisibleHint = z;
        if (this.mState < 5 && !z) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.mDeferStart = z2;
        if (this.mSavedFragmentState != null) {
            this.mSavedUserVisibleHint = Boolean.valueOf(z);
        }
    }

    public void performActivityCreated(Bundle bundle) {
        this.mChildFragmentManager.noteStateNotSaved();
        this.mState = 3;
        this.mCalled = false;
        onActivityCreated(bundle);
        if (this.mCalled) {
            restoreViewState();
            this.mChildFragmentManager.dispatchActivityCreated();
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Fragment ");
            sb.append(this);
            sb.append(" did not call through to super.onActivityCreated()");
            throw new SuperNotCalledException(StringBuilderCache.release(sb));
        }
    }

    public void setOnStartEnterTransitionListener(InterfaceC2269311DlG interfaceC2269311DlG) {
        ensureAnimationInfo();
        C1E91 c1e91 = this.mAnimationInfo;
        InterfaceC2269311DlG interfaceC2269311DlG2 = c1e91.LJJ;
        if (interfaceC2269311DlG == interfaceC2269311DlG2) {
            return;
        }
        if (interfaceC2269311DlG != null && interfaceC2269311DlG2 != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Trying to set a replacement startPostponedEnterTransition on ");
            sb.append(this);
            throw new IllegalStateException(StringBuilderCache.release(sb));
        }
        if (c1e91.LJIL) {
            c1e91.LJJ = interfaceC2269311DlG;
        }
        if (interfaceC2269311DlG != null) {
            ((C1E98) interfaceC2269311DlG).LIZJ++;
        }
    }

    public static void androidx_fragment_app_Fragment_com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_onDestroyView(Fragment fragment) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            fragment.androidx_fragment_app_Fragment__onDestroyView$___twin___();
            return;
        }
        if (C219000m9.LIZ && C0J1W.LIZ) {
            ScenePageContainerNew.LJIILIIL(fragment);
        }
        if (EnableUIActionAddFeMsgSetting.enable) {
            synchronized (UIActionUtil.INSTANCE) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                String strValueOf = String.valueOf(System.identityHashCode(fragment.getActivity()));
                String strValueOf2 = String.valueOf(System.identityHashCode(fragment));
                ArrayList<C1249320iVT> arrayList = UIActionUtil.LJ.get(strValueOf);
                if (arrayList != null) {
                    Iterator<C1249320iVT> it = arrayList.iterator();
                    Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                    while (it.hasNext()) {
                        C1249320iVT next = it.next();
                        Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                        if (Intrinsics.areEqual(next.LIZIZ, strValueOf2)) {
                            it.remove();
                        }
                    }
                    UIActionUtil.LJFF.remove(strValueOf2);
                }
            }
        }
        fragment.androidx_fragment_app_Fragment__onDestroyView$___twin___();
    }

    public void callStartTransitionListener(boolean z) {
        ViewGroup viewGroup;
        FragmentManager fragmentManager;
        C1E91 c1e91 = this.mAnimationInfo;
        if (c1e91 != null) {
            c1e91.LJIL = false;
            InterfaceC2269311DlG interfaceC2269311DlG = c1e91.LJJ;
            c1e91.LJJ = null;
            if (interfaceC2269311DlG != null) {
                C1E98 c1e98 = (C1E98) interfaceC2269311DlG;
                int i = c1e98.LIZJ - 1;
                c1e98.LIZJ = i;
                if (i == 0) {
                    c1e98.LIZIZ.LIZ.scheduleCommit();
                    return;
                }
                return;
            }
        }
        if (!FragmentManager.USE_STATE_MANAGER || this.mView == null || (viewGroup = this.mContainer) == null || (fragmentManager = this.mFragmentManager) == null) {
            return;
        }
        final SpecialEffectsController specialEffectsControllerLJI = SpecialEffectsController.LJI(viewGroup, fragmentManager.getSpecialEffectsControllerFactory());
        specialEffectsControllerLJI.LJII();
        if (z) {
            this.mHost.c.post(new Runnable() { // from class: X.1E9x
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    specialEffectsControllerLJI.LIZJ();
                }
            });
        } else {
            specialEffectsControllerLJI.LIZJ();
        }
    }

    public void performCreate(Bundle bundle) {
        this.mChildFragmentManager.noteStateNotSaved();
        this.mState = 1;
        this.mCalled = false;
        this.mLifecycleRegistry.addObserver(new LifecycleEventObserver() { // from class: X.1Dwc
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                View view;
                if (event == Lifecycle.Event.ON_STOP && (view = this.a.mView) != null) {
                    view.cancelPendingInputEvents();
                }
            }
        });
        this.mSavedStateRegistryController.performRestore(bundle);
        onCreate(bundle);
        this.mIsCreated = true;
        if (this.mCalled) {
            this.mLifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_CREATE);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Fragment ");
        sb.append(this);
        sb.append(" did not call through to super.onCreate()");
        throw new SuperNotCalledException(StringBuilderCache.release(sb));
    }

    public final void restoreViewState(Bundle bundle) {
        SparseArray<Parcelable> sparseArray = this.mSavedViewState;
        if (sparseArray != null) {
            this.mView.restoreHierarchyState(sparseArray);
            this.mSavedViewState = null;
        }
        if (this.mView != null) {
            C2276501Dwr c2276501Dwr = this.mViewLifecycleOwner;
            c2276501Dwr.e.performRestore(this.mSavedViewRegistryState);
            this.mSavedViewRegistryState = null;
        }
        this.mCalled = false;
        onViewStateRestored(bundle);
        if (this.mCalled) {
            if (this.mView != null) {
                this.mViewLifecycleOwner.LIZ(Lifecycle.Event.ON_CREATE);
            }
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Fragment ");
            sb.append(this);
            sb.append(" did not call through to super.onViewStateRestored()");
            throw new SuperNotCalledException(StringBuilderCache.release(sb));
        }
    }

    public static void androidx_fragment_app_Fragment_com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_onDestroy(Fragment fragment) {
        SchemaModelUnion schemaModelUnion;
        ISchemaData iSchemaData;
        Uri originUrl;
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            fragment.androidx_fragment_app_Fragment__onDestroy$___twin___();
            return;
        }
        if (C0J1W.LIZ) {
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            ScenePageContainerNew.LJIJI.remove(String.valueOf(System.identityHashCode(fragment)));
            Iterator<Map.Entry<String, String>> it = ScenePageContainerNew.LJIJJ.entrySet().iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(it.next().getValue(), fragment.getClass().getName())) {
                    it.remove();
                }
            }
            ScenePageContainerNew scenePageContainerNew = ScenePageContainerNew.LIZ;
            String name = fragment.getClass().getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            scenePageContainerNew.getClass();
            ScenePageContainerNew.LJI(name);
        } else {
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            String strValueOf = String.valueOf(System.identityHashCode(fragment));
            if (Intrinsics.areEqual(fragment.getClass().getName(), "com.bytedance.android.live.browser.webview.fragment.LiveAnnieFragment")) {
                HashMap<String, Boolean> map = ScenePageContainer.LJII;
                if (map.get(strValueOf) != null) {
                    Boolean bool = map.get(strValueOf);
                    Intrinsics.checkNotNull(bool);
                    if (bool.booleanValue()) {
                        ScenePageContainer scenePageContainer = ScenePageContainer.LIZ;
                        String name2 = fragment.getClass().getName();
                        Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                        scenePageContainer.getClass();
                        ScenePageContainer.LIZJ(name2);
                    }
                }
            } else if (Intrinsics.areEqual(fragment.getClass().getName(), "com.bytedance.ies.bullet.service.popup.ui.AbsPopupFragment")) {
                try {
                    BulletContext bulletContext = ((AbsPopupFragment) fragment).getBulletContext();
                    if (bulletContext != null && (schemaModelUnion = bulletContext.getSchemaModelUnion()) != null && (iSchemaData = schemaModelUnion.LIZ) != null && (originUrl = iSchemaData.getOriginUrl()) != null) {
                        String string = originUrl.toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        if (StringsKt__StringsKt.indexOf$default((CharSequence) string, "aweme_trade_lynx%2Fgroupon_lynx_detail_components_secondary%2Fdelivery_address", 0, false, 6, (Object) null) != -1) {
                            ScenePageContainer scenePageContainer2 = ScenePageContainer.LIZ;
                            String name3 = fragment.getClass().getName();
                            Intrinsics.checkNotNullExpressionValue(name3, "getName(...)");
                            scenePageContainer2.getClass();
                            ScenePageContainer.LIZJ(name3);
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.ta.per4.sce2", "trdeafrodes", "java/lang/Exception", ProfileManager.VERSION);
                }
            } else {
                ScenePageContainer scenePageContainer3 = ScenePageContainer.LIZ;
                String name4 = fragment.getClass().getName();
                Intrinsics.checkNotNullExpressionValue(name4, "getName(...)");
                scenePageContainer3.getClass();
                ScenePageContainer.LIZJ(name4);
            }
            ScenePageContainer.LJII.remove(strValueOf);
            Iterator<Map.Entry<String, String>> it2 = ScenePageContainer.LJIIIIZZ.entrySet().iterator();
            while (it2.hasNext()) {
                if (Intrinsics.areEqual(it2.next().getValue(), fragment.getClass().getName())) {
                    it2.remove();
                }
            }
        }
        fragment.androidx_fragment_app_Fragment__onDestroy$___twin___();
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x031f  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0336  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void androidx_fragment_app_Fragment_com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_onPause(androidx.fragment.app.Fragment r18) throws java.lang.NoSuchMethodException, java.lang.SecurityException {
        /*
            Method dump skipped, instructions count: 843
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.Fragment.androidx_fragment_app_Fragment_com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_onPause(androidx.fragment.app.Fragment):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x032b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void androidx_fragment_app_Fragment_com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_onResume(androidx.fragment.app.Fragment r19) throws java.lang.NoSuchMethodException, java.lang.SecurityException {
        /*
            Method dump skipped, instructions count: 832
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.Fragment.androidx_fragment_app_Fragment_com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_onResume(androidx.fragment.app.Fragment):void");
    }

    public static class InstantiationException extends RuntimeException {
        public InstantiationException(String str, Exception exc) {
            super(str, exc);
        }
    }

    public static Fragment instantiate(Context context, String str) {
        return instantiate(context, str, null);
    }

    public void startActivityForResult(Intent intent, int i) {
        startActivityForResult(intent, i, null);
    }

    public static void androidx_fragment_app_Fragment_com_bytedance_scalpel_scenemanager_lancet_common_FragmentManagerLancet_setUserVisibleHint(Fragment fragment, boolean z) {
        fragment.androidx_fragment_app_Fragment__setUserVisibleHint$___twin___(z);
        C0WOW.LIZ(new ARunnableS16S0110000_20(fragment, z, 0));
    }

    public final String getString(int i, Object... objArr) {
        return getResources().getString(i, objArr);
    }

    public void setSharedElementNames(ArrayList<String> arrayList, ArrayList<String> arrayList2) {
        ensureAnimationInfo();
        C1E91 c1e91 = this.mAnimationInfo;
        c1e91.LJIIIIZZ = arrayList;
        c1e91.LJIIIZ = arrayList2;
    }

    public boolean performCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        boolean z = false;
        if (this.mHidden) {
            return false;
        }
        if (this.mHasMenu && this.mMenuVisible) {
            onCreateOptionsMenu(menu, menuInflater);
            z = true;
        }
        return z | this.mChildFragmentManager.dispatchCreateOptionsMenu(menu, menuInflater);
    }

    @Override // androidx.activity.result.ActivityResultCaller
    public final <I, O> ActivityResultLauncher<I> registerForActivityResult(ActivityResultContract<I, O> activityResultContract, ActivityResultCallback<O> activityResultCallback) {
        return prepareCallInternal(activityResultContract, new Function<Void, C1E8X>() { // from class: X.1E8u
            @Override // androidx.arch.core.util.Function
            public final C1E8X apply(Void r4) {
                Fragment fragment = this.LIZ;
                Object obj = fragment.mHost;
                if (obj instanceof ActivityResultRegistryOwner) {
                    return ((ActivityResultRegistryOwner) obj).getActivityResultRegistry();
                }
                return fragment.requireActivity().getActivityResultRegistry();
            }
        }, activityResultCallback);
    }

    public final void postponeEnterTransition(long j, TimeUnit timeUnit) {
        Handler transmitHandler;
        ensureAnimationInfo().LJIL = true;
        FragmentManager fragmentManager = this.mFragmentManager;
        if (fragmentManager != null) {
            transmitHandler = fragmentManager.getHost().c;
        } else {
            transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "Fragment_postponeEnterTransition_handler");
        }
        QmiHandler.removeCallbacks2(transmitHandler, this.mPostponedDurationRunnable);
        transmitHandler.postDelayed(this.mPostponedDurationRunnable, timeUnit.toMillis(j));
    }

    public final void requestPermissions(String[] strArr, int i) {
        if (this.mHost != null) {
            getParentFragmentManager().launchRequestPermissions(this, strArr, i);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Fragment ");
        sb.append(this);
        sb.append(" not attached to Activity");
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }

    public void startActivity(Intent intent, Bundle bundle) {
        C1E92<?> c1e92 = this.mHost;
        if (c1e92 != null) {
            ContextCompat.startActivity(c1e92.b, intent, bundle);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Fragment ");
        sb.append(this);
        sb.append(" not attached to Activity");
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }

    public static void androidx_fragment_app_Fragment_com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_onCreate(Fragment fragment, Bundle bundle) {
        List<String> list;
        ComplianceBusinessServiceImpl.LIZ().setCurrentJsbUrl(null, null, fragment.getClass().getName());
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            fragment.androidx_fragment_app_Fragment__onCreate$___twin___(bundle);
            return;
        }
        if (C219000m9.LIZ && C0J1W.LIZ && (list = ScenePageContainerNew.LJIIJ) != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(fragment.getClass().getName(), it.next())) {
                    ScenePageContainerNew.LJIIJ(ScenePageContainerNew.LIZ, fragment, Boolean.FALSE, null, null, 12);
                }
            }
        }
        fragment.androidx_fragment_app_Fragment__onCreate$___twin___(bundle);
    }

    public static void androidx_fragment_app_Fragment_com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_onHiddenChanged(Fragment fragment, boolean z) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            fragment.androidx_fragment_app_Fragment__onHiddenChanged$___twin___(z);
            return;
        }
        if (C219000m9.LIZ && C0J1W.LIZ) {
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            List<String> list = ScenePageContainerNew.LJIIJ;
            if (list != null) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    if (Intrinsics.areEqual(fragment.getClass().getName(), it.next())) {
                        ScenePageContainerNew.LJIIJ(ScenePageContainerNew.LIZ, fragment, null, Boolean.valueOf(z), null, 10);
                    }
                }
            }
        }
        fragment.androidx_fragment_app_Fragment__onHiddenChanged$___twin___(z);
        if (C1261570ipE.LIZIZ()) {
            if (z) {
                C1261610ipI.LIZ.LIZ(fragment);
            } else {
                C1261610ipI.LIZ.LIZIZ(fragment);
            }
        }
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil uIActionUtil = UIActionUtil.INSTANCE;
            UIActionUtil.LJ(UIActionUtil.INSTANCE, fragment, null, Boolean.valueOf(z), null, 10);
        }
    }

    public static void androidx_fragment_app_Fragment_com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_setUserVisibleHint(Fragment fragment, boolean z) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            androidx_fragment_app_Fragment_com_bytedance_scalpel_scenemanager_lancet_common_FragmentManagerLancet_setUserVisibleHint(fragment, z);
            return;
        }
        if (C219000m9.LIZ && C0J1W.LIZ) {
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            List<String> list = ScenePageContainerNew.LJIIJ;
            if (list != null) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    if (Intrinsics.areEqual(fragment.getClass().getName(), it.next())) {
                        ScenePageContainerNew.LJIIJ(ScenePageContainerNew.LIZ, fragment, null, null, Boolean.valueOf(z), 6);
                    }
                }
            }
        }
        androidx_fragment_app_Fragment_com_bytedance_scalpel_scenemanager_lancet_common_FragmentManagerLancet_setUserVisibleHint(fragment, z);
        if (C1261570ipE.LIZIZ()) {
            if (z) {
                C1261610ipI.LIZ.LIZIZ(fragment);
            } else {
                C1261610ipI.LIZ.LIZ(fragment);
            }
        }
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil uIActionUtil = UIActionUtil.INSTANCE;
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            UIActionUtil.LJ(UIActionUtil.INSTANCE, fragment, null, null, Boolean.valueOf(z), 6);
        }
    }

    public void setTargetFragment(Fragment fragment, int i) {
        FragmentManager fragmentManager;
        FragmentManager fragmentManager2 = this.mFragmentManager;
        if (fragment != null) {
            fragmentManager = fragment.mFragmentManager;
        } else {
            fragmentManager = null;
        }
        if (fragmentManager2 != null && fragmentManager != null && fragmentManager2 != fragmentManager) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Fragment ");
            sb.append(fragment);
            sb.append(" must share the same FragmentManager to be set as a target fragment");
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
        for (Fragment targetFragment = fragment; targetFragment != null; targetFragment = targetFragment.getTargetFragment()) {
            if (targetFragment.equals(this)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Setting ");
                sb2.append(fragment);
                sb2.append(" as the target of ");
                sb2.append(this);
                sb2.append(" would create a target cycle");
                throw new IllegalArgumentException(StringBuilderCache.release(sb2));
            }
        }
        if (fragment == null) {
            this.mTargetWho = null;
            this.mTarget = null;
        } else if (this.mFragmentManager != null && fragment.mFragmentManager != null) {
            this.mTargetWho = fragment.mWho;
            this.mTarget = null;
        } else {
            this.mTargetWho = null;
            this.mTarget = fragment;
        }
        this.mTargetRequestCode = i;
    }

    public void onInflate(Activity activity, AttributeSet attributeSet, Bundle bundle) {
        this.mCalled = true;
    }

    public void androidx_fragment_app_Fragment_fork_by_sceneContext_onActivityResult(int i, int i2, Intent intent) {
        FragmentManager.isLoggingEnabled(2);
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        requireActivity().onCreateContextMenu(contextMenu, view, contextMenuInfo);
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i = this.mContentLayoutId;
        if (i != 0) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, i, viewGroup, false);
        }
        return null;
    }

    @Override // androidx.activity.result.ActivityResultCaller
    public final <I, O> ActivityResultLauncher<I> registerForActivityResult(ActivityResultContract<I, O> activityResultContract, final C1E8X c1e8x, ActivityResultCallback<O> activityResultCallback) {
        return prepareCallInternal(activityResultContract, new Function<Void, C1E8X>() { // from class: X.1E8v
            @Override // androidx.arch.core.util.Function
            public final C1E8X apply(Void r2) {
                return c1e8x;
            }
        }, activityResultCallback);
    }

    public void onInflate(Context context, AttributeSet attributeSet, Bundle bundle) {
        Activity activity;
        this.mCalled = true;
        C1E92<?> c1e92 = this.mHost;
        if (c1e92 != null && (activity = c1e92.a) != null) {
            this.mCalled = false;
            onInflate(activity, attributeSet, bundle);
        }
    }

    private <I, O> ActivityResultLauncher<I> prepareCallInternal(final ActivityResultContract<I, O> activityResultContract, final Function<Void, C1E8X> function, final ActivityResultCallback<O> activityResultCallback) {
        if (this.mState <= 1) {
            final AtomicReference atomicReference = new AtomicReference();
            registerOnPreAttachListener(new C1EA4() { // from class: X.1E9G
                @Override // X.C1EA4
                public final void LIZ() {
                    String strGenerateActivityResultKey = this.LJ.generateActivityResultKey();
                    atomicReference.set(((C1E8X) function.apply(null)).LIZLLL(strGenerateActivityResultKey, this.LJ, activityResultContract, activityResultCallback));
                }
            });
            return new ActivityResultLauncher<I>() { // from class: X.1E9f
                @Override // androidx.activity.result.ActivityResultLauncher
                public final void unregister() {
                    ActivityResultLauncher activityResultLauncher = (ActivityResultLauncher) atomicReference.getAndSet(null);
                    if (activityResultLauncher != null) {
                        activityResultLauncher.unregister();
                    }
                }

                @Override // androidx.activity.result.ActivityResultLauncher
                public final void LIZ(Object obj) {
                    ActivityResultLauncher activityResultLauncher = (ActivityResultLauncher) atomicReference.get();
                    if (activityResultLauncher != null) {
                        activityResultLauncher.LIZ(obj);
                        return;
                    }
                    throw new IllegalStateException("Operation cannot be started before fragment is in created state");
                }
            };
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Fragment ");
        sb.append(this);
        sb.append(" is attempting to registerForActivityResult after being created. Fragments must call registerForActivityResult() before they are created (i.e. initialization, onAttach(), or onCreate()).");
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }

    public void startActivityForResult(Intent intent, int i, Bundle bundle) {
        if (this.mHost != null) {
            getParentFragmentManager().launchStartActivityForResult(this, intent, i, bundle);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Fragment ");
        sb.append(this);
        sb.append(" not attached to Activity");
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }

    public void performCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.mChildFragmentManager.noteStateNotSaved();
        this.mPerformedCreateView = true;
        this.mViewLifecycleOwner = new C2276501Dwr(this, getViewModelStore());
        View viewCom_bytedance_timon_scenecontext_lancet_SceneContextLancet$FragmentLancet_onCreateViewX = GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$FragmentLancet_onCreateViewX(this, layoutInflater, viewGroup, bundle);
        this.mView = viewCom_bytedance_timon_scenecontext_lancet_SceneContextLancet$FragmentLancet_onCreateViewX;
        if (viewCom_bytedance_timon_scenecontext_lancet_SceneContextLancet$FragmentLancet_onCreateViewX != null) {
            this.mViewLifecycleOwner.LIZIZ();
            ViewTreeLifecycleOwner.LIZ(this.mView, this.mViewLifecycleOwner);
            ViewTreeViewModelStoreOwner.LIZ(this.mView, this.mViewLifecycleOwner);
            ViewTreeSavedStateRegistryOwner.LIZ(this.mView, this.mViewLifecycleOwner);
            this.mViewLifecycleOwnerLiveData.setValue(this.mViewLifecycleOwner);
            return;
        }
        if (this.mViewLifecycleOwner.d != null) {
            throw new IllegalStateException("Called getViewLifecycleOwner() but onCreateView() returned null");
        }
        this.mViewLifecycleOwner = null;
    }

    public static Fragment instantiate(Context context, String str, Bundle bundle) throws IllegalAccessException, java.lang.InstantiationException, IllegalArgumentException, InvocationTargetException {
        try {
            Fragment fragmentNewInstance = FragmentFactory.LIZIZ(context.getClassLoader(), str).getConstructor(new Class[0]).newInstance(new Object[0]);
            if (bundle != null) {
                bundle.setClassLoader(fragmentNewInstance.getClass().getClassLoader());
                fragmentNewInstance.setArguments(bundle);
            }
            return fragmentNewInstance;
        } catch (IllegalAccessException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Unable to instantiate fragment ");
            sb.append(str);
            sb.append(": make sure class name exists, is public, and has an empty constructor that is public");
            throw new InstantiationException(StringBuilderCache.release(sb), e);
        } catch (java.lang.InstantiationException e2) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Unable to instantiate fragment ");
            sb2.append(str);
            sb2.append(": make sure class name exists, is public, and has an empty constructor that is public");
            throw new InstantiationException(StringBuilderCache.release(sb2), e2);
        } catch (NoSuchMethodException e3) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("Unable to instantiate fragment ");
            sb3.append(str);
            sb3.append(": could not find Fragment constructor");
            throw new InstantiationException(StringBuilderCache.release(sb3), e3);
        } catch (InvocationTargetException e4) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("Unable to instantiate fragment ");
            sb4.append(str);
            sb4.append(": calling Fragment constructor caused an exception");
            throw new InstantiationException(StringBuilderCache.release(sb4), e4);
        }
    }

    public void setAnimations(int i, int i2, int i3, int i4) {
        if (this.mAnimationInfo == null && i == 0 && i2 == 0 && i3 == 0 && i4 == 0) {
            return;
        }
        ensureAnimationInfo().LIZLLL = i;
        ensureAnimationInfo().LJ = i2;
        ensureAnimationInfo().LJFF = i3;
        ensureAnimationInfo().LJI = i4;
    }

    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.print(str);
        printWriter.print("mFragmentId=#");
        printWriter.print(Integer.toHexString(this.mFragmentId));
        printWriter.print(" mContainerId=#");
        printWriter.print(Integer.toHexString(this.mContainerId));
        printWriter.print(" mTag=");
        printWriter.println(this.mTag);
        printWriter.print(str);
        printWriter.print("mState=");
        printWriter.print(this.mState);
        printWriter.print(" mWho=");
        printWriter.print(this.mWho);
        printWriter.print(" mBackStackNesting=");
        printWriter.println(this.mBackStackNesting);
        printWriter.print(str);
        printWriter.print("mAdded=");
        printWriter.print(this.mAdded);
        printWriter.print(" mRemoving=");
        printWriter.print(this.mRemoving);
        printWriter.print(" mFromLayout=");
        printWriter.print(this.mFromLayout);
        printWriter.print(" mInLayout=");
        printWriter.println(this.mInLayout);
        printWriter.print(str);
        printWriter.print("mHidden=");
        printWriter.print(this.mHidden);
        printWriter.print(" mDetached=");
        printWriter.print(this.mDetached);
        printWriter.print(" mMenuVisible=");
        printWriter.print(this.mMenuVisible);
        printWriter.print(" mHasMenu=");
        printWriter.println(this.mHasMenu);
        printWriter.print(str);
        printWriter.print("mRetainInstance=");
        printWriter.print(this.mRetainInstance);
        printWriter.print(" mUserVisibleHint=");
        printWriter.println(this.mUserVisibleHint);
        if (this.mFragmentManager != null) {
            printWriter.print(str);
            printWriter.print("mFragmentManager=");
            printWriter.println(this.mFragmentManager);
        }
        if (this.mHost != null) {
            printWriter.print(str);
            printWriter.print("mHost=");
            printWriter.println(this.mHost);
        }
        if (this.mParentFragment != null) {
            printWriter.print(str);
            printWriter.print("mParentFragment=");
            printWriter.println(this.mParentFragment);
        }
        if (this.mArguments != null) {
            printWriter.print(str);
            printWriter.print("mArguments=");
            printWriter.println(this.mArguments);
        }
        if (this.mSavedFragmentState != null) {
            printWriter.print(str);
            printWriter.print("mSavedFragmentState=");
            printWriter.println(this.mSavedFragmentState);
        }
        if (this.mSavedViewState != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewState=");
            printWriter.println(this.mSavedViewState);
        }
        if (this.mSavedViewRegistryState != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewRegistryState=");
            printWriter.println(this.mSavedViewRegistryState);
        }
        Fragment targetFragment = getTargetFragment();
        if (targetFragment != null) {
            printWriter.print(str);
            printWriter.print("mTarget=");
            printWriter.print(targetFragment);
            printWriter.print(" mTargetRequestCode=");
            printWriter.println(this.mTargetRequestCode);
        }
        printWriter.print(str);
        printWriter.print("mPopDirection=");
        printWriter.println(getPopDirection());
        if (getEnterAnim() != 0) {
            printWriter.print(str);
            printWriter.print("getEnterAnim=");
            printWriter.println(getEnterAnim());
        }
        if (getExitAnim() != 0) {
            printWriter.print(str);
            printWriter.print("getExitAnim=");
            printWriter.println(getExitAnim());
        }
        if (getPopEnterAnim() != 0) {
            printWriter.print(str);
            printWriter.print("getPopEnterAnim=");
            printWriter.println(getPopEnterAnim());
        }
        if (getPopExitAnim() != 0) {
            printWriter.print(str);
            printWriter.print("getPopExitAnim=");
            printWriter.println(getPopExitAnim());
        }
        if (this.mContainer != null) {
            printWriter.print(str);
            printWriter.print("mContainer=");
            printWriter.println(this.mContainer);
        }
        if (this.mView != null) {
            printWriter.print(str);
            printWriter.print("mView=");
            printWriter.println(this.mView);
        }
        if (getAnimatingAway() != null) {
            printWriter.print(str);
            printWriter.print("mAnimatingAway=");
            printWriter.println(getAnimatingAway());
        }
        if (getContext() != null) {
            AbstractC2280941E9p.LIZ(this).LIZLLL(str, printWriter);
        }
        printWriter.print(str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Child ");
        sb.append(this.mChildFragmentManager);
        sb.append(Constants.COLON_SEPARATOR);
        printWriter.println(StringBuilderCache.release(sb));
        FragmentManager fragmentManager = this.mChildFragmentManager;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str);
        sb2.append("  ");
        fragmentManager.dump(StringBuilderCache.release(sb2), fileDescriptor, printWriter, strArr);
    }

    public void startIntentSenderForResult(IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4, Bundle bundle) {
        if (this.mHost != null) {
            FragmentManager.isLoggingEnabled(2);
            getParentFragmentManager().launchStartIntentSenderForResult(this, intentSender, i, intent, i2, i3, i4, bundle);
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Fragment ");
            sb.append(this);
            sb.append(" not attached to Activity");
            throw new IllegalStateException(StringBuilderCache.release(sb));
        }
    }
}
