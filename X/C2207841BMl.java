package X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.feed.panel.TabChangeType;
import com.ss.android.ugc.aweme.feed.ui.IStaggeredNearByFragment;
import com.ss.android.ugc.aweme.homepage.log.PLog;
import com.ss.android.ugc.aweme.lego.lazy.LazyFragmentPagerAdapter;
import com.ss.android.ugc.aweme.log.ab.HpHomeLogPerformanceOptExp;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BMl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public class C2207841BMl extends C1B2O implements InterfaceC1109200erT, InterfaceC1109440err, InterfaceC202384140t, LazyFragmentPagerAdapter.Laziable {

    /* renamed from: m, reason: collision with root package name */
    public C2207411BKu f4605m;
    public boolean n;
    public InterfaceC2207861BMn p;
    public InterfaceC202449143g q;
    public String l = "";
    public boolean o = true;
    public final C1BKU r = new InterfaceC202449143g() { // from class: X.1BKU
        @Override // X.InterfaceC202449143g
        public final void onRefreshFinish() {
            InterfaceC202449143g interfaceC202449143g = this.LIZ.q;
            if (interfaceC202449143g != null) {
                interfaceC202449143g.onRefreshFinish();
            }
        }

        @Override // X.InterfaceC202449143g
        public final void onRefreshStartManually() {
            InterfaceC202449143g interfaceC202449143g = this.LIZ.q;
            if (interfaceC202449143g != null) {
                interfaceC202449143g.onRefreshStartManually();
            }
        }

        @Override // X.InterfaceC202449143g
        public final void onReleaseAndRefresh() {
            InterfaceC202449143g interfaceC202449143g = this.LIZ.q;
            if (interfaceC202449143g != null) {
                interfaceC202449143g.onReleaseAndRefresh();
            }
        }

        @Override // X.InterfaceC202449143g
        public final void onReleaseAndScrollBack() {
            InterfaceC202449143g interfaceC202449143g = this.LIZ.q;
            if (interfaceC202449143g != null) {
                interfaceC202449143g.onReleaseAndScrollBack();
            }
        }

        @Override // X.InterfaceC202449143g
        public final void LIZ(boolean z) {
            InterfaceC202449143g interfaceC202449143g = this.LIZ.q;
            if (interfaceC202449143g != null) {
                interfaceC202449143g.LIZ(z);
            }
        }

        @Override // X.InterfaceC202449143g
        public final void onOverScroll(float f, float f2) {
            InterfaceC202449143g interfaceC202449143g = this.LIZ.q;
            if (interfaceC202449143g != null) {
                interfaceC202449143g.onOverScroll(f, f2);
            }
        }
    };
    public final C2207851BMm s = new InterfaceC2207921BMt() { // from class: X.1BMm
        public boolean LIZ;

        /* JADX WARN: Multi-variable type inference failed */
        @Override // X.InterfaceC2207921BMt
        public final void LJFF(Fragment fragment) {
            InterfaceC202384140t interfaceC202384140t;
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            if ((fragment instanceof InterfaceC202384140t) && (interfaceC202384140t = (InterfaceC202384140t) fragment) != null) {
                interfaceC202384140t.Pf(this.LIZIZ.r);
            }
        }

        @Override // X.InterfaceC2207921BMt
        public final void LIZ(String tabId) {
            Boolean boolValueOf;
            C2209671BTm viewModel;
            MutableLiveData<Boolean> mutableLiveData;
            C2207911BMs c2207911BMsLIZIZ;
            C2207911BMs c2207911BMsLIZJ;
            C1BN7 c1bn7;
            Intrinsics.checkNotNullParameter(tabId, "tabId");
            C2207411BKu c2207411BKu = this.LIZIZ.f4605m;
            Boolean value = null;
            if (c2207411BKu != null && (c2207911BMsLIZIZ = c2207411BKu.LIZIZ()) != null && (c2207911BMsLIZJ = C2207911BMs.LIZJ(c2207911BMsLIZIZ, tabId, false)) != null && (c1bn7 = c2207911BMsLIZJ.LJI) != null) {
                boolValueOf = Boolean.valueOf(c1bn7.isDarkMode());
            } else {
                boolValueOf = null;
            }
            ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
            if (topTabAbility != null && (viewModel = topTabAbility.getViewModel()) != null && (mutableLiveData = viewModel.b) != null) {
                value = mutableLiveData.getValue();
            }
            if (!Intrinsics.areEqual(boolValueOf, value)) {
                C1BTA.LIZIZ.LJIILL(Boolean.FALSE, this.LIZIZ.l);
            }
            if (this.LIZIZ.n && this.LIZ) {
                this.LIZIZ.EV(!(r1.getCurrentFragment() instanceof InterfaceC1681770tky));
                this.LIZIZ.GV(new C1690660tzJ(5, 2, 0));
            }
            this.LIZ = true;
        }

        @Override // X.InterfaceC2207921BMt
        public final void LIZIZ(int i, String tabId) {
            ActivityResultCaller fragment;
            Intrinsics.checkNotNullParameter(tabId, "tabId");
            C2207411BKu c2207411BKu = this.LIZIZ.f4605m;
            C1B2O c1b2o = null;
            if (c2207411BKu != null) {
                fragment = c2207411BKu.LIZ.getFragment(i);
            } else {
                fragment = null;
            }
            if (fragment instanceof C1B2O) {
                c1b2o = (C1B2O) fragment;
            }
            String str = C1232120i3j.LIZ;
            TabChangeType callFrom = TabChangeType.XTabChange;
            Intrinsics.checkNotNullParameter(callFrom, "callFrom");
            C1232120i3j.LIZIZ = callFrom;
            C1232120i3j.LIZ = tabId;
            this.LIZIZ.CV(c1b2o);
            this.LIZIZ.FV(c1b2o, new C1690660tzJ(5, 2, 0));
        }
    };

    @Override // X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/homepage/ui/recommend/XContainerFragment";
    }

    @Override // X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "XContainerFragment";
    }

    @Override // X.InterfaceC1109440err
    /* renamed from: BV, reason: merged with bridge method [inline-methods] */
    public final C1B2O getCurrentFragment() {
        Fragment fragment;
        InterfaceC2207861BMn interfaceC2207861BMn = this.p;
        if (interfaceC2207861BMn == null) {
            return null;
        }
        C2207411BKu c2207411BKu = this.f4605m;
        if (c2207411BKu != null) {
            Intrinsics.checkNotNull(interfaceC2207861BMn);
            fragment = c2207411BKu.LIZ.getFragment(interfaceC2207861BMn.getCurrentItem());
        } else {
            fragment = null;
        }
        if (!(fragment instanceof C1B2O)) {
            return null;
        }
        return (C1B2O) fragment;
    }

    @Override // X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        C2207891BMq c2207891BMq = C2207891BMq.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDestroyView, ");
        sb.append(this);
        String strRelease = StringBuilderCache.release(sb);
        if (!HpHomeLogPerformanceOptExp.LIZ()) {
            c2207891BMq.getClass();
            PLog.LJFF("XContainerFragment", strRelease);
        }
        C2207411BKu c2207411BKu = this.f4605m;
        if (c2207411BKu != null) {
            C2207851BMm tabChangeListener = this.s;
            Intrinsics.checkNotNullParameter(tabChangeListener, "tabChangeListener");
            c2207411BKu.LIZ.LJ(tabChangeListener);
        }
    }

    @Override // X.C1B2O
    public final void handlePageResume(boolean z) {
        EV(z);
        super.handlePageResume(z);
    }

    @Override // X.C1B2O
    public final void handlePageStop(boolean z) {
        CV(getCurrentFragment());
        super.handlePageStop(z);
    }

    @Override // X.C1B2O, X.InterfaceC1025670cgk
    public final void handleResumeP(C1690660tzJ c1690660tzJ) {
        SceneContextTracker.pop(SceneContextTracker.push(this, "handleResumeP", "fragment"));
        GV(c1690660tzJ);
    }

    @Override // X.C1B2O
    public final boolean nf(boolean z) {
        C1B2O currentFragment = getCurrentFragment();
        if (currentFragment != null) {
            return currentFragment.nf(z);
        }
        return false;
    }

    @Override // X.InterfaceC1109440err
    public final Fragment getFragment(int i) {
        Fragment fragment;
        if (this.p == null) {
            return null;
        }
        C2207411BKu c2207411BKu = this.f4605m;
        if (c2207411BKu != null) {
            fragment = c2207411BKu.LIZ.getFragment(i);
        } else {
            fragment = null;
        }
        if (!(fragment instanceof C1B2O)) {
            return null;
        }
        return fragment;
    }

    @Override // X.C1B2O, X.InterfaceC1025670cgk
    public final void handlePauseP(C1690660tzJ c1690660tzJ) {
        SceneContextTracker.pop(SceneContextTracker.push(this, "handlePauseP", "fragment"));
        FV(getCurrentFragment(), c1690660tzJ);
    }

    @Override // androidx.fragment.app.Fragment
    public final void setArguments(Bundle bundle) {
        String string;
        super.setArguments(bundle);
        if (bundle == null || (string = bundle.getString("tab_id")) == null) {
            string = "";
        }
        this.l = string;
    }

    @Override // X.C1B2O, androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        if (this.n == z) {
            return;
        }
        this.n = z;
        HV(getCurrentFragment(), z, 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void CV(C1B2O c1b2o) {
        IStaggeredNearByFragment iStaggeredNearByFragment;
        if (c1b2o == 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("handlePageStop, ");
            sb.append(this.l);
            sb.append(", fragment null.");
            EnsureManager.ensureNotReachHere(StringBuilderCache.release(sb));
            return;
        }
        c1b2o.handlePageStop(false);
        if ((c1b2o instanceof IStaggeredNearByFragment) && (iStaggeredNearByFragment = (IStaggeredNearByFragment) c1b2o) != null) {
            iStaggeredNearByFragment.handlePageStop();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void EV(final boolean z) {
        IStaggeredNearByFragment iStaggeredNearByFragment;
        if (!this.n) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("innerHandlePageResume, ");
            sb.append(this.l);
            sb.append(", 有拦截行为.");
            EnsureManager.ensureNotReachHere(StringBuilderCache.release(sb));
            return;
        }
        C1B2O currentFragment = getCurrentFragment();
        if (currentFragment == 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("innerHandlePageResume, ");
            sb2.append(this.l);
            sb2.append(", currentFragment null.");
            EnsureManager.ensureNotReachHere(StringBuilderCache.release(sb2));
            return;
        }
        if (currentFragment.getView() == null) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("XContainerFragment innerHandlePageResume, view null, ");
            sb3.append(this.l);
            sb3.append(", ");
            sb3.append(currentFragment);
            EnsureManager.ensureNotReachHere(StringBuilderCache.release(sb3));
            InterfaceC2207861BMn interfaceC2207861BMn = this.p;
            if (interfaceC2207861BMn != null) {
                interfaceC2207861BMn.postDelayed(new Runnable() { // from class: X.1BMp
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.EV(z);
                    }
                }, 50L);
                return;
            }
            return;
        }
        currentFragment.handlePageResume(z);
        if ((currentFragment instanceof IStaggeredNearByFragment) && (iStaggeredNearByFragment = (IStaggeredNearByFragment) currentFragment) != null) {
            iStaggeredNearByFragment.handlePageResume();
        }
    }

    public final void GV(final C1690660tzJ c1690660tzJ) {
        if (!this.n) {
            return;
        }
        C1B2O currentFragment = getCurrentFragment();
        if (currentFragment == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("innerHandleResume, ");
            sb.append(this.l);
            sb.append(", currentFragment null.");
            EnsureManager.ensureNotReachHere(StringBuilderCache.release(sb));
            return;
        }
        if (currentFragment.getView() == null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("XContainerFragment innerHandleResume, view null, ");
            sb2.append(this.l);
            sb2.append(", ");
            sb2.append(currentFragment);
            EnsureManager.ensureNotReachHere(StringBuilderCache.release(sb2));
            InterfaceC2207861BMn interfaceC2207861BMn = this.p;
            if (interfaceC2207861BMn != null) {
                interfaceC2207861BMn.postDelayed(new Runnable() { // from class: X.1BKV
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C2207841BMl c2207841BMl = this.a;
                        C1690660tzJ c1690660tzJ2 = c1690660tzJ;
                        boolean zPush = SceneContextTracker.push(c2207841BMl, "handleResumeP", "fragment");
                        c2207841BMl.handleResumeP(c1690660tzJ2);
                        SceneContextTracker.pop(zPush);
                    }
                }, 50L);
                return;
            }
            return;
        }
        boolean zPush = SceneContextTracker.push(currentFragment, "handleResumeP", "fragment");
        currentFragment.handleResumeP(c1690660tzJ);
        SceneContextTracker.pop(zPush);
    }

    @Override // X.InterfaceC202384140t
    public final void Pf(InterfaceC202449143g interfaceC202449143g) {
        InterfaceC202384140t interfaceC202384140t;
        C1BQV c1bqv;
        C1BNM c1bnm;
        WeakReference<Fragment> weakReference;
        this.q = interfaceC202449143g;
        C2207411BKu c2207411BKu = this.f4605m;
        if (c2207411BKu == null) {
            return;
        }
        Intrinsics.checkNotNull(c2207411BKu);
        Iterator it = ((ArrayList) c2207411BKu.LIZIZ().LIZJ).iterator();
        while (it.hasNext()) {
            C1BN7 c1bn7 = ((C2207911BMs) it.next()).LJI;
            ActivityResultCaller activityResultCaller = null;
            if ((c1bn7 instanceof C1BQV) && (c1bqv = (C1BQV) c1bn7) != null && (c1bnm = c1bqv.a) != null && (weakReference = c1bnm.LIZJ) != null) {
                activityResultCaller = (Fragment) weakReference.get();
            }
            if ((activityResultCaller instanceof InterfaceC202384140t) && (interfaceC202384140t = (InterfaceC202384140t) activityResultCaller) != null) {
                interfaceC202384140t.Pf(this.r);
            }
        }
    }

    public final void FV(C1B2O c1b2o, C1690660tzJ c1690660tzJ) {
        if (c1b2o == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("innerHandlePauseP, ");
            sb.append(this.l);
            sb.append(", fragment null.");
            EnsureManager.ensureNotReachHere(StringBuilderCache.release(sb));
            return;
        }
        boolean zPush = SceneContextTracker.push(c1b2o, "handlePauseP", "fragment");
        c1b2o.handlePauseP(c1690660tzJ);
        SceneContextTracker.pop(zPush);
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0189  */
    @Override // X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onViewCreated(android.view.View r13, android.os.Bundle r14) {
        /*
            Method dump skipped, instructions count: 400
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2207841BMl.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    public final void HV(final C1B2O c1b2o, final boolean z, final int i) {
        InterfaceC2207861BMn interfaceC2207861BMn;
        if (c1b2o == null) {
            return;
        }
        if (c1b2o.isViewValid()) {
            c1b2o.setUserVisibleHint(z);
        } else {
            if (i > 3 || (interfaceC2207861BMn = this.p) == null) {
                return;
            }
            interfaceC2207861BMn.postDelayed(new Runnable() { // from class: X.1BMo
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.HV(c1b2o, z, i + 1);
                }
            }, 50L);
        }
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        C2207891BMq c2207891BMq = C2207891BMq.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCreateView, container: ");
        sb.append(viewGroup);
        sb.append(", ");
        sb.append(this);
        String strRelease = StringBuilderCache.release(sb);
        if (!HpHomeLogPerformanceOptExp.LIZ()) {
            c2207891BMq.getClass();
            PLog.LJFF("XContainerFragment", strRelease);
        }
        View viewLIZIZ = C2234501CQz.LIZIZ(getContext(), R.layout.__res_0x7f0d157b, viewGroup, false, -1);
        this.p = (InterfaceC2207861BMn) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ, R.id._4t4_res_0x7f0ac7d3);
        return viewLIZIZ;
    }
}
