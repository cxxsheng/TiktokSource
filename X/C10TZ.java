package X;

import android.os.Bundle;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.badge.DuxBadgeView;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.BreakPointClass;
import com.bytedance.dux.window.bean.BreakPointConfig;
import com.bytedance.dux.window.bean.BreakPointUpdate;
import com.bytedance.dux.window.interfaces.OnBreakPointChangeListener;
import com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenDelegate;
import com.ss.android.ugc.aweme.pad_api.profile.IPadUIService;
import com.ss.android.ugc.aweme.profile.ProfileBubbleManager;
import com.ss.android.ugc.aweme.profile.cardentry.CardEntriesScrollView;
import com.ss.android.ugc.aweme.profile.experiment.PandaMonitorMaxRecordExperiment;
import com.ss.android.ugc.aweme.profile.experiment.PandaPerformanceMonitorExperiment;
import com.ss.android.ugc.aweme.profile.experiment.PandaPerformanceMonitorExperimentV2;
import com.ss.android.ugc.aweme.profile.experiment.ProfileFunctionAreaRefactorExperiment;
import com.ss.android.ugc.aweme.profile.model.ProfileTabInfoStruct;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.PandaHeaderValueArea;
import com.ss.android.ugc.aweme.profile.panda.PandaTabLayout;
import com.ss.android.ugc.aweme.profile.panda.avatar.PandaHeaderAvatar;
import com.ss.android.ugc.aweme.profile.panda.avatar.PandaHeaderAvatarMy;
import com.ss.android.ugc.aweme.profile.panda.avatar.PandaHeaderAvatarUser;
import com.ss.android.ugc.aweme.profile.panda.bubble.HtsAccountSwitchBubbleManager;
import com.ss.android.ugc.aweme.profile.panda.core.ObserveUserType;
import com.ss.android.ugc.aweme.profile.panda.core.PandaEventViewModel;
import com.ss.android.ugc.aweme.profile.panda.nickname.PandaNickNameMy;
import com.ss.android.ugc.aweme.profile.panda.root.PandaBaseRoot;
import com.ss.android.ugc.aweme.profile.panda.root.PandaMyRoot;
import com.ss.android.ugc.aweme.profile.panda.titlebar.PandaMoles;
import com.ss.android.ugc.aweme.profile.panda.titlebar.PandaUserMoles;
import com.ss.android.ugc.aweme.profile.panda.titlebar.moles.MoleMoreBtn;
import com.ss.android.ugc.aweme.profile.panda.titlebar.moles.MoleMoreMyBtnNew;
import com.ss.android.ugc.aweme.profile.panda.titlebar.moles.MoleQuickTop;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
import com.ss.android.ugc.aweme.profile.tab.ProfileTabManager;
import com.ss.android.ugc.aweme.profile.ui.core.BasePandaFragment;
import com.ss.android.ugc.aweme.profile.ui.core.MyPandaContainerFragment;
import com.ss.android.ugc.aweme.profile.ui.core.UserPandaFragment;
import com.ss.android.ugc.aweme.profile.viewmodel.ProfileViewModel;
import com.ss.android.ugc.aweme.services.MainServiceImpl;
import com.ss.android.ugc.aweme.sidebar.HomeSideBarServiceProxy;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.reflect.GenericDeclaration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.10TZ, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10TZ implements LifecycleObserver {
    public static final /* synthetic */ int w = 0;
    public final boolean a;
    public final boolean b;
    public final InterfaceC19292910Tc c;
    public final PandaBaseRoot d;
    public final PandaEventViewModel e;
    public final C1354560lFD f;
    public boolean g;
    public boolean h;
    public boolean i;
    public final HashMap<Class<? extends C10TV>, C10TV> j;
    public final HashSet<C10TV> k;
    public final MutableLiveData l;

    /* renamed from: m, reason: collision with root package name */
    public final HashMap<C10TV, Observer<PandaEventViewModel.PageVisibleChangedEvent>> f3918m;
    public Observer<BreakPointUpdate> n;
    public final HashMap<C10TV, LifecycleObserver> o;
    public final C029J p;
    public final ProfileBubbleManager q;
    public final C19348610g5 r;
    public Integer s;

    /* renamed from: t, reason: collision with root package name */
    public final Map<ObserveUserType, User> f3919t;
    public final Map<ObserveUserType, Boolean> u;
    public PandaEventViewModel.PageVisibleChangedEvent v;

    public final FragmentActivity LJFF() {
        return this.c.getActivity();
    }

    public final PandaBaseRoot LJI() {
        PandaBaseRoot pandaBaseRoot = this.d;
        if (!(pandaBaseRoot instanceof PandaBaseRoot)) {
            return null;
        }
        return pandaBaseRoot;
    }

    public final Bundle LJII() {
        return this.c.getBundle();
    }

    @Deprecated(message = "下线中，推荐使用ProfilePageData")
    public final JSONObject LJIIJJI() {
        return this.c.Oh();
    }

    public final BasePandaFragment LJIIL() {
        return this.c.getProfile();
    }

    public final ProfileViewModel LJIILL() {
        return this.c.Mh();
    }

    public final C19290610Sf LJIILIIL() {
        return this.c.getProfile().n;
    }

    public final Aweme LJIILLIIL() {
        UserPandaFragment userPandaFragment;
        BasePandaFragment basePandaFragmentLJIIL = LJIIL();
        if (!(basePandaFragmentLJIIL instanceof UserPandaFragment) || (userPandaFragment = (UserPandaFragment) basePandaFragmentLJIIL) == null) {
            return null;
        }
        return userPandaFragment.P;
    }

    public final DmtTabLayout LJIJ() {
        PandaTabLayout pandaTabLayout = (PandaTabLayout) LIZLLL(PandaTabLayout.class);
        if (pandaTabLayout != null) {
            return pandaTabLayout.e;
        }
        return null;
    }

    public final C19348710g6 LJIJJ() {
        UserPandaFragment userPandaFragment;
        BasePandaFragment basePandaFragmentLJIIL = LJIIL();
        if (!(basePandaFragmentLJIIL instanceof UserPandaFragment) || (userPandaFragment = (UserPandaFragment) basePandaFragmentLJIIL) == null) {
            return null;
        }
        return userPandaFragment.N;
    }

    public final boolean LJ() {
        FragmentActivity fragmentActivityLJFF = LJFF();
        if (fragmentActivityLJFF != null && !fragmentActivityLJFF.isDestroyed() && !fragmentActivityLJFF.isFinishing() && LJIIL().isViewValid()) {
            return false;
        }
        return true;
    }

    public final CardEntriesScrollView LJIIIIZZ() {
        CardEntriesScrollView cardEntriesScrollView;
        C19408010pf c19408010pf = (C19408010pf) LIZLLL(C19408010pf.class);
        if (c19408010pf != null) {
            cardEntriesScrollView = c19408010pf.f;
        } else {
            cardEntriesScrollView = null;
        }
        if (!(cardEntriesScrollView instanceof CardEntriesScrollView)) {
            return null;
        }
        return cardEntriesScrollView;
    }

    public final MoleQuickTop LJIIIZ() {
        PandaMoles pandaMoles = (PandaMoles) LIZLLL(PandaUserMoles.class);
        if (pandaMoles != null) {
            return (MoleQuickTop) pandaMoles.LJJLJLI(MoleQuickTop.class);
        }
        return null;
    }

    public final LifecycleOwner LJIJJLI() {
        try {
            return LJIIL().getViewLifecycleOwner();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.pan.co.pan3", "gvlif1ow", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public final boolean LJIL() {
        PandaTabLayout pandaTabLayout = (PandaTabLayout) LIZLLL(PandaTabLayout.class);
        if (pandaTabLayout != null) {
            return pandaTabLayout.LJLL();
        }
        return false;
    }

    public final View LJIIJ() {
        GenericDeclaration genericDeclaration;
        if (this.a) {
            PandaMoles pandaMoles = (PandaMoles) LIZLLL(C854920XYx.class);
            if (pandaMoles == null) {
                return null;
            }
            Keva keva = C854920XYx.D;
            if (HomeSideBarServiceProxy.INSTANCE.isHomeProfileSideBarExpOpen()) {
                genericDeclaration = MoleMoreMyBtnNew.class;
            } else {
                genericDeclaration = MoleMoreBtn.class;
            }
            C0XZ1 c0xz1LJJLJLI = pandaMoles.LJJLJLI(genericDeclaration);
            if (c0xz1LJJLJLI == null) {
                return null;
            }
            return c0xz1LJJLJLI.LJIIIZ();
        }
        EnsureManager.ensureNotReachHere("moreview only my");
        return null;
    }

    public final ProfileTabManager LJIILJJIL() {
        if (this.a) {
            PandaBaseRoot pandaBaseRoot = (PandaBaseRoot) LIZLLL(PandaMyRoot.class);
            if (pandaBaseRoot == null) {
                return null;
            }
            return pandaBaseRoot.LJL();
        }
        PandaBaseRoot pandaBaseRoot2 = (PandaBaseRoot) LIZLLL(C10VI.class);
        if (pandaBaseRoot2 == null) {
            return null;
        }
        return pandaBaseRoot2.LJL();
    }

    public final C10ZV LJIJI() {
        if (ProfileFunctionAreaRefactorExperiment.LIZ()) {
            return null;
        }
        C10ZO c10zo = (C10ZO) LIZLLL(C10ZO.class);
        if (c10zo == null) {
            CrashlyticsWrapper.catchException(new RuntimeException("getUserFollowBtnHelper panda is null"));
            return null;
        }
        if (ProfileFunctionAreaRefactorExperiment.LIZ()) {
            return null;
        }
        return c10zo.e;
    }

    public final boolean LJJ() {
        LiveData<C0XZ2> liveDataLJJI;
        C0XZ2 value;
        int i;
        FragmentActivity fragmentActivityLJFF = LJFF();
        if (fragmentActivityLJFF != null) {
            IPadMultiScreenDelegate iPadMultiScreenDelegate = IPadMultiScreenDelegate.INSTANCE;
            if (iPadMultiScreenDelegate.LJI(LJIIL()) && (liveDataLJJI = iPadMultiScreenDelegate.LJJI(fragmentActivityLJFF)) != null && (value = liveDataLJJI.getValue()) != null && (i = value.LIZ) > 0 && i < value.LIZIZ) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean LJJI() {
        Class<?> cls;
        FragmentActivity fragmentActivityLJFF = LJFF();
        if ((fragmentActivityLJFF instanceof IMainActivity) && this.a) {
            AbstractC21647719h2.w.getClass();
            Fragment fragmentFl1 = C565630M0g.LIZ(fragmentActivityLJFF).fl1("USER");
            if (fragmentFl1 != null) {
                cls = fragmentFl1.getClass();
            } else {
                cls = null;
            }
            boolean zAreEqual = Intrinsics.areEqual(cls, MyPandaContainerFragment.class);
            if (LJIIL() == fragmentFl1 || zAreEqual) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void LJJIJIIJI() {
        C10TZ c10tzLJJIZ;
        ProfileBubbleManager profileBubbleManager;
        PandaNickNameMy pandaNickNameMy = (PandaNickNameMy) LIZLLL(PandaNickNameMy.class);
        if (pandaNickNameMy != null && (c10tzLJJIZ = pandaNickNameMy.LJJIZ()) != null && (profileBubbleManager = c10tzLJJIZ.q) != null) {
            View view = pandaNickNameMy.q;
            final HtsAccountSwitchBubbleManager htsAccountSwitchBubbleManager = (HtsAccountSwitchBubbleManager) profileBubbleManager.LJIILJJIL.getValue();
            htsAccountSwitchBubbleManager.LIZLLL = view;
            if (view != null && view.getWidth() == 0) {
                View view2 = htsAccountSwitchBubbleManager.LIZLLL;
                if (view2 != null) {
                    TimonTransmit.android_view_View_post(view2, new Runnable() { // from class: X.10Td
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            htsAccountSwitchBubbleManager.LJ.invoke();
                        }
                    });
                    return;
                }
                return;
            }
            htsAccountSwitchBubbleManager.LJ.invoke();
        }
    }

    public final void LJJIJIIJIL() {
        DuxBadgeView duxBadgeViewLJLIL;
        PandaTabLayout pandaTabLayout = (PandaTabLayout) LIZLLL(PandaTabLayout.class);
        if (pandaTabLayout != null && (duxBadgeViewLJLIL = pandaTabLayout.LJLIL()) != null && C098S.LIZ(Boolean.valueOf(pandaTabLayout.LJLL()))) {
            duxBadgeViewLJLIL.setVisibility(0);
            pandaTabLayout.LJLLILLLL();
        }
    }

    public final int LJIIZILJ() {
        int height;
        int height2 = 0;
        if (this.a) {
            PandaMoles pandaMoles = (PandaMoles) LIZLLL(C854920XYx.class);
            if (pandaMoles == null) {
                return 0;
            }
            View viewLJJZZIII = pandaMoles.LJJZZIII();
            if (viewLJJZZIII != null) {
                height = viewLJJZZIII.getHeight();
            } else {
                height = 0;
            }
            RelativeLayout relativeLayoutLJLIIIL = pandaMoles.LJLIIIL();
            if (relativeLayoutLJLIIIL != null) {
                height2 = relativeLayoutLJLIIIL.getHeight();
            }
        } else {
            PandaMoles pandaMoles2 = (PandaMoles) LIZLLL(PandaUserMoles.class);
            if (pandaMoles2 == null) {
                return 0;
            }
            View viewLJJZZIII2 = pandaMoles2.LJJZZIII();
            if (viewLJJZZIII2 != null) {
                height = viewLJJZZIII2.getHeight();
            } else {
                height = 0;
            }
            RelativeLayout relativeLayoutLJLIIIL2 = pandaMoles2.LJLIIIL();
            if (relativeLayoutLJLIIIL2 != null) {
                height2 = relativeLayoutLJLIIIL2.getHeight();
            }
        }
        return height2 + height;
    }

    public final void LIZIZ() {
        C192232102h c192232102hVV;
        if (C10RI.LJIILIIL(LJFF())) {
            return;
        }
        if (LJIJJ() != null) {
            C19348710g6 c19348710g6LJIJJ = LJIJJ();
            Intrinsics.checkNotNull(c19348710g6LJIJJ);
            c19348710g6LJIJJ.LJLJJLL = true;
        }
        PandaLog.LIZLLL("Router", "clearData");
        long jNanoTime = System.nanoTime();
        C029J c029j = this.p;
        if (c029j != null) {
            c029j.LIZJ("panda_clear_data");
            this.d.LJJIFFI();
            this.p.LIZ("panda_clear_data");
        } else {
            this.d.LJJIFFI();
        }
        BasePandaFragment basePandaFragmentLJIIL = LJIIL();
        if (basePandaFragmentLJIIL != null && (c192232102hVV = basePandaFragmentLJIIL.vV()) != null) {
            c192232102hVV.LIZ(System.nanoTime() - jNanoTime, C19305410Xx.LIZ(this.d), "Router", "panda_clear_data");
        }
        C19290610Sf c19290610SfLJIILIIL = LJIILIIL();
        c19290610SfLJIILIIL.LJIIIZ = "";
        c19290610SfLJIILIIL.LJIIJ = "";
        c19290610SfLJIILIIL.LJII(null);
        c19290610SfLJIILIIL.LJIIIIZZ = null;
        c19290610SfLJIILIIL.LJIILLIIL = "";
        c19290610SfLJIILIIL.LJIIIIZZ("");
        c19290610SfLJIILIIL.LJ.clear();
        c19290610SfLJIILIIL.LJII.clear();
        c19290610SfLJIILIIL.LIZLLL = new C19280010Od();
        c19290610SfLJIILIIL.LJIJJLI.LIZIZ();
        c19290610SfLJIILIIL.LJIJ = -1;
        c19290610SfLJIILIIL.LJIIZILJ = -1;
        c19290610SfLJIILIIL.LJIILL = -1L;
        this.f3919t.put(ObserveUserType.SIMPLE_USER, null);
        this.f3919t.put(ObserveUserType.FULL_USER, null);
    }

    public final void LJJIIZ(long j) {
        PandaHeaderAvatar pandaHeaderAvatar = (PandaHeaderAvatar) LIZLLL(PandaHeaderAvatarUser.class);
        if (pandaHeaderAvatar != null) {
            pandaHeaderAvatar.w = j;
        }
    }

    public final <T extends C10TV> T LIZLLL(Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        C10TV c10tv = this.j.get(clazz);
        if (c10tv instanceof C10TV) {
            return (T) c10tv;
        }
        return null;
    }

    public final void LJJIIZI(boolean z) {
        PandaEventViewModel.PageVisibleChangedEvent pageVisibleChangedEvent;
        if (z != this.h) {
            if (z) {
                pageVisibleChangedEvent = PandaEventViewModel.PageVisibleChangedEvent.show_by_swip;
            } else {
                pageVisibleChangedEvent = PandaEventViewModel.PageVisibleChangedEvent.hide_by_swip;
            }
            LJJIJ(pageVisibleChangedEvent);
            this.h = z;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZ(C10TV c10tv) {
        Intrinsics.checkNotNullParameter(this, "<set-?>");
        c10tv.b = this;
        this.j.put(c10tv.getClass(), c10tv);
        if (c10tv.LJJLIIIJ()) {
            EventBus.getDefault().register(c10tv);
            this.k.add(c10tv);
        }
    }

    public final void LIZJ(boolean z) {
        PandaHeaderAvatar pandaHeaderAvatar;
        if (this.a) {
            pandaHeaderAvatar = (PandaHeaderAvatar) LIZLLL(PandaHeaderAvatarMy.class);
        } else {
            pandaHeaderAvatar = (PandaHeaderAvatar) LIZLLL(PandaHeaderAvatarUser.class);
        }
        if (pandaHeaderAvatar == null) {
            CrashlyticsWrapper.catchException(new RuntimeException("displayLiveAndStoryStatus panda is null"));
        } else {
            pandaHeaderAvatar.LJL(z, false, PandaHeaderAvatar.DisplayLiveSource.DEFAULT);
        }
    }

    public final void LJJIIJ(ObserveUserType observeUserType) {
        PandaEventViewModel.PageVisibleChangedEvent pageVisibleChangedEvent = this.v;
        if (pageVisibleChangedEvent == null) {
            return;
        }
        int i = C19292710Ta.LIZIZ[observeUserType.ordinal()];
        if (i != 1 && i != 2) {
            if (i == 3) {
                LJJII(pageVisibleChangedEvent, ObserveUserType.SIMPLE_USER);
                LJJII(pageVisibleChangedEvent, ObserveUserType.FULL_USER);
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
        LJJII(pageVisibleChangedEvent, observeUserType);
    }

    public final void LJJIIJZLJL(InterfaceC1323930kRo listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        PandaBaseRoot pandaBaseRootLJI = LJI();
        if (pandaBaseRootLJI != null) {
            pandaBaseRootLJI.LJJZ().Fl(listener);
            if ((listener instanceof InterfaceC1323960kRr) && Intrinsics.areEqual(pandaBaseRootLJI.LJJZ().getMotionEventConsumer(), listener)) {
                pandaBaseRootLJI.LJJZ().setMotionEventConsumer(null);
            }
            pandaBaseRootLJI.f11836t = null;
            pandaBaseRootLJI.LJJLJ();
        }
    }

    public final void LJJIJ(PandaEventViewModel.PageVisibleChangedEvent visibleState) {
        PandaEventViewModel pandaEventViewModel = this.e;
        pandaEventViewModel.getClass();
        Intrinsics.checkNotNullParameter(visibleState, "visibleState");
        pandaEventViewModel.a.setValue(visibleState);
        this.v = visibleState;
        Map<ObserveUserType, Boolean> map = this.u;
        ObserveUserType observeUserType = ObserveUserType.SIMPLE_USER;
        Boolean bool = Boolean.TRUE;
        map.put(observeUserType, bool);
        this.u.put(ObserveUserType.FULL_USER, bool);
        LJJIIJ(ObserveUserType.ALL);
    }

    public final void LJJIJIL(long j) {
        PandaHeaderValueArea pandaHeaderValueArea = (PandaHeaderValueArea) LIZLLL(PandaHeaderValueArea.class);
        if (pandaHeaderValueArea != null && pandaHeaderValueArea.L != null && j >= 0) {
            try {
                pandaHeaderValueArea.LJLI(j);
                pandaHeaderValueArea.P = true;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.pan.pan20", "dis1totfav2fun", "java/lang/Throwable", ProfileManager.VERSION);
                C10RI.LIZIZ(th);
            }
        }
    }

    public final void LJJIII(boolean z) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View containerView;
        IHomeBottomTabAbility bottomTabAbility;
        this.f.a.setValue(Boolean.valueOf(z));
        C565630M0g c565630M0g = AbstractC21647719h2.w;
        FragmentActivity fragmentActivityLJFF = LJFF();
        Intrinsics.checkNotNull(fragmentActivityLJFF);
        c565630M0g.getClass();
        AbstractC21647719h2 abstractC21647719h2LIZ = C565630M0g.LIZ(fragmentActivityLJFF);
        int i = 0;
        if (LJFF() != null && (MainServiceImpl.createIMainServicebyMonsterPlugin(false).isMainPage(LJFF()) || C2263821DcP.LIZIZ.LJ(LJFF()))) {
            abstractC21647719h2LIZ.Ol1("PandaZoo#onFullScreenStateChanged", !z);
        }
        if ((abstractC21647719h2LIZ.gl1() instanceof InterfaceC1339640kr9) && !LJJ()) {
            if (z) {
                IHomeBottomTabAbility bottomTabAbility2 = EzHomePage.getBottomTabAbility();
                if (bottomTabAbility2 != null) {
                    bottomTabAbility2.i81("PandaZoo_onFullScreenStateChanged", false);
                }
                GoldBoosterDowngradeImpl.LIZ().setTaskPageEntranceVisibility(8);
            } else {
                IHomeBottomTabAbility bottomTabAbility3 = EzHomePage.getBottomTabAbility();
                if (bottomTabAbility3 != null && (containerView = bottomTabAbility3.getContainerView()) != null && containerView.getVisibility() != 0 && (bottomTabAbility = EzHomePage.getBottomTabAbility()) != null) {
                    bottomTabAbility.i81("PandaZoo_onFullScreenStateChanged", true);
                }
                GoldBoosterDowngradeImpl.LIZ().setTaskPageEntranceVisibility(0);
            }
        }
        PandaBaseRoot pandaBaseRootLJI = LJI();
        if (pandaBaseRootLJI != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(pandaBaseRootLJI.LJJJJZ(), R.id.uxq)) != null) {
            if (z) {
                i = 8;
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(i);
        }
    }

    public final void LJJIFFI(User user) {
        String str;
        C1023060ccX c1023060ccX;
        int profileLandingTab;
        Intrinsics.checkNotNullParameter(user, "user");
        if (C10RI.LJIILIIL(LJFF())) {
            return;
        }
        C19348710g6 c19348710g6LJIJJ = LJIJJ();
        if (c19348710g6LJIJJ != null) {
            c19348710g6LJIJJ.LJLJJLL = false;
        }
        C19290610Sf c19290610SfLJIILIIL = LJIILIIL();
        c19290610SfLJIILIIL.LJIIIIZZ = user;
        if (!this.a) {
            ProfileTabInfoStruct profileTabInfoStruct = user.getProfileTabInfoStruct();
            if (profileTabInfoStruct != null) {
                profileLandingTab = profileTabInfoStruct.getProfileLandingTab();
            } else {
                profileLandingTab = -1;
            }
            c19290610SfLJIILIIL.LJIJ = profileLandingTab;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadFullUser: ");
        sb.append(C10RI.LJIJJLI(user));
        if (this.a) {
            str = "\tMYSELF";
        } else {
            str = "";
        }
        sb.append(str);
        PandaLog.LIZLLL("Router", StringBuilderCache.release(sb));
        long jNanoTime = System.nanoTime();
        C029J c029j = this.p;
        if (c029j != null) {
            c029j.LIZJ("panda_load_full_user");
            this.d.LJJII(user);
            this.p.LIZ("panda_load_full_user");
        } else {
            this.d.LJJII(user);
        }
        C192232102h c192232102hVV = LJIIL().vV();
        if (c192232102hVV != null) {
            c192232102hVV.LIZ(System.nanoTime() - jNanoTime, C19305410Xx.LIZ(this.d), "Router", "panda_load_full_user");
        }
        C19361110i6 c19361110i6LIZ = C19293210Tf.LIZ(LJIIL(), this.a);
        if ((c19361110i6LIZ.LJIJI & 4) != 4) {
            c19361110i6LIZ.LJIIIIZZ = System.currentTimeMillis();
            c19361110i6LIZ.LJIJI |= 4;
            if (((HashMap) c19361110i6LIZ.LJIILIIL).containsKey(Integer.valueOf(c19361110i6LIZ.LJIJ))) {
                c19361110i6LIZ.LJIJI |= 32;
            }
            if (((HashMap) c19361110i6LIZ.LJIILLIIL).containsKey(Integer.valueOf(c19361110i6LIZ.LJIJ))) {
                c19361110i6LIZ.LJIJI |= 64;
            }
            int i = c19361110i6LIZ.LJIJ;
            if (i != 0 && i != 2 && i != 16) {
                if ((c19361110i6LIZ.LJIJI & 36) == 36) {
                    c19361110i6LIZ.LIZJ();
                }
            } else if ((c19361110i6LIZ.LJIJI & 100) == 100) {
                c19361110i6LIZ.LIZJ();
            }
        }
        C19361010i5 c19361010i5LIZ = C19348110g0.LIZ(this.a);
        if (c19361010i5LIZ != null && (c1023060ccX = c19361010i5LIZ.LIZIZ) != null) {
            c1023060ccX.LIZ(null, "header_load_user_finished");
            c1023060ccX.LIZJ();
        }
        Map<ObserveUserType, User> map = this.f3919t;
        ObserveUserType observeUserType = ObserveUserType.FULL_USER;
        map.put(observeUserType, user);
        LJJIIJ(observeUserType);
    }

    public final void LJJII(PandaEventViewModel.PageVisibleChangedEvent pageVisibleChangedEvent, ObserveUserType type) {
        if (Intrinsics.areEqual(((LinkedHashMap) this.u).get(type), Boolean.TRUE) && ((LinkedHashMap) this.f3919t).get(type) != null) {
            this.u.put(type, Boolean.FALSE);
            PandaEventViewModel pandaEventViewModel = this.e;
            C107A c107a = new C107A(pageVisibleChangedEvent, (User) ((LinkedHashMap) this.f3919t).get(type));
            pandaEventViewModel.getClass();
            Intrinsics.checkNotNullParameter(type, "type");
            int i = C19292810Tb.LIZ[type.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        pandaEventViewModel.d.setValue(c107a);
                        pandaEventViewModel.e.setValue(c107a);
                        return;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                pandaEventViewModel.e.setValue(c107a);
                return;
            }
            pandaEventViewModel.d.setValue(c107a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00d9  */
    @androidx.lifecycle.OnLifecycleEvent(androidx.lifecycle.Lifecycle.Event.ON_ANY)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onStateChanged(androidx.lifecycle.LifecycleOwner r7, androidx.lifecycle.Lifecycle.Event r8) {
        /*
            Method dump skipped, instructions count: 265
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C10TZ.onStateChanged(androidx.lifecycle.LifecycleOwner, androidx.lifecycle.Lifecycle$Event):void");
    }

    public C10TZ(boolean z, ViewModelProvider mViewModelProvider, boolean z2, C19290710Sg mMethodLinker) {
        Integer numValueOf;
        PandaBaseRoot c10vi;
        C029J c029jLIZ;
        String str;
        Intrinsics.checkNotNullParameter(mViewModelProvider, "mViewModelProvider");
        Intrinsics.checkNotNullParameter(mMethodLinker, "mMethodLinker");
        this.a = z;
        this.b = z2;
        this.c = mMethodLinker;
        this.g = true;
        this.j = new HashMap<>();
        this.k = new HashSet<>();
        this.f3918m = new HashMap<>();
        this.o = new HashMap<>();
        this.q = new ProfileBubbleManager(this);
        DuxWindowAdaptManager.INSTANCE.getClass();
        BreakPointClass breakPointClassLJIIIZ = DuxWindowAdaptManager.LJIIIZ();
        if (breakPointClassLJIIIZ != null) {
            numValueOf = Integer.valueOf(breakPointClassLJIIIZ.LIZ);
        } else {
            numValueOf = null;
        }
        this.s = numValueOf;
        this.f3919t = new LinkedHashMap();
        this.u = new LinkedHashMap();
        this.h = z2;
        PandaEventViewModel pandaEventViewModel = (PandaEventViewModel) mViewModelProvider.get(PandaEventViewModel.class);
        this.e = pandaEventViewModel;
        this.f = (C1354560lFD) mViewModelProvider.get(C1354560lFD.class);
        if (z) {
            c10vi = new PandaMyRoot();
        } else {
            c10vi = new C10VI();
        }
        this.d = c10vi;
        LIZ(c10vi);
        c10vi.b = this;
        MutableLiveData<PandaEventViewModel.PageVisibleChangedEvent> mutableLiveData = pandaEventViewModel.a;
        this.l = mutableLiveData;
        if (!((Boolean) PandaPerformanceMonitorExperimentV2.LIZ.getValue()).booleanValue() && ((Boolean) PandaPerformanceMonitorExperiment.LIZ.getValue()).booleanValue()) {
            if (z) {
                str = "my_profile";
            } else {
                str = "user_profile";
            }
            c029jLIZ = C029L.LIZ(1, "panda_monitor_performance", str);
        } else {
            c029jLIZ = null;
        }
        this.p = c029jLIZ;
        if (c029jLIZ != null) {
            ((Number) PandaMonitorMaxRecordExperiment.LIZ.getValue()).intValue();
            c029jLIZ.LJ = true;
        }
        if (!z) {
            this.r = new C19348610g5(this);
        } else {
            this.r = null;
        }
        Lifecycle lifecycle = LJIIL().getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
        lifecycle.addObserver(this);
        EventBus.getDefault().register(this);
        LifecycleOwner lifecycleOwnerLJIJJLI = LJIJJLI();
        if (lifecycleOwnerLJIJJLI != null) {
            mutableLiveData.observe(lifecycleOwnerLJIJJLI, new C511340Juj(new ALambdaS922S0100000_38(this, 710)));
        }
        if (IPadUIService.LIZ.getInstance().LJIILJJIL()) {
            BasePandaFragment basePandaFragmentLJIIL = LJIIL();
            BreakPointConfig breakPointConfig = new BreakPointConfig((LifecycleOwner) (basePandaFragmentLJIIL instanceof LifecycleOwner ? basePandaFragmentLJIIL : null));
            breakPointConfig.setOrientation(3);
            this.n = DuxWindowAdaptManager.LIZ(breakPointConfig, new OnBreakPointChangeListener() { // from class: X.10TX
                @Override // com.bytedance.dux.window.interfaces.OnBreakPointChangeListener
                public final void onChange(BreakPointUpdate windowSizeWithPageSize) {
                    MutableLiveData<BreakPointUpdate> mutableLiveData2;
                    Intrinsics.checkNotNullParameter(windowSizeWithPageSize, "windowSizeWithPageSize");
                    int i = windowSizeWithPageSize.getHorizontalBreakPoint().LIZ;
                    Integer num = this.a.s;
                    if (num == null || i != num.intValue()) {
                        this.a.s = Integer.valueOf(windowSizeWithPageSize.getHorizontalBreakPoint().LIZ);
                        PandaEventViewModel pandaEventViewModel2 = this.a.e;
                        if (pandaEventViewModel2 != null && (mutableLiveData2 = pandaEventViewModel2.g) != null) {
                            mutableLiveData2.setValue(windowSizeWithPageSize);
                        }
                    }
                }
            });
        }
    }
}
