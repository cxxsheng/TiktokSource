package X;

import android.os.SystemClock;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.experiment.SideBarPreFetchExp;
import com.ss.android.ugc.aweme.homepage.caption.CaptionDismissReason;
import com.ss.android.ugc.aweme.homepage.caption.CaptionShowFailedReason;
import com.ss.android.ugc.aweme.homepage.config.HomePageLeftEntranceList;
import com.ss.android.ugc.aweme.homepage.tab.defaultimpl.HomePageDiffAbilityDefaultImpl;
import com.ss.android.ugc.aweme.homepage.tab.mob.HomepageGuideComponentMobHelper;
import com.ss.android.ugc.aweme.sidebar.HomeSideBarServiceProxy;
import com.ss.android.ugc.aweme.sidebar.SideBarMobHelper;
import com.ss.android.ugc.aweme.sidebar.bubble.SideBarEntranceBubbleManager;
import com.ss.android.ugc.aweme.sidebar.caption.SideBarCaptionManager;
import com.ss.android.ugc.aweme.sidebar.caption.experiment.SideBarCaptionDurationExp;
import com.ss.android.ugc.aweme.sidebar.entrance.HomeSideBarEntranceLogicManager;
import com.ss.android.ugc.aweme.sidebar.entrance.anim.SideBarEntryAnimManager;
import com.ss.android.ugc.aweme.sidebar.mob.SideBarMonitorHelper;
import com.ss.android.ugc.aweme.sidebar.setting.HomeSideBarCaptionConsumeTypeExp;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.0XUa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C853650XUa extends C20517915Ag implements InterfaceC852400XPf {
    public InterfaceC853710XUg c;
    public InterfaceC853680XUd d;
    public SideBarEntranceBubbleManager e;
    public SideBarCaptionManager f;
    public SideBarEntryAnimManager g;
    public boolean h;
    public float i;

    @Override // X.C20517915Ag
    public final String LJ() {
        return "侧边栏";
    }

    @Override // X.C20517915Ag, X.InterfaceC2254871D7i
    public final C20524115Cq LIZ() {
        return new C20524115Cq(R.drawable.__res_0x7f0824a5, R.drawable.__res_0x7f0824a4, true, false, 24);
    }

    @Override // X.InterfaceC852400XPf
    public final boolean hasCaptionShowing() {
        SideBarCaptionManager sideBarCaptionManager = this.f;
        if (sideBarCaptionManager == null || !sideBarCaptionManager.LJIILJJIL) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC852400XPf
    public final boolean hasEntryAnimShowing() {
        SideBarEntryAnimManager sideBarEntryAnimManager = this.g;
        if (sideBarEntryAnimManager == null || !sideBarEntryAnimManager.LJI) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC852400XPf
    public final int getBadgeCount() {
        String strOk0;
        Integer intOrNull;
        InterfaceC853660XUb topCornerAbility = EzHomePage.getTopCornerAbility();
        if (topCornerAbility != null && (strOk0 = topCornerAbility.ok0(LJI())) != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(strOk0)) != null) {
            return intOrNull.intValue();
        }
        return 0;
    }

    @Override // X.InterfaceC852400XPf
    public final View getBubbleAnchorView() {
        InterfaceC853660XUb topCornerAbility = EzHomePage.getTopCornerAbility();
        if (topCornerAbility != null) {
            return topCornerAbility.PB0(LJI());
        }
        return null;
    }

    @Override // X.InterfaceC852400XPf
    public final int getShowingBadgeType() {
        InterfaceC853660XUb topCornerAbility = EzHomePage.getTopCornerAbility();
        if (topCornerAbility != null) {
            return topCornerAbility.av(LJI());
        }
        return -1;
    }

    @Override // X.InterfaceC852400XPf
    public final boolean hasAnyDotTipShowing() {
        InterfaceC853660XUb topCornerAbility = EzHomePage.getTopCornerAbility();
        if (topCornerAbility == null || !topCornerAbility.xT0(LJI())) {
            return false;
        }
        return true;
    }

    @Override // X.C20517915Ag
    public final void LJIIIIZZ() {
        HomeSideBarEntranceLogicManager homeSideBarEntranceLogicManagerI31;
        FragmentActivity activity = this.a.LIZ().getActivity();
        if (activity != null) {
            C788130Up6.LIZ.getClass();
            C0XT3 c0xt3 = (C0XT3) C788130Up6.LJFF(C0XT3.class, activity);
            if (c0xt3 != null) {
                homeSideBarEntranceLogicManagerI31 = c0xt3.I31("homepage_home");
            } else {
                homeSideBarEntranceLogicManagerI31 = null;
            }
            this.c = homeSideBarEntranceLogicManagerI31;
            if (homeSideBarEntranceLogicManagerI31 != null) {
                homeSideBarEntranceLogicManagerI31.LJJIIZI("homepage_home", this);
            }
            InterfaceC853710XUg interfaceC853710XUg = this.c;
            if (interfaceC853710XUg != null) {
                interfaceC853710XUg.LIZJ("homepage_home");
            }
            this.i = ViewConfiguration.get(activity).getScaledTouchSlop();
        }
    }

    @Override // X.C20517915Ag
    public final void LJIIIZ() {
        InterfaceC853660XUb topCornerAbility = EzHomePage.getTopCornerAbility();
        if (topCornerAbility != null) {
            topCornerAbility.ZC0(LJI(), "HomeSideBarEntranceNew-onEntranceDestroy");
        }
        this.h = true;
        this.e = null;
        this.f = null;
        this.g = null;
        InterfaceC853710XUg interfaceC853710XUg = this.c;
        if (interfaceC853710XUg != null) {
            interfaceC853710XUg.LJIIIZ("homepage_home", this);
        }
        this.c = null;
        this.d = null;
    }

    public final InterfaceC853680XUd LJIILIIL() {
        FragmentActivity activity;
        if (this.h || (activity = this.a.LIZ().getActivity()) == null) {
            return null;
        }
        if (this.d == null) {
            this.d = HomeSideBarServiceProxy.INSTANCE.getSideBarOuterDotDataManager(activity);
        }
        return this.d;
    }

    @Override // X.InterfaceC852400XPf
    public final View getShowingBadgeView() {
        View viewZ1;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        InterfaceC853660XUb topCornerAbility = EzHomePage.getTopCornerAbility();
        if (topCornerAbility == null || (viewZ1 = topCornerAbility.z1(LJI())) == null || (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewZ1, R.id._0xo_res_0x7f0aaf32)) == null || viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getVisibility() != 0) {
            return null;
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // X.InterfaceC852400XPf
    public final void consumeCaption(int i) {
        SideBarCaptionManager sideBarCaptionManager = this.f;
        if (sideBarCaptionManager == null) {
            return;
        }
        sideBarCaptionManager.LIZ(i);
    }

    @Override // X.C20517915Ag, X.InterfaceC2254871D7i
    public final void LIZLLL(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        HomePageDiffAbilityDefaultImpl.LJJIJIIJIL().LJJIJIIJI();
        InterfaceC853710XUg interfaceC853710XUg = this.c;
        if (interfaceC853710XUg != null) {
            interfaceC853710XUg.LIZLLL(view, "homepage_home");
        }
    }

    @Override // X.InterfaceC852400XPf
    public final boolean removePendantView(String businessId) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        new Pair("", "");
        InterfaceC853660XUb topCornerAbility = EzHomePage.getTopCornerAbility();
        if (topCornerAbility != null) {
            topCornerAbility.ZC0(LJI(), "HomeSideBarEntranceNew-removePendantView");
            return true;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C853650XUa(C0XW1 entranceContext) {
        super(entranceContext);
        Intrinsics.checkNotNullParameter(entranceContext, "entranceContext");
        new Pair("", "");
        this.i = TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
    }

    public final void LJIILJJIL(String str, String str2) {
        String strRQ;
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility == null || (strRQ = bottomTabAbility.rQ()) == null) {
            strRQ = "";
        }
        SideBarMobHelper.LJIIJ("homepage_home", strRQ, str, str2, HomePageLeftEntranceList.HOMEPAGE_LEFT_SIDEBAR.getId());
    }

    @Override // X.InterfaceC852400XPf
    public final void hideCaption(String str, String businessId) {
        InterfaceC853700XUf mPFHomeCaptionAbility;
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        SideBarCaptionManager sideBarCaptionManager = this.f;
        if (sideBarCaptionManager != null && sideBarCaptionManager.LJIILJJIL && (mPFHomeCaptionAbility = EzHomePage.getMPFHomeCaptionAbility()) != null) {
            mPFHomeCaptionAbility.hideCaption("", businessId);
        }
    }

    @Override // X.InterfaceC852400XPf
    public final void hideDotTips(String businessId, int i) {
        InterfaceC853660XUb topCornerAbility;
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        if (getShowingBadgeType() == 1 && (topCornerAbility = EzHomePage.getTopCornerAbility()) != null) {
            topCornerAbility.p91(LJI(), "HomeSideBarEntranceNew-hideDotTips");
        }
    }

    @Override // X.InterfaceC852400XPf
    public final void showEntryAnim(C0XTA config, InterfaceC852270XOs interfaceC852270XOs) {
        FragmentActivity activity;
        Intrinsics.checkNotNullParameter(config, "config");
        if (this.g == null && !this.h && (activity = this.a.LIZ().getActivity()) != null) {
            this.g = new SideBarEntryAnimManager(activity);
        }
        SideBarEntryAnimManager sideBarEntryAnimManager = this.g;
        if (sideBarEntryAnimManager != null) {
            sideBarEntryAnimManager.LIZJ(config, interfaceC852270XOs);
        }
    }

    @Override // X.C20517915Ag, X.InterfaceC2254871D7i
    public final boolean LIZJ(MotionEvent motionEvent, View view) {
        C0XRK c0xrk;
        Intrinsics.checkNotNullParameter(view, "view");
        Integer numValueOf = null;
        if (motionEvent != null) {
            numValueOf = Integer.valueOf(motionEvent.getAction());
        }
        if (numValueOf != null) {
            if (numValueOf.intValue() == 0) {
                C0XOO.LIZ = SystemClock.elapsedRealtime();
                if (((Boolean) SideBarPreFetchExp.LIZ.getValue()).booleanValue()) {
                    InterfaceC829820Wa9 homeSideBarAbility = EzHomePage.INSTANCE.getHomeSideBarAbility();
                    if ((homeSideBarAbility instanceof C0XRK) && (c0xrk = (C0XRK) homeSideBarAbility) != null) {
                        c0xrk.Y1();
                    }
                }
            } else {
                if (numValueOf.intValue() == 2) {
                    float x = motionEvent.getX();
                    float y = motionEvent.getY();
                    float f = this.i;
                    float f2 = -f;
                    if (x >= f2 && y >= f2 && x < (view.getRight() - view.getLeft()) + f && y < (view.getBottom() - view.getTop()) + f) {
                        return false;
                    }
                    C0XOO.LIZ();
                    return false;
                }
                if (numValueOf.intValue() == 3) {
                    C0XOO.LIZ();
                    return false;
                }
            }
        }
        return false;
    }

    @Override // X.InterfaceC852400XPf
    public final void showDotTips(String businessId, C853280XSp c853280XSp, C1021060cZJ c1021060cZJ, Function1<? super Integer, Unit> function1) {
        String strOH0;
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        InterfaceC853660XUb topCornerAbility = EzHomePage.getTopCornerAbility();
        if (topCornerAbility != null) {
            topCornerAbility.PQ(LJI(), "HomeSideBarEntranceNew-showDotTips", null);
        }
        InterfaceC853680XUd interfaceC853680XUdLJIILIIL = LJIILIIL();
        if (interfaceC853680XUdLJIILIIL == null || (strOH0 = interfaceC853680XUdLJIILIIL.oH0(null)) == null) {
            strOH0 = "";
        }
        LJIILJJIL("badge_dot_default", strOH0);
    }

    @Override // X.InterfaceC852400XPf
    public final boolean showPendantView(String businessId, View newPendantView, String pendantType, String realBusinessId) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        Intrinsics.checkNotNullParameter(newPendantView, "newPendantView");
        Intrinsics.checkNotNullParameter(pendantType, "pendantType");
        Intrinsics.checkNotNullParameter(realBusinessId, "realBusinessId");
        new Pair(businessId, pendantType);
        InterfaceC853660XUb topCornerAbility = EzHomePage.getTopCornerAbility();
        if (topCornerAbility != null) {
            topCornerAbility.WD0(newPendantView, LJI());
            topCornerAbility.a91(LJI());
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:75:? A[RETURN, SYNTHETIC] */
    @Override // X.InterfaceC852400XPf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void showBubble(java.lang.String r12, java.lang.String r13, final com.ss.android.ugc.aweme.sidebar.IHomePageBubbleListener r14, X.C853280XSp r15) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 373
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C853650XUa.showBubble(java.lang.String, java.lang.String, com.ss.android.ugc.aweme.sidebar.IHomePageBubbleListener, X.0XSp):void");
    }

    @Override // X.InterfaceC852400XPf
    public final void showCaption(String componentId, C0XUZ sideBarCaptionConfig, final C0XUX c0xux, C853280XSp c853280XSp) {
        C0XUZ c0xuz;
        String str;
        Map<String, ? extends Object> map;
        View bubbleAnchorView;
        C0XUT c0xut;
        List<String> list;
        String strCurrentShowTab;
        String str2;
        FragmentActivity activity;
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(sideBarCaptionConfig, "sideBarCaptionConfig");
        if (this.f == null && !this.h && (activity = this.a.LIZ().getActivity()) != null) {
            this.f = new SideBarCaptionManager(activity);
        }
        final SideBarCaptionManager sideBarCaptionManager = this.f;
        if (sideBarCaptionManager != null) {
            C0XUX c0xux2 = new C0XUX() { // from class: X.0XUY
                public View LIZ;

                @Override // X.C0XUX
                public final void onClickClose() {
                    String str3;
                    long j;
                    String str4;
                    SideBarCaptionManager sideBarCaptionManager2 = sideBarCaptionManager;
                    sideBarCaptionManager2.LJIILL = true;
                    InterfaceC2306861FBh interfaceC2306861FBh = HomepageGuideComponentMobHelper.LIZ;
                    String str5 = sideBarCaptionManager2.LJIIIIZZ;
                    String str6 = "";
                    if (str5 == null) {
                        str5 = "";
                    }
                    String id = HomePageLeftEntranceList.HOMEPAGE_LEFT_SIDEBAR.getId();
                    SideBarCaptionManager sideBarCaptionManager3 = sideBarCaptionManager;
                    C0XUZ c0xuz2 = sideBarCaptionManager3.LJIIJJI;
                    if (c0xuz2 == null || (str3 = c0xuz2.LIZ) == null) {
                        str3 = "";
                    }
                    String str7 = sideBarCaptionManager3.LJII;
                    if (str7 != null) {
                        str6 = str7;
                    }
                    C854660XXx c854660XXxLIZIZ = SideBarCaptionManager.LIZIZ();
                    if (c854660XXxLIZIZ != null) {
                        j = c854660XXxLIZIZ.LIZLLL;
                    } else {
                        j = -1;
                    }
                    C0XUZ c0xuz3 = sideBarCaptionManager.LJIIJJI;
                    if (c0xuz3 != null) {
                        str4 = c0xuz3.LJIIIZ;
                    } else {
                        str4 = null;
                    }
                    HomepageGuideComponentMobHelper.LJII(j, str5, id, str3, "close", str6, str4);
                }

                @Override // X.C0XUX
                public final void LIZ() {
                    View showingBadgeView;
                    String str3;
                    String str4;
                    String str5;
                    String str6;
                    sideBarCaptionManager.getClass();
                    C0XF5 homeSideBarEntranceAbility = EzHomePage.INSTANCE.getHomeSideBarEntranceAbility();
                    String str7 = null;
                    if (homeSideBarEntranceAbility != null) {
                        showingBadgeView = homeSideBarEntranceAbility.getShowingBadgeView();
                    } else {
                        showingBadgeView = null;
                    }
                    this.LIZ = showingBadgeView;
                    if (showingBadgeView != null) {
                        showingBadgeView.setAlpha(0.0f);
                    }
                    SideBarCaptionManager sideBarCaptionManager2 = sideBarCaptionManager;
                    sideBarCaptionManager2.LJIILJJIL = true;
                    sideBarCaptionManager2.LJIILL = false;
                    C1BQX c1bqx = C1BQX.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("showCaption success. cid:");
                    sb.append(sideBarCaptionManager.LJII);
                    sb.append(" biz:");
                    C0XUZ c0xuz2 = sideBarCaptionManager.LJIIJJI;
                    if (c0xuz2 != null) {
                        str3 = c0xuz2.LIZ;
                    } else {
                        str3 = null;
                    }
                    sb.append(str3);
                    sb.append(" subBiz:");
                    C0XUZ c0xuz3 = sideBarCaptionManager.LJIIJJI;
                    if (c0xuz3 != null) {
                        str4 = c0xuz3.LJIIIZ;
                    } else {
                        str4 = null;
                    }
                    sb.append(str4);
                    c1bqx.LIZLLL("SideBarCaptionManager", StringBuilderCache.release(sb));
                    SideBarCaptionManager sideBarCaptionManager3 = sideBarCaptionManager;
                    C0XUZ c0xuz4 = sideBarCaptionManager3.LJIIJJI;
                    String str8 = "";
                    if (c0xuz4 == null || (str5 = c0xuz4.LIZ) == null) {
                        str5 = "";
                    }
                    String str9 = sideBarCaptionManager3.LJII;
                    if (str9 == null) {
                        str9 = "";
                    }
                    SideBarMonitorHelper.LIZ(0, 0, str5, str9, "success");
                    C0XUX c0xux3 = c0xux;
                    if (c0xux3 != null) {
                        c0xux3.LIZ();
                    }
                    InterfaceC2306861FBh interfaceC2306861FBh = HomepageGuideComponentMobHelper.LIZ;
                    String id = HomePageLeftEntranceList.HOMEPAGE_LEFT_SIDEBAR.getId();
                    SideBarCaptionManager sideBarCaptionManager4 = sideBarCaptionManager;
                    C0XUZ c0xuz5 = sideBarCaptionManager4.LJIIJJI;
                    if (c0xuz5 == null || (str6 = c0xuz5.LIZ) == null) {
                        str6 = "";
                    }
                    String str10 = sideBarCaptionManager4.LJII;
                    if (str10 != null) {
                        str8 = str10;
                    }
                    String str11 = sideBarCaptionManager4.LJIIIIZZ;
                    Map<String, ? extends Object> map2 = sideBarCaptionManager4.LJIIL;
                    if (c0xuz5 != null) {
                        str7 = c0xuz5.LJIIIZ;
                    }
                    HomepageGuideComponentMobHelper.LIZLLL(id, str6, "deformation_bubble", str8, str11, str7, map2);
                }

                @Override // X.C0XUX
                public final void LIZJ(String str3) {
                    String str4;
                    String str5;
                    String str6;
                    long j;
                    C0XUX c0xux3 = c0xux;
                    if (c0xux3 != null) {
                        c0xux3.LIZJ(str3);
                    }
                    sideBarCaptionManager.LJIILL = true;
                    C1BQX c1bqx = C1BQX.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("caption click. cid:");
                    sb.append(sideBarCaptionManager.LJII);
                    sb.append(" biz:");
                    C0XUZ c0xuz2 = sideBarCaptionManager.LJIIJJI;
                    String str7 = null;
                    if (c0xuz2 != null) {
                        str4 = c0xuz2.LIZ;
                    } else {
                        str4 = null;
                    }
                    sb.append(str4);
                    sb.append(" subBiz:");
                    C0XUZ c0xuz3 = sideBarCaptionManager.LJIIJJI;
                    if (c0xuz3 != null) {
                        str5 = c0xuz3.LJIIIZ;
                    } else {
                        str5 = null;
                    }
                    sb.append(str5);
                    sb.append(" clickToken:");
                    sb.append(str3);
                    c1bqx.LIZLLL("SideBarCaptionManager", StringBuilderCache.release(sb));
                    InterfaceC2306861FBh interfaceC2306861FBh = HomepageGuideComponentMobHelper.LIZ;
                    String str8 = sideBarCaptionManager.LJIIIIZZ;
                    String str9 = "";
                    if (str8 == null) {
                        str8 = "";
                    }
                    String id = HomePageLeftEntranceList.HOMEPAGE_LEFT_SIDEBAR.getId();
                    SideBarCaptionManager sideBarCaptionManager2 = sideBarCaptionManager;
                    C0XUZ c0xuz4 = sideBarCaptionManager2.LJIIJJI;
                    if (c0xuz4 == null || (str6 = c0xuz4.LIZ) == null) {
                        str6 = "";
                    }
                    String str10 = sideBarCaptionManager2.LJII;
                    if (str10 != null) {
                        str9 = str10;
                    }
                    C854660XXx c854660XXxLIZIZ = SideBarCaptionManager.LIZIZ();
                    if (c854660XXxLIZIZ != null) {
                        j = c854660XXxLIZIZ.LIZLLL;
                    } else {
                        j = -1;
                    }
                    C0XUZ c0xuz5 = sideBarCaptionManager.LJIIJJI;
                    if (c0xuz5 != null) {
                        str7 = c0xuz5.LJIIIZ;
                    }
                    HomepageGuideComponentMobHelper.LJII(j, str8, id, str6, "valid_click", str9, str7);
                    if (((Number) HomeSideBarCaptionConsumeTypeExp.LIZ.getValue()).intValue() == 1) {
                        sideBarCaptionManager.LIZ(1);
                    }
                }

                @Override // X.C0XUX
                public final void LIZIZ(CaptionDismissReason reason, String str3) {
                    View bubbleAnchorView2;
                    boolean z;
                    SideBarCaptionManager sideBarCaptionManager2;
                    C0XUZ c0xuz2;
                    String strRelease;
                    Intrinsics.checkNotNullParameter(reason, "reason");
                    sideBarCaptionManager.LJIILJJIL = false;
                    C0XF5 homeSideBarEntranceAbility = EzHomePage.INSTANCE.getHomeSideBarEntranceAbility();
                    if (homeSideBarEntranceAbility != null) {
                        bubbleAnchorView2 = homeSideBarEntranceAbility.getBubbleAnchorView();
                    } else {
                        bubbleAnchorView2 = null;
                    }
                    View view = this.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("recoverView call sideBarView is null: ");
                    if (bubbleAnchorView2 == null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    sb.append(z);
                    StringBuilderCache.release(sb);
                    if (bubbleAnchorView2 != null) {
                        bubbleAnchorView2.setAlpha(1.0f);
                        bubbleAnchorView2.setScaleX(1.0f);
                        bubbleAnchorView2.setScaleY(1.0f);
                        bubbleAnchorView2.setTranslationX(0.0f);
                    }
                    if (view != null) {
                        view.setAlpha(1.0f);
                    }
                    InterfaceC1021830caY interfaceC1021830caY = C1021840caZ.LIZ;
                    View viewLIZIZ = C1021840caZ.LIZIZ();
                    if (viewLIZIZ != null) {
                        viewLIZIZ.setAlpha(1.0f);
                    }
                    this.LIZ = null;
                    C0XUX c0xux3 = c0xux;
                    if (c0xux3 != null) {
                        c0xux3.LIZIZ(reason, str3);
                    }
                    if (reason == CaptionDismissReason.CLICK_CAPTION && (c0xuz2 = (sideBarCaptionManager2 = sideBarCaptionManager).LJIIJJI) != null) {
                        if (SideBarCaptionManager.LJIILLIIL) {
                            strRelease = "sidebar_deformation";
                        } else {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(c0xuz2.LIZ);
                            sb2.append("_deformation");
                            strRelease = StringBuilderCache.release(sb2);
                        }
                        FragmentActivity fragmentActivity = sideBarCaptionManager2.LIZ;
                        String str4 = c0xuz2.LJI;
                        boolean z2 = c0xuz2.LJFF;
                        boolean z3 = c0xuz2.LJII;
                        String str5 = c0xuz2.LJIIIIZZ;
                        String str6 = c0xuz2.LIZ;
                        String str7 = sideBarCaptionManager2.LJII;
                        if (str7 == null) {
                            str7 = "";
                        }
                        SideBarCaptionManager.Companion.LIZIZ(fragmentActivity, str4, z2, z3, str5, strRelease, str6, str7);
                    }
                    SideBarCaptionManager sideBarCaptionManager3 = sideBarCaptionManager;
                    sideBarCaptionManager3.LJIILIIL = false;
                    sideBarCaptionManager3.LJII = null;
                    sideBarCaptionManager3.LJIIJJI = null;
                    sideBarCaptionManager3.LJIIIIZZ = null;
                    SideBarCaptionManager.LJIILLIIL = false;
                }

                @Override // X.C0XUX
                public final void LIZLLL(CaptionShowFailedReason reason, String str3) {
                    String str4;
                    String str5;
                    String str6;
                    Intrinsics.checkNotNullParameter(reason, "reason");
                    sideBarCaptionManager.LJIILJJIL = false;
                    C1BQX c1bqx = C1BQX.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("showCaption failed. cid:");
                    sb.append(sideBarCaptionManager.LJII);
                    sb.append(" biz:");
                    C0XUZ c0xuz2 = sideBarCaptionManager.LJIIJJI;
                    if (c0xuz2 != null) {
                        str4 = c0xuz2.LIZ;
                    } else {
                        str4 = null;
                    }
                    sb.append(str4);
                    sb.append(" subBiz:");
                    C0XUZ c0xuz3 = sideBarCaptionManager.LJIIJJI;
                    if (c0xuz3 != null) {
                        str5 = c0xuz3.LJIIIZ;
                    } else {
                        str5 = null;
                    }
                    sb.append(str5);
                    sb.append(", reason:");
                    sb.append(reason.getCode());
                    sb.append(", strategyType:");
                    sb.append(str3);
                    c1bqx.LJIIIIZZ("SideBarCaptionManager", StringBuilderCache.release(sb));
                    View view = this.LIZ;
                    if (view != null) {
                        view.setAlpha(1.0f);
                    }
                    SideBarCaptionManager sideBarCaptionManager2 = sideBarCaptionManager;
                    C0XUZ c0xuz4 = sideBarCaptionManager2.LJIIJJI;
                    String str7 = "";
                    if (c0xuz4 == null || (str6 = c0xuz4.LIZ) == null) {
                        str6 = "";
                    }
                    String str8 = sideBarCaptionManager2.LJII;
                    if (str8 != null) {
                        str7 = str8;
                    }
                    int code = reason.getCode();
                    String strName = reason.name();
                    Locale ROOT = Locale.ROOT;
                    Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
                    String lowerCase = strName.toLowerCase(ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    SideBarMonitorHelper.LIZ(1, code, str6, str7, lowerCase);
                    C0XUX c0xux3 = c0xux;
                    if (c0xux3 != null) {
                        c0xux3.LIZLLL(reason, str3);
                    }
                    SideBarCaptionManager sideBarCaptionManager3 = sideBarCaptionManager;
                    sideBarCaptionManager3.LJIILIIL = false;
                    sideBarCaptionManager3.LJII = null;
                    sideBarCaptionManager3.LJIIJJI = null;
                    sideBarCaptionManager3.LJIIIIZZ = null;
                    SideBarCaptionManager.LJIILLIIL = false;
                }
            };
            String str3 = "";
            if (sideBarCaptionManager.LJIILIIL) {
                C0XUZ c0xuz2 = sideBarCaptionManager.LJIIJJI;
                if (c0xuz2 == null || (str2 = c0xuz2.LIZ) == null) {
                    str2 = "";
                }
                String str4 = sideBarCaptionManager.LJII;
                if (str4 != null) {
                    str3 = str4;
                }
                CaptionShowFailedReason captionShowFailedReason = CaptionShowFailedReason.OTHER_POP_VIEW_SHOWING;
                int code = captionShowFailedReason.getCode();
                Locale ROOT = Locale.ROOT;
                Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
                String lowerCase = "OTHER_POP_VIEW_SHOWING".toLowerCase(ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                SideBarMonitorHelper.LIZ(1, code, str2, str3, lowerCase);
                if (c0xux != null) {
                    c0xux.LIZLLL(captionShowFailedReason, null);
                    return;
                }
                return;
            }
            sideBarCaptionManager.LJIILIIL = true;
            sideBarCaptionManager.LJII = componentId;
            sideBarCaptionManager.LJIIJJI = sideBarCaptionConfig;
            String str5 = sideBarCaptionConfig.LIZ;
            sideBarCaptionManager.LJIIIZ = str5;
            sideBarCaptionManager.LJIIJ = sideBarCaptionConfig.LJIIIZ;
            if (str5 != null && str5.length() != 0 && (c0xuz = sideBarCaptionManager.LJIIJJI) != null && (str = c0xuz.LIZIZ) != null && str.length() != 0) {
                ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
                if (topTabAbility != null && (strCurrentShowTab = topTabAbility.currentShowTab(true)) != null) {
                    str3 = strCurrentShowTab;
                }
                C0XUZ c0xuz3 = sideBarCaptionManager.LJIIJJI;
                if (c0xuz3 != null && (list = c0xuz3.LIZJ) != null && !list.isEmpty() && !list.contains(str3)) {
                    c0xux2.LIZLLL(CaptionShowFailedReason.NOT_IN_TAB, null);
                } else {
                    sideBarCaptionManager.LJIIIIZZ = str3;
                    if (c853280XSp != null) {
                        map = c853280XSp.LIZ;
                    } else {
                        map = null;
                    }
                    sideBarCaptionManager.LJIIL = map;
                    C0XF5 homeSideBarEntranceAbility = EzHomePage.INSTANCE.getHomeSideBarEntranceAbility();
                    if (homeSideBarEntranceAbility != null && (bubbleAnchorView = homeSideBarEntranceAbility.getBubbleAnchorView()) != null) {
                        Lazy lazy = SideBarCaptionDurationExp.LIZ;
                        long jLongValue = 3;
                        if (((Number) lazy.getValue()).longValue() >= 3) {
                            jLongValue = ((Number) lazy.getValue()).longValue();
                        }
                        long j = jLongValue * 1000;
                        ITopTabAbility topTabAbility2 = EzHomePage.getTopTabAbility();
                        if (topTabAbility2 != null && !topTabAbility2.isCurrentDarkMode(false)) {
                            c0xut = new C0XUT(bubbleAnchorView, j, ((Number) sideBarCaptionManager.LJ.getValue()).intValue(), ((Number) sideBarCaptionManager.LJFF.getValue()).intValue(), ((Number) sideBarCaptionManager.LJI.getValue()).intValue(), R.drawable.__res_0x7f0824a5, Integer.valueOf(R.drawable.__res_0x7f0824a4), sideBarCaptionConfig.LIZLLL, sideBarCaptionConfig.LIZIZ, sideBarCaptionManager.LJIIIIZZ);
                        } else {
                            c0xut = new C0XUT(bubbleAnchorView, j, ((Number) sideBarCaptionManager.LIZIZ.getValue()).intValue(), ((Number) sideBarCaptionManager.LIZJ.getValue()).intValue(), ((Number) sideBarCaptionManager.LIZLLL.getValue()).intValue(), R.drawable.__res_0x7f0824a4, Integer.valueOf(R.drawable.__res_0x7f0824a5), sideBarCaptionConfig.LJ, sideBarCaptionConfig.LIZIZ, sideBarCaptionManager.LJIIIIZZ);
                        }
                        InterfaceC853700XUf mPFHomeCaptionAbility = EzHomePage.getMPFHomeCaptionAbility();
                        if (mPFHomeCaptionAbility == null) {
                            return;
                        }
                        mPFHomeCaptionAbility.de1(componentId, c0xut, c0xux2);
                        return;
                    }
                    c0xux2.LIZLLL(CaptionShowFailedReason.UNKNOWN, null);
                    return;
                }
            } else {
                c0xux2.LIZLLL(CaptionShowFailedReason.PARAMS_ERROR, null);
            }
            sideBarCaptionManager.LJIILIIL = false;
            sideBarCaptionManager.LJII = null;
            sideBarCaptionManager.LJIIJJI = null;
            sideBarCaptionManager.LJIIIIZZ = null;
            SideBarCaptionManager.LJIILLIIL = false;
        }
    }

    @Override // X.InterfaceC852400XPf
    public final void updateNumberDotTips(String businessId, int i, Function1<? super Boolean, Unit> function1, C853280XSp c853280XSp, Integer num, C1021060cZJ c1021060cZJ, Function1<? super Integer, Unit> function12) {
        InterfaceC853660XUb topCornerAbility;
        String strKY0;
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        if (i > 0) {
            InterfaceC853660XUb topCornerAbility2 = EzHomePage.getTopCornerAbility();
            if (topCornerAbility2 != null) {
                topCornerAbility2.fx(i, LJI(), "HomeSideBarEntranceNew-updateNumberDotTips", null);
            }
            InterfaceC853680XUd interfaceC853680XUdLJIILIIL = LJIILIIL();
            if (interfaceC853680XUdLJIILIIL == null || (strKY0 = interfaceC853680XUdLJIILIIL.KY0(null)) == null) {
                strKY0 = "";
            }
            LJIILJJIL("badge_number", strKY0);
            return;
        }
        if (getShowingBadgeType() != 2 || (topCornerAbility = EzHomePage.getTopCornerAbility()) == null) {
            return;
        }
        topCornerAbility.p91(LJI(), "HomeSideBarEntranceNew-updateNumberDotTips");
    }
}
