package X;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentFactory;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentState;
import androidx.fragment.app.SpecialEffectsController;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sysoptimizer.perflock.PerfLockBooster;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.1E8w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2280751E8w {
    public final C2272561DqV LIZ;
    public final C2280781E8z LIZIZ;
    public final Fragment LIZJ;
    public boolean LIZLLL;
    public int LJ = -1;

    public final void LJIIL() {
        FragmentManager.isLoggingEnabled(3);
        Fragment fragment = this.LIZJ;
        boolean zPush = SceneContextTracker.push(fragment, "performPause", "fragment");
        fragment.performPause();
        SceneContextTracker.pop(zPush);
        this.LIZ.LJFF(this.LIZJ, false);
    }

    public final void LJIIZILJ() {
        FragmentManager.isLoggingEnabled(3);
        Fragment fragment = this.LIZJ;
        boolean zPush = SceneContextTracker.push(fragment, "performStart", "fragment");
        fragment.performStart();
        SceneContextTracker.pop(zPush);
        this.LIZ.LJIIJ(this.LIZJ, false);
    }

    public final void LJIJ() {
        FragmentManager.isLoggingEnabled(3);
        Fragment fragment = this.LIZJ;
        boolean zPush = SceneContextTracker.push(fragment, "performStop", "fragment");
        fragment.performStop();
        SceneContextTracker.pop(zPush);
        this.LIZ.LJIIJJI(this.LIZJ, false);
    }

    public final void LIZ() {
        FragmentManager.isLoggingEnabled(3);
        Fragment fragment = this.LIZJ;
        Bundle bundle = fragment.mSavedFragmentState;
        boolean zPush = SceneContextTracker.push(fragment, "performActivityCreated", "fragment");
        fragment.performActivityCreated(bundle);
        SceneContextTracker.pop(zPush);
        C2272561DqV c2272561DqV = this.LIZ;
        Fragment fragment2 = this.LIZJ;
        c2272561DqV.LIZ(fragment2, fragment2.mSavedFragmentState, false);
    }

    public final void LJIIIIZZ() {
        View view;
        FragmentManager.isLoggingEnabled(3);
        Fragment fragment = this.LIZJ;
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup != null && (view = fragment.mView) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
        }
        Fragment fragment2 = this.LIZJ;
        boolean zPush = SceneContextTracker.push(fragment2, "performDestroyView", "fragment");
        fragment2.performDestroyView();
        SceneContextTracker.pop(zPush);
        this.LIZ.LJIILIIL(this.LIZJ, false);
        Fragment fragment3 = this.LIZJ;
        fragment3.mContainer = null;
        fragment3.mView = null;
        fragment3.mViewLifecycleOwner = null;
        fragment3.mViewLifecycleOwnerLiveData.setValue(null);
        this.LIZJ.mInLayout = false;
    }

    public final void LIZIZ() {
        View view;
        View view2;
        C2280781E8z c2280781E8z = this.LIZIZ;
        Fragment fragment = this.LIZJ;
        c2280781E8z.getClass();
        ViewGroup viewGroup = fragment.mContainer;
        int iIndexOfChild = -1;
        if (viewGroup != null) {
            int iIndexOf = c2280781E8z.LIZ.indexOf(fragment);
            int i = iIndexOf - 1;
            while (true) {
                if (i < 0) {
                    while (true) {
                        iIndexOf++;
                        if (iIndexOf >= c2280781E8z.LIZ.size()) {
                            break;
                        }
                        Fragment fragment2 = c2280781E8z.LIZ.get(iIndexOf);
                        if (fragment2.mContainer == viewGroup && (view = fragment2.mView) != null) {
                            iIndexOfChild = viewGroup.indexOfChild(view);
                            break;
                        }
                    }
                } else {
                    Fragment fragment3 = c2280781E8z.LIZ.get(i);
                    if (fragment3.mContainer == viewGroup && (view2 = fragment3.mView) != null) {
                        iIndexOfChild = viewGroup.indexOfChild(view2) + 1;
                        break;
                    }
                    i--;
                }
            }
        }
        Fragment fragment4 = this.LIZJ;
        fragment4.mContainer.addView(fragment4.mView, iIndexOfChild);
    }

    public final void LJFF() {
        C1ECV c1ecv;
        if ((ABManager.getInstance().getIntValue(true, "douyin_refined_boost_ab", 31744, 0) & 2) != 0 && (c1ecv = (C1ECV) ABManager.getInstance().getValueSafely(true, "douyin_framework_perflock_control_ab", 31744, C1ECV.class, null)) != null && c1ecv.LIZ) {
            PerfLockBooster.boostByFrameworkPerfLock(null, c1ecv.LIZIZ, c1ecv.LIZJ, CameraPositionSearchWaitTime.DEFAULT);
        }
        FragmentManager.isLoggingEnabled(3);
        Fragment fragment = this.LIZJ;
        if (!fragment.mIsCreated) {
            this.LIZ.LJII(fragment, fragment.mSavedFragmentState, false);
            Fragment fragment2 = this.LIZJ;
            Bundle bundle = fragment2.mSavedFragmentState;
            boolean zPush = SceneContextTracker.push(fragment2, "performCreate", "fragment");
            fragment2.performCreate(bundle);
            SceneContextTracker.pop(zPush);
            C2272561DqV c2272561DqV = this.LIZ;
            Fragment fragment3 = this.LIZJ;
            c2272561DqV.LIZJ(fragment3, fragment3.mSavedFragmentState, false);
            return;
        }
        fragment.restoreChildFragmentState(fragment.mSavedFragmentState);
        this.LIZJ.mState = 1;
    }

    public final void LJIIIZ() {
        boolean z;
        FragmentManager.isLoggingEnabled(3);
        Fragment fragment = this.LIZJ;
        boolean zPush = SceneContextTracker.push(fragment, "performDetach", "fragment");
        fragment.performDetach();
        SceneContextTracker.pop(zPush);
        this.LIZ.LJ(this.LIZJ, false);
        Fragment fragment2 = this.LIZJ;
        fragment2.mState = -1;
        fragment2.mHost = null;
        fragment2.mParentFragment = null;
        fragment2.mFragmentManager = null;
        if (!fragment2.mRemoving || fragment2.isInBackStack()) {
            C1E8V c1e8v = this.LIZIZ.LIZJ;
            if (c1e8v.a.containsKey(this.LIZJ.mWho)) {
                if (c1e8v.d) {
                    z = c1e8v.e;
                } else {
                    z = true ^ c1e8v.f;
                }
                if (!z) {
                    return;
                }
            }
        }
        FragmentManager.isLoggingEnabled(3);
        this.LIZJ.initState();
    }

    public final void LJIIJ() {
        Fragment fragment = this.LIZJ;
        if (fragment.mFromLayout && fragment.mInLayout && !fragment.mPerformedCreateView) {
            FragmentManager.isLoggingEnabled(3);
            Fragment fragment2 = this.LIZJ;
            LayoutInflater layoutInflaterPerformGetLayoutInflater = fragment2.performGetLayoutInflater(fragment2.mSavedFragmentState);
            Bundle bundle = this.LIZJ.mSavedFragmentState;
            boolean zPush = SceneContextTracker.push(fragment2, "performCreateView", "fragment");
            fragment2.performCreateView(layoutInflaterPerformGetLayoutInflater, null, bundle);
            SceneContextTracker.pop(zPush);
            View view = this.LIZJ.mView;
            if (view != null) {
                view.setSaveFromParentEnabled(false);
                Fragment fragment3 = this.LIZJ;
                fragment3.mView.setTag(R.id.ji7, fragment3);
                Fragment fragment4 = this.LIZJ;
                if (fragment4.mHidden) {
                    fragment4.mView.setVisibility(8);
                }
                Fragment fragment5 = this.LIZJ;
                boolean zPush2 = SceneContextTracker.push(fragment5, "performViewCreated", "fragment");
                fragment5.performViewCreated();
                SceneContextTracker.pop(zPush2);
                C2272561DqV c2272561DqV = this.LIZ;
                Fragment fragment6 = this.LIZJ;
                c2272561DqV.LJIIL(fragment6, fragment6.mView, fragment6.mSavedFragmentState, false);
                this.LIZJ.mState = 2;
            }
        }
    }

    public final Bundle LJIILL() {
        Bundle bundle = new Bundle();
        Fragment fragment = this.LIZJ;
        boolean zPush = SceneContextTracker.push(fragment, "performSaveInstanceState", "fragment");
        fragment.performSaveInstanceState(bundle);
        SceneContextTracker.pop(zPush);
        this.LIZ.LJIIIZ(this.LIZJ, bundle, false);
        if (bundle.isEmpty()) {
            bundle = null;
        }
        if (this.LIZJ.mView != null) {
            LJIILLIIL();
        }
        if (this.LIZJ.mSavedViewState != null) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putSparseParcelableArray("android:view_state", this.LIZJ.mSavedViewState);
        }
        if (this.LIZJ.mSavedViewRegistryState != null) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putBundle("android:view_registry_state", this.LIZJ.mSavedViewRegistryState);
        }
        if (!this.LIZJ.mUserVisibleHint) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putBoolean("android:user_visible_hint", this.LIZJ.mUserVisibleHint);
        }
        return bundle;
    }

    public final void LIZLLL() {
        C2280751E8w c2280751E8w;
        FragmentManager.isLoggingEnabled(3);
        Fragment fragment = this.LIZJ;
        Fragment fragment2 = fragment.mTarget;
        if (fragment2 != null) {
            C2280781E8z c2280781E8z = this.LIZIZ;
            c2280751E8w = c2280781E8z.LIZIZ.get(fragment2.mWho);
            if (c2280751E8w != null) {
                Fragment fragment3 = this.LIZJ;
                fragment3.mTargetWho = fragment3.mTarget.mWho;
                fragment3.mTarget = null;
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Fragment ");
                sb.append(this.LIZJ);
                sb.append(" declared target fragment ");
                sb.append(this.LIZJ.mTarget);
                sb.append(" that does not belong to this FragmentManager!");
                throw new IllegalStateException(StringBuilderCache.release(sb));
            }
        } else {
            String str = fragment.mTargetWho;
            if (str != null) {
                c2280751E8w = this.LIZIZ.LIZIZ.get(str);
                if (c2280751E8w == null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Fragment ");
                    sb2.append(this.LIZJ);
                    sb2.append(" declared target fragment ");
                    sb2.append(this.LIZJ.mTargetWho);
                    sb2.append(" that does not belong to this FragmentManager!");
                    throw new IllegalStateException(StringBuilderCache.release(sb2));
                }
            }
            Fragment fragment4 = this.LIZJ;
            fragment4.mHost = fragment4.mFragmentManager.getHost();
            Fragment fragment5 = this.LIZJ;
            fragment5.mParentFragment = fragment5.mFragmentManager.getParent();
            this.LIZ.LJI(this.LIZJ, false);
            Fragment fragment6 = this.LIZJ;
            boolean zPush = SceneContextTracker.push(fragment6, "performAttach", "fragment");
            fragment6.performAttach();
            SceneContextTracker.pop(zPush);
            this.LIZ.LIZIZ(this.LIZJ, false);
        }
        if (FragmentManager.USE_STATE_MANAGER || c2280751E8w.LIZJ.mState < 1) {
            c2280751E8w.LJIIJJI();
        }
        Fragment fragment42 = this.LIZJ;
        fragment42.mHost = fragment42.mFragmentManager.getHost();
        Fragment fragment52 = this.LIZJ;
        fragment52.mParentFragment = fragment52.mFragmentManager.getParent();
        this.LIZ.LJI(this.LIZJ, false);
        Fragment fragment62 = this.LIZJ;
        boolean zPush2 = SceneContextTracker.push(fragment62, "performAttach", "fragment");
        fragment62.performAttach();
        SceneContextTracker.pop(zPush2);
        this.LIZ.LIZIZ(this.LIZJ, false);
    }

    public final int LJ() {
        Fragment fragment;
        ViewGroup viewGroup;
        Fragment fragment2 = this.LIZJ;
        if (fragment2.mFragmentManager == null) {
            return fragment2.mState;
        }
        int iMin = this.LJ;
        int i = C792170Uvc.LIZ[fragment2.mMaxState.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        iMin = Math.min(iMin, -1);
                    } else {
                        iMin = Math.min(iMin, 0);
                    }
                } else {
                    iMin = Math.min(iMin, 1);
                }
            } else {
                iMin = Math.min(iMin, 5);
            }
        }
        Fragment fragment3 = this.LIZJ;
        if (fragment3.mFromLayout) {
            if (fragment3.mInLayout) {
                iMin = Math.max(this.LJ, 2);
                View view = this.LIZJ.mView;
                if (view != null && view.getParent() == null) {
                    iMin = Math.min(iMin, 2);
                }
            } else {
                iMin = this.LJ < 4 ? Math.min(iMin, fragment3.mState) : Math.min(iMin, 1);
            }
        }
        if (!this.LIZJ.mAdded) {
            iMin = Math.min(iMin, 1);
        }
        SpecialEffectsController.Operation.LifecycleImpact lifecycleImpact = null;
        if (FragmentManager.USE_STATE_MANAGER && (viewGroup = (fragment = this.LIZJ).mContainer) != null) {
            SpecialEffectsController specialEffectsControllerLJFF = SpecialEffectsController.LJFF(viewGroup, fragment.getParentFragmentManager());
            specialEffectsControllerLJFF.getClass();
            SpecialEffectsController.Operation operationLIZLLL = specialEffectsControllerLJFF.LIZLLL(this.LIZJ);
            if (operationLIZLLL != null) {
                lifecycleImpact = operationLIZLLL.LIZIZ;
            }
            Fragment fragment4 = this.LIZJ;
            Iterator<SpecialEffectsController.Operation> it = specialEffectsControllerLJFF.LIZJ.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                SpecialEffectsController.Operation next = it.next();
                if (next.LIZJ.equals(fragment4) && !next.LJFF) {
                    if (lifecycleImpact == null || lifecycleImpact == SpecialEffectsController.Operation.LifecycleImpact.NONE) {
                        lifecycleImpact = next.LIZIZ;
                    }
                }
            }
        }
        if (lifecycleImpact == SpecialEffectsController.Operation.LifecycleImpact.ADDING) {
            iMin = Math.min(iMin, 6);
        } else if (lifecycleImpact == SpecialEffectsController.Operation.LifecycleImpact.REMOVING) {
            iMin = Math.max(iMin, 3);
        } else {
            Fragment fragment5 = this.LIZJ;
            if (fragment5.mRemoving) {
                if (fragment5.isInBackStack()) {
                    iMin = Math.min(iMin, 1);
                } else {
                    iMin = Math.min(iMin, -1);
                }
            }
        }
        Fragment fragment6 = this.LIZJ;
        if (fragment6.mDeferStart && fragment6.mState < 5) {
            iMin = Math.min(iMin, 4);
        }
        FragmentManager.isLoggingEnabled(2);
        return iMin;
    }

    public final void LJII() {
        boolean z;
        boolean z2;
        Fragment fragmentLIZIZ;
        FragmentManager.isLoggingEnabled(3);
        Fragment fragment = this.LIZJ;
        boolean zIsChangingConfigurations = true;
        if (fragment.mRemoving && !fragment.isInBackStack()) {
            z = true;
        } else {
            z = false;
            C1E8V c1e8v = this.LIZIZ.LIZJ;
            if (c1e8v.a.containsKey(this.LIZJ.mWho)) {
                if (c1e8v.d) {
                    z2 = c1e8v.e;
                } else {
                    z2 = !c1e8v.f;
                }
                if (!z2) {
                    String str = this.LIZJ.mTargetWho;
                    if (str != null && (fragmentLIZIZ = this.LIZIZ.LIZIZ(str)) != null && fragmentLIZIZ.mRetainInstance) {
                        this.LIZJ.mTarget = fragmentLIZIZ;
                    }
                    this.LIZJ.mState = 0;
                    return;
                }
            }
        }
        C1E92<?> c1e92 = this.LIZJ.mHost;
        if (c1e92 instanceof ViewModelStoreOwner) {
            zIsChangingConfigurations = this.LIZIZ.LIZJ.e;
        } else {
            Context context = c1e92.b;
            if (context instanceof Activity) {
                zIsChangingConfigurations = true ^ ((Activity) context).isChangingConfigurations();
            }
        }
        if (z || zIsChangingConfigurations) {
            C1E8V c1e8v2 = this.LIZIZ.LIZJ;
            Fragment fragment2 = this.LIZJ;
            c1e8v2.getClass();
            FragmentManager.isLoggingEnabled(3);
            C1E8V c1e8v3 = c1e8v2.b.get(fragment2.mWho);
            if (c1e8v3 != null) {
                c1e8v3.onCleared();
                c1e8v2.b.remove(fragment2.mWho);
            }
            ViewModelStore viewModelStore = c1e8v2.c.get(fragment2.mWho);
            if (viewModelStore != null) {
                viewModelStore.clear();
                c1e8v2.c.remove(fragment2.mWho);
            }
        }
        Fragment fragment3 = this.LIZJ;
        boolean zPush = SceneContextTracker.push(fragment3, "performDestroy", "fragment");
        fragment3.performDestroy();
        SceneContextTracker.pop(zPush);
        this.LIZ.LIZLLL(this.LIZJ, false);
        Iterator it = ((ArrayList) this.LIZIZ.LIZLLL()).iterator();
        while (it.hasNext()) {
            C2280751E8w c2280751E8w = (C2280751E8w) it.next();
            if (c2280751E8w != null) {
                Fragment fragment4 = c2280751E8w.LIZJ;
                if (this.LIZJ.mWho.equals(fragment4.mTargetWho)) {
                    fragment4.mTarget = this.LIZJ;
                    fragment4.mTargetWho = null;
                }
            }
        }
        Fragment fragment5 = this.LIZJ;
        String str2 = fragment5.mTargetWho;
        if (str2 != null) {
            fragment5.mTarget = this.LIZIZ.LIZIZ(str2);
        }
        this.LIZIZ.LJII(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x009c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJJI() {
        /*
            r9 = this;
            androidx.fragment.app.Fragment r2 = r9.LIZJ
            com.bytedance.ies.abmock.ABManager r4 = com.bytedance.ies.abmock.ABManager.getInstance()     // Catch: java.lang.Exception -> L37
            java.lang.String r3 = "douyin_refined_boost_ab"
            r1 = 0
            r0 = 1
            r6 = 31744(0x7c00, float:4.4483E-41)
            int r0 = r4.getIntValue(r0, r3, r6, r1)     // Catch: java.lang.Exception -> L37
            r0 = r0 & 4
            if (r0 == 0) goto L33
            com.bytedance.ies.abmock.ABManager r3 = com.bytedance.ies.abmock.ABManager.getInstance()     // Catch: java.lang.Exception -> L37
            r4 = 1
            java.lang.String r5 = "douyin_framework_perflock_control_ab"
            java.lang.Class<X.1ECV> r7 = X.C1ECV.class
            r8 = 0
            java.lang.Object r1 = r3.getValueSafely(r4, r5, r6, r7, r8)     // Catch: java.lang.Exception -> L37
            X.1ECV r1 = (X.C1ECV) r1     // Catch: java.lang.Exception -> L37
            if (r1 == 0) goto L33
            boolean r0 = r1.LIZ     // Catch: java.lang.Exception -> L37
            if (r0 == 0) goto L33
            int r3 = r1.LIZIZ     // Catch: java.lang.Exception -> L37
            java.lang.String r1 = r1.LIZJ     // Catch: java.lang.Exception -> L37
            r0 = 50
            com.bytedance.sysoptimizer.perflock.PerfLockBooster.boostByFrameworkPerfLock(r8, r3, r1, r0)     // Catch: java.lang.Exception -> L37
        L33:
            r9.LIZJ()     // Catch: java.lang.Exception -> L37
            return
        L37:
            r7 = move-exception
            java.lang.String r5 = ""
            if (r2 == 0) goto L3d
            goto L3f
        L3d:
            r6 = r5
            goto L47
        L3f:
            java.lang.Class r0 = r2.getClass()     // Catch: java.lang.Exception -> L90
            java.lang.String r6 = r0.getName()     // Catch: java.lang.Exception -> L90
        L47:
            com.bytedance.ies.ugc.appcontext.AppMonitor r0 = com.bytedance.ies.ugc.appcontext.AppMonitor.INSTANCE     // Catch: java.lang.Exception -> L90
            android.app.Activity r0 = r0.getCurrentActivity()     // Catch: java.lang.Exception -> L90
            if (r0 == 0) goto L8e
            java.lang.Class r0 = r0.getClass()     // Catch: java.lang.Exception -> L90
            java.lang.String r1 = r0.getName()     // Catch: java.lang.Exception -> L90
        L57:
            com.ss.android.ugc.aweme.app.event.EventJsonBuilder r3 = com.ss.android.ugc.aweme.app.event.EventJsonBuilder.newBuilder()     // Catch: java.lang.Exception -> L90
            java.lang.String r0 = "fragmentname"
            r3.addValuePair(r0, r6)     // Catch: java.lang.Exception -> L90
            java.lang.String r0 = "currentActivity"
            r3.addValuePair(r0, r1)     // Catch: java.lang.Exception -> L90
            java.lang.String r1 = "errorMsg"
            java.lang.String r0 = android.util.Log.getStackTraceString(r7)     // Catch: java.lang.Exception -> L90
            r3.addValuePair(r1, r0)     // Catch: java.lang.Exception -> L90
            org.json.JSONObject r0 = r3.build()     // Catch: java.lang.Exception -> L90
            java.lang.String r4 = "fragment_crash_log"
            com.ss.android.ugc.aweme.app.event.EventJsonBuilder r3 = com.ss.android.ugc.aweme.app.event.EventJsonBuilder.newBuilder()     // Catch: java.lang.Exception -> L90
            java.lang.String r1 = "errorDesc"
            java.lang.String r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r0)     // Catch: java.lang.Exception -> L90
            r3.addValuePair(r1, r0)     // Catch: java.lang.Exception -> L90
            java.lang.String r0 = "fragment_name"
            r3.addValuePair(r0, r6)     // Catch: java.lang.Exception -> L90
            org.json.JSONObject r0 = r3.build()     // Catch: java.lang.Exception -> L90
            X.C1271630j5S.monitorCommonLog(r4, r5, r0)     // Catch: java.lang.Exception -> L90
            goto L90
        L8e:
            r1 = r5
            goto L57
        L90:
            java.util.List<java.lang.Class> r0 = com.ss.android.ugc.aweme.lancet.TryFixFragmentManagerCrashLancet.WHITE_LIST
            java.util.Iterator r1 = r0.iterator()
        L96:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto La9
            java.lang.Object r0 = r1.next()
            java.lang.Class r0 = (java.lang.Class) r0
            boolean r0 = r0.isInstance(r2)
            if (r0 == 0) goto L96
            return
        La9:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2280751E8w.LJIIJJI():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILJJIL() {
        /*
            r5 = this;
            r0 = 3
            androidx.fragment.app.FragmentManager.isLoggingEnabled(r0)
            androidx.fragment.app.Fragment r0 = r5.LIZJ
            android.view.View r3 = r0.getFocusedView()
            r4 = 0
            if (r3 == 0) goto L64
            androidx.fragment.app.Fragment r0 = r5.LIZJ
            android.view.View r0 = r0.mView
            if (r3 == r0) goto L24
            android.view.ViewParent r1 = r3.getParent()
        L17:
            if (r1 == 0) goto L64
            androidx.fragment.app.Fragment r0 = r5.LIZJ
            android.view.View r0 = r0.mView
            if (r1 == r0) goto L24
            android.view.ViewParent r1 = r1.getParent()
            goto L17
        L24:
            boolean r2 = r3.requestFocus()
            r0 = 2
            boolean r0 = androidx.fragment.app.FragmentManager.isLoggingEnabled(r0)
            if (r0 == 0) goto L64
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "requestFocus: Restoring focused view "
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = " "
            r1.append(r0)
            if (r2 == 0) goto L8a
            java.lang.String r0 = "succeeded"
        L44:
            r1.append(r0)
            java.lang.String r0 = " on Fragment "
            r1.append(r0)
            androidx.fragment.app.Fragment r0 = r5.LIZJ
            r1.append(r0)
            java.lang.String r0 = " resulting in focused view "
            r1.append(r0)
            androidx.fragment.app.Fragment r0 = r5.LIZJ
            android.view.View r0 = r0.mView
            android.view.View r0 = r0.findFocus()
            r1.append(r0)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
        L64:
            androidx.fragment.app.Fragment r0 = r5.LIZJ
            r3 = 0
            r0.setFocusedView(r3)
            androidx.fragment.app.Fragment r2 = r5.LIZJ
            java.lang.String r1 = "performResume"
            java.lang.String r0 = "fragment"
            boolean r0 = com.bytedance.timon.scenecontext.SceneContextTracker.push(r2, r1, r0)
            r2.performResume()
            com.bytedance.timon.scenecontext.SceneContextTracker.pop(r0)
            X.1DqV r1 = r5.LIZ
            androidx.fragment.app.Fragment r0 = r5.LIZJ
            r1.LJIIIIZZ(r0, r4)
            androidx.fragment.app.Fragment r0 = r5.LIZJ
            r0.mSavedFragmentState = r3
            r0.mSavedViewState = r3
            r0.mSavedViewRegistryState = r3
            return
        L8a:
            java.lang.String r0 = "failed"
            goto L44
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2280751E8w.LJIILJJIL():void");
    }

    public final void LJIILLIIL() {
        if (!C1221100hlx.LIZ) {
            if (this.LIZJ.mView != null) {
                SparseArray<Parcelable> sparseArray = new SparseArray<>();
                this.LIZJ.mView.saveHierarchyState(sparseArray);
                if (sparseArray.size() > 0) {
                    this.LIZJ.mSavedViewState = sparseArray;
                }
                Bundle bundle = new Bundle();
                this.LIZJ.mViewLifecycleOwner.e.performSave(bundle);
                if (!bundle.isEmpty()) {
                    this.LIZJ.mSavedViewRegistryState = bundle;
                    return;
                }
                return;
            }
            return;
        }
        Fragment fragment = this.LIZJ;
        if (fragment.getView() == null) {
            return;
        }
        Integer num = C1221100hlx.LIZIZ.get(fragment.getClass().getName());
        if (num == null) {
            num = 10;
        }
        SparseArray<Parcelable> sparseArray2 = new SparseArray<>(num.intValue());
        fragment.getView().saveHierarchyState(sparseArray2);
        if (sparseArray2.size() > 0) {
            fragment.mSavedViewState = sparseArray2;
        }
        Bundle bundle2 = new Bundle();
        ((C2276501Dwr) fragment.getViewLifecycleOwner()).e.performSave(bundle2);
        if (bundle2.isEmpty()) {
            return;
        }
        fragment.mSavedViewRegistryState = bundle2;
    }

    public final void LIZJ() {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        if (this.LIZLLL) {
            FragmentManager.isLoggingEnabled(2);
            return;
        }
        try {
            this.LIZLLL = true;
            while (true) {
                int iLJ = LJ();
                Fragment fragment = this.LIZJ;
                int i = fragment.mState;
                if (iLJ != i) {
                    if (iLJ > i) {
                        switch (i + 1) {
                            case 0:
                                LIZLLL();
                                break;
                            case 1:
                                LJFF();
                                break;
                            case 2:
                                LJIIJ();
                                LJI();
                                break;
                            case 3:
                                LIZ();
                                break;
                            case 4:
                                if (fragment.mView != null && (viewGroup2 = fragment.mContainer) != null) {
                                    SpecialEffectsController specialEffectsControllerLJFF = SpecialEffectsController.LJFF(viewGroup2, fragment.getParentFragmentManager());
                                    SpecialEffectsController.Operation.State stateFrom = SpecialEffectsController.Operation.State.from(this.LIZJ.mView.getVisibility());
                                    specialEffectsControllerLJFF.getClass();
                                    FragmentManager.isLoggingEnabled(2);
                                    specialEffectsControllerLJFF.LIZ(stateFrom, SpecialEffectsController.Operation.LifecycleImpact.ADDING, this);
                                }
                                this.LIZJ.mState = 4;
                                break;
                            case 5:
                                LJIIZILJ();
                                break;
                            case 6:
                                fragment.mState = 6;
                                break;
                            case 7:
                                LJIILJJIL();
                                break;
                        }
                    } else {
                        switch (i - 1) {
                            case -1:
                                LJIIIZ();
                                break;
                            case 0:
                                LJII();
                                break;
                            case 1:
                                LJIIIIZZ();
                                this.LIZJ.mState = 1;
                                break;
                            case 2:
                                fragment.mInLayout = false;
                                fragment.mState = 2;
                                break;
                            case 3:
                                FragmentManager.isLoggingEnabled(3);
                                Fragment fragment2 = this.LIZJ;
                                if (fragment2.mView != null && fragment2.mSavedViewState == null) {
                                    LJIILLIIL();
                                }
                                Fragment fragment3 = this.LIZJ;
                                if (fragment3.mView != null && (viewGroup3 = fragment3.mContainer) != null) {
                                    SpecialEffectsController specialEffectsControllerLJFF2 = SpecialEffectsController.LJFF(viewGroup3, fragment3.getParentFragmentManager());
                                    specialEffectsControllerLJFF2.getClass();
                                    FragmentManager.isLoggingEnabled(2);
                                    specialEffectsControllerLJFF2.LIZ(SpecialEffectsController.Operation.State.REMOVED, SpecialEffectsController.Operation.LifecycleImpact.REMOVING, this);
                                }
                                this.LIZJ.mState = 3;
                                break;
                            case 4:
                                LJIJ();
                                break;
                            case 5:
                                fragment.mState = 5;
                                break;
                            case 6:
                                LJIIL();
                                break;
                        }
                    }
                } else {
                    if (FragmentManager.USE_STATE_MANAGER && fragment.mHiddenChanged) {
                        if (fragment.mView != null && (viewGroup = fragment.mContainer) != null) {
                            SpecialEffectsController specialEffectsControllerLJFF3 = SpecialEffectsController.LJFF(viewGroup, fragment.getParentFragmentManager());
                            if (this.LIZJ.mHidden) {
                                specialEffectsControllerLJFF3.getClass();
                                FragmentManager.isLoggingEnabled(2);
                                specialEffectsControllerLJFF3.LIZ(SpecialEffectsController.Operation.State.GONE, SpecialEffectsController.Operation.LifecycleImpact.NONE, this);
                            } else {
                                specialEffectsControllerLJFF3.getClass();
                                FragmentManager.isLoggingEnabled(2);
                                specialEffectsControllerLJFF3.LIZ(SpecialEffectsController.Operation.State.VISIBLE, SpecialEffectsController.Operation.LifecycleImpact.NONE, this);
                            }
                        }
                        Fragment fragment4 = this.LIZJ;
                        FragmentManager fragmentManager = fragment4.mFragmentManager;
                        if (fragmentManager != null) {
                            fragmentManager.invalidateMenuForFragment(fragment4);
                        }
                        Fragment fragment5 = this.LIZJ;
                        fragment5.mHiddenChanged = false;
                        fragment5.onHiddenChanged(fragment5.mHidden);
                    }
                    return;
                }
            }
        } finally {
            this.LIZLLL = false;
        }
    }

    public final void LJI() {
        String resourceName;
        if (this.LIZJ.mFromLayout) {
            return;
        }
        FragmentManager.isLoggingEnabled(3);
        Fragment fragment = this.LIZJ;
        LayoutInflater layoutInflaterPerformGetLayoutInflater = fragment.performGetLayoutInflater(fragment.mSavedFragmentState);
        Fragment fragment2 = this.LIZJ;
        ViewGroup viewGroup = fragment2.mContainer;
        if (viewGroup == null) {
            int i = fragment2.mContainerId;
            if (i != 0) {
                if (i != -1) {
                    viewGroup = (ViewGroup) fragment2.mFragmentManager.getContainer().LIZ(this.LIZJ.mContainerId);
                    if (viewGroup == null) {
                        Fragment fragment3 = this.LIZJ;
                        if (!fragment3.mRestored) {
                            try {
                                resourceName = fragment3.getResources().getResourceName(this.LIZJ.mContainerId);
                            } catch (Resources.NotFoundException unused) {
                                resourceName = "unknown";
                            }
                            throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(this.LIZJ.mContainerId) + " (" + resourceName + ") for fragment " + this.LIZJ);
                        }
                    }
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Cannot create fragment ");
                    sb.append(this.LIZJ);
                    sb.append(" for a container view with no id");
                    throw new IllegalArgumentException(StringBuilderCache.release(sb));
                }
            } else {
                viewGroup = null;
            }
        }
        Fragment fragment4 = this.LIZJ;
        fragment4.mContainer = viewGroup;
        Bundle bundle = fragment4.mSavedFragmentState;
        boolean zPush = SceneContextTracker.push(fragment4, "performCreateView", "fragment");
        fragment4.performCreateView(layoutInflaterPerformGetLayoutInflater, viewGroup, bundle);
        SceneContextTracker.pop(zPush);
        View view = this.LIZJ.mView;
        if (view != null) {
            boolean z = false;
            view.setSaveFromParentEnabled(false);
            Fragment fragment5 = this.LIZJ;
            fragment5.mView.setTag(R.id.ji7, fragment5);
            if (viewGroup != null) {
                LIZIZ();
            }
            Fragment fragment6 = this.LIZJ;
            if (fragment6.mHidden) {
                fragment6.mView.setVisibility(8);
            }
            if (ViewCompat.isAttachedToWindow(this.LIZJ.mView)) {
                ViewCompat.requestApplyInsets(this.LIZJ.mView);
            } else {
                final View view2 = this.LIZJ.mView;
                view2.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.1E5Z
                    @Override // android.view.View.OnAttachStateChangeListener
                    public final void onViewDetachedFromWindow(View view3) {
                    }

                    @Override // android.view.View.OnAttachStateChangeListener
                    public final void onViewAttachedToWindow(View view3) {
                        view2.removeOnAttachStateChangeListener(this);
                        ViewCompat.requestApplyInsets(view2);
                    }
                });
            }
            Fragment fragment7 = this.LIZJ;
            boolean zPush2 = SceneContextTracker.push(fragment7, "performViewCreated", "fragment");
            fragment7.performViewCreated();
            SceneContextTracker.pop(zPush2);
            C2272561DqV c2272561DqV = this.LIZ;
            Fragment fragment8 = this.LIZJ;
            c2272561DqV.LJIIL(fragment8, fragment8.mView, fragment8.mSavedFragmentState, false);
            int visibility = this.LIZJ.mView.getVisibility();
            float alpha = this.LIZJ.mView.getAlpha();
            if (FragmentManager.USE_STATE_MANAGER) {
                this.LIZJ.setPostOnViewCreatedAlpha(alpha);
                Fragment fragment9 = this.LIZJ;
                if (fragment9.mContainer != null && visibility == 0) {
                    View viewFindFocus = fragment9.mView.findFocus();
                    if (viewFindFocus != null) {
                        this.LIZJ.setFocusedView(viewFindFocus);
                        FragmentManager.isLoggingEnabled(2);
                    }
                    this.LIZJ.mView.setAlpha(0.0f);
                }
            } else {
                Fragment fragment10 = this.LIZJ;
                if (visibility == 0 && fragment10.mContainer != null) {
                    z = true;
                }
                fragment10.mIsNewlyAdded = z;
            }
        }
        this.LIZJ.mState = 2;
    }

    public final void LJIILIIL(ClassLoader classLoader) {
        Bundle bundle = this.LIZJ.mSavedFragmentState;
        if (bundle == null) {
            return;
        }
        bundle.setClassLoader(classLoader);
        Fragment fragment = this.LIZJ;
        fragment.mSavedViewState = fragment.mSavedFragmentState.getSparseParcelableArray("android:view_state");
        Fragment fragment2 = this.LIZJ;
        fragment2.mSavedViewRegistryState = fragment2.mSavedFragmentState.getBundle("android:view_registry_state");
        Fragment fragment3 = this.LIZJ;
        fragment3.mTargetWho = fragment3.mSavedFragmentState.getString("android:target_state");
        Fragment fragment4 = this.LIZJ;
        if (fragment4.mTargetWho != null) {
            fragment4.mTargetRequestCode = fragment4.mSavedFragmentState.getInt("android:target_req_state", 0);
        }
        Fragment fragment5 = this.LIZJ;
        Boolean bool = fragment5.mSavedUserVisibleHint;
        if (bool != null) {
            fragment5.mUserVisibleHint = bool.booleanValue();
            this.LIZJ.mSavedUserVisibleHint = null;
        } else {
            fragment5.mUserVisibleHint = fragment5.mSavedFragmentState.getBoolean("android:user_visible_hint", true);
        }
        Fragment fragment6 = this.LIZJ;
        if (!fragment6.mUserVisibleHint) {
            fragment6.mDeferStart = true;
        }
    }

    public C2280751E8w(C2272561DqV c2272561DqV, C2280781E8z c2280781E8z, Fragment fragment) {
        this.LIZ = c2272561DqV;
        this.LIZIZ = c2280781E8z;
        this.LIZJ = fragment;
    }

    public C2280751E8w(C2272561DqV c2272561DqV, C2280781E8z c2280781E8z, Fragment fragment, FragmentState fragmentState) {
        String str;
        this.LIZ = c2272561DqV;
        this.LIZIZ = c2280781E8z;
        this.LIZJ = fragment;
        fragment.mSavedViewState = null;
        fragment.mSavedViewRegistryState = null;
        fragment.mBackStackNesting = 0;
        fragment.mInLayout = false;
        fragment.mAdded = false;
        Fragment fragment2 = fragment.mTarget;
        if (fragment2 != null) {
            str = fragment2.mWho;
        } else {
            str = null;
        }
        fragment.mTargetWho = str;
        fragment.mTarget = null;
        Bundle bundle = fragmentState.mSavedFragmentState;
        if (bundle != null) {
            fragment.mSavedFragmentState = bundle;
        } else {
            fragment.mSavedFragmentState = new Bundle();
        }
    }

    public C2280751E8w(C2272561DqV c2272561DqV, C2280781E8z c2280781E8z, ClassLoader classLoader, FragmentFactory fragmentFactory, FragmentState fragmentState) {
        this.LIZ = c2272561DqV;
        this.LIZIZ = c2280781E8z;
        Fragment fragmentInstantiate = fragmentFactory.instantiate(classLoader, fragmentState.mClassName);
        this.LIZJ = fragmentInstantiate;
        Bundle bundle = fragmentState.mArguments;
        if (bundle != null) {
            bundle.setClassLoader(classLoader);
        }
        fragmentInstantiate.setArguments(fragmentState.mArguments);
        fragmentInstantiate.mWho = fragmentState.mWho;
        fragmentInstantiate.mFromLayout = fragmentState.mFromLayout;
        fragmentInstantiate.mRestored = true;
        fragmentInstantiate.mFragmentId = fragmentState.mFragmentId;
        fragmentInstantiate.mContainerId = fragmentState.mContainerId;
        fragmentInstantiate.mTag = fragmentState.mTag;
        fragmentInstantiate.mRetainInstance = fragmentState.mRetainInstance;
        fragmentInstantiate.mRemoving = fragmentState.mRemoving;
        fragmentInstantiate.mDetached = fragmentState.mDetached;
        fragmentInstantiate.mHidden = fragmentState.mHidden;
        fragmentInstantiate.mMaxState = Lifecycle.State.values()[fragmentState.mMaxLifecycleState];
        Bundle bundle2 = fragmentState.mSavedFragmentState;
        if (bundle2 != null) {
            fragmentInstantiate.mSavedFragmentState = bundle2;
        } else {
            fragmentInstantiate.mSavedFragmentState = new Bundle();
        }
        FragmentManager.isLoggingEnabled(2);
    }
}
