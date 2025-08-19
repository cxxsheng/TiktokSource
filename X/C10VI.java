package X;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.commercialize.feed.FeedRawAdLogServiceImpl;
import com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService;
import com.ss.android.ugc.aweme.commercialize.views.AdHalfWebPageContainer;
import com.ss.android.ugc.aweme.commercialize.views.AdHalfWebPageMaskLayer;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.experiment.ShowSearchIconIInProfilePageV3;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.friends.model.FriendStatusChangeEvent;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.UserProfilePopViewTrigger;
import com.ss.android.ugc.aweme.profile.event.ProfileMobEventV2;
import com.ss.android.ugc.aweme.profile.experiment.ProfileFunctionAreaRefactorExperiment;
import com.ss.android.ugc.aweme.profile.model.ProfileMoreItemViewModel;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.PandaAdBottomContainer;
import com.ss.android.ugc.aweme.profile.panda.PandaAdHalfWebPageContainer;
import com.ss.android.ugc.aweme.profile.panda.PandaProfileUserPager;
import com.ss.android.ugc.aweme.profile.panda.PandaUserBottomArea;
import com.ss.android.ugc.aweme.profile.panda.root.PandaBaseRoot;
import com.ss.android.ugc.aweme.profile.panda.root.PandaUserRoot$reportEnterProfilePage$2;
import com.ss.android.ugc.aweme.profile.presenter.RelationReasonPresenter;
import com.ss.android.ugc.aweme.profile.settings.RelationReasonFakeRefreshSetting;
import com.ss.android.ugc.aweme.profile.tab.ProfileTabManager;
import com.ss.android.ugc.aweme.profile.ui.UserProfileActivity;
import com.ss.android.ugc.aweme.profile.ui.core.BasePandaFragment;
import com.ss.android.ugc.aweme.setting.OtherProfileScrollOptExperiment;
import com.ss.android.ugc.aweme.userservice.api.IUserService;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.10VI, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10VI extends PandaBaseRoot implements C18NZ {
    public boolean A;
    public PandaAdHalfWebPageContainer B;
    public PandaProfileUserPager C;
    public PandaUserBottomArea D;
    public final String u = "PandaUserRoot";
    public final String v = "open_block";
    public ProfileMoreItemViewModel w;
    public RelationReasonPresenter x;
    public User y;
    public boolean z;

    @Override // com.ss.android.ugc.aweme.profile.panda.root.PandaBaseRoot
    public final int LJLI() {
        return R.layout.__res_0x7f0d2ace;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i) {
    }

    @Override // com.ss.android.ugc.aweme.profile.panda.root.PandaBaseRoot, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.C10TV
    public final String LJJIJIL() {
        return this.u;
    }

    @Override // com.ss.android.ugc.aweme.profile.panda.root.PandaBaseRoot
    public final ViewPager LJJZZIII() {
        PandaProfileUserPager pandaProfileUserPager = this.C;
        if (pandaProfileUserPager != null) {
            return pandaProfileUserPager.g;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.profile.panda.root.PandaBaseRoot
    public final void onCreate() {
        super.onCreate();
        ComplianceServiceProvider.businessService().addPersonalRecommendStatusListener(this);
    }

    @Override // com.ss.android.ugc.aweme.profile.panda.root.PandaBaseRoot, X.C10TV
    public final void LJJIIZI() {
        if (!isViewValid()) {
            return;
        }
        LJJZ().aj();
        this.z = false;
        C19291410Sn c19291410SnLIZLLL = C19288310Ri.LIZLLL(LJJJIL());
        if (c19291410SnLIZLLL != null) {
            c19291410SnLIZLLL.LIZ();
        }
    }

    @Override // X.InterfaceC1323930kRo
    public final boolean onScrollEnd() {
        ProfileTabManager profileTabManagerLJLIIIL;
        AbstractC19287710Rc abstractC19287710RcLJIIIZ;
        PandaUserBottomArea pandaUserBottomArea = this.D;
        if (pandaUserBottomArea == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPandaUserBottomArea");
            pandaUserBottomArea = null;
        }
        PandaAdBottomContainer pandaAdBottomContainer = pandaUserBottomArea.f;
        if (pandaAdBottomContainer != null) {
            pandaAdBottomContainer.u = false;
        }
        PandaProfileUserPager pandaProfileUserPager = this.C;
        if (pandaProfileUserPager != null && (profileTabManagerLJLIIIL = pandaProfileUserPager.LJLIIIL()) != null && (abstractC19287710RcLJIIIZ = profileTabManagerLJLIIIL.LJIIIZ()) != null) {
            abstractC19287710RcLJIIIZ.hh();
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.profile.panda.root.PandaBaseRoot
    public final void LJLJJLL() {
        Aweme aweme;
        LJJJLZIJ();
        if (LJJJLZIJ()) {
            if (ShowSearchIconIInProfilePageV3.LIZ() == 2) {
                LJJJJIZL().LJII(true);
            }
        } else {
            ((C10U1) LJJJJIZL().LIZJ.getValue()).LIZ(true);
        }
        C19348710g6 c19348710g6LJJJJLL = LJJJJLL();
        String strLJLIIL = null;
        if (c19348710g6LJJJJLL != null && (aweme = c19348710g6LJJJJLL.LIZIZ) != null && aweme.isAd() && LJJJLZIJ() && this.z) {
            IFeedRawAdLogService iFeedRawAdLogServiceLJLLI = FeedRawAdLogServiceImpl.LJLLI();
            FragmentActivity fragmentActivityLJJIJIIJI = LJJIJIIJI();
            PandaProfileUserPager pandaProfileUserPager = this.C;
            if (pandaProfileUserPager != null) {
                strLJLIIL = pandaProfileUserPager.LJLIIL(pandaProfileUserPager.LJLIIIL().LJ);
            }
            iFeedRawAdLogServiceLJLLI.LJLIL(fragmentActivityLJJIJIIJI, aweme, strLJLIIL);
        }
        if (!LJJJLZIJ()) {
            LJLLL();
            PopViewManager.LIZ(UserProfilePopViewTrigger.LIZ);
        }
    }

    public final void LJLLL() {
        if (!isViewValid()) {
            return;
        }
        User user = this.n;
        if (user != null) {
            Intrinsics.checkNotNull(user);
            if (user.getUid() != null) {
                ProfileMoreItemViewModel profileMoreItemViewModel = this.w;
                Intrinsics.checkNotNull(profileMoreItemViewModel);
                if (profileMoreItemViewModel.ll1() != null) {
                    ProfileMoreItemViewModel profileMoreItemViewModel2 = this.w;
                    Intrinsics.checkNotNull(profileMoreItemViewModel2);
                    Boolean boolLl1 = profileMoreItemViewModel2.ll1();
                    Intrinsics.checkNotNull(boolLl1);
                    if (!boolLl1.booleanValue()) {
                        IUserService iUserService = C556160Lkp.LIZ;
                        User user2 = this.n;
                        Intrinsics.checkNotNull(user2);
                        String uid = user2.getUid();
                        if (uid == null) {
                            uid = "";
                        }
                        iUserService.LIZLLL(new C1024740cfF(uid));
                    }
                }
            }
        }
        ProfileMoreItemViewModel profileMoreItemViewModel3 = this.w;
        Intrinsics.checkNotNull(profileMoreItemViewModel3);
        profileMoreItemViewModel3.resetData();
    }

    @Override // com.ss.android.ugc.aweme.profile.panda.root.PandaBaseRoot
    public final void onDestroy() {
        Aweme awemeLJIILLIIL;
        Aweme awemeLJIILLIIL2;
        User author;
        super.onDestroy();
        PandaUserBottomArea pandaUserBottomArea = this.D;
        if (pandaUserBottomArea == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPandaUserBottomArea");
            pandaUserBottomArea = null;
        }
        PandaAdBottomContainer pandaAdBottomContainer = pandaUserBottomArea.f;
        if (pandaAdBottomContainer != null) {
            ViewGroup viewGroup = pandaAdBottomContainer.j;
            if (viewGroup != null) {
                TimonTransmit.android_view_View_removeCallbacks(viewGroup, pandaAdBottomContainer.B);
            }
            if (pandaAdBottomContainer.LJJIZ().LJIILLIIL() != null && (awemeLJIILLIIL = pandaAdBottomContainer.LJJIZ().LJIILLIIL()) != null && awemeLJIILLIIL.isAd() && (awemeLJIILLIIL2 = pandaAdBottomContainer.LJJIZ().LJIILLIIL()) != null && awemeLJIILLIIL2.getAuthor() != null) {
                Aweme awemeLJIILLIIL3 = pandaAdBottomContainer.LJJIZ().LJIILLIIL();
                if (awemeLJIILLIIL3 != null) {
                    author = awemeLJIILLIIL3.getAuthor();
                } else {
                    author = null;
                }
                Intrinsics.checkNotNull(author);
                if (!author.isAdFake() && pandaAdBottomContainer.i != 0) {
                    Aweme awemeLJIILLIIL4 = pandaAdBottomContainer.LJJIZ().LJIILLIIL();
                    Intrinsics.checkNotNull(awemeLJIILLIIL4);
                    pandaAdBottomContainer.LJJZZIII(pandaAdBottomContainer.i, awemeLJIILLIIL4);
                    pandaAdBottomContainer.i = 0L;
                }
            }
            InterfaceC19353910gw interfaceC19353910gw = pandaAdBottomContainer.r;
            if (interfaceC19353910gw != null) {
                interfaceC19353910gw.unBind();
            }
        }
        PandaAdHalfWebPageContainer pandaAdHalfWebPageContainer = this.B;
        if (pandaAdHalfWebPageContainer == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPandaAdHalfWebPageContainer");
            pandaAdHalfWebPageContainer = null;
        }
        C10VM c10vm = pandaAdHalfWebPageContainer.h;
        if (c10vm != null) {
            ((AnonymousClass1955) c10vm).LJIIJJI();
        }
        pandaAdHalfWebPageContainer.h = null;
        AdHalfWebPageContainer adHalfWebPageContainer = (AdHalfWebPageContainer) pandaAdHalfWebPageContainer.g.getValue();
        if (adHalfWebPageContainer != null) {
            adHalfWebPageContainer.LJ();
        }
        AdHalfWebPageMaskLayer adHalfWebPageMaskLayer = (AdHalfWebPageMaskLayer) pandaAdHalfWebPageContainer.f.getValue();
        if (adHalfWebPageMaskLayer != null) {
            adHalfWebPageMaskLayer.LIZIZ();
        }
        if (LJJIJIIJI() instanceof UserProfileActivity) {
            LJLLL();
        }
        ComplianceServiceProvider.businessService().removePersonalRecommendStatusListener(this);
    }

    @Override // com.ss.android.ugc.aweme.profile.panda.root.PandaBaseRoot
    public final void LJLIL(boolean z) {
        PandaProfileUserPager pandaProfileUserPager = this.C;
        if (pandaProfileUserPager != null && z) {
            pandaProfileUserPager.LJZI();
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LJLL(this, view);
        } else {
            OperateMonitor.onClick(view, C10VI.class.getName());
            LJLL(this, view);
        }
    }

    @Override // X.C10TV
    public final void LJJLI(User user) {
        User user2;
        Intrinsics.checkNotNullParameter(user, "user");
        this.n = user;
        if (isViewValid() && (user2 = this.y) != user) {
            if (user2 != null && TextUtils.equals(user2.getUid(), user.getUid())) {
                return;
            }
            this.y = user;
        }
    }

    @Override // X.C18NZ
    public final void LJJLL(boolean z) {
        C10ZV c10zvLJIJI;
        if (!ProfileFunctionAreaRefactorExperiment.LIZ() && (!z) && LJJIZ() != null && (c10zvLJIJI = LJJIZ().LJIJI()) != null) {
            FrameLayout frameLayout = c10zvLJIJI.y;
            if (frameLayout != null) {
                frameLayout.setVisibility(8);
            }
            c10zvLJIJI.c.LIZIZ(null, false, false, false);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onFriendStatusChangeEvent(FriendStatusChangeEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        ProfileMoreItemViewModel profileMoreItemViewModel = this.w;
        Intrinsics.checkNotNull(profileMoreItemViewModel);
        User user = profileMoreItemViewModel.getUser();
        if (user != null && TextUtils.equals(user.getUid(), event.LIZIZ())) {
            User user2 = this.n;
            if (user2 != null) {
                Intrinsics.checkNotNull(user2);
                user2.newFriendType = event.LIZ();
            }
            ProfileMoreItemViewModel profileMoreItemViewModel2 = this.w;
            Intrinsics.checkNotNull(profileMoreItemViewModel2);
            profileMoreItemViewModel2.Te1(event.LIZ(), false);
            ProfileMoreItemViewModel profileMoreItemViewModel3 = this.w;
            Intrinsics.checkNotNull(profileMoreItemViewModel3);
            profileMoreItemViewModel3.setUser(user);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00f6  */
    @Override // com.ss.android.ugc.aweme.profile.panda.root.PandaBaseRoot, X.C10TV
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJZ(com.ss.android.ugc.aweme.profile.model.User r10) {
        /*
            r9 = this;
            java.lang.String r0 = "user"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            super.LJJJZ(r10)
            androidx.fragment.app.FragmentActivity r5 = r9.LJJIJIIJI()
            if (r5 != 0) goto Lf
            return
        Lf:
            boolean r0 = r9.isViewValid()
            if (r0 == 0) goto Laa
            java.lang.Class<com.ss.android.ugc.aweme.pad_api.business.social.IPadBusinessSocialService> r0 = com.ss.android.ugc.aweme.pad_api.business.social.IPadBusinessSocialService.class
            r7 = 0
            java.lang.Object r2 = com.ss.android.ugc.MonsterSingleTon.getServiceFromMap(r0, r7)
            if (r2 == 0) goto Lf9
            com.ss.android.ugc.aweme.pad_api.business.social.IPadBusinessSocialService r2 = (com.ss.android.ugc.aweme.pad_api.business.social.IPadBusinessSocialService) r2
        L20:
            boolean r1 = r5 instanceof com.ss.android.ugc.aweme.main.IMainActivity
            com.ss.android.ugc.aweme.profile.model.TabSetting r0 = r10.getTabSetting()
            r8 = 1
            if (r0 == 0) goto Lf6
            com.ss.android.ugc.aweme.profile.model.TabSetting r0 = r10.getTabSetting()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            com.ss.android.ugc.aweme.profile.model.EnterpriseTab r0 = r0.getEnterpriseTab()
            if (r0 == 0) goto Lf6
            r0 = 1
        L37:
            r2.LIZ(r5, r1, r0)
            r9.z = r8
            X.10TZ r0 = r9.LJJIZ()
            X.10ZV r2 = r0.LJIJI()
            if (r2 == 0) goto L6e
            X.0M0g r0 = X.AbstractC21647719h2.w
            r0.getClass()
            X.19h2 r1 = X.C565630M0g.LIZ(r5)
            r2.LJJI(r7)
            Y.AObjectS175S0100000_38 r0 = r2.f3935Y
            r1.rl1(r5, r0)
            boolean r0 = r2.LJJIIJ()
            if (r0 == 0) goto L6e
            org.greenrobot.eventbus.EventBus r0 = org.greenrobot.eventbus.EventBus.getDefault()
            boolean r0 = r0.isRegistered(r2)
            if (r0 != 0) goto L6e
            org.greenrobot.eventbus.EventBus r0 = org.greenrobot.eventbus.EventBus.getDefault()
            r0.register(r2)
        L6e:
            X.1Imx r2 = X.C2397761Imx.LIZIZ
            boolean r0 = r2.shouldShowThemeSettingGuide()
            if (r0 == 0) goto L83
            com.ss.android.ugc.aweme.profile.ui.core.BasePandaFragment r0 = r9.LJJJIL()
            androidx.fragment.app.FragmentManager r1 = r0.requireFragmentManager()
            java.lang.String r0 = "others_homepage"
            r2.showThemeSettingGuide(r1, r0)
        L83:
            r9.LJLLI(r8)
            boolean r0 = r9.LJJJLZIJ()
            if (r0 == 0) goto La3
            boolean r0 = r10.userDeleted
            if (r0 != 0) goto L94
            boolean r0 = r10.showEmptyProfile
            if (r0 == 0) goto Lab
        L94:
            com.ss.android.ugc.aweme.profile.model.UserSpecialStateStruct r0 = r10.specialStateInfo
            if (r0 == 0) goto Lab
            int r0 = r0.specialState
            if (r0 != r8) goto Lab
            java.lang.String r1 = r9.u
            java.lang.String r0 = "loadFullUser() user was deleted"
            com.ss.android.ugc.aweme.profile.panda.utils.PandaLog.LIZIZ(r1, r0)
        La3:
            com.ss.android.ugc.aweme.service.RelationService r1 = com.ss.android.ugc.aweme.service.RelationService.INSTANCE
            java.lang.String r0 = "METHOD_LOAD_FULL_USER"
            r1.onOtherProfileFullUserLoaded(r10, r0)
        Laa:
            return
        Lab:
            android.os.Bundle r6 = r9.LJJIJIIJIL()
            java.lang.String r1 = "profile_log"
            java.lang.String r0 = "triggerPopView UserProfilePopViewTrigger"
            com.ss.android.ugc.aweme.utils.RelationLog.i(r1, r0)
            com.ss.android.ugc.aweme.profile.ui.core.BasePandaFragment r3 = r9.LJJJIL()
            java.lang.String r0 = "OtherProfileLoginGuideRegistry"
            java.lang.String[] r2 = new java.lang.String[]{r0}
            kotlin.jvm.internal.ALambdaS869S0100000_38 r1 = new kotlin.jvm.internal.ALambdaS869S0100000_38
            r0 = 590(0x24e, float:8.27E-43)
            r1.<init>(r9, r0)
            com.bytedance.ies.popviewmanager.PopViewManager.LJIIIIZZ(r3, r2, r1)
            com.ss.android.ugc.aweme.profile.ui.core.BasePandaFragment r4 = r9.LJJJIL()
            java.lang.String[] r3 = new java.lang.String[r8]
            com.ss.android.ugc.aweme.profile.UserProfilePopViewTrigger r2 = com.ss.android.ugc.aweme.profile.UserProfilePopViewTrigger.LIZ
            r2.getClass()
            java.lang.String r0 = X.C0LNW.LIZ(r2)
            r3[r7] = r0
            kotlin.jvm.internal.ALambdaS869S0100000_38 r1 = new kotlin.jvm.internal.ALambdaS869S0100000_38
            r0 = 591(0x24f, float:8.28E-43)
            r1.<init>(r6, r0)
            com.bytedance.ies.popviewmanager.PopViewManager.LJIIIIZZ(r4, r3, r1)
            X.112K r1 = X.C112J.LIZJ
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            com.ss.android.ugc.aweme.profile.ui.core.BasePandaFragment r0 = r9.LJJJIL()
            X.112J r0 = X.C112K.LIZ(r1, r5, r0)
            com.bytedance.ies.popviewmanager.PopViewManager.LJIIJJI(r0, r2)
            goto La3
        Lf6:
            r0 = 0
            goto L37
        Lf9:
            com.ss.android.ugc.aweme.pad_impl.business.social.PadBusinessSocialServiceImpl r2 = com.ss.android.ugc.aweme.pad_impl.business.social.PadBusinessSocialServiceImpl.LIZJ()
            goto L20
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C10VI.LJJJZ(com.ss.android.ugc.aweme.profile.model.User):void");
    }

    public final void tm(User user) {
        String str;
        String str2;
        String str3;
        String str4;
        LifecycleCoroutineScope lifecycleScope;
        BasePandaFragment basePandaFragmentLJJJIL = LJJJIL();
        if (basePandaFragmentLJJJIL != null && (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(basePandaFragmentLJJJIL)) != null) {
            BuildersKt__Builders_commonKt.launch$default(lifecycleScope, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO().plus(new C430160Gn5(CoroutineExceptionHandler.Key)), null, new PandaUserRoot$reportEnterProfilePage$2(user, null), 2, null);
        }
        HashMap mapLIZ = C566820M4v.LIZ(user);
        if (!mapLIZ.isEmpty()) {
            ProfileMobEventV2.Name name = ProfileMobEventV2.Name.enter_life_personal_detail;
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            C19348710g6 c19348710g6LJJJJLL = LJJJJLL();
            if (c19348710g6LJJJJLL != null) {
                str = c19348710g6LJJJJLL.LJIJ;
            } else {
                str = null;
            }
            eventMapBuilderNewBuilder.appendParam("enter_from", str);
            C19348710g6 c19348710g6LJJJJLL2 = LJJJJLL();
            if (c19348710g6LJJJJLL2 != null) {
                str2 = c19348710g6LJJJJLL2.LJJIJIIJIL;
            } else {
                str2 = null;
            }
            eventMapBuilderNewBuilder.appendParam("enter_method", str2);
            C19348710g6 c19348710g6LJJJJLL3 = LJJJJLL();
            if (c19348710g6LJJJJLL3 != null) {
                str3 = c19348710g6LJJJJLL3.LJJIIZI;
            } else {
                str3 = null;
            }
            eventMapBuilderNewBuilder.appendParam("user_id", str3);
            C19348710g6 c19348710g6LJJJJLL4 = LJJJJLL();
            if (c19348710g6LJJJJLL4 != null) {
                str4 = c19348710g6LJJJJLL4.LJJIIZI;
            } else {
                str4 = null;
            }
            eventMapBuilderNewBuilder.appendParam("to_user_id", str4);
            eventMapBuilderNewBuilder.appendParam("reserve_components", (String) mapLIZ.get("reserve_components"));
            eventMapBuilderNewBuilder.appendParam("reserve_ability", (String) mapLIZ.get("reserve_ability"));
            eventMapBuilderNewBuilder.appendParam("personal_type", (String) mapLIZ.get("personal_type"));
            Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
            ProfileMobEventV2.LIZJ(name, mapBuilder, LJJIL().LIZIZ(), null);
        }
    }

    public final void LJLLI(boolean z) {
        final FragmentActivity fragmentActivityLJJIJIIJI;
        User user;
        ArrayList<Aweme> arrayListLJL;
        Aweme aweme;
        JSONObject jSONObject;
        String string;
        Object obj;
        String str;
        String str2;
        String string2;
        String str3;
        String str4;
        String str5;
        if (isViewValid() && z && (fragmentActivityLJJIJIIJI = LJJIJIIJI()) != null && (user = this.n) != null) {
            Intrinsics.checkNotNull(user);
            if (!user.isBlock) {
                Bundle bundleLJJIJIIJIL = LJJIJIIJIL();
                boolean z2 = false;
                if (bundleLJJIJIIJIL != null && bundleLJJIJIIJIL.getBoolean(this.v, false)) {
                    C10VT c10vt = new C10VT() { // from class: X.10Q3
                        @Override // X.C10VT
                        public final boolean isProfileCancelFollowDialogFragment() {
                            return false;
                        }

                        @Override // X.C10VT
                        public final void onClickCallBack() {
                        }

                        @Override // X.C10VT
                        public final FragmentActivity getWindowContext() {
                            return fragmentActivityLJJIJIIJI;
                        }

                        @Override // X.C10VT
                        public final HashMap<String, String> getExtra() {
                            return new HashMap<>();
                        }

                        @Override // X.C10VT
                        public final LifecycleOwner getLifeCycleOwner() {
                            return this.a.LJJJIL();
                        }

                        @Override // X.C10VT
                        public final Fragment getWindowPartentFragment() {
                            return this.a.LJJJIL();
                        }

                        @Override // X.C10VT
                        public final String getEnterFrom() {
                            String str6;
                            C19348710g6 c19348710g6LJJJJLL = this.a.LJJJJLL();
                            if (c19348710g6LJJJJLL == null || (str6 = c19348710g6LJJJJLL.LJIJ) == null) {
                                return "";
                            }
                            return str6;
                        }
                    };
                    ProfileMoreItemViewModel profileMoreItemViewModel = this.w;
                    if (profileMoreItemViewModel != null) {
                        profileMoreItemViewModel.setUser(this.n);
                    }
                    ProfileMoreItemViewModel profileMoreItemViewModel2 = this.w;
                    if (profileMoreItemViewModel2 != null) {
                        C19348710g6 c19348710g6LJJJJLL = LJJJJLL();
                        if (c19348710g6LJJJJLL != null) {
                            str5 = c19348710g6LJJJJLL.LJIJ;
                        } else {
                            str5 = null;
                        }
                        profileMoreItemViewModel2.setEnterFrom(str5);
                    }
                    ProfileMoreItemViewModel profileMoreItemViewModel3 = this.w;
                    if (profileMoreItemViewModel3 != null) {
                        C19348710g6 c19348710g6LJJJJLL2 = LJJJJLL();
                        if (c19348710g6LJJJJLL2 != null) {
                            str4 = c19348710g6LJJJJLL2.LIZJ;
                        } else {
                            str4 = null;
                        }
                        profileMoreItemViewModel3.Cl1(str4);
                    }
                    ProfileMoreItemViewModel profileMoreItemViewModel4 = this.w;
                    if (profileMoreItemViewModel4 != null) {
                        C19348710g6 c19348710g6LJJJJLL3 = LJJJJLL();
                        if (c19348710g6LJJJJLL3 != null) {
                            str3 = c19348710g6LJJJJLL3.LJIIIIZZ;
                        } else {
                            str3 = null;
                        }
                        profileMoreItemViewModel4.setRequestId(str3);
                    }
                    ProfileMoreItemViewModel profileMoreItemViewModel5 = this.w;
                    String str6 = "";
                    if (profileMoreItemViewModel5 != null) {
                        Bundle bundleLJJIJIIJIL2 = LJJIJIIJIL();
                        if (bundleLJJIJIIJIL2 != null) {
                            string2 = bundleLJJIJIIJIL2.getString("from", "");
                        } else {
                            string2 = null;
                        }
                        profileMoreItemViewModel5.Jl1(string2);
                    }
                    ProfileMoreItemViewModel profileMoreItemViewModel6 = this.w;
                    if (profileMoreItemViewModel6 != null) {
                        C19348710g6 c19348710g6LJJJJLL4 = LJJJJLL();
                        if (c19348710g6LJJJJLL4 != null) {
                            str2 = c19348710g6LJJJJLL4.LIZ;
                        } else {
                            str2 = null;
                        }
                        profileMoreItemViewModel6.Tl1(str2);
                    }
                    ProfileMoreItemViewModel profileMoreItemViewModel7 = this.w;
                    if (profileMoreItemViewModel7 != null) {
                        C19348710g6 c19348710g6LJJJJLL5 = LJJJJLL();
                        if (c19348710g6LJJJJLL5 != null) {
                            str = c19348710g6LJJJJLL5.LJI;
                        } else {
                            str = null;
                        }
                        profileMoreItemViewModel7.setPreviousPage(str);
                    }
                    ProfileMoreItemViewModel profileMoreItemViewModel8 = this.w;
                    if (profileMoreItemViewModel8 != null) {
                        Bundle bundleLJJIJIIJIL3 = LJJIJIIJIL();
                        if (bundleLJJIJIIJIL3 != null) {
                            z2 = bundleLJJIJIIJIL3.getBoolean("from_rec_large_card");
                        }
                        profileMoreItemViewModel8.Ll1(z2);
                    }
                    try {
                        C19348710g6 c19348710g6LJJJJLL6 = LJJJJLL();
                        if (c19348710g6LJJJJLL6 != null) {
                            aweme = c19348710g6LJJJJLL6.LIZIZ;
                        } else {
                            aweme = null;
                        }
                        if (C1975207hj.LIZ(aweme)) {
                            jSONObject = new JSONObject();
                            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
                            Intrinsics.checkNotNull(awemeRawAdLIZIZ);
                            jSONObject.put("log_extra", awemeRawAdLIZIZ.getLogExtra());
                            jSONObject.put("cid", String.valueOf(awemeRawAdLIZIZ.getCreativeId()));
                            String str7 = "0";
                            if (awemeRawAdLIZIZ.isHardAd()) {
                                obj = "0";
                            } else {
                                obj = ProfileManager.VERSION;
                            }
                            jSONObject.put("is_soft_ad", obj);
                            if (awemeRawAdLIZIZ.isDoubleStock()) {
                                str7 = ProfileManager.VERSION;
                            }
                            jSONObject.put("is_double_stock", str7);
                        } else {
                            jSONObject = null;
                        }
                        ProfileMoreItemViewModel profileMoreItemViewModel9 = this.w;
                        if (profileMoreItemViewModel9 != null) {
                            profileMoreItemViewModel9.Gl1(jSONObject);
                        }
                        ProfileMoreItemViewModel profileMoreItemViewModel10 = this.w;
                        if (profileMoreItemViewModel10 != null) {
                            Bundle bundleLJJIJIIJIL4 = LJJIJIIJIL();
                            if (bundleLJJIJIIJIL4 != null && (string = bundleLJJIJIIJIL4.getString("event_map_json")) != null) {
                                str6 = string;
                            }
                            profileMoreItemViewModel10.Rl1(new JSONObject(str6));
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.pan.roo.pan40", "trhbl", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    ProfileMoreItemViewModel profileMoreItemViewModel11 = this.w;
                    if (profileMoreItemViewModel11 != null) {
                        PandaProfileUserPager pandaProfileUserPager = this.C;
                        if (pandaProfileUserPager != null) {
                            arrayListLJL = pandaProfileUserPager.LJL();
                        } else {
                            arrayListLJL = null;
                        }
                        profileMoreItemViewModel11.Dl1(arrayListLJL);
                    }
                    new C10WM(c10vt).onClick(null);
                }
            }
        }
    }

    public static void LJLL(C10VI c10vi, View view) {
        String simpleName;
        c10vi.getClass();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(c10vi.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.pan.roo.pan40", "com_ss_android_ugc_aweme_profile_panda_root_PandaUserRoot_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // X.InterfaceC1323930kRo
    public final void onScrolled(float f, float f2) {
        PandaProfileUserPager pandaProfileUserPager;
        if (isViewValid() && (pandaProfileUserPager = this.C) != null && pandaProfileUserPager.LJJZ() != null) {
            PandaProfileUserPager pandaProfileUserPager2 = this.C;
            if (pandaProfileUserPager2 != null && ((pandaProfileUserPager2.LJJJLIIL() || pandaProfileUserPager2.B) && (!OtherProfileScrollOptExperiment.isOptOpened || !TextUtils.equals(pandaProfileUserPager2.LJLIIL(pandaProfileUserPager2.LJLIIIL().LJ), "output") || !pandaProfileUserPager2.r))) {
                pandaProfileUserPager2.oc1();
            }
            PandaUserBottomArea pandaUserBottomArea = this.D;
            if (pandaUserBottomArea == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPandaUserBottomArea");
                pandaUserBottomArea = null;
            }
            PandaAdBottomContainer pandaAdBottomContainer = pandaUserBottomArea.f;
            if (pandaAdBottomContainer != null) {
                if (f2 > 5.0f) {
                    if (!pandaAdBottomContainer.u) {
                        pandaAdBottomContainer.LJJZ(pandaAdBottomContainer.e);
                    }
                    pandaAdBottomContainer.u = true;
                } else {
                    if (f2 >= -5) {
                        return;
                    }
                    if (!pandaAdBottomContainer.u && pandaAdBottomContainer.v) {
                        pandaAdBottomContainer.LJLI(false);
                    }
                    pandaAdBottomContainer.u = true;
                }
            }
        }
    }

    public final void LJLLILLLL(String str, C845903Cc c845903Cc) {
        User user;
        int i;
        if (c845903Cc == null || (user = this.n) == null || !Intrinsics.areEqual(user.getUid(), c845903Cc.LIZ)) {
            return;
        }
        boolean z = true;
        if (Intrinsics.areEqual(str, "not_see_daily")) {
            C192188100p.LIZIZ(user, 2, c845903Cc.LIZIZ);
        } else if (!Intrinsics.areEqual(str, "not_show_daily")) {
            return;
        } else {
            C192188100p.LIZIZ(user, 1, c845903Cc.LIZIZ);
        }
        if (this.x == null) {
            this.x = new RelationReasonPresenter();
        }
        if (RelationReasonFakeRefreshSetting.LIZ()) {
            RelationReasonPresenter relationReasonPresenter = this.x;
            if (relationReasonPresenter != null) {
                User user2 = this.n;
                if (Intrinsics.areEqual(str, "not_see_daily")) {
                    i = 7;
                } else if (Intrinsics.areEqual(str, "not_show_daily")) {
                    i = 6;
                } else {
                    i = 0;
                }
                if (!Intrinsics.areEqual(str, "not_see_daily") ? !Intrinsics.areEqual(str, "not_show_daily") || C192188100p.LIZ(1, user) != 1 : C192188100p.LIZ(2, user) != 1) {
                    z = false;
                }
                relationReasonPresenter.LJJJJLL(i, user2, z);
                return;
            }
            return;
        }
        RelationReasonPresenter relationReasonPresenter2 = this.x;
        if (relationReasonPresenter2 == null) {
            return;
        }
        relationReasonPresenter2.LJJJLZIJ(this.n, "UserProfileFragment_onBlockUserBaseEvent");
    }

    public final void LJLLJ(User user, String str) {
        User user2;
        int i;
        if (user == null || (user2 = this.n) == null || !Intrinsics.areEqual(user2.getUid(), user.getUid())) {
            return;
        }
        if (Intrinsics.areEqual(str, "user_not_see")) {
            user2.userNotSee = user.userNotSee;
        } else if (!Intrinsics.areEqual(str, "user_not_show")) {
            return;
        } else {
            user2.userNotShow = user.userNotShow;
        }
        if (this.x == null) {
            this.x = new RelationReasonPresenter();
        }
        if (RelationReasonFakeRefreshSetting.LIZ()) {
            RelationReasonPresenter relationReasonPresenter = this.x;
            if (relationReasonPresenter != null) {
                User user3 = this.n;
                boolean z = false;
                if (Intrinsics.areEqual(str, "user_not_see")) {
                    i = 5;
                } else if (Intrinsics.areEqual(str, "user_not_show")) {
                    i = 4;
                } else {
                    i = 0;
                }
                if (!Intrinsics.areEqual(str, "user_not_see") ? !(!Intrinsics.areEqual(str, "user_not_show") || user2.userNotShow != 2) : user2.userNotSee == 1) {
                    z = true;
                }
                relationReasonPresenter.LJJJJLL(i, user3, z);
                return;
            }
            return;
        }
        RelationReasonPresenter relationReasonPresenter2 = this.x;
        if (relationReasonPresenter2 == null) {
            return;
        }
        relationReasonPresenter2.LJJJLZIJ(this.n, "UserProfileFragment_onBlockUserBaseEvent");
    }

    @Override // com.ss.android.ugc.aweme.profile.panda.root.PandaBaseRoot
    public final void LJLJI(float f, int i, int i2) {
        if (isViewValid() && LJJJLZIJ() && i >= 0) {
            boolean z = true;
            float f2 = 1 - f;
            C19295410Ub c19295410Ub = (C19295410Ub) LJJIJ(C19295410Ub.class);
            if (c19295410Ub != null) {
                c19295410Ub.LJLI(f2);
            }
            if (f2 >= 0.75d) {
                z = false;
            }
            C0XZ3.LIZIZ(LJJIJIIJI(), z);
        }
    }
}
