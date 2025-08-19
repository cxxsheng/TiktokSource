package X;

import android.app.Application;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.android.ugc.aweme.aigc.IAIGCMobService;
import com.ss.android.ugc.aweme.draft.AIGCDraftServiceImpl;
import com.ss.android.ugc.aweme.inspire.IRecordInspireDetailService;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.memories.MemoriesComposerBridgeService;
import com.ss.android.ugc.aweme.port.in.IABTestService;
import com.ss.android.ugc.aweme.port.in.IAVShootMobService;
import com.ss.android.ugc.aweme.port.in.ICreativeMvTemplateService;
import com.ss.android.ugc.aweme.port.in.IHashTagService;
import com.ss.android.ugc.aweme.port.in.ILocationService;
import com.ss.android.ugc.aweme.port.in.IPoiService;
import com.ss.android.ugc.aweme.port.in.IPublishService;
import com.ss.android.ugc.aweme.property.AVPreferences;
import com.ss.android.ugc.aweme.property.VESDKABManager;
import com.ss.android.ugc.aweme.services.IAVServiceProxy;
import com.ss.android.ugc.aweme.services.binding.IMaterialBindingService;
import com.ss.android.ugc.aweme.services.composer.IMainComposerService;
import com.ss.android.ugc.aweme.services.recording.IRecordPageFragmentService;
import com.ss.android.ugc.aweme.services.video.IVideoConfigService;
import com.ss.android.ugc.aweme.servicimpl.FlavorHookServiceDefaultHolder;
import com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueServiceImpl;
import com.ss.android.ugc.aweme.tools.draft.security.CreationXBizServiceImpl;
import com.ss.android.ugc.aweme.tools.draft.service.DraftServiceOld;
import com.ss.android.ugc.aweme.tools.draft.service.InfiniDraftService;
import com.ss.android.ugc.gamora.editor.effectsticker.utils.AppCoverGenericTemplateService;
import com.ss.android.ugc.gamora.editor.effectsticker.utils.AppGenericTemplateService;
import com.ss.android.ugc.gamora.editor.effectsticker.utils.CreativeEffectImageTemplateService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tsz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C765060Tsz implements InterfaceC765020Tsv {
    public final Application LIZ;
    public final InterfaceC765210TtE LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;
    public final Lazy LJIIIZ;
    public final Lazy LJIIJ;
    public final Lazy LJIIJJI;
    public final Lazy LJIIL;
    public final Lazy LJIILIIL;
    public final Lazy LJIILJJIL;
    public final Lazy LJIILL;
    public final Lazy LJIILLIIL;
    public final Lazy LJIIZILJ;
    public final Lazy LJIJ;
    public final Lazy LJIJI;
    public final Lazy LJIJJ;
    public final Lazy LJIJJLI;
    public final Lazy LJIL;
    public final Lazy LJJ;
    public final Lazy LJJI;
    public final Lazy LJJIFFI;
    public final Lazy LJJII;
    public final Lazy LJJIII;
    public final Lazy LJJIIJ;
    public final Lazy LJJIIJZLJL;
    public final Lazy LJJIIZ;
    public final Lazy LJJIIZI;
    public final Lazy LJJIJ;
    public final Lazy LJJIJIIJI;
    public final Lazy LJJIJIIJIL;
    public final Lazy LJJIJIL;
    public final Lazy LJJIJL;
    public final Lazy LJJIJLIJ;
    public final Lazy LJJIL;
    public final Lazy LJJIZ;
    public final Lazy LJJJ;
    public final Lazy LJJJI;
    public final Lazy LJJJIL;
    public final Lazy LJJJJ;
    public final Lazy LJJJJI;
    public final Lazy LJJJJIZL;
    public final Lazy LJJJJJ;
    public final Lazy LJJJJJL;
    public final Lazy LJJJJL;
    public final Lazy LJJJJLI;
    public final Lazy LJJJJLL;
    public final Lazy LJJJJZ;
    public final Lazy LJJJJZI;
    public final Lazy LJJJLIIL;
    public final Lazy LJJJLL;
    public final Lazy LJJJLZIJ;
    public final Lazy LJJJZ;
    public final Lazy LJJL;
    public final Lazy LJJLI;
    public final Lazy LJJLIIIIJ;
    public final Lazy LJJLIIIJ;
    public final Lazy LJJLIIIJILLIZJL;
    public final Lazy LJJLIIIJJI;
    public final Lazy LJJLIIIJJIZ;
    public final Lazy LJJLIIIJL;
    public final Lazy LJJLIIIJLJLI;
    public final Lazy LJJLIIIJLLLLLLLZ;
    public final Lazy LJJLIIJ;
    public final C1080060e6T LJJLIL;
    public final Lazy LJJLJ;
    public final Lazy LJJLJLI;
    public final Lazy LJJLL;
    public final Lazy LJJZ;

    @Override // X.InterfaceC765020Tsv
    public final C505780Jll LJII() {
        return C505780Jll.LIZIZ;
    }

    @Override // X.InterfaceC765020Tsv
    public final void LJIIJ() {
        AppCoverGenericTemplateService appCoverGenericTemplateService = AppCoverGenericTemplateService.LIZ;
    }

    @Override // X.InterfaceC765020Tsv
    public final C0JYD LJIILL() {
        return C0JYD.LIZIZ;
    }

    @Override // X.InterfaceC765020Tsv
    public final void LJIJ() {
        CreationXBizServiceImpl creationXBizServiceImpl = CreationXBizServiceImpl.LIZ;
    }

    @Override // X.InterfaceC765020Tsv
    public final InfiniDraftService LJIJI() {
        return InfiniDraftService.LIZ;
    }

    @Override // X.InterfaceC765020Tsv
    public final void LJJIIZ() {
        DraftServiceOld draftServiceOld = DraftServiceOld.LIZ;
    }

    @Override // X.InterfaceC765020Tsv
    public final void LJJIJIIJI() {
    }

    @Override // X.InterfaceC765020Tsv
    public final void LJJIZ() {
    }

    @Override // X.InterfaceC765020Tsv
    public final void LJJJLZIJ() {
        AppGenericTemplateService appGenericTemplateService = AppGenericTemplateService.LIZ;
    }

    @Override // X.InterfaceC765020Tsv
    public final void LJJJZ() {
    }

    @Override // X.InterfaceC765020Tsv
    public final void LJJLIIIJJI() {
        AIGCDraftServiceImpl aIGCDraftServiceImpl = AIGCDraftServiceImpl.LIZ;
    }

    @Override // X.InterfaceC765020Tsv
    public final void LJJLIIIJL() {
    }

    @Override // X.InterfaceC765020Tsv
    public final void LJJLIIIJLLLLLLLZ() {
    }

    @Override // X.InterfaceC765020Tsv
    public final void LJJLIIJ() {
        MemoriesComposerBridgeService memoriesComposerBridgeService = MemoriesComposerBridgeService.LIZ;
    }

    @Override // X.InterfaceC765020Tsv
    public final AICreationQueueServiceImpl LJJLIL() {
        return AICreationQueueServiceImpl.LIZ;
    }

    @Override // X.InterfaceC765020Tsv
    public final C0JXM LJJLJ() {
        return C0JXM.LIZIZ;
    }

    @Override // X.InterfaceC765020Tsv
    public final void LJJLL() {
    }

    @Override // X.InterfaceC765020Tsv
    public final C1080060e6T LJJZ() {
        return this.LJJLIL;
    }

    @Override // X.InterfaceC765020Tsv
    public final C0TMX LJLLILLLL() {
        return C0TMX.LIZIZ;
    }

    @Override // X.InterfaceC765020Tsv
    public final C2249161Ctr LJI() {
        return new C2249161Ctr();
    }

    @Override // X.InterfaceC765020Tsv
    public final CreativeEffectImageTemplateService LJLLI() {
        return new CreativeEffectImageTemplateService();
    }

    @Override // X.InterfaceC765020Tsv
    public final InterfaceC757810ThI LIZ() {
        return (InterfaceC757810ThI) this.LJ.getValue();
    }

    @Override // X.InterfaceC765020Tsv
    public final InterfaceC697730RIi LIZIZ() {
        return (InterfaceC697730RIi) this.LJJIII.getValue();
    }

    @Override // X.InterfaceC765020Tsv
    public final InterfaceC678670Qcw LIZJ() {
        return (InterfaceC678670Qcw) this.LJJJLZIJ.getValue();
    }

    @Override // X.InterfaceC765020Tsv
    public final IABTestService LIZLLL() {
        IABTestService aBService = LJLLL().getABService();
        Intrinsics.checkNotNullExpressionValue(aBService, "getABService(...)");
        return aBService;
    }

    @Override // X.InterfaceC765020Tsv
    public final C0L9Y LJ() {
        return (C0L9Y) this.LJJII.getValue();
    }

    @Override // X.InterfaceC765020Tsv
    public final C0RXL LJFF() {
        return (C0RXL) this.LJJJLL.getValue();
    }

    @Override // X.InterfaceC765020Tsv
    public final InterfaceC417600GIx LJIIIIZZ() {
        return (InterfaceC417600GIx) this.LJIJJLI.getValue();
    }

    @Override // X.InterfaceC765020Tsv
    public final C0GP8 LJIIIZ() {
        return (C0GP8) this.LJJI.getValue();
    }

    @Override // X.InterfaceC765020Tsv
    public final C0TKB LJIIJJI() {
        return (C0TKB) this.LJJJI.getValue();
    }

    @Override // X.InterfaceC765020Tsv
    public final InterfaceC755700Tdt LJIIL() {
        return (InterfaceC755700Tdt) this.LJJLIIIIJ.getValue();
    }

    @Override // X.InterfaceC765020Tsv
    public final IMainComposerService LJIILIIL() {
        IMainComposerService shareDependService = LJLLL().getShareDependService();
        Intrinsics.checkNotNullExpressionValue(shareDependService, "getShareDependService(...)");
        return shareDependService;
    }

    @Override // X.InterfaceC765020Tsv
    public final C0RIT LJIILJJIL() {
        return (C0RIT) this.LJIIL.getValue();
    }

    @Override // X.InterfaceC765020Tsv
    public final C0RZS LJIILLIIL() {
        return (C0RZS) this.LJJIJL.getValue();
    }

    @Override // X.InterfaceC765020Tsv
    public final InterfaceC744470T2c LJIIZILJ() {
        return (InterfaceC744470T2c) this.LJJJ.getValue();
    }

    @Override // X.InterfaceC765020Tsv
    public final IVideoConfigService LJIJJ() {
        return (IVideoConfigService) this.LJII.getValue();
    }

    @Override // X.InterfaceC765020Tsv
    public final AVPreferences LJIJJLI() {
        return (AVPreferences) this.LIZLLL.getValue();
    }

    @Override // X.InterfaceC765020Tsv
    public final IMaterialBindingService LJIL() {
        return (IMaterialBindingService) this.LJJLIIIJL.getValue();
    }

    @Override // X.InterfaceC765020Tsv
    public final C0TQ5 LJJ() {
        return (C0TQ5) this.LJJJJ.getValue();
    }

    @Override // X.InterfaceC765020Tsv
    public final InterfaceC1389440m9T LJJI() {
        return (InterfaceC1389440m9T) this.LJJIFFI.getValue();
    }

    @Override // X.InterfaceC765020Tsv
    public final IRecordPageFragmentService LJJIFFI() {
        return (IRecordPageFragmentService) this.LJJIZ.getValue();
    }

    @Override // X.InterfaceC765020Tsv
    public final InterfaceC709140Rkz LJJII() {
        return (InterfaceC709140Rkz) this.LJIIIIZZ.getValue();
    }

    @Override // X.InterfaceC765020Tsv
    public final InterfaceC810702zO LJJIII() {
        return (InterfaceC810702zO) this.LJJLIIIJLJLI.getValue();
    }

    @Override // X.InterfaceC765020Tsv
    public final InterfaceC753170TZo LJJIIJ() {
        return (InterfaceC753170TZo) this.LJJLI.getValue();
    }

    @Override // X.InterfaceC765020Tsv
    public final InterfaceC521040KOt LJJIIJZLJL() {
        return (InterfaceC521040KOt) this.LJJLIIIJJI.getValue();
    }

    @Override // X.InterfaceC765020Tsv
    public final InterfaceC727070SXe LJJIIZI() {
        return (InterfaceC727070SXe) this.LJJJJIZL.getValue();
    }

    @Override // X.InterfaceC765020Tsv
    public final C0T60 LJJIJ() {
        return (C0T60) this.LJJLL.getValue();
    }

    @Override // X.InterfaceC765020Tsv
    public final C0G9Z LJJIJIIJIL() {
        return (C0G9Z) this.LJIL.getValue();
    }

    @Override // X.InterfaceC765020Tsv
    public final InterfaceC1027630cju LJJIJIL() {
        return (InterfaceC1027630cju) this.LJJIIZ.getValue();
    }

    @Override // X.InterfaceC765020Tsv
    public final InterfaceC730080Sdf LJJIJL() {
        return (InterfaceC730080Sdf) this.LJJIIZI.getValue();
    }

    @Override // X.InterfaceC765020Tsv
    public final C0JX4 LJJIJLIJ() {
        return (C0JX4) this.LJJLIIIJILLIZJL.getValue();
    }

    @Override // X.InterfaceC765020Tsv
    public final InterfaceC712150Rpq LJJIL() {
        return (InterfaceC712150Rpq) this.LJJJJI.getValue();
    }

    @Override // X.InterfaceC765020Tsv
    public final IVideoConfigService LJJJ() {
        return (IVideoConfigService) this.LJI.getValue();
    }

    @Override // X.InterfaceC765020Tsv
    public final InterfaceC416310GDy LJJJI() {
        return (InterfaceC416310GDy) this.LJIJJ.getValue();
    }

    @Override // X.InterfaceC765020Tsv
    public final InterfaceC699490RPc LJJJIL() {
        return (InterfaceC699490RPc) this.LJIIZILJ.getValue();
    }

    @Override // X.InterfaceC765020Tsv
    public final InterfaceC688640Qt1 LJJJJ() {
        return (InterfaceC688640Qt1) this.LJJJIL.getValue();
    }

    @Override // X.InterfaceC765020Tsv
    public final InterfaceC720600S8h LJJJJI() {
        return (InterfaceC720600S8h) this.LJJLIIJ.getValue();
    }

    @Override // X.InterfaceC765020Tsv
    public final IPublishService LJJJJIZL() {
        IPublishService publishService = LJLLL().getPublishService();
        Intrinsics.checkNotNullExpressionValue(publishService, "getPublishService(...)");
        return publishService;
    }

    @Override // X.InterfaceC765020Tsv
    public final InterfaceC701680RXn LJJJJJ() {
        return (InterfaceC701680RXn) this.LJJIJ.getValue();
    }

    @Override // X.InterfaceC765020Tsv
    public final C0RIT LJJJJJL() {
        return (C0RIT) this.LJIILIIL.getValue();
    }

    @Override // X.InterfaceC765020Tsv
    public final InterfaceC1368710lc2 LJJJJL() {
        return (InterfaceC1368710lc2) this.LJJLJLI.getValue();
    }

    @Override // X.InterfaceC765020Tsv
    public final IRecordInspireDetailService LJJJJLI() {
        return (IRecordInspireDetailService) this.LJJIJLIJ.getValue();
    }

    @Override // X.InterfaceC765020Tsv
    public final InterfaceC515410K3c LJJJJLL() {
        return (InterfaceC515410K3c) this.LJJJJLL.getValue();
    }

    @Override // X.InterfaceC765020Tsv
    public final InterfaceC420540GUf LJJJJZ() {
        return (InterfaceC420540GUf) this.LJJJJZ.getValue();
    }

    @Override // X.InterfaceC765020Tsv
    public final InterfaceC419410GPw LJJJJZI() {
        return (InterfaceC419410GPw) this.LJJ.getValue();
    }

    @Override // X.InterfaceC765020Tsv
    public final InterfaceC721330SBc LJJJLIIL() {
        return (InterfaceC721330SBc) this.LJIJ.getValue();
    }

    @Override // X.InterfaceC765020Tsv
    public final InterfaceC748180TGj LJJJLL() {
        return (InterfaceC748180TGj) this.LJJIL.getValue();
    }

    @Override // X.InterfaceC765020Tsv
    public final InterfaceC676180QXl LJJL() {
        return (InterfaceC676180QXl) this.LJJJJJL.getValue();
    }

    @Override // X.InterfaceC765020Tsv
    public final C0SDN LJJLI() {
        return (C0SDN) this.LJJJJJ.getValue();
    }

    @Override // X.InterfaceC765020Tsv
    public final InterfaceC515450K3g LJJLIIIIJ() {
        return (InterfaceC515450K3g) this.LJJJJLI.getValue();
    }

    @Override // X.InterfaceC765020Tsv
    public final C0RGE LJJLIIIJ() {
        return (C0RGE) this.LJIILLIIL.getValue();
    }

    @Override // X.InterfaceC765020Tsv
    public final C0TLO LJJLIIIJILLIZJL() {
        C0TLO aVConverter = LJLLL().getAVConverter();
        Intrinsics.checkNotNullExpressionValue(aVConverter, "getAVConverter(...)");
        return aVConverter;
    }

    @Override // X.InterfaceC765020Tsv
    public final IAIGCMobService LJJLIIIJJIZ() {
        return (IAIGCMobService) this.LJIJI.getValue();
    }

    @Override // X.InterfaceC765020Tsv
    public final C0RSX LJJLIIIJLJLI() {
        return (C0RSX) this.LJJJJZI.getValue();
    }

    @Override // X.InterfaceC765020Tsv
    public final InterfaceC765520Ttj LJJLJLI() {
        return (InterfaceC765520Ttj) this.LJJZ.getValue();
    }

    @Override // X.InterfaceC765020Tsv
    public final C0RIT LJJZZI() {
        return (C0RIT) this.LJIIJJI.getValue();
    }

    @Override // X.InterfaceC765020Tsv
    public final InterfaceC1370090leG LJJZZIII() {
        return (InterfaceC1370090leG) this.LJJIJIIJI.getValue();
    }

    @Override // X.InterfaceC765020Tsv
    public final InterfaceC674470QQw LJL() {
        return (InterfaceC674470QQw) this.LJJLIIIJJIZ.getValue();
    }

    @Override // X.InterfaceC765020Tsv
    public final InterfaceC432340Gqb LJLI() {
        return (InterfaceC432340Gqb) this.LIZJ.getValue();
    }

    @Override // X.InterfaceC765020Tsv
    public final InterfaceC699710RPy LJLIIIL() {
        LJJIII().LIZ().LIZIZ();
        return FlavorHookServiceDefaultHolder.LIZ;
    }

    @Override // X.InterfaceC765020Tsv
    public final InterfaceC698680RLz LJLIIL() {
        return (InterfaceC698680RLz) this.LJJJJL.getValue();
    }

    @Override // X.InterfaceC765020Tsv
    public final C1FSG LJLIL() {
        return (C1FSG) this.LJJL.getValue();
    }

    @Override // X.InterfaceC765020Tsv
    public final InterfaceC765170TtA LJLILLLLZI() {
        return (InterfaceC765170TtA) this.LJJJLIIL.getValue();
    }

    @Override // X.InterfaceC765020Tsv
    public final C0QNW LJLJI() {
        C0QNW aVPluginService = LJLLL().getAVPluginService();
        Intrinsics.checkNotNullExpressionValue(aVPluginService, "getAVPluginService(...)");
        return aVPluginService;
    }

    @Override // X.InterfaceC765020Tsv
    public final VESDKABManager LJLJJI() {
        return (VESDKABManager) this.LJIIJ.getValue();
    }

    @Override // X.InterfaceC765020Tsv
    public final InterfaceC770570U4m LJLJJL() {
        return (InterfaceC770570U4m) this.LJJIJIL.getValue();
    }

    @Override // X.InterfaceC765020Tsv
    public final InterfaceC698510RLi LJLJJLL() {
        return (InterfaceC698510RLi) this.LJJIJIIJIL.getValue();
    }

    @Override // X.InterfaceC765020Tsv
    public final ICreativeMvTemplateService LJLJL() {
        return (ICreativeMvTemplateService) this.LJJLIIIJ.getValue();
    }

    @Override // X.InterfaceC765020Tsv
    public final C0RIT LJLJLJ() {
        return (C0RIT) this.LJIILJJIL.getValue();
    }

    @Override // X.InterfaceC765020Tsv
    public final C1AOH LJLJLLL() {
        return (C1AOH) this.LJIILL.getValue();
    }

    @Override // X.InterfaceC765020Tsv
    public final InterfaceC427040Gi3 LJLL() {
        return (InterfaceC427040Gi3) this.LJJIIJZLJL.getValue();
    }

    @Override // X.InterfaceC765020Tsv
    public final C0R0Z LJLLJ() {
        return (C0R0Z) this.LJJJZ.getValue();
    }

    public final IAVServiceProxy LJLLL() {
        return (IAVServiceProxy) this.LJJLIIIJLLLLLLLZ.getValue();
    }

    @Override // X.InterfaceC765020Tsv
    public final InterfaceC497690JWy getAccountService() {
        InterfaceC497690JWy accountService = LJLLL().getAccountService();
        Intrinsics.checkNotNullExpressionValue(accountService, "getAccountService(...)");
        return accountService;
    }

    @Override // X.InterfaceC765020Tsv
    public final InterfaceC23585095w getAppUpdateService() {
        InterfaceC23585095w appUpdateService = LJLLL().getAppUpdateService();
        Intrinsics.checkNotNullExpressionValue(appUpdateService, "getAppUpdateService(...)");
        return appUpdateService;
    }

    @Override // X.InterfaceC765020Tsv
    public final InterfaceC765180TtB getApplicationService() {
        InterfaceC765180TtB applicationService = LJLLL().getApplicationService();
        Intrinsics.checkNotNullExpressionValue(applicationService, "getApplicationService(...)");
        return applicationService;
    }

    @Override // X.InterfaceC765020Tsv
    public final InterfaceC765190TtC getBridgeService() {
        InterfaceC765190TtC bridgeService = LJLLL().getBridgeService();
        Intrinsics.checkNotNullExpressionValue(bridgeService, "getBridgeService(...)");
        return bridgeService;
    }

    @Override // X.InterfaceC765020Tsv
    public final InterfaceC751640TTr getBusinessGoodsService() {
        InterfaceC751640TTr businessGoodsService = LJLLL().getBusinessGoodsService();
        Intrinsics.checkNotNullExpressionValue(businessGoodsService, "getBusinessGoodsService(...)");
        return businessGoodsService;
    }

    @Override // X.InterfaceC765020Tsv
    public final InterfaceC769990U2g getChallengeService() {
        InterfaceC769990U2g dmtChallengeService = LJLLL().getDmtChallengeService();
        Intrinsics.checkNotNullExpressionValue(dmtChallengeService, "getDmtChallengeService(...)");
        return dmtChallengeService;
    }

    @Override // X.InterfaceC765020Tsv
    public final InterfaceC497700JWz getCommerceService() {
        InterfaceC497700JWz commerceService = LJLLL().getCommerceService();
        Intrinsics.checkNotNullExpressionValue(commerceService, "getCommerceService(...)");
        return commerceService;
    }

    @Override // X.InterfaceC765020Tsv
    public final InterfaceC533430KpG getCookieService() {
        InterfaceC533430KpG cookieService = LJLLL().getCookieService();
        Intrinsics.checkNotNullExpressionValue(cookieService, "getCookieService(...)");
        return cookieService;
    }

    @Override // X.InterfaceC765020Tsv
    public final InterfaceC527140Kf7 getDecompressService() {
        InterfaceC527140Kf7 decompressService = LJLLL().getDecompressService();
        Intrinsics.checkNotNullExpressionValue(decompressService, "getDecompressService(...)");
        return decompressService;
    }

    @Override // X.InterfaceC765020Tsv
    public final IHashTagService getHashTagService() {
        IHashTagService hashTagService = LJLLL().getHashTagService();
        Intrinsics.checkNotNullExpressionValue(hashTagService, "getHashTagService(...)");
        return hashTagService;
    }

    @Override // X.InterfaceC765020Tsv
    public final InterfaceC1385530m3A getHybridService() {
        return (InterfaceC1385530m3A) this.LJFF.getValue();
    }

    @Override // X.InterfaceC765020Tsv
    public final InterfaceC410930FxA getIStickerPropService() {
        InterfaceC410930FxA iStickerPropService = LJLLL().getIStickerPropService();
        Intrinsics.checkNotNullExpressionValue(iStickerPropService, "getIStickerPropService(...)");
        return iStickerPropService;
    }

    @Override // X.InterfaceC765020Tsv
    public final InterfaceC688470Qsk getLiveService() {
        return LJLLL().getLiveService();
    }

    @Override // X.InterfaceC765020Tsv
    public final InterfaceC765030Tsw getLocalHashTagService() {
        InterfaceC765030Tsw localHashTagService = LJLLL().getLocalHashTagService();
        Intrinsics.checkNotNullExpressionValue(localHashTagService, "getLocalHashTagService(...)");
        return localHashTagService;
    }

    @Override // X.InterfaceC765020Tsv
    public final ILocationService getLocationService() {
        ILocationService locationService = LJLLL().getLocationService();
        Intrinsics.checkNotNullExpressionValue(locationService, "getLocationService(...)");
        return locationService;
    }

    @Override // X.InterfaceC765020Tsv
    public final InterfaceC763110Tpq getNationalTaskService() {
        return LJLLL().getNationalTaskService();
    }

    @Override // X.InterfaceC765020Tsv
    public final InterfaceC702730Rae getPerformanceService() {
        InterfaceC702730Rae performanceService = LJLLL().getPerformanceService();
        Intrinsics.checkNotNullExpressionValue(performanceService, "getPerformanceService(...)");
        return performanceService;
    }

    @Override // X.InterfaceC765020Tsv
    public final IPoiService getPoiService() {
        IPoiService poiService = LJLLL().getPoiService();
        Intrinsics.checkNotNullExpressionValue(poiService, "getPoiService(...)");
        return poiService;
    }

    @Override // X.InterfaceC765020Tsv
    public final C0S2O getPublishService() {
        return (C0S2O) this.LJJIIJ.getValue();
    }

    @Override // X.InterfaceC765020Tsv
    public final InterfaceC765040Tsx getSettingService() {
        InterfaceC765040Tsx settingService = LJLLL().getSettingService();
        Intrinsics.checkNotNullExpressionValue(settingService, "getSettingService(...)");
        return settingService;
    }

    @Override // X.InterfaceC765020Tsv
    public final IAVShootMobService getShootMobService() {
        IAVShootMobService shootMobService = LJLLL().getShootMobService();
        Intrinsics.checkNotNullExpressionValue(shootMobService, "getShootMobService(...)");
        return shootMobService;
    }

    @Override // X.InterfaceC765020Tsv
    public final InterfaceC695210R8q getSmartHarService() {
        InterfaceC695210R8q smartHarService = LJLLL().getSmartHarService();
        Intrinsics.checkNotNullExpressionValue(smartHarService, "getSmartHarService(...)");
        return smartHarService;
    }

    @Override // X.InterfaceC765020Tsv
    public final C0S9E getSpService() {
        C0S9E spService = LJLLL().getSpService();
        Intrinsics.checkNotNullExpressionValue(spService, "getSpService(...)");
        return spService;
    }

    @Override // X.InterfaceC765020Tsv
    public final InterfaceC524570Kay getStoryPublishService() {
        InterfaceC524570Kay storyPublishService = LJLLL().getStoryPublishService();
        Intrinsics.checkNotNullExpressionValue(storyPublishService, "getStoryPublishService(...)");
        return storyPublishService;
    }

    @Override // X.InterfaceC765020Tsv
    public final InterfaceC758920Tj5 getSummonFriendService() {
        InterfaceC758920Tj5 summonFriendService = LJLLL().getSummonFriendService();
        Intrinsics.checkNotNullExpressionValue(summonFriendService, "getSummonFriendService(...)");
        return summonFriendService;
    }

    @Override // X.InterfaceC765020Tsv
    public final InterfaceC765050Tsy getToolsComponentService() {
        InterfaceC765050Tsy toolsComponentService = LJLLL().getToolsComponentService();
        Intrinsics.checkNotNullExpressionValue(toolsComponentService, "getToolsComponentService(...)");
        return toolsComponentService;
    }

    @Override // X.InterfaceC765020Tsv
    public final InterfaceC699510RPe getUiService() {
        InterfaceC699510RPe uiService = LJLLL().getUiService();
        Intrinsics.checkNotNullExpressionValue(uiService, "getUiService(...)");
        return uiService;
    }

    public C765060Tsz(Application application, C765200TtD initializer) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(initializer, "initializer");
        this.LIZ = application;
        this.LIZIZ = initializer;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(38));
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS316S0000000_18.get$arr$(36));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 10));
        this.LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(54));
        this.LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(64));
        this.LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(55));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(68));
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(34));
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 11));
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(53));
        this.LJIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(57));
        this.LJIILIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(164));
        this.LJIILJJIL = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(167));
        this.LJIILL = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(35));
        this.LJIILLIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(59));
        this.LJIIZILJ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(61));
        this.LJIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(26));
        this.LJIJI = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(186));
        this.LJIJJ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(189));
        this.LJIJJLI = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(188));
        this.LJIL = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(BuildConfig.VERSION_CODE));
        this.LJJ = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(84));
        this.LJJI = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(187));
        this.LJJIFFI = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(33));
        this.LJJII = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(66));
        this.LJJIII = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(60));
        this.LJJIIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(62));
        this.LJJIIJZLJL = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(193));
        this.LJJIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(51));
        this.LJJIIZI = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(196));
        this.LJJIJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS316S0000000_18.get$arr$(40));
        this.LJJIJIIJI = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(52));
        this.LJJIJIIJIL = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(162));
        this.LJJIJIL = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(47));
        this.LJJIJL = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(161));
        this.LJJIJLIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(195));
        this.LJJIL = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(166));
        this.LJJIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(63));
        this.LJJJ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(44));
        this.LJJJI = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(45));
        this.LJJJIL = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(159));
        this.LJJJJ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(42));
        this.LJJJJI = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(23));
        this.LJJJJIZL = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(21));
        this.LJJJJJ = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(22));
        this.LJJJJJL = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(46));
        this.LJJJJL = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(49));
        this.LJJJJLI = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(158));
        this.LJJJJLL = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(48));
        this.LJJJJZ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(50));
        this.LJJJJZI = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(43));
        this.LJJJLIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(191));
        this.LJJJLL = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(25));
        this.LJJJLZIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(157));
        this.LJJJZ = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(165));
        this.LJJL = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(39));
        this.LJJLI = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(192));
        this.LJJLIIIIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(41));
        this.LJJLIIIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(BalanceExecutionNormalLow.ID));
        this.LJJLIIIJILLIZJL = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(110));
        this.LJJLIIIJJI = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(111));
        this.LJJLIIIJJIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(163));
        this.LJJLIIIJL = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(37));
        this.LJJLIIIJLJLI = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(195));
        this.LJJLIIIJLLLLLLLZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(194));
        this.LJJLIIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(24));
        this.LJJLIL = C1080060e6T.LIZ;
        this.LJJLJ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(56));
        this.LJJLJLI = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(67));
        this.LJJLL = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(58));
        this.LJJZ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(65));
    }
}
