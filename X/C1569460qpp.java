package X;

import Y.AObjectS13S0000000_3;
import Y.AObjectS322S0100000_31;
import Y.AObserverS261S0100000_31;
import Y.ARunnableS163S0200000_31;
import android.app.Activity;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.android.rifle.initializer.depend.business.IDisableSwipeHandler;
import com.bytedance.ies.uikit.base.AbsFragment;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.ad.container.AdContainerService;
import com.ss.android.ugc.aweme.ad.container.api.AdContainerServiceProvider;
import com.ss.android.ugc.aweme.ad.container.profile.delegate.AdProfilePageDelegate;
import com.ss.android.ugc.aweme.ad.feed.lynx.FeedLynxAdLightFeedbackServiceImpl;
import com.ss.android.ugc.aweme.ad.feed.lynx.IFeedLynxAdLightFeedbackService;
import com.ss.android.ugc.aweme.ad.preload.AdLandPagePreloadServiceImpl;
import com.ss.android.ugc.aweme.ad.preload.IAdLandPagePreloadService;
import com.ss.android.ugc.aweme.ad.preload.PreloadAdWebHelper;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.model.NativeSiteConfig;
import com.ss.android.ugc.aweme.commercialize.model.feed.model.AdLynxContainerModel;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdUtilsKt;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.experiment.AdLandPagePreRenderAB;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.landpage.AwemeRawAdUserExtensions;
import com.ss.android.ugc.aweme.feed.model.playable.PlayableLandPageConfig;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.landpage.AdLandPageServiceImpl;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.playable.PlayableServiceImpl;
import com.ss.android.ugc.aweme.profile.ProfilePageFragmentV2;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.presenter.IUserAdProfilePresenter;
import com.ss.android.ugc.aweme.profile.presenter.UserAdProfilePresenterImpl;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0qpp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1569460qpp extends ProfilePageFragmentV2.ProfilePageDelegate {
    public Aweme LIZJ;
    public InterfaceC1566460qkz LIZLLL;
    public boolean LJ;
    public C1569470qpq LJI;
    public String LJII;
    public InterfaceC1569490qps LJIIIZ;
    public C1569520qpv LJIIJ;
    public IUserAdProfilePresenter LJIIJJI;
    public C676850Qa0 LJIIL;
    public final String LJFF = "BUNDLE_KEY_EVENT_TYPE";
    public Long LJIIIIZZ = 0L;
    public Boolean LJIILIIL = Boolean.FALSE;
    public long LJIILJJIL = -1;
    public long LJIILL = -1;
    public String LJIILLIIL = "";
    public double LJIIZILJ = 0.0d;
    public final AObserverS261S0100000_31 LJIJ = new AObserverS261S0100000_31(this, 23);
    public final C1569590qq2 LJIJI = new C1569590qq2(this);

    @Override // com.ss.android.ugc.aweme.profile.ProfilePageFragmentV2.ProfilePageDelegate
    public final void LJIIJJI(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.profile.ProfilePageFragmentV2.ProfilePageDelegate
    public final void LJIIL(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.profile.ProfilePageFragmentV2.ProfilePageDelegate
    public final Aweme LJ() {
        return this.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.profile.ProfilePageFragmentV2.ProfilePageDelegate
    public final void LIZ() {
        C1034100cuL.LIZ = null;
        LJIL();
    }

    @Override // com.ss.android.ugc.aweme.profile.ProfilePageFragmentV2.ProfilePageDelegate
    public final void LJIILLIIL() {
        this.LJIIIZ = null;
        LJIL();
    }

    @Override // com.ss.android.ugc.aweme.profile.ProfilePageFragmentV2.ProfilePageDelegate
    public final boolean LJIILL() {
        InterfaceC1569490qps interfaceC1569490qps;
        if (!this.LJ && (interfaceC1569490qps = this.LJIIIZ) != null && interfaceC1569490qps.isViewValid()) {
            return this.LJIIIZ.LJI();
        }
        return false;
    }

    public final boolean LJIJJLI() {
        if (((C1569770qqK) AdLandPagePreRenderAB.LIZIZ.getValue()).LIZ() && this.LJIILIIL.booleanValue()) {
            return true;
        }
        return false;
    }

    public final void LJIL() {
        MutableLiveData<Triple<Boolean, Double, String>> mutableLiveData;
        this.LJIILIIL = Boolean.FALSE;
        this.LJIILJJIL = -1L;
        this.LJIILL = -1L;
        this.LJIILLIIL = "";
        this.LJIIZILJ = 0.0d;
        C676850Qa0 c676850Qa0 = this.LJIIL;
        if (c676850Qa0 != null && (mutableLiveData = c676850Qa0.a) != null) {
            mutableLiveData.removeObserver(this.LJIJ);
        }
    }

    public final void LJIIZILJ(boolean z) throws JSONException {
        long j = this.LJIILJJIL;
        if (j > 0) {
            long j2 = this.LJIILL;
            if (j2 > 0) {
                LJJ(j - j2, "finish");
                if (!z) {
                    this.LJIILJJIL = -1L;
                    this.LJIILL = -1L;
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.ProfilePageFragmentV2.ProfilePageDelegate
    public final void LJIIIIZZ(final Aweme aweme) throws JSONException {
        this.LIZJ = aweme;
        if (aweme == null) {
            return;
        }
        C1569470qpq c1569470qpq = this.LJI;
        if (c1569470qpq == null) {
            CrashlyticsWrapper.catchException(new RuntimeException("mAdContainerFragment not ready but loading aweme"));
        } else if (c1569470qpq.isAdded()) {
            LJIJJ(this.LJI, aweme);
        } else {
            if (LIZLLL() == null) {
                return;
            }
            LIZLLL().registerFragmentLifecycleCallbacks(new FragmentManager.FragmentLifecycleCallbacks() { // from class: X.0qpy
                @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
                public final void onFragmentViewCreated(FragmentManager fragmentManager, Fragment fragment, View view, Bundle bundle) throws JSONException {
                    if (fragment != null && fragment.equals(this.b.LJI)) {
                        C1569460qpp c1569460qpp = this.b;
                        c1569460qpp.LJIJJ(c1569460qpp.LJI, aweme);
                        fragmentManager.unregisterFragmentLifecycleCallbacks(this);
                    }
                }
            }, false);
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.ProfilePageFragmentV2.ProfilePageDelegate
    public final void LJIIJ(boolean z) {
        int iHashCode;
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        FragmentActivity fragmentActivityLIZJ = LIZJ();
        C546000LMt c546000LMt = new C546000LMt(z);
        if (fragmentActivityLIZJ != null) {
            iHashCode = fragmentActivityLIZJ.hashCode();
        } else {
            iHashCode = 0;
        }
        c546000LMt.LIZIZ = iHashCode;
        EventBusWrapper.post(c546000LMt);
        if (!z) {
            FragmentActivity fragmentActivityLIZJ2 = LIZJ();
            View viewFindFocus = null;
            if ((fragmentActivityLIZJ2 instanceof Activity) && fragmentActivityLIZJ2 != null && (window = fragmentActivityLIZJ2.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
                viewFindFocus = viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.findFocus();
            }
            C1321660kO9.LIZ(fragmentActivityLIZJ2, viewFindFocus);
        }
    }

    public final C1553980qQr LJIJ(AdLynxContainerModel adLynxContainerModel) {
        FragmentActivity fragmentActivityLIZJ;
        if (adLynxContainerModel == null || (fragmentActivityLIZJ = LIZJ()) == null) {
            return null;
        }
        if (adLynxContainerModel.getLynxType() == 11) {
            if (this.LJIIIZ.getRootView() != null) {
                return new C1553980qQr(fragmentActivityLIZJ, this.LJIIIZ.getRootView());
            }
        } else if (adLynxContainerModel.getLynxType() == 12 && this.LJIIIZ.LIZIZ() != null) {
            return new C1553980qQr(fragmentActivityLIZJ, this.LJIIIZ.LIZIZ());
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.profile.ProfilePageFragmentV2.ProfilePageDelegate
    public final void LJIILIIL(boolean z) throws JSONException {
        AwemeRawAd awemeRawAdLIZIZ;
        FragmentActivity fragmentActivityLIZJ;
        JSONObject jSONObject;
        String lynxRawData;
        AwemeRawAd awemeRawAdLIZIZ2;
        IUserAdProfilePresenter iUserAdProfilePresenterLIZIZ;
        C1569470qpq c1569470qpq = this.LJI;
        if (c1569470qpq != null) {
            c1569470qpq.setUserVisibleHint(z);
        }
        int i = 0;
        if (z && !CommonAdUtilsKt.LJIILIIL(this.LIZJ) && !LJIJJLI()) {
            LJIJI(this.LIZJ, false);
        }
        String pageFrom = null;
        if (z) {
            IFeedLynxAdLightFeedbackService iFeedLynxAdLightFeedbackServiceLIZIZ = FeedLynxAdLightFeedbackServiceImpl.LIZIZ();
            if (iFeedLynxAdLightFeedbackServiceLIZIZ != null) {
                iFeedLynxAdLightFeedbackServiceLIZIZ.LIZ();
            }
            C1034100cuL.LIZ = this.LIZJ;
        } else {
            C1034100cuL.LIZ = null;
        }
        if (this.LJ) {
            if (z) {
                C2264041Dcl c2264041Dcl = C2264041Dcl.LIZIZ;
                c2264041Dcl.LJIILL(LIZJ(), this.LIZJ);
                c2264041Dcl.LIZJ(LIZJ(), this.LIZJ, LJFF());
            }
            InterfaceC1566460qkz interfaceC1566460qkz = this.LIZLLL;
            if (interfaceC1566460qkz != null) {
                if (z) {
                    LIZIZ("ProfilePageDelegateAd#onPageDisplay", !interfaceC1566460qkz.LIZJ());
                    this.LIZLLL.onShow();
                    return;
                } else {
                    interfaceC1566460qkz.onHide();
                    return;
                }
            }
            return;
        }
        if (this.LIZJ == null) {
            return;
        }
        if (z) {
            if (AdLandPageServiceImpl.LIZ().getAdLynxLandPageUtils().LIZIZ(AwemeRawAdExtensions.LIZIZ(this.LIZJ))) {
                C2264041Dcl.LIZIZ.LJIIIIZZ(LIZJ(), this.LIZJ);
            } else {
                C2264041Dcl.LIZIZ.LJIILL(LIZJ(), this.LIZJ);
            }
            C2264041Dcl.LIZIZ.LIZJ(LIZJ(), this.LIZJ, LJFF());
            Aweme aweme = this.LIZJ;
            if (aweme != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ2.getRealUserProfileAdType() > 0) {
                if (this.LJIIJJI == null) {
                    Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IUserAdProfilePresenter.class, false);
                    if (serviceFromMap != null) {
                        iUserAdProfilePresenterLIZIZ = (IUserAdProfilePresenter) serviceFromMap;
                    } else {
                        iUserAdProfilePresenterLIZIZ = UserAdProfilePresenterImpl.LIZIZ();
                    }
                    this.LJIIJJI = iUserAdProfilePresenterLIZIZ;
                }
                this.LJIIJJI.LIZ(this.LIZJ.getAuthorUid(), this.LIZJ.getSecAuthorUid(), new InterfaceC19385710m4() { // from class: X.0qpz
                    @Override // X.InterfaceC19385710m4
                    public final void LIZ(int i2, User user) {
                        C1569460qpp c1569460qpp = this.LIZ;
                        if (user == null) {
                            c1569460qpp.getClass();
                            return;
                        }
                        C1569520qpv c1569520qpv = c1569460qpp.LJIIJ;
                        if (c1569520qpv != null) {
                            c1569520qpv.LIZJ = i2;
                        }
                        c1569460qpp.LJIIIZ.LJFF(user);
                    }
                });
            }
            LJJ(-1L, "page_show");
            this.LJIILL = System.currentTimeMillis();
            LJIIZILJ(this.LJIILIIL.booleanValue());
        }
        InterfaceC1569490qps interfaceC1569490qps = this.LJIIIZ;
        if (interfaceC1569490qps != null) {
            if (z) {
                interfaceC1569490qps.onShow();
            } else {
                interfaceC1569490qps.onHide();
            }
        }
        if (z) {
            AdLynxContainerModel adLynxContainerModelLIZIZ = AwemeRawAdUserExtensions.LIZIZ(AwemeRawAdExtensions.LIZIZ(this.LIZJ));
            C1553980qQr c1553980qQrLJIJ = LJIJ(adLynxContainerModelLIZIZ);
            if (c1553980qQrLJIJ != null) {
                c1553980qQrLJIJ.LJIIJJI = true;
                c1553980qQrLJIJ.LIZIZ = adLynxContainerModelLIZIZ.getTemplateUrl();
                c1553980qQrLJIJ.LIZJ = AdProfilePageDelegate.LIZ().LJLLLL(this.LIZJ, LIZJ(), this.LJII);
                c1553980qQrLJIJ.LIZLLL = "lp_visitcard";
                HashMap map = new HashMap();
                try {
                    map.put("lynx_raw_data", adLynxContainerModelLIZIZ.getLynxRawData());
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.pag.del.pro137", "opagdis1", "java/lang/Exception", ProfileManager.VERSION);
                }
                c1553980qQrLJIJ.LJIIL = map;
                if (AdContainerServiceProvider.LIZIZ() != null) {
                    AdContainerServiceProvider.LIZIZ().LJIJJLI(c1553980qQrLJIJ);
                }
            }
        } else {
            C1553980qQr c1553980qQrLJIJ2 = LJIJ(AwemeRawAdUserExtensions.LIZIZ(AwemeRawAdExtensions.LIZIZ(this.LIZJ)));
            if (c1553980qQrLJIJ2 != null) {
                c1553980qQrLJIJ2.LJIIJJI = false;
                if (AdContainerServiceProvider.LIZIZ() != null) {
                    AdContainerServiceProvider.LIZIZ().LJIJJLI(c1553980qQrLJIJ2);
                }
            }
        }
        int i2 = 4;
        if (z) {
            AdLynxContainerModel adLynxContainerModelLIZ = AwemeRawAdUserExtensions.LIZ(AwemeRawAdExtensions.LIZIZ(this.LIZJ));
            if (adLynxContainerModelLIZ != null && (fragmentActivityLIZJ = LIZJ()) != null && C1569510qpu.LIZ(adLynxContainerModelLIZ) && this.LJIIIZ.getRootView() != null) {
                C1553970qQq c1553970qQq = new C1553970qQq(fragmentActivityLIZJ, this.LJIIIZ.getRootView());
                FragmentActivity activity = LIZJ();
                Intrinsics.checkNotNullParameter(activity, "activity");
                if (adLynxContainerModelLIZ != null && (lynxRawData = adLynxContainerModelLIZ.getLynxRawData()) != null) {
                    try {
                        jSONObject = new JSONObject(lynxRawData);
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pr.uti.rif14", "gglpro7ma", "java/lang/Exception", ProfileManager.VERSION);
                    }
                } else {
                    jSONObject = new JSONObject();
                }
                if (activity instanceof IMainActivity) {
                    i2 = 3;
                } else if (!(activity instanceof AnonymousClass1463)) {
                    i2 = 0;
                }
                Map<String, ? extends Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("lynx_raw_data", jSONObject));
                mapMutableMapOf.put("ai_card_scene", Integer.valueOf(i2));
                c1553970qQq.LJIILIIL = mapMutableMapOf;
                c1553970qQq.LJIIL = this.LIZJ;
                c1553970qQq.LJIIJJI = true;
                c1553970qQq.LIZIZ = adLynxContainerModelLIZ.getTemplateUrl();
                if (AdContainerServiceProvider.LIZIZ() != null) {
                    AdContainerServiceProvider.LIZIZ().LJIJJLI(c1553970qQq);
                }
                this.LJIIIIZZ = Long.valueOf(System.currentTimeMillis());
                return;
            }
            AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(this.LIZJ);
            if (awemeRawAdLIZIZ3 != null) {
                pageFrom = awemeRawAdLIZIZ3.getPageFrom();
            }
            if (!Intrinsics.areEqual(pageFrom, "interactive_AI_page")) {
                return;
            }
            this.LJIIIIZZ = Long.valueOf(System.currentTimeMillis());
            return;
        }
        if (AwemeRawAdUserExtensions.LIZ(AwemeRawAdExtensions.LIZIZ(this.LIZJ)) == null) {
            AwemeRawAd awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ(this.LIZJ);
            if (awemeRawAdLIZIZ4 != null) {
                pageFrom = awemeRawAdLIZIZ4.getPageFrom();
            }
            if (!Intrinsics.areEqual(pageFrom, "interactive_AI_page")) {
                return;
            }
        }
        FragmentActivity fragmentActivityLIZJ2 = LIZJ();
        if (fragmentActivityLIZJ2 instanceof IMainActivity) {
            i = 3;
        } else if (fragmentActivityLIZJ2 instanceof AnonymousClass1463) {
            i = 4;
        }
        Long lValueOf = Long.valueOf(System.currentTimeMillis() - this.LJIIIIZZ.longValue());
        Aweme aweme2 = this.LIZJ;
        long jLongValue = lValueOf.longValue();
        if (aweme2 == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme2)) == null) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("duration", Long.valueOf(jLongValue));
        linkedHashMap.put("enter_from", Integer.valueOf(i));
        linkedHashMap.put("event", "interactive_assistant_card");
        C19818112Zc c19818112ZcLIZ = AdLogService.LJI().LIZ("landing_ad", "exit", String.valueOf(awemeRawAdLIZIZ.getCreativeId()), awemeRawAdLIZIZ.getLogExtra(), String.valueOf(awemeRawAdLIZIZ.getGroupId()), null);
        c19818112ZcLIZ.LIZ(linkedHashMap);
        c19818112ZcLIZ.LJIIIZ();
    }

    @Override // com.ss.android.ugc.aweme.profile.ProfilePageFragmentV2.ProfilePageDelegate
    public final Fragment LJII(Bundle bundle, Aweme aweme) {
        IAdLandPagePreloadService iAdLandPagePreloadServiceLJIILL;
        if (this.LJI == null) {
            if (C1975207hj.LIZ(aweme) && AdLandPageServiceImpl.LIZ().getAdLynxLandPageUtils().LIZIZ(AwemeRawAdExtensions.LIZIZ(aweme))) {
                List<String> secondPageGeckoChannel = AwemeRawAdExtensions.LIZIZ(aweme).getNativeSiteConfig().getSecondPageGeckoChannel();
                if (!CollectionUtils.isEmpty(secondPageGeckoChannel) && (iAdLandPagePreloadServiceLJIILL = AdLandPagePreloadServiceImpl.LJIILL()) != null) {
                    iAdLandPagePreloadServiceLJIILL.LIZLLL();
                    PreloadAdWebHelper.LIZ.LJIIL(secondPageGeckoChannel);
                }
            }
            C1569470qpq c1569470qpq = new C1569470qpq();
            this.LJI = c1569470qpq;
            c1569470qpq.d = this.LJIJI;
        }
        if (bundle != null) {
            this.LJII = bundle.getString(this.LJFF);
        }
        return this.LJI;
    }

    public final void LJJ(long j, String str) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("status", str);
            jSONObject.put("ctr", this.LJIIZILJ);
            jSONObject.put("is_prerender", this.LJIILIIL);
            jSONObject.put("url", this.LJIILLIIL);
            jSONObject.put("perceived_duration", j);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("ad_landing_page_prerender_track", jSONObject, "com.ss.android.ugc.aweme.profile.page.delegate.ProfilePageDelegateAd", "com.ss.android.ugc.aweme.profile.page.delegate.ProfilePageDelegateAd", "sendLandPageRenderLog", "(Ljava/lang/String;J)V", "0");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.pag.del.pro137", "sendLandPageRenderLog", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public final void LJIJI(Aweme aweme, boolean z) throws JSONException {
        if (this.LJ) {
            InterfaceC1566460qkz interfaceC1566460qkz = this.LIZLLL;
            if (interfaceC1566460qkz != null) {
                interfaceC1566460qkz.LJI(true);
                return;
            }
            return;
        }
        if (!this.LJI.isAdded()) {
            LJIILJJIL();
            CrashlyticsWrapper.catchException(new RuntimeException("MainActivity Landing ProfilePageFragmentV2 Directly"));
            return;
        }
        InterfaceC1569490qps interfaceC1569490qps = this.LJIIIZ;
        if (interfaceC1569490qps == null || !interfaceC1569490qps.isViewValid() || AwemeRawAdExtensions.LIZIZ(aweme) == null) {
            return;
        }
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        InterfaceC1569490qps interfaceC1569490qps2 = this.LJIIIZ;
        if (interfaceC1569490qps2 != null && ((InterfaceC1550770qLg) interfaceC1569490qps2).LIZJ() == 2 && C1554490qRg.LIZ(awemeRawAdLIZIZ)) {
            return;
        }
        String strLJLLLLLL = AdProfilePageDelegate.LIZ().LJLLLLLL(aweme, LJFF(), this.LJII);
        this.LJIILLIIL = strLJLLLLLL;
        if (z) {
            this.LJIILIIL = Boolean.TRUE;
            if (strLJLLLLLL != null) {
                try {
                    if (strLJLLLLLL.length() > 0) {
                        strLJLLLLLL = Uri.parse(strLJLLLLLL).buildUpon().appendQueryParameter("is_pre_render", ProfileManager.VERSION).build().toString();
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.pag.del.pro137", "showAdAfterContainerCreated", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        }
        LJJ(-1L, "start_load");
        this.LJIIIZ.LIZ(strLJLLLLLL, LJFF());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v2, types: [X.0qpt] */
    public final void LJIJJ(final C1569470qpq c1569470qpq, final Aweme aweme) throws JSONException {
        FragmentActivity fragmentActivityLIZJ;
        C1554480qRf c1554480qRf;
        boolean z;
        NativeSiteConfig nativeSiteConfig;
        String lynxScheme;
        ViewModelProvider viewModelProviderLIZIZ = C951690alQ.LIZIZ(c1569470qpq.getActivity(), null, true);
        if (viewModelProviderLIZIZ != null) {
            this.LJIIL = (C676850Qa0) viewModelProviderLIZIZ.get(C676850Qa0.class);
        }
        boolean zUseRifle = PlayableLandPageConfig.useRifle(AwemeRawAdExtensions.LIZIZ(aweme));
        this.LJ = zUseRifle;
        if (zUseRifle) {
            this.LIZLLL = PlayableServiceImpl.LJ().LIZLLL(LIZJ(), aweme);
            if (CommonAdUtilsKt.LJIILIIL(aweme) && this.LIZLLL.LIZJ()) {
                LIZIZ("ProfilePageDelegateAd#doLoadAweme", true);
            }
            Bundle bundleLJLLLL = AdProfilePageDelegate.LIZ().LJLLLL(aweme, LIZJ(), this.LJII);
            String strLIZ = PlayableServiceImpl.LJ().LIZ(LIZJ(), bundleLJLLLL, AwemeRawAdExtensions.LIZIZ(aweme));
            if (strLIZ == null) {
                strLIZ = AdProfilePageDelegate.LIZ().LJLLLLLL(aweme, LJFF(), this.LJII);
            }
            this.LIZLLL.LIZIZ(strLIZ, bundleLJLLLL, CommonAdUtilsKt.LJIILIIL(aweme), new InterfaceC1552830qP0() { // from class: X.0qq1
                @Override // X.InterfaceC1552830qP0
                public final void LIZ(AbsFragment absFragment) {
                    c1569470qpq.uV(absFragment);
                }
            }, new ARunnableS163S0200000_31(this, aweme, 3), this.LIZIZ);
        } else if (this.LJIIIZ == null && (fragmentActivityLIZJ = LIZJ()) != null) {
            Bundle bundleLJLLLL2 = AdProfilePageDelegate.LIZ().LJLLLL(aweme, LIZJ(), this.LJII);
            String strLJLLLLLL = AdProfilePageDelegate.LIZ().LJLLLLLL(aweme, LJFF(), this.LJII);
            if (AdContainerServiceProvider.LIZIZ() != null) {
                String string = bundleLJLLLL2.getString("qpon_landing_bg_url");
                if (TextUtils.isEmpty(string)) {
                    string = strLJLLLLLL;
                }
                this.LJIIIZ = AdContainerServiceProvider.LIZIZ().LIZJ(string);
                AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
                C1569520qpv c1569520qpv = null;
                if (awemeRawAdLIZIZ != null && (nativeSiteConfig = AwemeRawAdExtensions.LIZIZ(aweme).getNativeSiteConfig()) != null && (lynxScheme = nativeSiteConfig.getLynxScheme()) != null) {
                    c1554480qRf = new C1554480qRf(new C1554000qQt(nativeSiteConfig.getGeckoChannel(), nativeSiteConfig.getSecondPageGeckoChannel(), lynxScheme), awemeRawAdLIZIZ.getNativeSiteAdInfo(), awemeRawAdLIZIZ.getAppData());
                    if (awemeRawAdLIZIZ.getRealUserProfileAdType() > 0 || AdContainerService.LJIL().LJIJ().LIZLLL(aweme)) {
                        c1554480qRf.LIZLLL.put("hideNavBar", 1);
                    }
                } else {
                    c1554480qRf = null;
                }
                final AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
                if (awemeRawAdLIZIZ2 != null) {
                    final C1569520qpv c1569520qpv2 = new C1569520qpv();
                    awemeRawAdLIZIZ2.getWebTitle();
                    if (aweme.getAuthor() != null) {
                        final User author = aweme.getAuthor();
                        aweme.getAuthor().getTotalFavorited();
                        aweme.getUserDigg();
                        c1569520qpv2.LIZJ = author.getFollowerCount();
                        c1569520qpv2.LIZ = author.getNickname();
                        c1569520qpv2.LJFF = C196Y.LIZIZ.LIZJ();
                        c1569520qpv2.LJI = author;
                        c1569520qpv = c1569520qpv2;
                        c1569520qpv2.LJIIIIZZ = new Runnable() { // from class: X.0qpr
                            @Override // java.lang.Runnable
                            public final void run() {
                                C1569460qpp c1569460qpp = this.a;
                                User user = author;
                                AwemeRawAd awemeRawAd = awemeRawAdLIZIZ2;
                                C1569520qpv c1569520qpv3 = c1569520qpv2;
                                Aweme aweme2 = aweme;
                                SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(c1569460qpp.LIZJ(), "//user/profile");
                                smartRouteBuildRoute.withParam("uid", user.getUid());
                                smartRouteBuildRoute.withParam("sec_user_id", user.getSecUid());
                                smartRouteBuildRoute.withParam("enter_from", "native_external_url");
                                smartRouteBuildRoute.withParam("source_aid", String.valueOf(awemeRawAd.getCreativeId()));
                                smartRouteBuildRoute.open();
                                c1569520qpv3.getClass();
                                C2264041Dcl.LIZIZ.LJIIJJI(aweme2);
                            }
                        };
                        c1569520qpv2.LJIIIZ = new ARunnableS163S0200000_31(c1569520qpv2, aweme, 4);
                        c1569520qpv2.LIZIZ = aweme.getAuthor().getAvatarThumb();
                    } else {
                        c1569520qpv = c1569520qpv2;
                    }
                    c1569520qpv.LIZLLL = awemeRawAdLIZIZ2.getRealUserProfileAdType();
                    c1569520qpv.LJ = new ARunnableS163S0200000_31(this, aweme, 5);
                }
                this.LJIIJ = c1569520qpv;
                InterfaceC1569490qps interfaceC1569490qps = this.LJIIIZ;
                if (interfaceC1569490qps != 0) {
                    if (!CommonAdUtilsKt.LJIILIIL(aweme) && !LJIJJLI()) {
                        z = false;
                    } else {
                        z = true;
                    }
                    interfaceC1569490qps.LIZLLL(fragmentActivityLIZJ, strLJLLLLLL, bundleLJLLLL2, c1554480qRf, z, new IDisableSwipeHandler() { // from class: X.0qpt
                        @Override // com.bytedance.ies.android.rifle.initializer.depend.business.IDisableSwipeHandler
                        public final void disableSwipe() throws JSONException {
                            C1569460qpp c1569460qpp = this.LIZIZ;
                            Aweme aweme2 = aweme;
                            c1569460qpp.getClass();
                            c1569460qpp.LJIILJJIL = System.currentTimeMillis();
                            c1569460qpp.LJJ(-1L, "load_success");
                            c1569460qpp.LJIIZILJ(c1569460qpp.LJIILIIL.booleanValue());
                            if (!CommonAdUtilsKt.LJIILIIL(aweme2) && !c1569460qpp.LJIJJLI()) {
                                c1569460qpp.LIZIZ("ProfilePageDelegateAd#initRifleLoaderBuilder", true);
                            }
                        }
                    }, this.LIZIZ, new AObjectS322S0100000_31(c1569470qpq, 0), new AObjectS13S0000000_3(0), this.LJIIJ, null, null);
                }
            }
        }
        if (this.LJ && CommonAdUtilsKt.LJIILIIL(aweme)) {
            LJIJI(aweme, true);
        }
    }
}
