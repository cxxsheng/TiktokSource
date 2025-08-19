package X;

import Y.ACallableS229S0000000_50;
import Y.ACallableS422S0100000_35;
import Y.AObjectS122S0000000_29;
import Y.AObjectS320S0100000_29;
import android.app.Activity;
import android.app.Application;
import android.os.Build;
import android.os.Looper;
import android.util.Log;
import androidx.lifecycle.MutableLiveData;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bef.effectsdk.BuildConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ckresource_combined_impl.CKExtensionsKt;
import com.bytedance.ies.ckresource_combined_impl.CKResource;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.logger.Logger;
import com.bytedance.scene.logger.LoggerManager;
import com.google.gson.Gson;
import com.ss.android.common.applog.TeaAgent;
import com.ss.android.ugc.aweme.ckresource.CKResourceMonitor;
import com.ss.android.ugc.aweme.dmt_integration.AVInitializerImpl;
import com.ss.android.ugc.aweme.effectplatforn.EffectPlatformFactory;
import com.ss.android.ugc.aweme.experiment.CKMarkUsedAsyncAB;
import com.ss.android.ugc.aweme.experiment.PresetMobMarkUsedAB;
import com.ss.android.ugc.aweme.experiment.PresetStorageCleanAB;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.matrix.MatrixManager;
import com.ss.android.ugc.aweme.out.AVServiceImpl;
import com.ss.android.ugc.aweme.port.in.ActivityMonitor;
import com.ss.android.ugc.aweme.port.in.DownloadEffectModelLogger;
import com.ss.android.ugc.aweme.port.in.IABTestService;
import com.ss.android.ugc.aweme.port.in.IHashTagService;
import com.ss.android.ugc.aweme.port.in.ILocationService;
import com.ss.android.ugc.aweme.port.in.IPoiService;
import com.ss.android.ugc.aweme.port.in.IPublishService;
import com.ss.android.ugc.aweme.property.EffectFileCacheOptiConfig;
import com.ss.android.ugc.aweme.property.EffectPreloadConfig;
import com.ss.android.ugc.aweme.property.VESDKABManager;
import com.ss.android.ugc.aweme.qiaofu.IQiaofuService;
import com.ss.android.ugc.aweme.qiaofu.QiaofuManager;
import com.ss.android.ugc.aweme.services.IAVInitializer;
import com.ss.android.ugc.aweme.services.composer.IMainComposerService;
import com.ss.android.ugc.aweme.services.effectplatform.EffectPlatformBuilder;
import com.ss.android.ugc.aweme.services.effectplatform.IEffectPlatformFactory;
import com.ss.android.ugc.aweme.setting.CKExchangeDataOptimize;
import com.ss.android.ugc.aweme.setting.CKResourceCommonResourceDataType;
import com.ss.android.ugc.aweme.setting.CKResourceDAVMarkUsedOptimize;
import com.ss.android.ugc.aweme.setting.CKResourceEnableCacheBridge;
import com.ss.android.ugc.aweme.setting.CKResourceEnableCommonResource;
import com.ss.android.ugc.aweme.setting.CKResourceEnableLokiCacheUpdate;
import com.ss.android.ugc.aweme.setting.CKResourceEnableModelCheckFix;
import com.ss.android.ugc.aweme.setting.CKResourceEnableRemoteAsset;
import com.ss.android.ugc.aweme.setting.CKResourceEnableTTDownloader;
import com.ss.android.ugc.aweme.setting.CkDbConflictFix;
import com.ss.android.ugc.aweme.setting.EPFixParcelModel;
import com.ss.android.ugc.aweme.setting.EPFixParcelRequirements;
import com.ss.android.ugc.aweme.setting.EPFixParcelType;
import com.ss.android.ugc.aweme.setting.EffectPlatformEnablePreloadResource;
import com.ss.android.ugc.aweme.setting.EpBusinessBoard;
import com.ss.android.ugc.aweme.setting.EpIgnoreModelLruVersion;
import com.ss.android.ugc.aweme.setting.EpModelNameMappingAB;
import com.ss.android.ugc.aweme.setting.EpReadDavCache;
import com.ss.android.ugc.aweme.setting.EpRemoveDeviceInfo;
import com.ss.android.ugc.aweme.setting.EpSkipModelListRequestBlock;
import com.ss.android.ugc.aweme.setting.performance.EnableInitAVLazyOuter;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.tools.extension.SupportedBusiness;
import com.ss.android.ugc.effectmanager.DownloadableModelConfig;
import com.ss.android.ugc.effectmanager.DownloadableModelSupport;
import com.ss.android.ugc.effectmanager.DownloadableModelSupportLibraryLoader;
import com.ss.android.ugc.effectmanager.EffectConfiguration;
import com.ss.android.ugc.effectmanager.FetchModelType;
import com.ss.android.ugc.effectmanager.ModelEventListener;
import com.ss.android.ugc.effectmanager.common.logger.EPLog;
import com.ss.android.ugc.effectmanager.common.logger.ILogger;
import com.ss.android.ugc.effectmanager.effect.DataExchangeUtil;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectBeanAb;
import com.ss.android.ugc.effectmanager.model.ModelInfo;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import com.ss.android.vesdk.VEABSetType;
import com.ss.ugc.android.ckresource.CKConfig;
import com.ss.ugc.android.ckresource.CkABConfig;
import com.ss.ugc.android.ckresource.cache.CKCacheDBManager;
import com.ss.ugc.android.davinciresource.jni.AlgorithmResourceGlobalSettings;
import com.ss.ugc.android.davinciresource.jni.CKGlobalABConfigBuilder;
import com.ss.ugc.android.davinciresource.jni.CKLogLevel;
import com.ss.ugc.android.davinciresource.jni.ICKLogger;
import com.ss.ugc.effectplatform.task.ModelConfigArbiter;
import com.ss.ugc.effectplatform.util.EffectRequestUtil;
import dmt.av.video.loader.TELibraryLoaderManager;
import java.io.File;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1Fga, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2317371Fga {
    public static Application LIZ;
    public static Gson LIZIZ;
    public static InterfaceC765180TtB LIZJ;
    public static InterfaceC769990U2g LIZLLL;
    public static InterfaceC763110Tpq LJ;
    public static InterfaceC758920Tj5 LJFF;
    public static ILocationService LJI;
    public static C1AOH LJII;
    public static IABTestService LJIIIIZZ;
    public static IHashTagService LJIIIZ;
    public static IPoiService LJIIJ;
    public static InterfaceC497700JWz LJIIJJI;
    public static C0S9E LJIIL;
    public static C765160Tt9 LJIILIIL;
    public static C2382801I9j LJIILJJIL;
    public static C2382891I9s LJIILL;
    public static IPublishService LJIILLIIL;
    public static InterfaceC688470Qsk LJIIZILJ;
    public static InterfaceC765190TtC LJIJ;
    public static InterfaceC497690JWy LJIJI;
    public static C0TLO LJIJJ;
    public static InterfaceC751640TTr LJIJJLI;
    public static InterfaceC765030Tsw LJIL;
    public static InterfaceC533430KpG LJJ;
    public static C0JX4 LJJI;
    public static IMainComposerService LJJIFFI;
    public static InterfaceC702730Rae LJJII;
    public static InterfaceC765020Tsv LJJIII;
    public static InterfaceC527140Kf7 LJJIIJ;
    public static VESDKABManager LJJIIJZLJL;
    public static C1774440wAR LJJIIZ;
    public static int LJJIIZI;
    public static ActivityMonitor LJJIJ;
    public static final Object LJJIJIIJI = new Object();
    public static boolean LJJIJIIJIL;
    public static boolean LJJIJIL;
    public static final MutableLiveData<Boolean> LJJIJL;
    public static boolean LJJIJLIJ;
    public static Boolean LJJIL;

    public static boolean LJFF() {
        ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
        if (iLiveOuterServiceLLLLLLIL == null) {
            return false;
        }
        return iLiveOuterServiceLLLLLLIL.isStreaming();
    }

    public static void LJ() {
        LIZLLL(true);
        C1766020vwr.LIZIZ(LIZ, LIZIZ, LJJIIJZLJL).LIZJ(LIZ());
    }

    public static C1765560vw7 LIZ() {
        C1765560vw7 c1765560vw7 = new C1765560vw7();
        c1765560vw7.LIZ = ((C20786516Fo) C2268221DjV.LIZ().getApplicationService()).LIZIZ();
        C2268221DjV.LIZ().getApplicationService().getClass();
        c1765560vw7.LIZJ = TeaAgent.getServerDeviceId();
        c1765560vw7.LIZIZ = C2268221DjV.LIZ().getAccountService().getCurrentUserID();
        c1765560vw7.LIZLLL = VEABSetType.VEABSetType_MobileUGC;
        return c1765560vw7;
    }

    public static String LIZIZ() {
        StringBuilder sb = new StringBuilder();
        for (Activity activity : LJJIJ.LIZ) {
            if (activity instanceof InterfaceC720580S8f) {
                sb.append(activity);
                sb.append(" isRecording: ");
                sb.append(((InterfaceC720580S8f) activity).isRecording());
                sb.append("\n");
            } else {
                sb.append(activity);
                sb.append("\n");
            }
        }
        return sb.toString();
    }

    public static void LJII() {
        if (ABManager.getInstance().getBooleanValue(true, "async_init_vesdk", 31744, true) || Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
            LIZLLL(true);
        } else {
            try {
                Task.call(new ACallableS229S0000000_50(5), Task.UI_THREAD_EXECUTOR).waitForCompletion();
            } catch (InterruptedException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.por1.in.ave2", "wafovesdkin", "java/lang/InterruptedException", ProfileManager.VERSION);
            }
        }
        C1766020vwr c1766020vwrLIZIZ = C1766020vwr.LIZIZ(LIZ, LIZIZ, LJJIIJZLJL);
        c1766020vwrLIZIZ.getClass();
        if (ABManager.getInstance().getBooleanValue(true, "async_init_vesdk", 31744, true)) {
            if (!c1766020vwrLIZIZ.LIZIZ) {
                c1766020vwrLIZIZ.LIZJ(((C1766150vx4) c1766020vwrLIZIZ.LIZJ).LIZ());
            }
        } else if (Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
            if (c1766020vwrLIZIZ.LIZIZ) {
                return;
            }
            c1766020vwrLIZIZ.LIZJ(((C1766150vx4) c1766020vwrLIZIZ.LIZJ).LIZ());
        } else {
            try {
                Task.call(new ACallableS422S0100000_35(c1766020vwrLIZIZ, 11), Task.UI_THREAD_EXECUTOR).waitForCompletion();
            } catch (InterruptedException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.por1.in.ves1", "wafovesdkin", "java/lang/InterruptedException", ProfileManager.VERSION);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v109, types: [X.1FhN] */
    /* JADX WARN: Type inference failed for: r0v81, types: [X.0wAR] */
    static {
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z = true;
        if (EnableInitAVLazyOuter.LIZ()) {
            C702490RaG.LIZIZ = false;
            SupportedBusiness supportedBusiness = SupportedBusiness.MAIN_BUSINESS;
            C2317871FhO c2317871FhO = new C2317871FhO();
            if (C702490RaG.LIZIZ) {
                c2317871FhO = new C2317861FhN(c2317871FhO);
            }
            ((ConcurrentHashMap) C702490RaG.LIZ).put(supportedBusiness, c2317871FhO);
            C822110W6s.LIZ = true;
        }
        if (C2268221DjV.LIZ() == null || C2268221DjV.LIZIZ() == null || (EnableInitAVLazyOuter.LIZ() && !C0QNU.LIZ.get())) {
            C530450KkS c530450KkS = C530450KkS.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AVEnv cInit null before sAPI=");
            sb.append(C2268221DjV.LIZ());
            sb.append(" sApplication=");
            sb.append(C2268221DjV.LIZIZ());
            C1G59.LJIILIIL(c530450KkS, StringBuilderCache.release(sb));
            IAVInitializer iAVInitializerLIZIZ = AVInitializerImpl.LIZIZ();
            iAVInitializerLIZIZ.initAvEnv(ApplicationHolder.getApplication());
            iAVInitializerLIZIZ.ensureInitialize(ApplicationHolder.getApplication());
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("AVEnv cInit null after sAPI=");
            sb2.append(C2268221DjV.LIZ());
            sb2.append(" sApplication=");
            sb2.append(C2268221DjV.LIZIZ());
            sb2.append(" service=");
            sb2.append(iAVInitializerLIZIZ);
            C1G59.LJIILIIL(c530450KkS, StringBuilderCache.release(sb2));
        } else {
            z = false;
        }
        C1G59.LJIILIIL(C530450KkS.LIZIZ, "AVEnv cInit EnableInitAVLazy sAPI=" + C2268221DjV.LIZ() + " sApplication=" + C2268221DjV.LIZIZ() + " cost=" + (System.currentTimeMillis() - jCurrentTimeMillis) + " isCurrentInit=" + z);
        Application applicationLIZIZ = C2268221DjV.LIZIZ();
        InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
        LIZ = applicationLIZIZ;
        LJJIII = interfaceC765020TsvLIZ;
        LIZIZ = interfaceC765020TsvLIZ.LJJLIIIJLJLI().getGson();
        LJJIJ = new ActivityMonitor(applicationLIZIZ);
        LIZJ = LJJIII.getApplicationService();
        LIZLLL = LJJIII.getChallengeService();
        LJ = LJJIII.getNationalTaskService();
        LJFF = LJJIII.getSummonFriendService();
        LJI = LJJIII.getLocationService();
        LJJ = LJJIII.getCookieService();
        LJII = LJJIII.LJLJLLL();
        LJJIII.getToolsComponentService();
        LJIILLIIL = LJJIII.LJJJJIZL();
        LJIIIIZZ = LJJIII.LIZLLL();
        LJIIIZ = LJJIII.getHashTagService();
        LJIIJ = LJJIII.getPoiService();
        LJIIJJI = LJJIII.getCommerceService();
        LJIIL = LJJIII.getSpService();
        LJIIZILJ = LJJIII.getLiveService();
        LJIJ = LJJIII.getBridgeService();
        LJIJI = LJJIII.getAccountService();
        LJJIII.getStoryPublishService();
        LJJIII.getSettingService();
        LJIJJ = LJJIII.LJJLIIIJILLIZJL();
        LJIJJLI = LJJIII.getBusinessGoodsService();
        LJJIII.getIStickerPropService();
        LJJIIJ = LJJIII.getDecompressService();
        LJIL = LJJIII.getLocalHashTagService();
        LJJI = LJJIII.LJJIJLIJ();
        LJJIFFI = LJJIII.LJIILIIL();
        LJJII = LJJIII.getPerformanceService();
        LJIILIIL = new C765160Tt9();
        LJJIIJZLJL = LJJIII.LJLJJI();
        LJIILJJIL = new C2382801I9j();
        LJIILL = new C2382891I9s();
        LJJIIZ = new Object() { // from class: X.0wAR
        };
        C1766020vwr.LIZIZ(applicationLIZIZ, LIZIZ, LJJIIJZLJL);
        Lazy lazy = MatrixManager.LIZ;
        MatrixManager.LJFF = System.currentTimeMillis();
        String string = MatrixManager.LIZ().LIZ.getString("matrix_so", "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        MatrixManager.LJ = string;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(MatrixManager.LJ);
        sb3.append(".config.so");
        StringBuilderCache.release(sb3);
        Lazy lazy2 = MatrixManager.LIZ;
        String string2 = MatrixManager.LIZ().LIZ.getString("matrix_md5", "");
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        MatrixManager.LIZLLL = string2;
        IQiaofuService iQiaofuService = (IQiaofuService) QiaofuManager.LIZ.getValue();
        if (iQiaofuService != null) {
            iQiaofuService.init();
        }
        FileAdapterUtils fileAdapterUtils = FileAdapterUtils.LIZ;
        fileAdapterUtils.getClass();
        FileAdapterUtils.LIZJ.setValue(fileAdapterUtils, FileAdapterUtils.LIZIZ[0], applicationLIZIZ);
        LoggerManager.getInstance().setLogger(new Logger() { // from class: X.1Dws
            @Override // com.bytedance.scene.logger.Logger
            public final void d(String str, String str2) {
                C1G59.LIZLLL(C530450KkS.LIZIZ, str, str2);
            }

            @Override // com.bytedance.scene.logger.Logger
            public final void e(String str, String str2) {
                C1G59.LJII(C530450KkS.LIZIZ, str, str2);
            }

            @Override // com.bytedance.scene.logger.Logger
            public final void i(String str, String str2) {
                C1G59.LJIILJJIL(C530450KkS.LIZIZ, str, str2);
            }

            @Override // com.bytedance.scene.logger.Logger
            public final void v(String str, String str2) {
                C1G59.LJIIZILJ(C530450KkS.LIZIZ, str, str2);
            }
        });
        LJJIJIIJIL = false;
        LJJIJIL = false;
        LJJIJL = new MutableLiveData<>();
        LJJIJLIJ = false;
        LJJIL = Boolean.FALSE;
    }

    public static void LJI(boolean z) {
        LJJIJIL = z;
        Boolean boolValueOf = Boolean.valueOf(z);
        MutableLiveData<Boolean> mutableLiveData = LJJIJL;
        if (!boolValueOf.equals(mutableLiveData.getValue())) {
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() == Looper.myLooper()) {
                mutableLiveData.setValue(Boolean.valueOf(z));
            } else {
                mutableLiveData.postValue(Boolean.valueOf(z));
            }
        }
    }

    public static DownloadableModelConfig LIZJ(Boolean bool) {
        IEffectPlatformFactory iEffectPlatformFactoryLIZ = EffectPlatformFactory.LIZ();
        EffectPlatformBuilder effectPlatformBuilder = new EffectPlatformBuilder();
        effectPlatformBuilder.setContext(LIZ);
        EffectConfiguration effectConfigurationBuild = iEffectPlatformFactoryLIZ.createEffectConfigurationBuilder(effectPlatformBuilder, bool.booleanValue()).build();
        C708990Rkk c708990Rkk = new C708990Rkk();
        c708990Rkk.LIZ = EffectPreloadConfig.LIZ().getEffectPreloadFactor().getMaxDownloadTaskSize();
        c708990Rkk.LIZIZ = EffectPreloadConfig.LIZ().getEffectPreloadFactor().getMaxPreloadTaskSize();
        c708990Rkk.LIZJ = EffectPreloadConfig.LIZ().getPreloadLimitFactor();
        final DownloadEffectModelLogger downloadEffectModelLogger = new DownloadEffectModelLogger();
        DownloadableModelConfig.Builder builder = new DownloadableModelConfig.Builder();
        builder.setAssetManager(LIZ.getAssets());
        builder.setJsonConverter(C1280500jJl.LIZ());
        builder.setMonitorService(new C1765660vwH());
        builder.setAppId(C2316521FfD.LJJLIIIJJIZ());
        builder.setAccessKey(C1766020vwr.LIZ());
        builder.setDeviceType(Build.MODEL);
        builder.setHosts(EffectPlatformFactory.LIZ().getHosts());
        builder.setSdkVersion(BuildConfig.VERSION_NAME);
        builder.setWorkspace(new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(LIZ), "effectmodel").getPath());
        builder.setEffectNetWorker(new C19785612Mp());
        builder.setEffectConfiguration(effectConfigurationBuild);
        builder.preloadReadEnable(EffectPlatformEnablePreloadResource.open());
        builder.modelMapping(EpModelNameMappingAB.isEnabled());
        builder.enableCKCache(CKResourceEnableCacheBridge.isEnabled());
        builder.enableEpReadDavCache(EpReadDavCache.isEnable());
        builder.businessBoard(EpBusinessBoard.isEnabled());
        builder.ignoreModelLruVersion(EpIgnoreModelLruVersion.isEnabled());
        builder.networkType(new InterfaceC2314641FcB() { // from class: X.1Fgv
            @Override // X.InterfaceC2314641FcB
            public final String LIZ() {
                return NetworkUtils.getNetworkAccessType(NetworkUtils.getNetworkTypeFast(C2317371Fga.LIZ));
            }
        });
        builder.setExecutor(ThreadPoolHelper.getIOExecutor());
        builder.setEventListener(new ModelEventListener() { // from class: X.0liz
            @Override // com.ss.android.ugc.effectmanager.ModelEventListener
            public final void onModelDownloadStart(Effect effect, ModelInfo modelInfo) {
                DownloadEffectModelLogger downloadEffectModelLogger2 = downloadEffectModelLogger;
                Application application = C2317371Fga.LIZ;
                downloadEffectModelLogger2.startDownloadEffectModelAlog(effect, modelInfo, BuildConfig.VERSION_NAME);
            }

            @Override // com.ss.android.ugc.effectmanager.ModelEventListener
            public final void onModelNotFound(Effect effect, Exception exc) {
                C530450KkS c530450KkS = C530450KkS.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onModelNotFound");
                sb.append(Log.getStackTraceString(exc));
                C1G59.LJI(c530450KkS, StringBuilderCache.release(sb));
                CreativeMonitorExperiment.LJIIIIZZ(1, "model_not_found_rate", new AObjectS320S0100000_29(exc, 9));
            }

            @Override // com.ss.android.ugc.effectmanager.ModelEventListener
            public final void onModelDownloadError(Effect effect, ModelInfo modelInfo, Exception exc) {
                C530450KkS c530450KkS = C530450KkS.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onModelDownloadError ");
                sb.append(effect.getName());
                sb.append(" requirements ");
                sb.append(modelInfo.getName());
                C1G59.LJI(c530450KkS, StringBuilderCache.release(sb));
                CreativeMonitorExperiment.LJIIIIZZ(1, "service_model_download_error_rate", new AObjectS320S0100000_29(exc, 8));
                DownloadEffectModelLogger downloadEffectModelLogger2 = downloadEffectModelLogger;
                Application application = C2317371Fga.LIZ;
                downloadEffectModelLogger2.endDownloadEffectModelAlog(effect, modelInfo, -1L, -1, exc, BuildConfig.VERSION_NAME);
            }

            @Override // com.ss.android.ugc.effectmanager.ModelEventListener
            public final void onModelDownloadSuccess(Effect effect, ModelInfo modelInfo, final long j) {
                C530450KkS c530450KkS = C530450KkS.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onModelDownloadSuccess ");
                sb.append(effect.getName());
                sb.append(" requirements ");
                sb.append(modelInfo.getName());
                C1G59.LIZJ(c530450KkS, StringBuilderCache.release(sb));
                CreativeMonitorExperiment.LJIIIIZZ(0, "model_download_time", new Function1() { // from class: X.0FoY
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) throws JSONException {
                        try {
                            ((JSONObject) obj).put("duration", j);
                            return null;
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.por1.in.AVEnv$2", "lambda$onModelDownloadSuccess$0", "org/json/JSONException", ProfileManager.VERSION);
                            return null;
                        }
                    }
                });
                CreativeMonitorExperiment.LJIIIIZZ(0, "service_model_download_error_rate", new AObjectS122S0000000_29(3));
                DownloadEffectModelLogger downloadEffectModelLogger2 = downloadEffectModelLogger;
                Application application = C2317371Fga.LIZ;
                downloadEffectModelLogger2.endDownloadEffectModelAlog(effect, modelInfo, j, 0, null, BuildConfig.VERSION_NAME);
            }

            @Override // com.ss.android.ugc.effectmanager.ModelEventListener
            public final void onFetchModelList(boolean z, String str, long j, String str2) {
                downloadEffectModelLogger.reportModelListAlog(z, str, j, str2);
            }
        });
        builder.setModelFileEnv(DownloadableModelConfig.ModelFileEnv.ONLINE);
        builder.setModelType(FetchModelType.ORIGIN);
        builder.taskManagerConfig(c708990Rkk);
        return builder.build();
    }

    public static void LIZLLL(boolean z) {
        synchronized (LJJIJIIJI) {
            TELibraryLoaderManager.LJFF.LIZ(LIZ).LIZ();
            C530450KkS c530450KkS = C530450KkS.LIZIZ;
            C1G59.LJIILIIL(c530450KkS, "AVEnv initDownloadableModelV2 start ");
            if (!DownloadableModelSupport.isInitialized()) {
                DownloadableModelConfig downloadableModelConfigLIZJ = LIZJ(Boolean.valueOf(z));
                EffectRequestUtil.INSTANCE.setRemoveDeviceInfo(EpRemoveDeviceInfo.isEnabled());
                EffectFileCacheOptiConfig.LIZ();
                ModelConfigArbiter.Companion.setSkipRequestAB(EpSkipModelListRequestBlock.isEnabled());
                DataExchangeUtil.INSTANCE.setEnableOptimize(CKExchangeDataOptimize.isEnabled());
                EffectBeanAb effectBeanAb = EffectBeanAb.INSTANCE;
                effectBeanAb.setFixEffectParcelRequirements(EPFixParcelRequirements.isEnabled());
                effectBeanAb.setFixEffectParcelTypes(EPFixParcelType.isEnabled());
                effectBeanAb.setFixEffectModelNames(EPFixParcelModel.isEnabled());
                EPLog.INSTANCE.setLogger(new ILogger() { // from class: X.0fnv
                    @Override // com.ss.android.ugc.effectmanager.common.logger.ILogger
                    public final void d(String str) {
                        C1145350fnm.LIZ(C530450KkS.LIZIZ, str);
                    }

                    @Override // com.ss.android.ugc.effectmanager.common.logger.ILogger
                    public final void i(String str) {
                        C1145350fnm.LIZJ(C530450KkS.LIZIZ, str);
                    }

                    @Override // com.ss.android.ugc.effectmanager.common.logger.ILogger
                    public final void w(String str) {
                        C1145350fnm.LJ(C530450KkS.LIZIZ, str);
                    }

                    @Override // com.ss.android.ugc.effectmanager.common.logger.ILogger
                    public final void e(String str, Throwable th) {
                        C530450KkS c530450KkS2 = C530450KkS.LIZIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(str);
                        sb.append(", cause::");
                        sb.append(Log.getStackTraceString(th));
                        C1145350fnm.LIZIZ(c530450KkS2, StringBuilderCache.release(sb));
                    }
                });
                DownloadableModelSupport.initialize(downloadableModelConfigLIZJ);
                DownloadableModelSupport.setLibraryLoader(new DownloadableModelSupportLibraryLoader() { // from class: X.1FIa
                    @Override // com.ss.android.ugc.effectmanager.DownloadableModelSupportLibraryLoader
                    public final void loadLibrary(String str) {
                        AVServiceImpl.LIZ().loadLibrary(str, C2317371Fga.LIZ);
                    }
                });
                AlgorithmResourceGlobalSettings.setAlgorithmModelMappingRuleValid(EpModelNameMappingAB.isEnabled());
            }
            if (!LJJIL.booleanValue()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("initDownloadableModelV2 enter CKInit, CKResourceEnableTTDownloader:");
                sb.append(CKResourceEnableTTDownloader.isEnabled());
                C1G59.LJIILIIL(c530450KkS, StringBuilderCache.release(sb));
                DownloadableModelConfig downloadableModelConfigLIZJ2 = LIZJ(Boolean.valueOf(z));
                AlgorithmResourceGlobalSettings.setAlgorithmModelMappingRuleValid(EpModelNameMappingAB.isEnabled());
                CkABConfig.INSTANCE.setFixDbConflict(CkDbConflictFix.isEnabled());
                CkABConfig.LIZ = CKResourceEnableCommonResource.isEnabled();
                CkABConfig.LIZIZ = CKResourceCommonResourceDataType.getDataType();
                CkABConfig.LIZLLL = CKResourceDAVMarkUsedOptimize.isEnabled();
                CKGlobalABConfigBuilder enableEffectRemoteAsset = new CKGlobalABConfigBuilder().enableCKCache(CKResourceEnableCacheBridge.isEnabled()).enableCKDownloaderInDAV(CKResourceEnableTTDownloader.isEnabled()).enableDebugEnvironment(false).setMarkUsedWhileCheckExist(((Boolean) PresetStorageCleanAB.LIZ.getValue()).booleanValue()).setMarkUsedAsync(((Boolean) CKMarkUsedAsyncAB.LIZ.getValue()).booleanValue()).setEnableLokiEffectCacheUpdated(CKResourceEnableLokiCacheUpdate.isEnabled()).setModelCheckFix(CKResourceEnableModelCheckFix.isEnabled()).setEnableEffectRemoteAsset(CKResourceEnableRemoteAsset.isEnabled());
                C2317321FgV cKConfigBuilder = CKExtensionsKt.toCKConfigBuilder(downloadableModelConfigLIZJ2.getKNEffectConfig());
                cKConfigBuilder.LIZIZ = enableEffectRemoteAsset;
                cKConfigBuilder.LJIIL = "https://aweme.snssdk.com";
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(LIZ).getPath());
                sb2.append("/preset/common");
                cKConfigBuilder.LJIILJJIL = new File(StringBuilderCache.release(sb2)).getPath();
                CKResource.LJIIIIZZ.init(new CKConfig(cKConfigBuilder), new ICKLogger() { // from class: X.0eZR
                    @Override // com.ss.ugc.android.davinciresource.jni.ICKLogger
                    public final void onLog(CKLogLevel cKLogLevel, String str) {
                        if (str != null && cKLogLevel != null) {
                            int i = C1097870eZC.LIZ[cKLogLevel.ordinal()];
                            if (i != 1) {
                                if (i != 2) {
                                    if (i != 3) {
                                        if (i != 4) {
                                            if (i == 5) {
                                                C1G59.LJI(ToolsLogBusiness.CKResource.INSTANCE, str);
                                                return;
                                            }
                                            return;
                                        }
                                        C1G59.LJIJ(ToolsLogBusiness.CKResource.INSTANCE, str);
                                        return;
                                    }
                                    C1G59.LJIILIIL(ToolsLogBusiness.CKResource.INSTANCE, str);
                                    return;
                                }
                                C1G59.LIZJ(ToolsLogBusiness.CKResource.INSTANCE, str);
                                return;
                            }
                            ToolsLogBusiness.CKResource tag = ToolsLogBusiness.CKResource.INSTANCE;
                            int i2 = C1G59.LIZ;
                            Intrinsics.checkNotNullParameter(tag, "tag");
                            C1G59.LJIILL(2, tag.getValue(), null, str);
                        }
                    }
                }, new CKResourceMonitor());
                CKCacheDBManager.Companion.setMobMarkUsed(((Boolean) PresetMobMarkUsedAB.LIZ.getValue()).booleanValue());
                LJJIL = Boolean.TRUE;
            }
        }
    }
}
