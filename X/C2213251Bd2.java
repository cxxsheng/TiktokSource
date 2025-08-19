package X;

import com.bytedance.iac.iacGen.api.IaC;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Bd2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2213251Bd2 {
    public static final String LIZ;

    static {
        String packageName;
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        if (!appContextManager.isPreinstall()) {
            packageName = appContextManager.getApplicationContext().getPackageName();
            Intrinsics.checkNotNull(packageName);
        } else {
            packageName = "com.ss.android.ugc.aweme";
        }
        LIZ = packageName;
    }

    public static List LIZJ(String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        return C2214051BeK.LIZ(IaC.INSTANCE).LIZIZ(packageName);
    }

    @JvmStatic
    public static final boolean LIZIZ(String pathOrName) {
        Intrinsics.checkNotNullParameter(pathOrName, "pathOrName");
        List list = (List) ((HashMap) C446201hh.LIZIZ).get(C0HQ8.LJIILJJIL(pathOrName));
        boolean z = false;
        if (list == null || list.isEmpty() || (list.size() == 1 && Intrinsics.areEqual(CollectionsKt___CollectionsKt.firstOrNull(list), LIZ))) {
            z = true;
        }
        return !z;
    }

    public static String LIZ(Class service) {
        Intrinsics.checkNotNullParameter(service, "service");
        switch (service.getName().hashCode()) {
            case -2089834192:
                if (service.getName().equals("com.ss.bytedance.ies.videoclip.logapi.ILogMonitorService")) {
                    return "com.ss.android.ugc.aweme.iesvideoclip";
                }
                break;
            case -2086116425:
                if (service.getName().equals("com.larus.bmhome.chat.api.IAuthModelService")) {
                    return "com.ss.android.ugc.aweme.flow";
                }
                break;
            case -2082729518:
                if (service.getName().equals("com.ss.android.ugc.aweme.im.document.api.IDocumentService")) {
                    return "m.l.plugin.document_plugin";
                }
                break;
            case -2079534761:
                if (service.getName().equals("kba.a")) {
                    return "com.ss.android.ugc.aweme.flow";
                }
                break;
            case -2076923937:
                if (service.getName().equals("com.ivy.ivykit.api.bridge.IBridgeService")) {
                    return "com.ss.android.ugc.aweme.flow";
                }
                break;
            case -2002071954:
                if (service.getName().equals("com.bytedance.bmf_mods_api.TdiLiteStrategyAPI")) {
                    return "com.ss.android.ugc.aweme.pgo";
                }
                break;
            case -1995461969:
                if (service.getName().equals("com.ss.android.ugc.aweme.life_service.im.ILifeServiceImService")) {
                    return "com.ss.android.ugc.aweme.life_service.im";
                }
                break;
            case -1891048851:
                if (service.getName().equals("com.bytedance.bmf_mods_api.ColorShiftAPI")) {
                    return "com.ss.android.ugc.aweme.pgo";
                }
                break;
            case -1859502304:
                if (service.getName().equals("com.bytedance.bmf_mods_api.VideoSuperResolutionAPI")) {
                    return "com.ss.android.ugc.aweme.pgo";
                }
                break;
            case -1857330358:
                if (service.getName().equals("com.larus.platform.m")) {
                    return "com.ss.android.ugc.aweme.flow";
                }
                break;
            case -1856311186:
                if (service.getName().equals("com.larus.bmhome.bot.IBotStatusCacheService")) {
                    return "com.ss.android.ugc.aweme.flow";
                }
                break;
            case -1788325683:
                if (service.getName().equals("com.bytedance.bmf_mods_api.VideoSRRaisrAPI")) {
                    return "com.ss.android.ugc.aweme.pgo";
                }
                break;
            case -1758245390:
                if (service.getName().equals("com.larus.bmhome.auth.feature_config.model.IFeatureKitService")) {
                    return "com.ss.android.ugc.aweme.flow";
                }
                break;
            case -1689796830:
                if (service.getName().equals("com.bytedance.bmf_mods_api.NoiseLiveAPI")) {
                    return "com.ss.android.ugc.aweme.pgo";
                }
                break;
            case -1562927334:
                if (service.getName().equals("com.larus.audio.ttsV2.e")) {
                    return "com.ss.android.ugc.aweme.flow";
                }
                break;
            case -1549499957:
                if (service.getName().equals("com.larus.bmhome.auth.ILaunchMetricService")) {
                    return "com.ss.android.ugc.aweme.flow";
                }
                break;
            case -1546470126:
                if (service.getName().equals("hha.c")) {
                    return "com.ss.android.ugc.aweme.flow";
                }
                break;
            case -1531684588:
                if (service.getName().equals("com.ss.bytedance.ies.audiorecord.api.IAudioRecorderService")) {
                    return "com.ss.android.ugc.aweme.iesvideoclip";
                }
                break;
            case -1464627302:
                if (service.getName().equals("g8a.a")) {
                    return "com.ss.android.ugc.aweme.flow";
                }
                break;
            case -1420487376:
                if (service.getName().equals("com.larus.audio.j")) {
                    return "com.ss.android.ugc.aweme.flow";
                }
                break;
            case -1364971920:
                if (service.getName().equals("com.bytedance.bmf_mods_api.VideoOCLSRAPI")) {
                    return "com.ss.android.ugc.aweme.pgo";
                }
                break;
            case -1317882728:
                if (service.getName().equals("com.bytedance.bmf_mods_api.VideoSRLutDspAPI")) {
                    return "com.ss.android.ugc.aweme.pgo";
                }
                break;
            case -1280178145:
                if (service.getName().equals("hda.e")) {
                    return "com.ss.android.ugc.aweme.flow";
                }
                break;
            case -1267374852:
                if (service.getName().equals("jia.b")) {
                    return "com.ss.android.ugc.aweme.flow";
                }
                break;
            case -1219976780:
                if (service.getName().equals("gga.a")) {
                    return "com.ss.android.ugc.aweme.flow";
                }
                break;
            case -1207459585:
                if (service.getName().equals("z9a.b")) {
                    return "com.ss.android.ugc.aweme.flow";
                }
                break;
            case -1179020113:
                if (service.getName().equals("laa.b")) {
                    return "com.ss.android.ugc.aweme.flow";
                }
                break;
            case -1123227231:
                if (service.getName().equals("com.larus.bmhome.router.FlowNavService")) {
                    return "com.ss.android.ugc.aweme.flow";
                }
                break;
            case -1077200566:
                if (service.getName().equals("com.bytedance.bmf_mods_api.AdaptiveGradingAPI")) {
                    return "com.ss.android.ugc.aweme.pgo";
                }
                break;
            case -972367967:
                if (service.getName().equals("com.larus.bmhome.chat.api.h")) {
                    return "com.ss.android.ugc.aweme.flow";
                }
                break;
            case -965490233:
                if (service.getName().equals("maa.a")) {
                    return "com.ss.android.ugc.aweme.flow";
                }
                break;
            case -921963023:
                if (service.getName().equals("com.larus.im.IInstantMessenger")) {
                    return "com.ss.android.ugc.aweme.flow";
                }
                break;
            case -887614667:
                if (service.getName().equals("t9a.b")) {
                    return "com.ss.android.ugc.aweme.flow";
                }
                break;
            case -833110194:
                if (service.getName().equals("com.bytedance.android.gamecp_business_api.aircompress.IAirCompressService")) {
                    return "com.ss.android.ugc.aweme.bgpatch";
                }
                break;
            case -827629535:
                if (service.getName().equals("com.ss.bytedance.ies.audiorecord.api.IAudioEffectService")) {
                    return "com.ss.android.ugc.aweme.iesvideoclip";
                }
                break;
            case -806379544:
                if (service.getName().equals("com.larus.bmhome.chat.api.i")) {
                    return "com.ss.android.ugc.aweme.flow";
                }
                break;
            case -776643493:
                if (service.getName().equals("com.ss.bytedance.ies.audiorecord.api.ILibraryLoader")) {
                    return "com.ss.android.ugc.aweme.iesvideoclip";
                }
                break;
            case -770192981:
                if (service.getName().equals("hha.a")) {
                    return "com.ss.android.ugc.aweme.flow";
                }
                break;
            case -767436525:
                if (service.getName().equals("com.bytedance.bmf_mods_api.VideoBrightAPI")) {
                    return "com.ss.android.ugc.aweme.pgo";
                }
                break;
            case -757161414:
                if (service.getName().equals("com.ss.android.ugc.aweme.im.biz.api.IIMBizService")) {
                    return "com.ss.android.ugc.aweme.im.biz.plugin";
                }
                break;
            case -713602482:
                if (service.getName().equals("com.larus.bmhome.instruction.s")) {
                    return "com.ss.android.ugc.aweme.flow";
                }
                break;
            case -639851537:
                if (service.getName().equals("com.ss.android.ugc.aweme.im.service.sessionlist.IEcommerceSessionService")) {
                    return "com.ss.android.ugc.aweme.ecomcs.im.plugin";
                }
                break;
            case -625937929:
                if (service.getName().equals("com.larus.bmhome.chat.model.repo.ISettingRepoService")) {
                    return "com.ss.android.ugc.aweme.flow";
                }
                break;
            case -612783996:
                if (service.getName().equals("com.ss.android.ecomcs.service.api.IIMPluginService")) {
                    return "com.ss.android.ugc.aweme.ecomcs.im.plugin";
                }
                break;
            case -594196599:
                if (service.getName().equals("com.larus.platform.spi.IAIChatService")) {
                    return "com.ss.android.ugc.aweme.flow";
                }
                break;
            case -571933918:
                if (service.getName().equals("com.larus.bmhome.chat.model.repo.IUserSettingRepoService")) {
                    return "com.ss.android.ugc.aweme.flow";
                }
                break;
            case -520691330:
                if (service.getName().equals("hha.e")) {
                    return "com.ss.android.ugc.aweme.flow";
                }
                break;
            case -435917014:
                if (service.getName().equals("com.larus.platform.IFlowSdkDepend")) {
                    return "com.ss.android.ugc.aweme.flow";
                }
                break;
            case -426268003:
                if (service.getName().equals("com.bytedance.ies.ugc.aweme.novelapi.INovelService")) {
                    return "m.l.novel";
                }
                break;
            case -395076556:
                if (service.getName().equals("hha.f")) {
                    return "com.ss.android.ugc.aweme.flow";
                }
                break;
            case -379246765:
                if (service.getName().equals("com.larus.bmhome.chat.api.IAiChatTraceService")) {
                    return "com.ss.android.ugc.aweme.flow";
                }
                break;
            case -336304401:
                if (service.getName().equals("com.larus.bmhome.video.b")) {
                    return "com.ss.android.ugc.aweme.flow";
                }
                break;
            case -272000052:
                if (service.getName().equals("com.larus.bmhome.utils.ILaunchLandingConfigHelper")) {
                    return "com.ss.android.ugc.aweme.flow";
                }
                break;
            case -238899267:
                if (service.getName().equals("com.ss.android.ugc.aweme.im.service.sessionlist.IFlowSessionService")) {
                    return "com.ss.android.ugc.aweme.flow";
                }
                break;
            case -198523465:
                if (service.getName().equals("com.larus.platform.IFlowSdkService")) {
                    return "com.ss.android.ugc.aweme.flow";
                }
                break;
            case -191462075:
                if (service.getName().equals("com.larus.bmhome.nestedfile.INestedFileCacheManagerService")) {
                    return "com.ss.android.ugc.aweme.flow";
                }
                break;
            case -166380543:
                if (service.getName().equals("com.bytedance.bmf_mods_api.SitiAPI")) {
                    return "com.ss.android.ugc.aweme.pgo";
                }
                break;
            case -61568626:
                if (service.getName().equals("baa.b")) {
                    return "com.ss.android.ugc.aweme.flow";
                }
                break;
            case -59265275:
                if (service.getName().equals("com.larus.bmhome.chat.api.IBotInfoCacheService")) {
                    return "com.ss.android.ugc.aweme.flow";
                }
                break;
            case 26004728:
                if (service.getName().equals("com.bytedance.bmf_mods_api.HydraHDRAPI")) {
                    return "com.ss.android.ugc.aweme.pgo";
                }
                break;
            case 107885642:
                if (service.getName().equals("gda.b")) {
                    return "com.ss.android.ugc.aweme.flow";
                }
                break;
            case 133070657:
                if (service.getName().equals("com.ss.bytedance.ies.audiorecord.api.IMidiService")) {
                    return "com.ss.android.ugc.aweme.iesvideoclip";
                }
                break;
            case 165097319:
                if (service.getName().equals("com.larus.bmhome.chat.model.repo.IChatRepoService")) {
                    return "com.ss.android.ugc.aweme.flow";
                }
                break;
            case 166148813:
                if (service.getName().equals("com.ss.android.ugc.aweme.miniapp_api.services.ISoLoadService")) {
                    return "com.ss.android.ugc.aweme.miniapp";
                }
                break;
            case 195663544:
                if (service.getName().equals("com.larus.bmhome.chat.model.repo.IRepoDispatcherService")) {
                    return "com.ss.android.ugc.aweme.flow";
                }
                break;
            case 225036552:
                if (service.getName().equals("com.bytedance.bmf_mods_api.ByteStreamHDAPI")) {
                    return "com.ss.android.ugc.aweme.pgo";
                }
                break;
            case 245268781:
                if (service.getName().equals("com.ivy.ivykit.api.plugin.IvyResourceService")) {
                    return "com.ss.android.ugc.aweme.flow";
                }
                break;
            case 295448819:
                if (service.getName().equals("com.larus.bmhome.chat.api.l")) {
                    return "com.ss.android.ugc.aweme.flow";
                }
                break;
            case 324928791:
                if (service.getName().equals("com.ss.android.ugc.aweme.flow.sdk.impl.IMainPageLifecycleCallbackWrapper")) {
                    return "com.ss.android.ugc.aweme.flow";
                }
                break;
            case 345709191:
                if (service.getName().equals("com.larus.bmhome.audio.IUgcVoiceService")) {
                    return "com.ss.android.ugc.aweme.flow";
                }
                break;
            case 457914255:
                if (service.getName().equals("sba.a")) {
                    return "com.ss.android.ugc.aweme.flow";
                }
                break;
            case 477254501:
                if (service.getName().equals("com.bytedance.bmf_mods_api.VqscoreLiveAPI")) {
                    return "com.ss.android.ugc.aweme.pgo";
                }
                break;
            case 486105608:
                if (service.getName().equals("naa.b")) {
                    return "com.ss.android.ugc.aweme.flow";
                }
                break;
            case 772574662:
                if (service.getName().equals("com.larus.bmhome.chat.feedback.b")) {
                    return "com.ss.android.ugc.aweme.flow";
                }
                break;
            case 825320480:
                if (service.getName().equals("com.larus.bmhome.chat.model.repo.IBotRepoService")) {
                    return "com.ss.android.ugc.aweme.flow";
                }
                break;
            case 826186266:
                if (service.getName().equals("jia.a")) {
                    return "com.ss.android.ugc.aweme.flow";
                }
                break;
            case 847391849:
                if (service.getName().equals("bca.a")) {
                    return "com.ss.android.ugc.aweme.flow";
                }
                break;
            case 943232628:
                if (service.getName().equals("hha.b")) {
                    return "com.ss.android.ugc.aweme.flow";
                }
                break;
            case 990077711:
                if (service.getName().equals("com.larus.bmhome.utils.q")) {
                    return "com.ss.android.ugc.aweme.flow";
                }
                break;
            case 1018767285:
                if (service.getName().equals("com.ss.bytedance.ies.videoclip.IVideoClipService")) {
                    return "com.ss.android.ugc.aweme.iesvideoclip";
                }
                break;
            case 1046325534:
                if (service.getName().equals("com.ivy.ivykit.api.plugin.IIvyAIPackageResourceService")) {
                    return "com.ss.android.ugc.aweme.flow";
                }
                break;
            case 1053771019:
                if (service.getName().equals("com.bytedance.bmf_mods_api.NoiseDetectAPI")) {
                    return "com.ss.android.ugc.aweme.pgo";
                }
                break;
            case 1076512045:
                if (service.getName().equals("com.larus.bmhome.auth.ILaunchCacheService")) {
                    return "com.ss.android.ugc.aweme.flow";
                }
                break;
            case 1102306945:
                if (service.getName().equals("com.larus.platform.spi.a")) {
                    return "com.ss.android.ugc.aweme.flow";
                }
                break;
            case 1124973035:
                if (service.getName().equals("hha.d")) {
                    return "com.ss.android.ugc.aweme.flow";
                }
                break;
            case 1151578439:
                if (service.getName().equals("com.larus.bmhome.chat.api.k")) {
                    return "com.ss.android.ugc.aweme.flow";
                }
                break;
            case 1159930051:
                if (service.getName().equals("com.bytedance.bmf_mods_api.ColorHistAPI")) {
                    return "com.ss.android.ugc.aweme.pgo";
                }
                break;
            case 1189945176:
                if (service.getName().equals("com.larus.utils.logger.ILogger")) {
                    return "com.ss.android.ugc.aweme.flow";
                }
                break;
            case 1370313704:
                if (service.getName().equals("com.ivy.ivykit.api.plugin.IvyPluginService")) {
                    return "com.ss.android.ugc.aweme.flow";
                }
                break;
            case 1374719809:
                if (service.getName().equals("com.larus.common.apphost.AppHost")) {
                    return "com.ss.android.ugc.aweme.flow";
                }
                break;
            case 1430409564:
                if (service.getName().equals("com.larus.bmhome.chat.model.repo.IConversationRepoService")) {
                    return "com.ss.android.ugc.aweme.flow";
                }
                break;
            case 1437344373:
                if (service.getName().equals("com.larus.platform.n")) {
                    return "com.ss.android.ugc.aweme.flow";
                }
                break;
            case 1450665400:
                if (service.getName().equals("g7a.a")) {
                    return "com.ss.android.ugc.aweme.flow";
                }
                break;
            case 1580477573:
                if (service.getName().equals("cia.c")) {
                    return "com.ss.android.ugc.aweme.flow";
                }
                break;
            case 1678604719:
                if (service.getName().equals("com.bytedance.bmf_mods_api.DenoiseAPI")) {
                    return "com.ss.android.ugc.aweme.pgo";
                }
                break;
            case 1681539682:
                if (service.getName().equals("com.ss.android.ugc.flow.api.IFlowPluginService")) {
                    return "com.ss.android.ugc.aweme.flow";
                }
                break;
            case 1738596336:
                if (service.getName().equals("com.bytedance.bmf_mods_api.MotionSenseAPI")) {
                    return "com.ss.android.ugc.aweme.pgo";
                }
                break;
            case 1747504013:
                if (service.getName().equals("hda.d")) {
                    return "com.ss.android.ugc.aweme.flow";
                }
                break;
            case 1771368059:
                if (service.getName().equals("com.bytedance.bmf_mods_api.VideoSRLutAPI")) {
                    return "com.ss.android.ugc.aweme.pgo";
                }
                break;
            case 1883144456:
                if (service.getName().equals("com.larus.bmhome.setting.b")) {
                    return "com.ss.android.ugc.aweme.flow";
                }
                break;
            case 1923981014:
                if (service.getName().equals("com.ivy.ivykit.api.plugin.IIvyWebService")) {
                    return "com.ss.android.ugc.aweme.flow";
                }
                break;
            case 1998453055:
                if (service.getName().equals("r7a.a")) {
                    return "com.ss.android.ugc.aweme.flow";
                }
                break;
            case 2029515145:
                if (service.getName().equals("com.larus.audio.ttsV2.d")) {
                    return "com.ss.android.ugc.aweme.flow";
                }
                break;
            case 2138051593:
                if (service.getName().equals("com.larus.bmhome.utils.p")) {
                    return "com.ss.android.ugc.aweme.flow";
                }
                break;
        }
        Map<String, String> spiOwnerMap = LocalTest.get().getSpiOwnerMap();
        Intrinsics.checkNotNullExpressionValue(spiOwnerMap, "getSpiOwnerMap(...)");
        return spiOwnerMap.get(service.getName());
    }
}
