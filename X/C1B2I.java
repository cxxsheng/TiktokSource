package X;

import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.nita.Nita;
import com.bytedance.nita.api.AbsGlobalNitaView;
import com.bytedance.nita.api.NitaSchdulerType;
import com.bytedance.nita.view.NitaViewFactory;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.IEnterTabPredict;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.homepage.api.constant.MainPageMobEvent;
import com.ss.android.ugc.aweme.homepage.experiment.HpTabFragmentDuplicateAddCheck;
import com.ss.android.ugc.aweme.homepage.land.router.HomePageRouteServiceImpl;
import com.ss.android.ugc.aweme.playlet.center.mob.PlayletCenterLogger;
import com.ss.android.ugc.aweme.playlet.exp.PlayletTabDefaultStyleExp;
import com.ss.android.ugc.aweme.playlet.exp.PlayletTabSingleFirstFrameOptExperiment;
import com.ss.android.ugc.aweme.playlet.mob.PlayletCenterSourceHolder;
import com.ss.android.ugc.aweme.playlet.model.PlayletTabLandingParam;
import com.ss.android.ugc.aweme.playlet.service.IPlayletCinemaService;
import com.ss.android.ugc.aweme.playlet.service.IPlayletTabService;
import com.ss.android.ugc.aweme.playlet.service.PlayletTabService;
import com.ss.android.ugc.aweme.playlet.tab.PlayletTabLogger;
import com.ss.android.ugc.aweme.utils.DateUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1B2I, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1B2I extends C1BQV implements IEnterTabPredict {
    public String c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public boolean h;
    public int i;
    public boolean j;

    @Override // com.ss.android.ugc.aweme.api.tab.IEnterTabPredict
    public final void LJJII(IEnterTabPredict.SCENE predictScene) {
        Intrinsics.checkNotNullParameter(predictScene, "predictScene");
    }

    @Override // com.ss.android.ugc.aweme.api.tab.IEnterTabPredict
    public final IEnterTabPredict.SCENE[] LJJIIJ() {
        return new IEnterTabPredict.SCENE[]{IEnterTabPredict.SCENE.SCENE_BEFORE_FORMER_PAGE_STOP, IEnterTabPredict.SCENE.SCENE_ON_PAGE_SCROLL_START};
    }

    @Override // X.C1BQV, X.C1BN7
    public final void LJIIZILJ() {
        IPlayletTabService iPlayletTabServiceLJJIJIIJI = PlayletTabService.LJJIJIIJI();
        new LinkedHashMap();
        iPlayletTabServiceLJJIJIIJI.LJIIZILJ();
        if (!this.j && ((C2202021B0b) PlayletTabSingleFirstFrameOptExperiment.LIZIZ.getValue()).LJ()) {
            this.j = true;
            Nita nita = Nita.INSTANCE;
            if (nita.hasNitaView("PlayletTabNitaView")) {
                Nita.LJIIZILJ("PlayletTabNitaView");
            }
            nita.addNitaView(new AbsGlobalNitaView() { // from class: X.1BEH
                @Override // com.bytedance.nita.api.INitaView
                public final int theme() {
                    return R.style.__res_0x7f1200b0;
                }

                @Override // com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
                public final String viewTag() {
                    return "PlayletTabNitaView";
                }

                @Override // com.bytedance.nita.api.INitaView
                public final NitaSchdulerType schdulerType() {
                    return NitaSchdulerType.AT_ONCE;
                }

                @Override // com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
                public final NitaViewFactory viewFactory() {
                    return C934170aJA.LIZ;
                }

                @Override // com.bytedance.nita.api.INitaView
                public final int[] layoutResIds() {
                    return new int[]{R.layout.__res_0x7f0d2846, R.layout.__res_0x7f0d0877};
                }
            });
            nita.preCreateView("PlayletTabNitaView", 1, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LJJLI() {
        String from;
        String extraParams;
        boolean z;
        String str;
        PlayletTabLandingParam playletTabLandingParamLJJI = PlayletTabService.LJJIJIIJI().LJJI();
        String str2 = "";
        if (playletTabLandingParamLJJI == null || (from = playletTabLandingParamLJJI.getFrom()) == null) {
            from = "";
        }
        C1697090u9g.LIZ("homepage_playlet_stream", "first_page_openway", from);
        if (playletTabLandingParamLJJI == null || (extraParams = playletTabLandingParamLJJI.getExtraParams()) == null) {
            extraParams = "";
        }
        if (extraParams.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            try {
                String strOptString = new JSONObject(extraParams).optString("install_name");
                Result.m1866constructorimpl(strOptString);
                str = strOptString;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pla2.tab.PlayletSingleFeedTab", "updateMobPageParams", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                str = objCreateFailure;
            }
            if (!Result.m1872isFailureimpl(str)) {
                str2 = str;
            }
            str2 = str2;
        }
        C1697090u9g.LIZ("homepage_playlet_stream", "install_name", str2);
    }

    @Override // X.C1BQV, X.C1BN7
    public final Fragment fragment() {
        if (HpTabFragmentDuplicateAddCheck.LIZ()) {
            ALog.e("PlayletSingleFeedTab", "getfragment(), ", new RuntimeException());
            C1BTG.LIZIZ.LIZIZ("PlayletSingleFeedTab", "getfragment(), ", new RuntimeException());
        }
        String str = "";
        int tabPosition = -1;
        if (PlayletTabDefaultStyleExp.LIZ()) {
            IPlayletTabService iPlayletTabServiceLJJIJIIJI = PlayletTabService.LJJIJIIJI();
            ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
            if (topTabAbility != null) {
                String str2 = this.a.LJ;
                if (str2 != null) {
                    str = str2;
                }
                tabPosition = topTabAbility.getTabPosition(str);
            }
            return iPlayletTabServiceLJJIJIIJI.LIZIZ(tabPosition);
        }
        IPlayletTabService iPlayletTabServiceLJJIJIIJI2 = PlayletTabService.LJJIJIIJI();
        ITopTabAbility topTabAbility2 = EzHomePage.getTopTabAbility();
        if (topTabAbility2 != null) {
            String str3 = this.a.LJ;
            if (str3 != null) {
                str = str3;
            }
            tabPosition = topTabAbility2.getTabPosition(str);
        }
        return iPlayletTabServiceLJJIJIIJI2.LJJ(tabPosition);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1B2I(C1BNM tabContext) {
        super(tabContext);
        Intrinsics.checkNotNullParameter(tabContext, "tabContext");
        this.h = true;
    }

    @Override // X.C1BQV, X.C1BN7
    public final void LJIJ(Bundle bundle) {
        if (this.f) {
            this.e = true;
        }
        PlayletCenterSourceHolder.INSTANCE.getClass();
        PlayletCenterSourceHolder.LIZJ();
    }

    @Override // X.C1BQV, X.C1BN7
    public final void LJJIIJZLJL(C2207191BJy c2207191BJy) {
        super.LJJIIJZLJL(c2207191BJy);
        IPlayletTabService iPlayletTabServiceLJJIJIIJI = PlayletTabService.LJJIJIIJI();
        new LinkedHashMap();
        iPlayletTabServiceLJJIJIIJI.LJJIIJ();
    }

    @Override // X.C1BQV, X.C1BN7
    public final void LIZ(Bundle bundle) {
        int tabCount;
        if (!this.d) {
            this.d = true;
            C1297240jkl.LIZ("homepage_playlet_stream");
            if (!PlayletTabDefaultStyleExp.LIZ()) {
                C1297240jkl.LIZ("homepage_playlet_cinema");
            }
            C1BN0 mPFTabChangeAbility = EzHomePage.getMPFTabChangeAbility(null);
            if (mPFTabChangeAbility != null) {
                mPFTabChangeAbility.yV(new InterfaceC1234520i7b() { // from class: X.1B2P
                    @Override // X.InterfaceC1234520i7b
                    public final void LJLLLLLL(String tabId, C14ED otherTabChangeInfo) {
                        int tabPosition;
                        boolean z;
                        int tabCount2;
                        int tabPosition2;
                        Intrinsics.checkNotNullParameter(tabId, "tabId");
                        Intrinsics.checkNotNullParameter(otherTabChangeInfo, "otherTabChangeInfo");
                        C1B2I c1b2i = this.a;
                        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
                        boolean z2 = false;
                        if (bottomTabAbility != null) {
                            tabPosition = bottomTabAbility.getTabPosition("homepage_home");
                        } else {
                            tabPosition = 0;
                        }
                        if (tabPosition == otherTabChangeInfo.LIZ) {
                            z = true;
                        } else {
                            z = false;
                        }
                        c1b2i.h = z;
                        C1B2I c1b2i2 = this.a;
                        if (c1b2i2.g && !c1b2i2.h) {
                            PlayletTabService.LJJIJIIJI().LJJIIJZLJL();
                            PlayletCenterSourceHolder.INSTANCE.getClass();
                            PlayletCenterSourceHolder.LIZJ();
                        }
                        C1B2I c1b2i3 = this.a;
                        if (c1b2i3.g && c1b2i3.h) {
                            PlayletCenterSourceHolder playletCenterSourceHolder = PlayletCenterSourceHolder.INSTANCE;
                            ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
                            if (topTabAbility != null) {
                                tabCount2 = topTabAbility.getTabCount();
                            } else {
                                tabCount2 = 0;
                            }
                            ITopTabAbility topTabAbility2 = EzHomePage.getTopTabAbility();
                            if (topTabAbility2 != null) {
                                String str = this.a.a.LJ;
                                if (str == null) {
                                    str = "";
                                }
                                tabPosition2 = topTabAbility2.getTabPosition(str);
                            } else {
                                tabPosition2 = 0;
                            }
                            playletCenterSourceHolder.getClass();
                            PlayletCenterSourceHolder.LIZ(tabCount2 - tabPosition2, "homepage_playlet_stream");
                            this.a.getClass();
                            C1B2I.LJJLI();
                        }
                        IPlayletTabService iPlayletTabServiceLJJIJIIJI = PlayletTabService.LJJIJIIJI();
                        C1B2I c1b2i4 = this.a;
                        if (c1b2i4.g && c1b2i4.h) {
                            z2 = true;
                        }
                        iPlayletTabServiceLJJIJIIJI.LJIIL(z2);
                    }
                }, "root");
            }
            C1BN0 mPFTabChangeAbility2 = EzHomePage.getMPFTabChangeAbility(null);
            if (mPFTabChangeAbility2 != null) {
                mPFTabChangeAbility2.yV(new InterfaceC1234520i7b() { // from class: X.1B2K
                    @Override // X.InterfaceC1234520i7b
                    public final void LJLLLLLL(String tabId, C14ED otherTabChangeInfo) {
                        int tabCount2;
                        int tabPosition;
                        int tabPosition2;
                        int iCurrentTabPosition;
                        boolean z;
                        Intrinsics.checkNotNullParameter(tabId, "tabId");
                        Intrinsics.checkNotNullParameter(otherTabChangeInfo, "otherTabChangeInfo");
                        C1B2I c1b2i = this.a;
                        InterfaceC2386531INs interfaceC2386531INs = C2386521INr.LIZ;
                        c1b2i.c = C2386521INr.LJIIL(tabId, otherTabChangeInfo.LIZLLL, otherTabChangeInfo.LJ);
                        if (!"slide".equals(this.a.c) && !"click".equals(this.a.c)) {
                            this.a.c = null;
                        }
                        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
                        boolean z2 = false;
                        if (topTabAbility != null) {
                            tabCount2 = topTabAbility.getTabCount();
                        } else {
                            tabCount2 = 0;
                        }
                        ITopTabAbility topTabAbility2 = EzHomePage.getTopTabAbility();
                        String str = "";
                        if (topTabAbility2 != null) {
                            String str2 = this.a.a.LJ;
                            if (str2 == null) {
                                str2 = "";
                            }
                            tabPosition = topTabAbility2.getTabPosition(str2);
                        } else {
                            tabPosition = 0;
                        }
                        int i = tabCount2 - tabPosition;
                        ITopTabAbility topTabAbility3 = EzHomePage.getTopTabAbility();
                        if (topTabAbility3 != null) {
                            String str3 = this.a.a.LJ;
                            if (str3 == null) {
                                str3 = "";
                            }
                            tabPosition2 = topTabAbility3.getTabPosition(str3);
                        } else {
                            tabPosition2 = 0;
                        }
                        ITopTabAbility topTabAbility4 = EzHomePage.getTopTabAbility();
                        if (topTabAbility4 != null) {
                            iCurrentTabPosition = topTabAbility4.currentTabPosition();
                        } else {
                            iCurrentTabPosition = 0;
                        }
                        if (tabPosition2 == iCurrentTabPosition) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (Intrinsics.areEqual(this.a.a.LJ, "homepage_playlet_stream") && !Intrinsics.areEqual(tabId, "homepage_playlet_stream")) {
                            PlayletTabService.LJJIJIIJI().LJJIIJZLJL();
                        }
                        C1B2I c1b2i2 = this.a;
                        if (i == c1b2i2.i && z == c1b2i2.g) {
                            return;
                        }
                        c1b2i2.i = i;
                        c1b2i2.g = z;
                        PlayletCenterSourceHolder.INSTANCE.getClass();
                        PlayletCenterSourceHolder.LIZLLL(i);
                        if (!PlayletTabDefaultStyleExp.LIZ()) {
                            IPlayletCinemaService.LIZ.getClass();
                            IPlayletCinemaService iPlayletCinemaServiceLIZ = C1700620uFN.LIZ();
                            HashMap map = new HashMap();
                            C1B2I c1b2i3 = this.a;
                            map.put("rank_num", String.valueOf(c1b2i3.i));
                            String str4 = c1b2i3.c;
                            if (str4 != null) {
                                str = str4;
                            }
                            map.put("enter_way", str);
                            String strLJIILLIIL = C1700620uFN.LIZ().LJIILLIIL();
                            if (strLJIILLIIL.length() > 0) {
                                map.put("first_page_openway", strLJIILLIIL);
                            }
                            iPlayletCinemaServiceLIZ.LIZ(map);
                        }
                        IPlayletTabService iPlayletTabServiceLJJIJIIJI = PlayletTabService.LJJIJIIJI();
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        C1B2I c1b2i4 = this.a;
                        String str5 = c1b2i4.c;
                        if (str5 != null) {
                            linkedHashMap.put("enter_way", str5);
                        }
                        linkedHashMap.put("rank_num", String.valueOf(c1b2i4.i));
                        iPlayletTabServiceLJJIJIIJI.LIZ(linkedHashMap);
                        IPlayletTabService iPlayletTabServiceLJJIJIIJI2 = PlayletTabService.LJJIJIIJI();
                        C1B2I c1b2i5 = this.a;
                        if (c1b2i5.g && c1b2i5.h) {
                            z2 = true;
                        }
                        iPlayletTabServiceLJJIJIIJI2.LJIIL(z2);
                        PlayletTabService.LJJIJIIJI().LJIILJJIL(this.a.i);
                    }
                }, "homepage_home");
            }
            IPlayletTabService iPlayletTabServiceLJJIJIIJI = PlayletTabService.LJJIJIIJI();
            Pair[] pairArr = new Pair[7];
            int tabPosition = 0;
            pairArr[0] = TuplesKt.to("enter_from", "homepage_playlet_stream");
            ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
            if (topTabAbility != null) {
                tabCount = topTabAbility.getTabCount();
            } else {
                tabCount = 0;
            }
            ITopTabAbility topTabAbility2 = EzHomePage.getTopTabAbility();
            if (topTabAbility2 != null) {
                String str = this.a.LJ;
                if (str == null) {
                    str = "";
                }
                tabPosition = topTabAbility2.getTabPosition(str);
            }
            pairArr[1] = TuplesKt.to("rank_num", String.valueOf(tabCount - tabPosition));
            pairArr[2] = TuplesKt.to("tab_name", "短剧");
            pairArr[3] = TuplesKt.to("first_page", "homepage_playlet_stream");
            pairArr[4] = TuplesKt.to("tab_type", "homepage_playlet_stream");
            pairArr[5] = TuplesKt.to("enter_method", "homepage_playlet_stream");
            pairArr[6] = TuplesKt.to("sub_enter_method", "feed");
            iPlayletTabServiceLJJIJIIJI.LJFF(MapsKt__MapsKt.mutableMapOf(pairArr));
            if (PlayletTabService.LJJIJIIJI().LIZLLL()) {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "PlayletSingleFeedTab_onTabCreated");
                transmitHandler.postDelayed(new Runnable() { // from class: X.1B2Q
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        int tabPosition2;
                        IPlayletTabService iPlayletTabServiceLJJIJIIJI2 = PlayletTabService.LJJIJIIJI();
                        ITopTabAbility topTabAbility3 = EzHomePage.getTopTabAbility();
                        if (topTabAbility3 != null) {
                            String str2 = this.a.a.LJ;
                            if (str2 == null) {
                                str2 = "";
                            }
                            tabPosition2 = topTabAbility3.getTabPosition(str2);
                        } else {
                            tabPosition2 = -1;
                        }
                        iPlayletTabServiceLJJIJIIJI2.LJIJI(tabPosition2);
                    }
                }, PlayletTabService.LJJIJIIJI().LIZJ() * 1000);
            }
        }
    }

    @Override // X.C1BQV, X.C1BN7
    public final void LJIILL(Bundle bundle) {
        String string;
        int tabCount;
        int tabPosition;
        boolean zAreEqual;
        String from;
        Intent intent;
        Bundle extras;
        this.f = true;
        FragmentActivity fragmentActivityLJJIJLIJ = LJJIJLIJ();
        String str = "";
        if (fragmentActivityLJJIJLIJ == null || (intent = fragmentActivityLJJIJLIJ.getIntent()) == null || (extras = intent.getExtras()) == null || (string = extras.getString("from")) == null) {
            string = "";
        }
        PlayletTabService.LJJIJIIJI().LIZ(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("first_page_openway", string), TuplesKt.to("enter_entrance", string)));
        PlayletCenterSourceHolder playletCenterSourceHolder = PlayletCenterSourceHolder.INSTANCE;
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility != null) {
            tabCount = topTabAbility.getTabCount();
        } else {
            tabCount = 0;
        }
        ITopTabAbility topTabAbility2 = EzHomePage.getTopTabAbility();
        if (topTabAbility2 != null) {
            String str2 = this.a.LJ;
            if (str2 == null) {
                str2 = "";
            }
            tabPosition = topTabAbility2.getTabPosition(str2);
        } else {
            tabPosition = 0;
        }
        playletCenterSourceHolder.getClass();
        PlayletCenterSourceHolder.LIZ(tabCount - tabPosition, "homepage_playlet_stream");
        playletCenterSourceHolder.updateSubEnterMethod("feed");
        IPlayletTabService iPlayletTabServiceLJJIJIIJI = PlayletTabService.LJJIJIIJI();
        PlayletTabLandingParam playletTabLandingParamLJJI = PlayletTabService.LJJIJIIJI().LJJI();
        if (playletTabLandingParamLJJI != null) {
            zAreEqual = Intrinsics.areEqual(playletTabLandingParamLJJI.getFromTriggerLanding(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        if (zAreEqual) {
            from = "trigger_landing";
        } else if (playletTabLandingParamLJJI == null || (from = playletTabLandingParamLJJI.getFrom()) == null || from.length() <= 0) {
            from = this.c;
        }
        iPlayletTabServiceLJJIJIIJI.LJIIJ(from);
        if (this.e) {
            PlayletCenterLogger.LIZIZ("homepage_playlet_tab", "");
        }
        C1009550cGk.LIZJ();
        C1009550cGk.LIZLLL(LJJIJLIJ());
        Map<String, String> map = PlayletTabLogger.LIZ;
        long jLIZ = C1114080ezL.LIZ();
        Lazy lazy = PlayletTabLogger.LJIIIIZZ;
        long j = ((Keva) lazy.getValue()).getLong("update_time", -1L);
        PlayletTabLogger.LJIIIZ = ((Keva) lazy.getValue()).getString("first_page_openway_ofday", null);
        if (j == -1 || (jLIZ > j && !DateUtils.LJI(j, jLIZ))) {
            ((Keva) lazy.getValue()).storeString("first_page_openway_ofday", string);
            ((Keva) lazy.getValue()).storeLong("update_time", jLIZ);
            PlayletTabLogger.LJIIIZ = string;
        }
        String str3 = PlayletTabLogger.LJIIIZ;
        if (str3 != null) {
            str = str3;
        }
        C1697090u9g.LIZ("homepage_playlet_stream", "first_page_openway_ofday", str);
        LJJLI();
    }

    @Override // X.C1BQV, X.C1BN7
    public final void LLLILZLLLI(String refreshType, Map params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(refreshType, "refreshType");
        C1BKX.LIZLLL(params, refreshType);
    }

    @Override // X.C1BQV, X.C1BN7
    public final Map<String, String> LJLL(MainPageMobEvent event, C1BKW publicMobParams) {
        Set<String> setKeySet;
        String string;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(publicMobParams, "publicMobParams");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        TuplesKt.to("tab_name", tabId());
        if (Intrinsics.areEqual(this.a.LJ, "homepage_playlet_stream")) {
            Bundle routeParams = HomePageRouteServiceImpl.LJIIIIZZ().getRouteParams();
            if (routeParams != null && (setKeySet = routeParams.keySet()) != null) {
                for (String str : setKeySet) {
                    Object obj = routeParams.get(str);
                    if (obj == null || (string = obj.toString()) == null) {
                        string = "";
                    }
                    linkedHashMap.put(str, string);
                }
            }
            linkedHashMap.putAll(PlayletTabService.LJJIJIIJI().getCommonLogParams());
        }
        return linkedHashMap;
    }
}
