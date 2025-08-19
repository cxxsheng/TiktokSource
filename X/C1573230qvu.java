package X;

import Y.AObjectS157S0100000_19;
import Y.AObjectS168S0100000_31;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.ies.android.base.runtime.depend.IAdThirdTrackerDepend;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.lynx.card.api.AdLynxCardServiceProvider;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum;
import com.ss.android.ugc.aweme.commercialize.feed.CNYUtils;
import com.ss.android.ugc.aweme.commercialize.feed.lynxcard.AdLynxCardManager;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.log.FeedAdTraceLogServiceImpl;
import com.ss.android.ugc.aweme.commercialize.log.IAdLogService;
import com.ss.android.ugc.aweme.commercialize.model.feed.model.AdLynxContainerModel;
import com.ss.android.ugc.aweme.commercialize.service.IFeedAdTraceLogService;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.AwemeSplashInfo;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS305S0300000_31;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qvu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1573230qvu extends AbstractC1573270qvy {
    public AbstractC1573420qwD<C1566260qkf> A;
    public C1572910qvO B;
    public C1572520qul C;
    public boolean D;
    public boolean E;
    public boolean F;
    public boolean G;
    public final AObjectS168S0100000_31 H;
    public final AObjectS168S0100000_31 I;

    /* renamed from: J, reason: collision with root package name */
    public final AObjectS157S0100000_19 f3441J;
    public final RunnableC1573340qw5 K;
    public final AObjectS168S0100000_31 L;

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent
    public final InterfaceC944310aZW LJJL() {
        return AdFeedComponentEnum.CNYPendant;
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, X.InterfaceC21423018lt
    public final Set<InterfaceC21422818lr> LJJ() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.add(new C1573300qw1());
        return linkedHashSet;
    }

    public final boolean LJJLIIIJLJLI() {
        AwemeRawAd awemeRawAdLIZIZ;
        Aweme aweme = this.a.getAweme();
        if (aweme != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        } else {
            awemeRawAdLIZIZ = null;
        }
        return AdLynxCardManager.LJIILIIL(awemeRawAdLIZIZ);
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJL() {
        C1673830tYA<Boolean> c1673830tYA;
        C1673830tYA<Boolean> c1673830tYA2;
        super.LJJJJL();
        C1572910qvO c1572910qvO = this.B;
        if (c1572910qvO != null) {
            c1572910qvO.q.removeObserver(this.H);
            c1572910qvO.u.removeObserver(this.f3441J);
        }
        C1673740tY1 c1673740tY1 = this.b;
        if (c1673740tY1 != null && (c1673830tYA2 = c1673740tY1.p) != null) {
            c1673830tYA2.removeObserver(this.L);
        }
        C1673740tY1 c1673740tY12 = this.b;
        if (c1673740tY12 != null && (c1673830tYA = c1673740tY12.l) != null) {
            c1673830tYA.removeObserver(this.I);
        }
    }

    public final void LJJLJ() {
        Fragment fragment;
        ViewModelProvider viewModelProviderLIZ;
        C1572520qul c1572520qul;
        QArchLiveData<Boolean> qArchLiveData;
        if (!this.G && (fragment = this.a.getFragment()) != null && (viewModelProviderLIZ = C951690alQ.LIZ(fragment, null, true)) != null && (c1572520qul = (C1572520qul) viewModelProviderLIZ.get(C1572520qul.class)) != null && (qArchLiveData = c1572520qul.a) != null) {
            qArchLiveData.setValue(Boolean.TRUE);
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJJL() {
        boolean z;
        AwemeSplashInfo awemeSplashInfoLJIILLIIL;
        QArchLiveData<Object> qArchLiveData;
        super.LJJJJJL();
        if (LJJLIIIJLJLI()) {
            C1572910qvO c1572910qvO = this.B;
            if (c1572910qvO != null && (qArchLiveData = c1572910qvO.c) != null) {
                qArchLiveData.setValue(3);
            }
            LJJLIIIJLLLLLLLZ("adtrace_try_show", null);
        }
        if (CommonAdDataBaseUtils.LJJJ(this.a.getAweme()) && ((awemeSplashInfoLJIILLIIL = CommonAdDataBaseUtils.LJIILLIIL(this.a.getAweme())) == null || !awemeSplashInfoLJIILLIIL.isStartShow())) {
            z = true;
        } else {
            z = false;
        }
        boolean z2 = this.E;
        if (!z && !z2) {
            LJJLIIIJL();
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJLI() {
        QArchLiveData<Object> qArchLiveData;
        QArchLiveData<Pair<String, Object>> qArchLiveData2;
        QArchLiveData<Integer> qArchLiveData3;
        Integer value;
        QArchLiveData<Integer> qArchLiveData4;
        Integer value2;
        super.LJJJJLI();
        if (LJJLIIIJLJLI()) {
            C1572910qvO c1572910qvO = this.B;
            if (c1572910qvO != null && (qArchLiveData3 = c1572910qvO.l) != null && (value = qArchLiveData3.getValue()) != null && value.intValue() == 1) {
                C1572910qvO c1572910qvO2 = this.B;
                if (c1572910qvO2 == null || (qArchLiveData4 = c1572910qvO2.k) == null || (value2 = qArchLiveData4.getValue()) == null || value2.intValue() != 0) {
                    LJJLIL("app_tech_problem");
                }
            } else {
                LJJLIL("load_timeout");
            }
            C1572910qvO c1572910qvO3 = this.B;
            if (c1572910qvO3 != null && (qArchLiveData2 = c1572910qvO3.j) != null) {
                qArchLiveData2.setValue(null);
            }
            C1572910qvO c1572910qvO4 = this.B;
            if (c1572910qvO4 != null && (qArchLiveData = c1572910qvO4.b) != null) {
                qArchLiveData.setValue(4);
            }
        }
        this.E = false;
        this.F = false;
        this.G = false;
        this.D = false;
    }

    public final void LJJLIIIJL() {
        AwemeRawAd awemeRawAdLIZIZ;
        List<AdLynxContainerModel> adLynxContainerModel;
        AdLynxContainerModel adLynxContainerModelLJII;
        int showButtonSeconds;
        AwemeRawAd awemeRawAdLIZIZ2;
        QArchLiveData<Pair<String, Object>> qArchLiveData;
        if (LJJLIIIJLJLI()) {
            C1572910qvO c1572910qvO = this.B;
            if (c1572910qvO != null && (qArchLiveData = c1572910qvO.i) != null) {
                qArchLiveData.setValue(null);
                return;
            }
            return;
        }
        Aweme aweme = this.a.getAweme();
        if (aweme == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null || LJJLIIIJLJLI()) {
            return;
        }
        Aweme aweme2 = this.a.getAweme();
        if (aweme2 != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme2)) != null) {
            adLynxContainerModel = awemeRawAdLIZIZ2.getAdLynxContainerModel();
        } else {
            adLynxContainerModel = null;
        }
        if (AdLynxCardManager.LJII(adLynxContainerModel) == null || (adLynxContainerModelLJII = AdLynxCardManager.LJII(awemeRawAdLIZIZ.getAdLynxContainerModel())) == null || (showButtonSeconds = adLynxContainerModelLJII.getShowButtonSeconds()) <= 0) {
            return;
        }
        this.a.LJIIIIZZ(0, null).postDelayed(this.K, showButtonSeconds * 1000);
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJIJLIJ() {
        C1572910qvO c1572910qvO;
        QArchLiveData<Object> qArchLiveData;
        Fragment fragment;
        View rootView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        C1572520qul c1572520qul;
        C1572910qvO c1572910qvO2;
        C1673830tYA<Boolean> c1673830tYA;
        C1673830tYA<Boolean> c1673830tYA2;
        super.LJJIJLIJ();
        Fragment fragment2 = this.a.getFragment();
        if (fragment2 != null) {
            ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(fragment2, null, true);
            if (viewModelProviderLIZ != null) {
                c1572520qul = (C1572520qul) viewModelProviderLIZ.get(C1572520qul.class);
            } else {
                c1572520qul = null;
            }
            this.C = c1572520qul;
            ViewModelProvider viewModelProviderLIZ2 = C951690alQ.LIZ(fragment2, null, true);
            if (viewModelProviderLIZ2 != null) {
                c1572910qvO2 = (C1572910qvO) viewModelProviderLIZ2.get(C1572910qvO.class);
            } else {
                c1572910qvO2 = null;
            }
            this.B = c1572910qvO2;
            if (c1572910qvO2 != null) {
                c1572910qvO2.q.observe(fragment2, this.H);
                c1572910qvO2.u.observe(fragment2, this.f3441J);
            }
            C1673740tY1 c1673740tY1 = this.b;
            if (c1673740tY1 != null && (c1673830tYA2 = c1673740tY1.p) != null) {
                c1673830tYA2.observe(fragment2, this.L, false);
            }
            C1673740tY1 c1673740tY12 = this.b;
            if (c1673740tY12 != null && (c1673830tYA = c1673740tY12.l) != null) {
                c1673830tYA.observe(fragment2, this.I, false);
            }
        }
        if (this.A == null && (fragment = this.a.getFragment()) != null && (rootView = this.a.getRootView()) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.iw_)) != null) {
            AbstractC1573420qwD<C1566260qkf> abstractC1573420qwDLIZ = AdLynxCardServiceProvider.LIZ();
            this.A = abstractC1573420qwDLIZ;
            if (abstractC1573420qwDLIZ != null) {
                AbstractC1573430qwE.LIZ(abstractC1573420qwDLIZ, fragment, new ALambdaS305S0300000_31(this, fragment, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 14));
            }
        }
        if (LJJLIIIJLJLI() && (c1572910qvO = this.B) != null && (qArchLiveData = c1572910qvO.c) != null) {
            qArchLiveData.setValue(null);
        }
        LJJLIIIJLLLLLLLZ("adtrace_bind", null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0qw5] */
    public C1573230qvu(C146D provider) {
        super(provider);
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.H = new AObjectS168S0100000_31(this, 70);
        this.I = new AObjectS168S0100000_31(this, 69);
        this.f3441J = new AObjectS157S0100000_19(this, 44);
        this.K = new Runnable() { // from class: X.0qw5
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJJLJ();
            }
        };
        this.L = new AObjectS168S0100000_31(this, 68);
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, X.InterfaceC21423018lt
    public final void LJIIZILJ(InterfaceC951730alU interfaceC951730alU) {
        C1673830tYA<C1572950qvS> c1673830tYA;
        C1572950qvS value;
        C1572910qvO c1572910qvO;
        C1673830tYA<C1572950qvS> c1673830tYA2;
        C1572910qvO c1572910qvO2 = this.B;
        if (c1572910qvO2 != null && (c1673830tYA = c1572910qvO2.o) != null && (value = c1673830tYA.getValue()) != null && (c1572910qvO = this.B) != null && (c1673830tYA2 = c1572910qvO.o) != null) {
            c1673830tYA2.setValue(new C1572950qvS(2, value.LIZJ, value.LIZIZ));
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJIL(C21401518iQ command) {
        QArchLiveData<Object> qArchLiveData;
        QArchLiveData<Object> qArchLiveData2;
        QArchLiveData<Boolean> qArchLiveData3;
        Intrinsics.checkNotNullParameter(command, "command");
        super.LJJIL(command);
        boolean z = command.LIZ;
        this.G = z;
        if (z) {
            C1572520qul c1572520qul = this.C;
            if (c1572520qul != null && (qArchLiveData3 = c1572520qul.a) != null) {
                qArchLiveData3.setValue(Boolean.FALSE);
            }
            C1572910qvO c1572910qvO = this.B;
            if (c1572910qvO != null && (qArchLiveData2 = c1572910qvO.b) != null) {
                qArchLiveData2.setValue(4);
                return;
            }
            return;
        }
        C1572910qvO c1572910qvO2 = this.B;
        if (c1572910qvO2 == null || (qArchLiveData = c1572910qvO2.c) == null) {
            return;
        }
        qArchLiveData.setValue(3);
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJIZ(int i) {
        QArchLiveData<Boolean> qArchLiveData;
        C1572910qvO c1572910qvO;
        QArchLiveData<Pair<String, Object>> qArchLiveData2;
        if (LJJLIIIJLJLI() && (c1572910qvO = this.B) != null && (qArchLiveData2 = c1572910qvO.h) != null) {
            qArchLiveData2.setValue(new Pair<>("foldContent", null));
        }
        C1572520qul c1572520qul = this.C;
        if (c1572520qul != null && (qArchLiveData = c1572520qul.a) != null) {
            qArchLiveData.setValue(Boolean.FALSE);
        }
        this.F = true;
    }

    public final void LJJLIL(String str) {
        if (this.D) {
            return;
        }
        this.D = true;
        LJJLIIJ("timer_card", "othershow_fail", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("fail_reason", str)));
        LJJLIIIJLLLLLLLZ("show_result", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("result", 1), TuplesKt.to(MiPushCommandMessage.KEY_REASON, str)));
    }

    @Override // X.AbstractC1573270qvy, X.InterfaceC1573360qw7
    public final void LJ(C1569150qpK logModel) {
        AwemeRawAd awemeRawAdLIZIZ;
        Context context;
        Intrinsics.checkNotNullParameter(logModel, "logModel");
        if (logModel.LJFF() == 2) {
            LJJLJ();
            return;
        }
        View rootView = this.a.getRootView();
        if (rootView != null && (context = rootView.getContext()) != null) {
            CNYUtils.LIZ(context, this.a.getAweme(), false);
        }
        String strLJII = logModel.LJII();
        if (strLJII == null) {
            strLJII = "null";
        }
        Aweme aweme = this.a.getAweme();
        if (aweme == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null) {
            return;
        }
        List<String> urlList = null;
        LJJLIIJ(strLJII, "click", null);
        IAdThirdTrackerDepend iAdThirdTrackerDepend = C1544500qBZ.LJI;
        if (iAdThirdTrackerDepend == null) {
            return;
        }
        UrlModel clickTrackUrlList = awemeRawAdLIZIZ.getClickTrackUrlList();
        if (clickTrackUrlList != null) {
            urlList = clickTrackUrlList.getUrlList();
        }
        iAdThirdTrackerDepend.track("click", urlList, awemeRawAdLIZIZ.getCreativeId(), awemeRawAdLIZIZ.getLogExtra(), null);
    }

    public final void LJJLIIIJLLLLLLLZ(String str, Map<String, Object> map) {
        AwemeRawAd awemeRawAdLIZIZ;
        String aid;
        Aweme aweme = this.a.getAweme();
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
            String creativeIdStr = awemeRawAdLIZIZ.getCreativeIdStr();
            String logExtra = awemeRawAdLIZIZ.getLogExtra();
            String strValueOf = String.valueOf(awemeRawAdLIZIZ.getGroupId());
            IFeedAdTraceLogService iFeedAdTraceLogServiceLJ = FeedAdTraceLogServiceImpl.LJ();
            Aweme aweme2 = this.a.getAweme();
            if (aweme2 != null) {
                aid = aweme2.getAid();
            } else {
                aid = null;
            }
            String strLIZIZ = iFeedAdTraceLogServiceLJ.LIZIZ(aid);
            AdLynxCardManager.LIZ.getClass();
            C1570200qr1 c1570200qr1LIZ = C1572940qvR.LIZ(new C1572920qvP("draw_ad", str, creativeIdStr, logExtra, strValueOf, strLIZIZ, AdLynxCardManager.LJIIIIZZ(15)));
            c1570200qr1LIZ.LJI = "feed";
            c1570200qr1LIZ.LJIILIIL.LIZ(map);
            c1570200qr1LIZ.LIZIZ();
        }
    }

    public final void LJJLIIJ(String str, String str2, Map<String, Object> map) {
        AwemeRawAd awemeRawAdLIZIZ;
        String string;
        Aweme aweme = this.a.getAweme();
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
            IAdLogService iAdLogServiceLJI = AdLogService.LJI();
            String creativeIdStr = awemeRawAdLIZIZ.getCreativeIdStr();
            String logExtra = awemeRawAdLIZIZ.getLogExtra();
            Long groupId = awemeRawAdLIZIZ.getGroupId();
            if (groupId == null || (string = groupId.toString()) == null) {
                string = "";
            }
            C19818112Zc c19818112ZcLIZ = iAdLogServiceLJI.LIZ("draw_ad", str2, creativeIdStr, logExtra, string, null);
            c19818112ZcLIZ.LIZLLL(str, "refer");
            c19818112ZcLIZ.LIZJ("turn", "trigger_method");
            c19818112ZcLIZ.LIZ(map);
            c19818112ZcLIZ.LJIIIZ();
        }
    }
}
