package X;

import android.app.Activity;
import android.os.SystemClock;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.familiar.multitab.exp.FamiliarFeedStrategyExperiment;
import com.ss.android.ugc.aweme.familiar.multitab.ui.FamiliarFragment;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.familiar.service.IFamiliarTabBaseService;
import com.ss.android.ugc.aweme.feed.ui.FeedFamiliarFragment;
import com.ss.android.ugc.aweme.im.service.experiment.ABImGlobalPlaneExp;
import com.ss.android.ugc.aweme.main.BaseMainPageExperimentHelper;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.service.MainActivityTabService;
import com.ss.android.ugc.aweme.service.MainActivityTabServiceImpl;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cgd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1025600cgd implements IFamiliarTabBaseService {
    public static final C1025600cgd LIZ = new C1025600cgd();

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarTabBaseService
    public final Class<? extends C1BXO> LLILLL() {
        return FamiliarFragment.class;
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarTabBaseService
    public final boolean LLIILZL() {
        return C1025630cgg.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarTabBaseService
    public final boolean LLJ() {
        return BaseMainPageExperimentHelper.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarTabBaseService
    public final Class<? extends C1BXO> LLIIZ() {
        if (C1025630cgg.LIZ()) {
            return FamiliarFragment.class;
        }
        return FeedFamiliarFragment.class;
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarTabBaseService
    public final boolean LLIL() {
        if (BaseMainPageExperimentHelper.LIZ()) {
            return C1025490cgS.LIZJ.LIZIZ;
        }
        return C1025490cgS.LIZJ.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarTabBaseService
    public final boolean LLILZIL() {
        if (C1BTA.LIZIZ.LJIJJLI("homepage_familiar") == "homepage_bottom") {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarTabBaseService
    public final boolean haveFamiliarTab() {
        if (!BaseMainPageExperimentHelper.LIZIZ() && !BaseMainPageExperimentHelper.LIZ()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarTabBaseService
    public final boolean LLILII() {
        if (ABImGlobalPlaneExp.LJ(2) && !C1025630cgg.LIZ()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarTabBaseService
    public final boolean LLILL() {
        String strCurrentShowTab;
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility != null) {
            strCurrentShowTab = topTabAbility.currentShowTab(true);
        } else {
            strCurrentShowTab = null;
        }
        return Intrinsics.areEqual(strCurrentShowTab, "homepage_familiar");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [T, java.lang.Integer] */
    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarTabBaseService
    public final int LLILZLL() {
        Lazy lazy = FamiliarFeedStrategyExperiment.LIZ;
        if (((Number) lazy.getValue()).intValue() == -1) {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = 2;
            }
            return ((Number) callScope.getCallResult().value).intValue();
        }
        return ((Number) lazy.getValue()).intValue();
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarTabBaseService
    public final boolean LLILLJJLI() {
        int tabPosition;
        int tabPosition2;
        boolean z;
        if (!FamiliarTabService.INSTANCE.baseService().LLJ()) {
            return false;
        }
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility != null) {
            tabPosition = topTabAbility.getTabPosition("homepage_familiar");
        } else {
            tabPosition = -1;
        }
        InterfaceC1021830caY interfaceC1021830caY = C1021840caZ.LIZ;
        ITopTabAbility topTabAbility2 = EzHomePage.getTopTabAbility();
        if (topTabAbility2 == null) {
            tabPosition2 = -1;
        } else {
            tabPosition2 = topTabAbility2.getTabPosition("homepage_hot");
            if (tabPosition2 < 0) {
                tabPosition2 = topTabAbility2.getTabPosition("homepage_hot_container");
            }
        }
        if (tabPosition == -1 || tabPosition2 == -1) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pos isLight of Hot ");
        if (tabPosition < tabPosition2) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        String str = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(str, "str");
        if (tabPosition >= tabPosition2) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarTabBaseService
    public final void LLILLIZIL(C1BXO fragment) {
        InterfaceC1025670cgk interfaceC1025670cgk;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if ((fragment instanceof InterfaceC1025670cgk) && (interfaceC1025670cgk = (InterfaceC1025670cgk) fragment) != null) {
            interfaceC1025670cgk.handleResumeP(new C1690660tzJ(4, 2, 0));
        }
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarTabBaseService
    public final boolean LLIZ(Activity activity) {
        if (BaseMainPageExperimentHelper.LIZ()) {
            return LLILL();
        }
        return MainActivityTabServiceImpl.LJI().LLIIL(activity);
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarTabBaseService
    public final boolean LLJI(Activity activity) {
        FragmentActivity fragmentActivity;
        if ((activity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activity) != null) {
            AbstractC21647719h2.w.getClass();
            return C565630M0g.LIZ(fragmentActivity).isCurrentPager("page_feed");
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarTabBaseService
    public final boolean LLIIL(Activity activity) {
        if (BaseMainPageExperimentHelper.LIZ()) {
            if (activity != null) {
                MainActivityTabService mainActivityTabServiceLJI = MainActivityTabServiceImpl.LJI();
                Intrinsics.checkNotNull(mainActivityTabServiceLJI, "null cannot be cast to non-null type com.ss.android.ugc.aweme.service.MainActivityTabService");
                if (mainActivityTabServiceLJI.isUnderMainTab(activity) && (activity instanceof IMainActivity) && (activity instanceof FragmentActivity) && (C0M1D.LIZ((FragmentActivity) activity).getCurFragment() instanceof InterfaceC2209291BSa)) {
                    return LIZ.LLILL();
                }
                return false;
            }
            return false;
        }
        return MainActivityTabServiceImpl.LJI().LLIIL(activity);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarTabBaseService
    public final boolean LLIILII(Fragment fragment) {
        C1BXO c1bxo;
        if (!(fragment instanceof InterfaceC1025670cgk)) {
            return false;
        }
        if ((fragment instanceof C1BXO) && (c1bxo = (C1BXO) fragment) != null) {
            c1bxo.handlePageStop(false);
        }
        InterfaceC1025670cgk interfaceC1025670cgk = (InterfaceC1025670cgk) fragment;
        if (interfaceC1025670cgk != null) {
            interfaceC1025670cgk.handlePauseP(new C1690660tzJ(4, 2, 0));
            return true;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarTabBaseService
    public final boolean LLILZ(Fragment fragment) {
        C1BXO c1bxo;
        if (!(fragment instanceof InterfaceC1025670cgk)) {
            return false;
        }
        if ((fragment instanceof C1BXO) && (c1bxo = (C1BXO) fragment) != null) {
            c1bxo.handlePageResume(false);
        }
        InterfaceC1025670cgk interfaceC1025670cgk = (InterfaceC1025670cgk) fragment;
        if (interfaceC1025670cgk != null) {
            interfaceC1025670cgk.handleResumeP(new C1690660tzJ(4, 2, 0));
            return true;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarTabBaseService
    public final void LLILIL(LifecycleOwner owner, Observer<String> observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        C1025620cgf.LIZ.observe(owner, observer);
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarTabBaseService
    public final void LLIZLLLIL(String str, String str2, Boolean bool, boolean z) {
        C1025610cge.LIZ.getClass();
        C1025610cge.LIZJ = str2;
        C1025610cge.LIZLLL = bool;
        C1025610cge.LJ = z;
        if (C1024980cfd.LIZIZ || (!C1024980cfd.LIZ && C1024980cfd.LIZJ == null)) {
            C1024980cfd.LIZJ = str;
        }
        if (C1024980cfd.LIZIZ || (!C1024980cfd.LIZ && C1024980cfd.LIZLLL == null)) {
            C1024980cfd.LIZLLL = str2;
        }
        Long lValueOf = Long.valueOf(SystemClock.elapsedRealtime());
        if (C1024980cfd.LIZIZ || (!C1024980cfd.LIZ && C1024980cfd.LJ == null)) {
            C1024980cfd.LJ = lValueOf;
        }
    }
}
