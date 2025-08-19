package X;

import Y.AObjectS527S0100000_50;
import Y.AObjectS530S0100000_53;
import com.bytedance.android.live.base.LiveServiceProviderManager;
import com.bytedance.android.livehostapi.IBaseHostServiceForSaas$CC;
import com.bytedance.android.livehostapi.business.IBcmSearchTrack;
import com.bytedance.android.livehostapi.business.IHostAliYunVerifyProxy;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livehostapi.business.IHostCheckLive;
import com.bytedance.android.livehostapi.business.IHostEmoji;
import com.bytedance.android.livehostapi.business.IHostFeed;
import com.bytedance.android.livehostapi.business.IHostGameCP;
import com.bytedance.android.livehostapi.business.IHostLiveAd;
import com.bytedance.android.livehostapi.business.IHostLiveByteCast;
import com.bytedance.android.livehostapi.business.IHostLiveLocalLife;
import com.bytedance.android.livehostapi.business.IHostLiveOpenPlatform;
import com.bytedance.android.livehostapi.business.IHostMarketing;
import com.bytedance.android.livehostapi.business.IHostMiniAppCard;
import com.bytedance.android.livehostapi.business.IHostMultiDeviceResume;
import com.bytedance.android.livehostapi.business.IHostOCRApiProxy;
import com.bytedance.android.livehostapi.business.IHostOCRPreloadApiProxy;
import com.bytedance.android.livehostapi.business.IHostProfile;
import com.bytedance.android.livehostapi.business.IHostShare;
import com.bytedance.android.livehostapi.business.IHostSocial;
import com.bytedance.android.livehostapi.business.IHostVerify;
import com.bytedance.android.livehostapi.business.IHostWallet;
import com.bytedance.android.livehostapi.business.IMiddleWareHostEmoji;
import com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness;
import com.bytedance.android.livehostapi.business.IMiddlewareHostGameCP;
import com.bytedance.android.livehostapi.business.IMiddlewareHostLiveByteCast;
import com.bytedance.android.livehostapi.business.IMiddlewareHostSocial;
import com.bytedance.android.livehostapi.business.IMiddlewareHostVerify;
import com.bytedance.android.livehostapi.foundation.IHostApp;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livehostapi.foundation.IHostNetwork;
import com.bytedance.android.livehostapi.foundation.IHostPlugin;
import com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext;
import com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp;
import com.bytedance.android.livehostapi.foundation.IMiddlewareHostNetwork;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livehostapi.platform.IHostLog;
import com.bytedance.android.livehostapi.platform.IHostPerformanceHelper;
import com.bytedance.android.livehostapi.platform.IHostPerformanceMonitor;
import com.bytedance.android.livehostapi.platform.IHostUser;
import com.bytedance.android.livehostapi.platform.IMiddlewareHostAction;
import com.bytedance.android.livesdkapi.init.LiveInitAssistant;
import com.bytedance.android.livesdkapi.service.IHostCommerceServiceLive;
import com.bytedance.android.livesdkapi.service.IMiddlewareHostCommerceServiceLive;
import com.ss.android.ugc.aweme.experiment.LiveInitOptNewAB;
import com.ss.android.ugc.aweme.live.ILiveInnerService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.base.ICheckLiveStateService;
import com.ss.android.ugc.aweme.live.livehostimpl.BcmSearchTracker;
import com.ss.android.ugc.aweme.live.livehostimpl.LiveHostApp;
import com.ss.android.ugc.aweme.live.livehostimpl.LiveHostEmoji;
import com.ss.android.ugc.aweme.live.livehostimpl.LiveHostLocalLife;
import com.ss.android.ugc.aweme.live.livehostimpl.LiveHostMarketingProvider;
import com.ss.android.ugc.aweme.live.livehostimpl.LiveHostPerformanceHelper;
import com.ss.android.ugc.aweme.live.livehostimpl.LiveHostSocial;
import com.ss.android.ugc.aweme.projectscreen_api.init.live.HostLiveByteCast;
import com.ss.android.ugc.aweme.projectscreen_api.init.live.HostMultiDeviceResume;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IiP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2394941IiP implements InterfaceC1486140ofR {
    public C18B4 LIZ;
    public C19RB LIZIZ;
    public C1289980jZ3 LIZJ;
    public C19883012k5 LIZLLL;
    public C937160aNz LJ;
    public C2270591DnK LJFF;
    public LiveHostApp LJI;
    public C20691215r9 LJII;
    public C2329471G0g LJIIIIZZ;
    public C20608915ds LJIIIZ;
    public C1IOG LJIIJ;
    public C1476150oPK LJIIJJI;
    public C18S6 LJIIL;
    public C1420660mxp LJIILIIL;
    public C1885750z3y LJIILJJIL;
    public IHostFeed LJIILL;
    public LiveHostEmoji LJIILLIIL;
    public C2219191Bmc LJIIZILJ;
    public C2219271Bmk LJIJ;
    public C2219311Bmo LJIJI;
    public IHostLiveAd LJIJJ;
    public C1288330jWO LJIJJLI;
    public LiveHostPerformanceHelper LJIL;
    public C20518415Al LJJ;
    public C2394931IiO LJJI;
    public LiveHostSocial LJJIFFI;
    public LiveHostLocalLife LJJII;
    public C19643511mY LJJIII;
    public HostLiveByteCast LJJIIJ;
    public BcmSearchTracker LJJIIJZLJL;
    public C1HIM LJJIIZ;
    public LiveHostMarketingProvider LJJIIZI;
    public C1742470vKs LJJIJ;
    public IHostCommerceServiceLive LJJIJIIJI;
    public ICheckLiveStateService LJJIJIIJIL;
    public C11GT LJJIJIL;
    public HostMultiDeviceResume LJJIJL;

    @Override // X.InterfaceC1486140ofR
    public final /* bridge */ /* synthetic */ InterfaceC1486120ofP LIZIZ() {
        return null;
    }

    @Override // X.InterfaceC1486110ofO
    public final /* synthetic */ void LJIILL() {
        IBaseHostServiceForSaas$CC.$default$videoContext(this);
    }

    @Override // X.InterfaceC1486140ofR
    public final IHostPerformanceHelper LIZ() {
        if (this.LJIL == null) {
            this.LJIL = new LiveHostPerformanceHelper();
        }
        return this.LJIL;
    }

    @Override // X.InterfaceC1486140ofR
    public final IHostPerformanceMonitor LIZJ() {
        if (this.LJIJJLI == null) {
            this.LJIJJLI = new C1288330jWO();
        }
        return this.LJIJJLI;
    }

    @Override // X.InterfaceC1486140ofR
    public final IHostMiniAppCard LJII() {
        if (this.LJJIJIL == null) {
            this.LJJIJIL = new C11GT();
        }
        return this.LJJIJIL;
    }

    @Override // X.InterfaceC1486140ofR
    public final IHostLiveOpenPlatform LJIJJ() {
        if (this.LJJIIZ == null) {
            this.LJJIIZ = new C1HIM();
        }
        return this.LJJIIZ;
    }

    @Override // X.InterfaceC1486140ofR, com.bytedance.android.livehostapi.IMiddleHostService
    public final IHostUser user() {
        if (this.LJIIIZ == null) {
            this.LJIIIZ = new C20608915ds();
        }
        return this.LJIIIZ;
    }

    @Override // X.InterfaceC1486140ofR
    /* renamed from: LJFF, reason: merged with bridge method [inline-methods] */
    public final InterfaceC1604770rkm LJJII() {
        if (this.LJIILJJIL == null) {
            C1885750z3y c1885750z3y = new C1885750z3y();
            this.LJIILJJIL = c1885750z3y;
            C937420aOP.LIZ(InterfaceC1604770rkm.class, c1885750z3y);
        }
        return this.LJIILJJIL;
    }

    @Override // X.InterfaceC1486140ofR
    /* renamed from: LJI, reason: merged with bridge method [inline-methods] */
    public final IHostLog log() {
        if (this.LJ == null) {
            C937160aNz c937160aNz = new C937160aNz();
            this.LJ = c937160aNz;
            C937420aOP.LIZ(IHostLog.class, c937160aNz);
        }
        return this.LJ;
    }

    @Override // X.InterfaceC1486140ofR
    /* renamed from: LJIIIZ, reason: merged with bridge method [inline-methods] */
    public final InterfaceC940870aTy config() {
        if (this.LJIIJJI == null) {
            C1476150oPK c1476150oPK = new C1476150oPK();
            this.LJIIJJI = c1476150oPK;
            C937420aOP.LIZ(InterfaceC940870aTy.class, c1476150oPK);
        }
        return this.LJIIJJI;
    }

    @Override // X.InterfaceC1486140ofR
    /* renamed from: LJIIJ, reason: merged with bridge method [inline-methods] */
    public final InterfaceC936960aNf monitor() {
        if (this.LIZJ == null) {
            C1289980jZ3 c1289980jZ3 = new C1289980jZ3();
            this.LIZJ = c1289980jZ3;
            C937420aOP.LIZ(InterfaceC936960aNf.class, c1289980jZ3);
        }
        return this.LIZJ;
    }

    @Override // X.InterfaceC1486140ofR
    public final IHostCheckLive LJIIJJI() {
        if (this.LJJIJIIJIL == null) {
            this.LJJIJIIJIL = LiveOuterService.LLLLLLIL().LLILZIL();
        }
        return this.LJJIJIIJIL;
    }

    @Override // X.InterfaceC1486140ofR
    /* renamed from: LJIILJJIL, reason: merged with bridge method [inline-methods] */
    public final IHostContext appContext() {
        if (this.LIZIZ == null) {
            C19RB c19rb = new C19RB();
            this.LIZIZ = c19rb;
            C937420aOP.LIZ(IHostContext.class, c19rb);
        }
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1486140ofR
    /* renamed from: LJIIZILJ, reason: merged with bridge method [inline-methods] */
    public final IHostShare share() {
        if (this.LJII == null) {
            C20691215r9 c20691215r9 = new C20691215r9();
            this.LJII = c20691215r9;
            C937420aOP.LIZ(IHostShare.class, c20691215r9);
        }
        return this.LJII;
    }

    @Override // X.InterfaceC1486140ofR
    public final IHostFeed LJIJ() {
        if (this.LJIILL == null) {
            this.LJIILL = ((ILiveInnerService) C937420aOP.LIZIZ(ILiveInnerService.class)).getFeedUrlService();
        }
        return this.LJIILL;
    }

    @Override // X.InterfaceC1486140ofR
    /* renamed from: LJIJI, reason: merged with bridge method [inline-methods] */
    public final IHostBusiness LJIIL() {
        if (this.LJJ == null) {
            C20518415Al c20518415Al = new C20518415Al();
            this.LJJ = c20518415Al;
            C937420aOP.LIZ(IHostBusiness.class, c20518415Al);
        }
        return this.LJJ;
    }

    @Override // X.InterfaceC1486140ofR
    /* renamed from: LJIJJLI, reason: merged with bridge method [inline-methods] */
    public final InterfaceC1429040nBL LJIILLIIL() {
        if (this.LJIIL == null) {
            C18S6 c18s6 = new C18S6();
            this.LJIIL = c18s6;
            C937420aOP.LIZ(InterfaceC1429040nBL.class, c18s6);
        }
        return this.LJIIL;
    }

    @Override // X.InterfaceC1486140ofR
    /* renamed from: LJJ, reason: merged with bridge method [inline-methods] */
    public final IHostLiveAd LJIILIIL() {
        if (this.LJIJJ == null) {
            IHostLiveAd iHostLiveAdLIZ = C928880aAd.LIZ.LIZ();
            this.LJIJJ = iHostLiveAdLIZ;
            C937420aOP.LIZ(IHostLiveAd.class, iHostLiveAdLIZ);
        }
        return this.LJIJJ;
    }

    @Override // X.InterfaceC1486140ofR
    /* renamed from: LJJI, reason: merged with bridge method [inline-methods] */
    public final IHostVerify LJIIIIZZ() {
        if (this.LJIILIIL == null) {
            C1420660mxp c1420660mxp = new C1420660mxp();
            this.LJIILIIL = c1420660mxp;
            C937420aOP.LIZ(IHostVerify.class, c1420660mxp);
            C937420aOP.LIZ(IMiddlewareHostVerify.class, this.LJIILIIL);
        }
        return this.LJIILIIL;
    }

    @Override // X.InterfaceC1486140ofR
    /* renamed from: LJJIFFI, reason: merged with bridge method [inline-methods] */
    public final IHostAction action() {
        if (this.LIZ == null) {
            C18B4 c18b4 = new C18B4();
            this.LIZ = c18b4;
            C937420aOP.LIZ(IHostAction.class, c18b4);
        }
        return this.LIZ;
    }

    @Override // X.InterfaceC1486140ofR
    /* renamed from: LJJIII, reason: merged with bridge method [inline-methods] */
    public final IHostNetwork network() {
        if (this.LIZLLL == null) {
            C19883012k5 c19883012k5 = new C19883012k5();
            this.LIZLLL = c19883012k5;
            C937420aOP.LIZ(IHostNetwork.class, c19883012k5);
        }
        return this.LIZLLL;
    }

    @Override // X.InterfaceC1486140ofR
    /* renamed from: LJJIIJ, reason: merged with bridge method [inline-methods] */
    public final IHostApp LJ() {
        if (this.LJI == null) {
            LiveHostApp liveHostApp = new LiveHostApp();
            this.LJI = liveHostApp;
            C937420aOP.LIZ(IHostApp.class, liveHostApp);
        }
        return this.LJI;
    }

    public final IHostEmoji LJJIIZ() {
        if (this.LJIILLIIL == null) {
            LiveHostEmoji liveHostEmoji = new LiveHostEmoji();
            this.LJIILLIIL = liveHostEmoji;
            C937420aOP.LIZ(IHostEmoji.class, liveHostEmoji);
        }
        return this.LJIILLIIL;
    }

    public final IHostGameCP LJJIIZI() {
        if (this.LJJIII == null) {
            C19643511mY c19643511mY = new C19643511mY();
            this.LJJIII = c19643511mY;
            C937420aOP.LIZ(IHostGameCP.class, c19643511mY);
            C937420aOP.LIZ(IMiddlewareHostGameCP.class, this.LJJIII);
        }
        return this.LJJIII;
    }

    public final IHostCommerceServiceLive LJJIIJZLJL() {
        if (this.LJJIJIIJI == null) {
            IHostCommerceServiceLive commerceService = ((ILiveInnerService) C937420aOP.LIZIZ(ILiveInnerService.class)).getCommerceService();
            this.LJJIJIIJI = commerceService;
            C937420aOP.LIZ(IHostCommerceServiceLive.class, commerceService);
            C937420aOP.LIZ(IMiddlewareHostCommerceServiceLive.class, this.LJJIJIIJI);
        }
        return this.LJJIJIIJI;
    }

    public C2394941IiP() {
        LiveInitAssistant liveInitAssistant = LiveInitAssistant.INSTANCE;
        liveInitAssistant.markTimeStart("host_service_init_duration");
        if ((LiveInitOptNewAB.LIZIZ().LIZLLL() & 4) > 0) {
            Lazy lazy = LiveServiceProviderManager.LIZ;
            LiveServiceProviderManager.LIZ(IHostAction.class, new AObjectS530S0100000_53(this, 25));
            LiveServiceProviderManager.LIZ(IHostContext.class, new AObjectS530S0100000_53(this, 10));
            LiveServiceProviderManager.LIZ(InterfaceC936960aNf.class, new AObjectS530S0100000_53(this, 7));
            LiveServiceProviderManager.LIZ(IHostNetwork.class, new AObjectS530S0100000_53(this, 21));
            LiveServiceProviderManager.LIZ(IHostLog.class, new AObjectS530S0100000_53(this, 20));
            LiveServiceProviderManager.LIZ(InterfaceC1604770rkm.class, new AObjectS530S0100000_53(this, 24));
            LiveServiceProviderManager.LIZ(IHostApp.class, new AObjectS530S0100000_53(this, 26));
            LiveServiceProviderManager.LIZ(IHostPlugin.class, new AObjectS530S0100000_53(this, 22));
            LiveServiceProviderManager.LIZ(InterfaceC1429040nBL.class, new AObjectS530S0100000_53(this, 23));
            LiveServiceProviderManager.LIZ(IMiddlewareHostAction.class, new AObjectS530S0100000_53(this, 25));
            LiveServiceProviderManager.LIZ(IMiddleWareHostContext.class, new AObjectS530S0100000_53(this, 10));
            LiveServiceProviderManager.LIZ(IMiddlewareHostNetwork.class, new AObjectS530S0100000_53(this, 21));
            LiveServiceProviderManager.LIZ(InterfaceC1604770rkm.class, new AObjectS530S0100000_53(this, 24));
            LiveServiceProviderManager.LIZ(IMiddlewareHostApp.class, new AObjectS530S0100000_53(this, 26));
            C1G94.LJI = System.currentTimeMillis();
            LiveServiceProviderManager.LIZ(IHostCommerceServiceLive.class, new AObjectS530S0100000_53(this, 28));
            LiveServiceProviderManager.LIZ(IMiddlewareHostCommerceServiceLive.class, new AObjectS530S0100000_53(this, 28));
            C1G94.LJII = System.currentTimeMillis();
            LiveServiceProviderManager.LIZ(IHostShare.class, new AObjectS530S0100000_53(this, 30));
            LiveServiceProviderManager.LIZ(IHostProfile.class, new AObjectS527S0100000_50(this, 0));
            LiveServiceProviderManager.LIZ(InterfaceC940870aTy.class, new AObjectS530S0100000_53(this, 2));
            LiveServiceProviderManager.LIZ(InterfaceC1449080nhf.class, new AObjectS530S0100000_53(this, 2));
            LiveServiceProviderManager.LIZ(IHostVerify.class, new AObjectS530S0100000_53(this, 4));
            LiveServiceProviderManager.LIZ(IMiddlewareHostVerify.class, new AObjectS530S0100000_53(this, 4));
            LiveServiceProviderManager.LIZ(IHostOCRApiProxy.class, new AObjectS530S0100000_53(this, 27));
            LiveServiceProviderManager.LIZ(IHostOCRPreloadApiProxy.class, new AObjectS530S0100000_53(this, 29));
            LiveServiceProviderManager.LIZ(IHostAliYunVerifyProxy.class, new AObjectS530S0100000_53(this, 0));
            LiveServiceProviderManager.LIZ(IHostEmoji.class, new AObjectS530S0100000_53(this, 1));
            LiveServiceProviderManager.LIZ(IMiddleWareHostEmoji.class, new AObjectS530S0100000_53(this, 1));
            LiveServiceProviderManager.LIZ(IHostWallet.class, new AObjectS530S0100000_53(this, 3));
            LiveServiceProviderManager.LIZ(IHostLiveAd.class, new AObjectS530S0100000_53(this, 5));
            LiveServiceProviderManager.LIZ(IHostBusiness.class, new AObjectS530S0100000_53(this, 6));
            LiveServiceProviderManager.LIZ(IMiddlewareHostBusiness.class, new AObjectS530S0100000_53(this, 6));
            LiveServiceProviderManager.LIZ(C1G9C.class, new AObjectS530S0100000_53(this, 8));
            LiveServiceProviderManager.LIZ(IHostSocial.class, new AObjectS530S0100000_53(this, 9));
            LiveServiceProviderManager.LIZ(IMiddlewareHostSocial.class, new AObjectS530S0100000_53(this, 9));
            LiveServiceProviderManager.LIZ(IHostLiveLocalLife.class, new AObjectS530S0100000_53(this, 11));
            LiveServiceProviderManager.LIZ(IHostGameCP.class, new AObjectS530S0100000_53(this, 12));
            LiveServiceProviderManager.LIZ(IHostLiveByteCast.class, new AObjectS530S0100000_53(this, 13));
            LiveServiceProviderManager.LIZ(IMiddlewareHostLiveByteCast.class, new AObjectS530S0100000_53(this, 13));
            LiveServiceProviderManager.LIZ(IBcmSearchTrack.class, new AObjectS530S0100000_53(this, 14));
            LiveServiceProviderManager.LIZ(IHostMarketing.class, new AObjectS530S0100000_53(this, 15));
            LiveServiceProviderManager.LIZ(InterfaceC1742480vKt.class, new AObjectS530S0100000_53(this, 16));
            LiveServiceProviderManager.LIZ(IHostCheckLive.class, new AObjectS530S0100000_53(this, 17));
            LiveServiceProviderManager.LIZ(IMiddlewareHostGameCP.class, new AObjectS530S0100000_53(this, 12));
            LiveServiceProviderManager.LIZ(IHostMiniAppCard.class, new AObjectS530S0100000_53(this, 18));
            LiveServiceProviderManager.LIZ(IHostMultiDeviceResume.class, new AObjectS530S0100000_53(this, 19));
        } else {
            this.LIZ = new C18B4();
            this.LIZIZ = new C19RB();
            this.LIZJ = new C1289980jZ3();
            this.LIZLLL = new C19883012k5();
            this.LJ = new C937160aNz();
            this.LJFF = new C2270591DnK();
            this.LJI = new LiveHostApp();
            this.LJII = new C20691215r9();
            this.LJIIIIZZ = new C2329471G0g();
            this.LJIIIZ = new C20608915ds();
            this.LJIIJ = new C1IOG();
            this.LJIIJJI = new C1476150oPK();
            this.LJIIL = new C18S6();
            this.LJIILIIL = new C1420660mxp();
            this.LJIILJJIL = new C1885750z3y();
            this.LJIILL = ((ILiveInnerService) C937420aOP.LIZIZ(ILiveInnerService.class)).getFeedUrlService();
            this.LJIILLIIL = new LiveHostEmoji();
            this.LJIJJ = C928880aAd.LIZ.LIZ();
            this.LJIIZILJ = new C2219191Bmc();
            this.LJIJ = new C2219271Bmk();
            this.LJIJI = new C2219311Bmo();
            this.LJIJJLI = new C1288330jWO();
            this.LJIL = new LiveHostPerformanceHelper();
            this.LJJ = new C20518415Al();
            this.LJJI = new C2394931IiO();
            this.LJJIFFI = new LiveHostSocial();
            this.LJJII = new LiveHostLocalLife();
            this.LJJIII = new C19643511mY();
            this.LJJIIJ = new HostLiveByteCast();
            this.LJJIIJZLJL = new BcmSearchTracker();
            this.LJJIIZ = new C1HIM();
            this.LJJIIZI = new LiveHostMarketingProvider();
            this.LJJIJ = new C1742470vKs();
            InterfaceC303960Bp1 interfaceC303960Bp1 = new InterfaceC303960Bp1() { // from class: X.1IiQ
                @Override // X.InterfaceC303960Bp1
                public final void setPpeEnv(String env) {
                    Intrinsics.checkNotNullParameter(env, "env");
                }
            };
            this.LJJIJIIJIL = LiveOuterService.LLLLLLIL().LLILZIL();
            this.LJJIJIL = new C11GT();
            this.LJJIJL = new HostMultiDeviceResume();
            C937420aOP.LIZ(IHostAction.class, action());
            C937420aOP.LIZ(IHostContext.class, appContext());
            C937420aOP.LIZ(InterfaceC936960aNf.class, monitor());
            C937420aOP.LIZ(IHostNetwork.class, network());
            C937420aOP.LIZ(IHostLog.class, log());
            C937420aOP.LIZ(InterfaceC1604770rkm.class, LJJII());
            C937420aOP.LIZ(IHostApp.class, LJ());
            if (this.LJFF == null) {
                C2270591DnK c2270591DnK = new C2270591DnK();
                this.LJFF = c2270591DnK;
                C937420aOP.LIZ(IHostPlugin.class, c2270591DnK);
            }
            C937420aOP.LIZ(IHostPlugin.class, this.LJFF);
            C937420aOP.LIZ(InterfaceC1429040nBL.class, LJIILLIIL());
            C937420aOP.LIZ(IMiddlewareHostAction.class, action());
            C937420aOP.LIZ(IMiddleWareHostContext.class, appContext());
            C937420aOP.LIZ(IMiddlewareHostNetwork.class, network());
            C937420aOP.LIZ(InterfaceC1604770rkm.class, LJJII());
            C937420aOP.LIZ(IMiddlewareHostApp.class, LJ());
            C1G94.LJI = System.currentTimeMillis();
            C937420aOP.LIZ(IHostCommerceServiceLive.class, LJJIIJZLJL());
            C937420aOP.LIZ(IMiddlewareHostCommerceServiceLive.class, LJJIIJZLJL());
            C1G94.LJII = System.currentTimeMillis();
            C937420aOP.LIZ(IHostShare.class, share());
            if (this.LJIIIIZZ == null) {
                C2329471G0g c2329471G0g = new C2329471G0g();
                this.LJIIIIZZ = c2329471G0g;
                C937420aOP.LIZ(IHostProfile.class, c2329471G0g);
            }
            C937420aOP.LIZ(IHostProfile.class, this.LJIIIIZZ);
            C937420aOP.LIZ(InterfaceC940870aTy.class, config());
            C937420aOP.LIZ(InterfaceC1449080nhf.class, config());
            C937420aOP.LIZ(IHostVerify.class, LJIIIIZZ());
            C937420aOP.LIZ(IMiddlewareHostVerify.class, LJIIIIZZ());
            C937420aOP.LIZ(IHostOCRApiProxy.class, this.LJIIZILJ);
            C937420aOP.LIZ(IHostOCRPreloadApiProxy.class, this.LJIJ);
            C937420aOP.LIZ(IHostAliYunVerifyProxy.class, this.LJIJI);
            C937420aOP.LIZ(IHostEmoji.class, LJJIIZ());
            C937420aOP.LIZ(IMiddleWareHostEmoji.class, LJJIIZ());
            if (this.LJIIJ == null) {
                C1IOG c1iog = new C1IOG();
                this.LJIIJ = c1iog;
                C937420aOP.LIZ(IHostWallet.class, c1iog);
            }
            C937420aOP.LIZ(IHostWallet.class, this.LJIIJ);
            C937420aOP.LIZ(IHostLiveAd.class, LJIILIIL());
            C937420aOP.LIZ(IHostBusiness.class, LJIIL());
            C937420aOP.LIZ(IMiddlewareHostBusiness.class, LJIIL());
            C937420aOP.LIZ(C1G9C.class, this.LJJI);
            C937420aOP.LIZ(IHostSocial.class, this.LJJIFFI);
            C937420aOP.LIZ(IMiddlewareHostSocial.class, this.LJJIFFI);
            if (this.LJJII == null) {
                LiveHostLocalLife liveHostLocalLife = new LiveHostLocalLife();
                this.LJJII = liveHostLocalLife;
                C937420aOP.LIZ(IHostLiveLocalLife.class, liveHostLocalLife);
            }
            C937420aOP.LIZ(IHostLiveLocalLife.class, this.LJJII);
            C937420aOP.LIZ(IHostGameCP.class, LJJIIZI());
            C937420aOP.LIZ(IMiddlewareHostGameCP.class, LJJIIZI());
            C937420aOP.LIZ(IHostLiveByteCast.class, this.LJJIIJ);
            C937420aOP.LIZ(IMiddlewareHostLiveByteCast.class, this.LJJIIJ);
            C937420aOP.LIZ(IBcmSearchTrack.class, this.LJJIIJZLJL);
            C937420aOP.LIZ(IHostMarketing.class, this.LJJIIZI);
            C937420aOP.LIZ(InterfaceC1742480vKt.class, this.LJJIJ);
            C937420aOP.LIZ(InterfaceC303960Bp1.class, interfaceC303960Bp1);
            C937420aOP.LIZ(IHostCheckLive.class, LJIIJJI());
            C937420aOP.LIZ(IHostMiniAppCard.class, this.LJJIJIL);
            C937420aOP.LIZ(IHostMultiDeviceResume.class, this.LJJIJL);
        }
        liveInitAssistant.markTimeEnd("host_service_init_duration");
    }
}
