package X;

import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.nita.Nita;
import com.bytedance.nita.api.AbsGlobalNitaView;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.IMFPageAbility;
import com.ss.android.ugc.aweme.base.ui.ScrollableViewPager;
import com.ss.android.ugc.aweme.experiment.NPreCreateAB;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.service.CommonFeedService;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.homepage.ui.inflate.X2CActivityMain;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CBaseInflate;
import com.ss.android.ugc.aweme.main.base.IScrollSwitchAbility;
import com.ss.android.ugc.aweme.main.uiApiImpl.HomePageUIFrameServiceImpl;
import com.ss.android.ugc.aweme.service.BootHomeStyleService;
import com.ss.android.ugc.aweme.service.HomepageCommonService;
import com.ss.android.ugc.aweme.service.HomepageDetailService;
import com.ss.android.ugc.aweme.services.IMainService;
import com.ss.android.ugc.aweme.services.MainServiceImpl;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.NotImplementedError;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.19ee, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21632919ee extends Fragment implements IScrollSwitchAbility, InterfaceC2209461BSr, InterfaceC1853410yDo, SceneInterface {
    public C858760Xfj c;
    public ScrollableViewPager d;
    public InterfaceC1296730jjw e;
    public C21626919dg f;
    public AbstractC21647719h2 g;
    public C21635019ez h;
    public List<? extends C858740Xfh> j;
    public C11FS k;
    public Set<String> l;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/main/MainRootFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "MainRootFragment";
    }

    @Override // X.InterfaceC1853410yDo
    public final String getTetrisPageName() {
        return "page_root";
    }

    @Override // X.InterfaceC2209461BSr
    public final String zg() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.main.base.IScrollSwitchAbility
    public final ScrollableViewPager getViewPager() {
        return uV();
    }

    @Override // com.ss.android.ugc.aweme.main.base.IScrollSwitchAbility
    public final InterfaceC1296730jjw Es0() {
        InterfaceC1296730jjw interfaceC1296730jjw = this.e;
        if (interfaceC1296730jjw == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mScrollSwitchHelper");
            return null;
        }
        return interfaceC1296730jjw;
    }

    @Override // com.ss.android.ugc.aweme.main.base.IScrollSwitchAbility
    public final C858760Xfj getAdapter() {
        C858760Xfj c858760Xfj = this.c;
        if (c858760Xfj == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            return null;
        }
        return c858760Xfj;
    }

    public final ScrollableViewPager uV() {
        ScrollableViewPager scrollableViewPager = this.d;
        if (scrollableViewPager != null) {
            return scrollableViewPager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mViewPager");
        return null;
    }

    public final List<C858740Xfh> vV() {
        List list = this.j;
        if (list != null) {
            return list;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mainPages");
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
        C21635019ez c21635019ez = this.h;
        C11FS c11fs = null;
        if (c21635019ez == null) {
            Intrinsics.throwUninitializedPropertyAccessException("componentsManager");
            c21635019ez = null;
        }
        c21635019ez.LIZLLL();
        C11FS c11fs2 = this.k;
        if (c11fs2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("commerceHelper");
        } else {
            c11fs = c11fs2;
        }
        c11fs.getClass();
        EventBusWrapper.unregister(c11fs);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        BootHomeStyleService.LIZ.getClass();
        BootHomeStyleService.Companion.LIZ().LJIIIIZZ(hashCode(), "MainRootFragment");
        C788130Up6.LIZ.getClass();
        C788130Up6.LJIIIIZZ(IScrollSwitchAbility.class, this);
        C21635019ez c21635019ez = this.h;
        if (c21635019ez == null) {
            Intrinsics.throwUninitializedPropertyAccessException("componentsManager");
            c21635019ez = null;
        }
        c21635019ez.LJI(State.ON_DESTROY_VIEW, null, null);
    }

    @Override // X.InterfaceC1853410yDo
    public final Fragment getFragmentByName(String pageName) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        return null;
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        C21635019ez c21635019ez = this.h;
        if (c21635019ez == null) {
            Intrinsics.throwUninitializedPropertyAccessException("componentsManager");
            c21635019ez = null;
        }
        c21635019ez.LJI(State.BEFORE_ON_CONFIGURATION_CHANGED, null, new C1302550jtK(newConfig));
        super.onConfigurationChanged(newConfig);
    }

    @Override // com.ss.android.ugc.aweme.main.base.IScrollSwitchAbility
    public final void g41(String pageName) {
        C858760Xfj c858760Xfj;
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Set<String> set = this.l;
        if ((set != null && set.contains(pageName)) || (c858760Xfj = this.c) == null) {
            return;
        }
        c858760Xfj.LJJIIZ(pageName);
        if (this.l == null) {
            this.l = new LinkedHashSet();
        }
        Set<String> set2 = this.l;
        if (set2 != null) {
            set2.add(pageName);
        }
    }

    @Subscribe
    public final void onScrollToDetailEvent(C1404830mYI c1404830mYI) {
        if (c1404830mYI != null && c1404830mYI.LIZIZ) {
            C21626919dg c21626919dg = null;
            if (this.e != null) {
                C21626919dg c21626919dg2 = this.f;
                if (c21626919dg2 != null) {
                    c21626919dg = c21626919dg2;
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("homePageViewModel");
                }
                c21626919dg.Zk1(c1404830mYI.LIZ);
                return;
            }
            Intrinsics.throwUninitializedPropertyAccessException("mScrollSwitchHelper");
        }
    }

    public final boolean wV(String pageName) {
        String str;
        C858740Xfh c858740Xfh;
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        if (vV() != null) {
            List<C858740Xfh> listVV = vV();
            Intrinsics.checkNotNull(listVV);
            int size = listVV.size();
            for (int i = 0; i < size; i++) {
                List<C858740Xfh> listVV2 = vV();
                if (listVV2 != null && (c858740Xfh = listVV2.get(i)) != null) {
                    str = c858740Xfh.LIZIZ;
                } else {
                    str = null;
                }
                if (TextUtils.equals(pageName, str)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Subscribe
    public final void onEvent(C1223420hph c1223420hph) {
        C20234413zf c20234413zf;
        IFeedViewHolder viewHolder;
        FeedItemFragmentVM feedVM;
        QLiveData<Boolean> qLiveData;
        if (c1223420hph != null) {
            boolean z = c1223420hph.LIZ;
            Fragment curFragment = null;
            C1BQH c1bqhLIZ = null;
            curFragment = null;
            if (getActivity() != null) {
                FragmentActivity activity = getActivity();
                Intrinsics.checkNotNull(activity);
                if (C0M1D.LIZ(activity) != null) {
                    if (getActivity() != null) {
                        FragmentActivity activity2 = getActivity();
                        Intrinsics.checkNotNull(activity2);
                        c1bqhLIZ = C0M1D.LIZ(activity2);
                    }
                    Intrinsics.checkNotNull(c1bqhLIZ);
                    curFragment = c1bqhLIZ.getCurFragment();
                }
            }
            if (curFragment instanceof InterfaceC2209291BSa) {
                IMFPageAbility.Companion companion = IMFPageAbility.LLZ;
                FragmentActivity activity3 = getActivity();
                companion.getClass();
                Fragment fragmentLIZ = IMFPageAbility.Companion.LIZ(activity3);
                if ((fragmentLIZ instanceof C20234413zf) && (c20234413zf = (C20234413zf) fragmentLIZ) != null && (viewHolder = c20234413zf.getViewHolder()) != null && (feedVM = viewHolder.getFeedVM()) != null && (qLiveData = feedVM.P5) != null) {
                    qLiveData.postValue(Boolean.valueOf(z));
                }
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        IMainService iMainServiceCreateIMainServicebyMonsterPlugin = MainServiceImpl.createIMainServicebyMonsterPlugin(false);
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity);
        C11FS c11fsCreateHomePageCommerceHelper = iMainServiceCreateIMainServicebyMonsterPlugin.createHomePageCommerceHelper(activity);
        Intrinsics.checkNotNullExpressionValue(c11fsCreateHomePageCommerceHelper, "createHomePageCommerceHelper(...)");
        this.k = c11fsCreateHomePageCommerceHelper;
        BootHomeStyleService.LIZ.getClass();
        BootHomeStyleService.Companion.LIZ().LJI(hashCode(), "MainRootFragment");
        C788130Up6 c788130Up6 = C788130Up6.LIZ;
        InterfaceC21634219er interfaceC21634219er = new InterfaceC21634219er() { // from class: X.19ef
            @Override // X.InterfaceC21634219er
            public final void onNightModeChanged() {
                C21635019ez c21635019ez = this.a.h;
                if (c21635019ez == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("componentsManager");
                    c21635019ez = null;
                }
                c21635019ez.LJI(State.ON_NIGHT_MODE_CHANGED, null, null);
            }

            @Override // X.InterfaceC21634219er
            public final void onActivityResult(int i, int i2, Intent intent) {
                this.a.onActivityResult(i, i2, intent);
            }
        };
        FragmentActivity activity2 = getActivity();
        Intrinsics.checkNotNull(activity2, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        c788130Up6.getClass();
        C788130Up6.LIZ(InterfaceC21634219er.class, interfaceC21634219er, activity2);
        C11FS c11fs = this.k;
        C21635019ez c21635019ez = null;
        if (c11fs == null) {
            Intrinsics.throwUninitializedPropertyAccessException("commerceHelper");
            c11fs = null;
        }
        final C19WL c19wl = (C19WL) c11fs;
        c19wl.getClass();
        InterfaceC848203Cz interfaceC848203Cz = new InterfaceC848203Cz() { // from class: X.19WP
            @Override // X.InterfaceC848203Cz
            public final void I81() {
                c19wl.LIZIZ();
            }

            @Override // X.InterfaceC848203Cz
            public final boolean W61() {
                C21615119bm c21615119bm = c19wl.LJFF;
                if (c21615119bm != null && c21615119bm.isAd()) {
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC848203Cz
            public final boolean GN() {
                C19WL c19wl2 = c19wl;
                ActivityResultCaller activityResultCaller = (C1B2O) c19wl2.LIZLLL.Rl1();
                if (activityResultCaller instanceof InterfaceC994480bsR) {
                    InterfaceC994480bsR interfaceC994480bsR = (InterfaceC994480bsR) activityResultCaller;
                    if ("FeedFollowFragment".equals(interfaceC994480bsR.f1()) || "FeedRecommendFragment".equals(interfaceC994480bsR.f1())) {
                        c19wl2.LJFF.LJIILIIL(c19wl2.LIZ);
                        c19wl2.LIZIZ();
                        return true;
                    }
                }
                c19wl2.LJFF.clear();
                return false;
            }
        };
        FragmentActivity fragmentActivity = c19wl.LIZ;
        c788130Up6.getClass();
        C788130Up6.LIZ(InterfaceC848203Cz.class, interfaceC848203Cz, fragmentActivity);
        EventBusWrapper.register(this);
        FragmentActivity activity3 = getActivity();
        Intrinsics.checkNotNull(activity3);
        C2209381BSj c2209381BSj = C2209211BRs.LIZ(activity3).g;
        c2209381BSj.LIZIZ(-1, "page_main_activity", "page_root", true, true);
        c2209381BSj.LJ("page_root", this);
        ArrayList arrayList = new ArrayList();
        arrayList.add(HomepageCommonService.LJII().LJJIII());
        arrayList.add(HomepageDetailService.LIZ().LJIJ());
        arrayList.add(HomepageDetailService.LIZ().LJFF());
        arrayList.add(CommonFeedService.LIZ().LJIIIZ());
        C789840Urr.LIZ(arrayList);
        C21635019ez c21635019ez2 = new C21635019ez(arrayList);
        this.h = c21635019ez2;
        c21635019ez2.LIZJ(this, "MainRootFragment");
        C21635019ez c21635019ez3 = this.h;
        if (c21635019ez3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("componentsManager");
        } else {
            c21635019ez = c21635019ez3;
        }
        c21635019ez.LIZIZ = HomePageUIFrameServiceImpl.createHomePageUIFrameServicebyMonsterPlugin(false).getComponentLogger();
    }

    @Override // X.InterfaceC2209461BSr
    public final boolean V6(int i, Bundle args) {
        Intrinsics.checkNotNullParameter(args, "args");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("An operation is not implemented: ");
        sb.append("Not yet implemented");
        throw new NotImplementedError(StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC2209461BSr
    public final boolean Da(Bundle args, String to) throws Resources.NotFoundException {
        int size;
        String string;
        List<C858740Xfh> listVV;
        Integer numValueOf;
        Integer numValueOf2;
        FragmentActivity activity;
        boolean z;
        int iEl1;
        Intrinsics.checkNotNullParameter(to, "to");
        Intrinsics.checkNotNullParameter(args, "args");
        boolean z2 = false;
        if (this.d == null) {
            return false;
        }
        boolean z3 = args.getBoolean("checkShowing", false);
        boolean z4 = args.getBoolean("smoothScroll", false);
        boolean z5 = args.getBoolean("forceNotSmooth", false);
        boolean z6 = args.getBoolean("notify", true);
        if (z3 && !wV(to)) {
            C2208591BPi c2208591BPi = C2208591BPi.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("switchToNode(), setShowPage:");
            sb.append(to);
            c2208591BPi.LIZLLL("MainRootFragment", StringBuilderCache.release(sb));
            AbstractC21647719h2 abstractC21647719h2 = this.g;
            if (abstractC21647719h2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stateManager");
                abstractC21647719h2 = null;
            }
            abstractC21647719h2.setShowPage(to);
        }
        if (vV() == null) {
            size = 0;
        } else {
            List<C858740Xfh> listVV2 = vV();
            Intrinsics.checkNotNull(listVV2);
            size = listVV2.size();
        }
        int iKl1 = 0;
        while (true) {
            if (iKl1 < size) {
                List<C858740Xfh> listVV3 = vV();
                Intrinsics.checkNotNull(listVV3);
                if (TextUtils.equals(to, listVV3.get(iKl1).LIZIZ)) {
                    break;
                }
                iKl1++;
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("indexOfPage(), not found ");
                sb2.append(to);
                sb2.append(", mainPages:");
                List<C858740Xfh> listVV4 = vV();
                if (listVV4 != null) {
                    string = listVV4.toString();
                } else {
                    string = null;
                }
                sb2.append(string);
                C2208591BPi.LIZIZ.LIZ("MainRootFragment", StringBuilderCache.release(sb2));
                AbstractC21647719h2 abstractC21647719h22 = this.g;
                if (abstractC21647719h22 != null) {
                    iKl1 = abstractC21647719h22.kl1("page_feed");
                } else {
                    iKl1 = 0;
                }
            }
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("switchToNode(), to:");
        sb3.append(to);
        sb3.append(" index:");
        sb3.append(iKl1);
        sb3.append(" pages:");
        if (this.j != null) {
            listVV = vV();
        } else {
            listVV = null;
        }
        sb3.append(listVV);
        sb3.append(" ViewPagerRTL:");
        sb3.append(uV().LJJJJIZL());
        sb3.append(" stateManager@");
        AbstractC21647719h2 abstractC21647719h23 = this.g;
        if (abstractC21647719h23 != null) {
            numValueOf = Integer.valueOf(abstractC21647719h23.hashCode());
        } else {
            numValueOf = null;
        }
        sb3.append(numValueOf);
        sb3.append(" activity@");
        FragmentActivity activity2 = getActivity();
        if (activity2 != null) {
            numValueOf2 = Integer.valueOf(activity2.hashCode());
        } else {
            numValueOf2 = null;
        }
        sb3.append(numValueOf2);
        StringBuilder sb4 = new StringBuilder(StringBuilderCache.release(sb3));
        C2208591BPi c2208591BPi2 = C2208591BPi.LIZIZ;
        String string2 = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        c2208591BPi2.LIZLLL("MainRootFragment", string2);
        AbstractC21647719h2 abstractC21647719h24 = this.g;
        if (abstractC21647719h24 != null && iKl1 != (iEl1 = abstractC21647719h24.El1(to))) {
            boolean zWV = wV(to);
            AbstractC21647719h2 abstractC21647719h25 = this.g;
            if (abstractC21647719h25 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stateManager");
                abstractC21647719h25 = null;
            }
            boolean zPl1 = abstractC21647719h25.pl1(to);
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("\tindex:");
            sb5.append(iKl1);
            sb5.append(" originIndex:");
            sb5.append(iEl1);
            sb5.append(", pageShowing:");
            sb5.append(zWV);
            sb5.append(" originPageShowing:");
            sb5.append(zPl1);
            sb4.append(StringBuilderCache.release(sb5));
            String string3 = sb4.toString();
            Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
            c2208591BPi2.LIZ("MainRootFragment", string3);
        }
        if (z5) {
            uV().LJJJ(iKl1, false);
        } else if (z4) {
            uV().LJJJ(iKl1, z4);
        } else {
            uV().setCurrentItem(iKl1);
        }
        if (z6 && (activity = getActivity()) != null) {
            AbstractC21647719h2.w.getClass();
            AbstractC21647719h2 abstractC21647719h2LIZ = C565630M0g.LIZ(activity);
            if (abstractC21647719h2LIZ.isCurrentPager("page_feed") && abstractC21647719h2LIZ.dl1("page_feed") != null) {
                z = true;
            } else {
                z = false;
            }
            if (abstractC21647719h2LIZ.isCurrentPager("page_feed") && abstractC21647719h2LIZ.gl1() != null && Intrinsics.areEqual(abstractC21647719h2LIZ.j, "USER")) {
                z2 = true;
            }
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append(abstractC21647719h2LIZ.Zk1());
            sb6.append("  isProfile = ");
            sb6.append(abstractC21647719h2LIZ.isCurrentPager("page_profile"));
            CrashlyticsWrapper.log(4, "FeedAvatarView", StringBuilderCache.release(sb6));
            if (z) {
                if (z2) {
                    if (!abstractC21647719h2LIZ.pl1("page_setting")) {
                        abstractC21647719h2LIZ.setShowPage("page_setting");
                        return true;
                    }
                    return true;
                }
                if (!abstractC21647719h2LIZ.pl1("page_setting")) {
                    return true;
                }
                abstractC21647719h2LIZ.setShowPage("page_profile");
                return true;
            }
            return true;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00d0  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onViewCreated(android.view.View r11, android.os.Bundle r12) throws android.content.res.Resources.NotFoundException, java.lang.NoSuchMethodException, java.lang.SecurityException {
        /*
            Method dump skipped, instructions count: 675
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21632919ee.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "fragment");
        super.onActivityResult(i, i2, intent);
        Bundle bundle = new Bundle();
        bundle.putInt("onActivityResult_requestCode", i);
        bundle.putInt("onActivityResult_resultCode", i2);
        C21635019ez c21635019ez = this.h;
        if (c21635019ez == null) {
            Intrinsics.throwUninitializedPropertyAccessException("componentsManager");
            c21635019ez = null;
        }
        c21635019ez.LJI(State.ON_ACTIVITY_RESULT, bundle, new C1345620l0n(intent));
        SceneContextTracker.pop(zPush);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        C21635019ez c21635019ez = this.h;
        if (c21635019ez == null) {
            Intrinsics.throwUninitializedPropertyAccessException("componentsManager");
            c21635019ez = null;
        }
        c21635019ez.LJI(State.BEFORE_SUPER_ON_VIEW_CREATED, bundle, null);
        if (NPreCreateAB.LIZ()) {
            AbsGlobalNitaView absGlobalNitaView = (AbsGlobalNitaView) Nita.INSTANCE.getNitaView("MainRootFragmentNitaView");
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity);
            return AbsGlobalNitaView.getReuseViewWithActvity$default(absGlobalNitaView, R.layout.__res_0x7f0d1565, activity, false, 4, null);
        }
        return ((X2CBaseInflate) Lego.INSTANCE.getInflate(X2CActivityMain.class)).getView(getContext(), R.layout.__res_0x7f0d1565);
    }
}
