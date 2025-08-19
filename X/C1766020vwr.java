package X;

import Y.AObjectS127S0000000_35;
import Y.AObjectS41S0000000_35;
import android.app.Application;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bef.effectsdk.AssetResourceFinder;
import com.bef.effectsdk.ResourceFinder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.common.IESAppLogger;
import com.bytedance.ies.nleeditor.NLE;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ttve.nativePort.TEEffectUtils;
import com.ss.android.ttve.nativePort.TELogcat;
import com.ss.android.ttve.nativePort.TENativeLibsLoader;
import com.ss.android.ugc.aweme.adaptation.singlecreation.ab.SCreationConfig;
import com.ss.android.ugc.aweme.experiment.EffectAMGCacheConfig;
import com.ss.android.ugc.aweme.experiment.EffectAMGDiskCacheConfigModel;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import com.ss.android.ugc.aweme.local_test.LocalTestApi;
import com.ss.android.ugc.aweme.port.in.LegacyEffectModels$removeLegacyEffectModelFiles$1;
import com.ss.android.ugc.aweme.property.EnableEffectAsyncAPI;
import com.ss.android.ugc.aweme.property.EnableOpenImageQualityReport;
import com.ss.android.ugc.aweme.property.EnableVECacheGLContext;
import com.ss.android.ugc.aweme.property.EnableVEHook;
import com.ss.android.ugc.aweme.property.ToolsALogEnableLevel;
import com.ss.android.ugc.aweme.property.VESDKABManager;
import com.ss.android.ugc.aweme.services.IVEExternalLibraryLoader;
import com.ss.android.ugc.aweme.setting.EnableH264HWDecoder;
import com.ss.android.ugc.aweme.setting.EnableHDH265HWDecoder;
import com.ss.android.ugc.aweme.setting.EnableImport10BitByteVC1Video;
import com.ss.android.ugc.aweme.setting.HDH265HWDecoderHighFpsLowerLimit;
import com.ss.android.ugc.aweme.setting.HDH265HWDecoderHighFpsMinSide;
import com.ss.android.ugc.aweme.setting.HDH265HWDecoderMinSide;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.effectmanager.DownloadableModelSupport;
import com.ss.android.vesdk.VEEditor;
import com.ss.android.vesdk.VELogProtocol;
import com.ss.android.vesdk.VESDK;
import com.ss.android.vesdk.runtime.VEMem;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.ugc.effectplatform.algorithm.AlgorithmModelResourceFinder;
import dmt.av.video.loader.TELibraryLoaderManager;
import java.io.File;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* renamed from: X.0vwr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1766020vwr {
    public static volatile C1766020vwr LJI;
    public Application LIZ;
    public volatile boolean LIZIZ;
    public volatile InterfaceC1766110vx0 LIZJ;
    public final ReentrantLock LIZLLL;
    public final Gson LJ;
    public final VESDKABManager LJFF;

    public static String LIZ() {
        Boolean bool = (Boolean) AwemePaasTargetUtilsKt.call(new AObjectS127S0000000_35(2));
        if (C2268221DjV.LIZ().getAccountService().isTeenModeOn()) {
            return "0a560550324311ec95417d3e6cbc4799";
        }
        if (ABManager.getInstance().getBooleanValue(true, "force_dy_access_key", 31744, false) || !bool.booleanValue()) {
            return "142710f02c3a11e8b42429f14557854a";
        }
        return "85076980f71911ea9dd3036418bd1100";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v20, types: [X.0vwx] */
    /* JADX WARN: Type inference failed for: r1v4, types: [X.0vwJ] */
    public final void LIZJ(C1765560vw7 c1765560vw7) {
        boolean z;
        if (!this.LIZIZ) {
            C1145460fnx c1145460fnx = C1145460fnx.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("storyOptimize VESDKLoader initVESDK start in Thread ");
            sb.append(ThreadMethodProxy.currentThread());
            sb.append(", in MainThread: ");
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() == Looper.myLooper()) {
                z = true;
            } else {
                z = false;
            }
            sb.append(z);
            C1G59.LJIILIIL(c1145460fnx, StringBuilderCache.release(sb));
            try {
                this.LIZLLL.lock();
                if (!this.LIZIZ) {
                    C0QNU.LIZIZ();
                    TELibraryLoaderManager.LJFF.LIZ(this.LIZ).LIZ();
                    if (((Boolean) EnableVEHook.LIZ.getValue()).booleanValue()) {
                        C765350TtS.LIZ.storeBoolean("key_ve_hook_switch", true);
                        C765350TtS.LIZ();
                    }
                    InterfaceC1766130vx2 interfaceC1766130vx2 = new InterfaceC1766130vx2() { // from class: X.0vwy
                    };
                    AlgorithmModelResourceFinder.Companion.getClass();
                    AlgorithmModelResourceFinder.commonResFinderInject = interfaceC1766130vx2;
                    LIZLLL(new ResourceFinder(this) { // from class: X.0vwJ
                        public final AssetResourceFinder LIZ;

                        @Override // com.bef.effectsdk.ResourceFinder
                        public final void release(long j) {
                            this.LIZ.release(j);
                        }

                        {
                            this.LIZ = new AssetResourceFinder(this.LIZ.getAssets(), "");
                        }

                        @Override // com.bef.effectsdk.ResourceFinder
                        public final long createNativeResourceFinder(long j) {
                            this.LIZ.createNativeResourceFinder(j);
                            return DownloadableModelSupport.getInstance().getResourceFinder().getNativeResourceFinder();
                        }
                    }, new InterfaceC1765640vwF() { // from class: X.0vwx
                    }, c1765560vw7);
                    Application context = this.LIZ;
                    Intrinsics.checkNotNullParameter(context, "context");
                    File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context);
                    Intrinsics.checkNotNullExpressionValue(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir, "getFilesDir(...)");
                    File fileResolve = FilesKt__UtilsKt.resolve(FilesKt__UtilsKt.resolve(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir, "vesdk"), "models");
                    if (fileResolve.exists()) {
                        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new LegacyEffectModels$removeLegacyEffectModelFiles$1(fileResolve, null), 3, null);
                    }
                    AObjectS41S0000000_35 aObjectS41S0000000_35 = new AObjectS41S0000000_35(4);
                    if (EnableOpenImageQualityReport.LIZ() || C3071010w.LIZ()) {
                        aObjectS41S0000000_35.invoke();
                    }
                    this.LIZIZ = true;
                }
                this.LIZLLL.unlock();
                C1G59.LJIILIIL(c1145460fnx, "storyOptimize VESDKLoader initVESDK end");
            } catch (Throwable th) {
                this.LIZLLL.unlock();
                throw th;
            }
        }
    }

    public static C1766020vwr LIZIZ(Application application, Gson gson, VESDKABManager vESDKABManager) {
        if (LJI == null) {
            synchronized (C1766020vwr.class) {
                if (LJI == null) {
                    LJI = new C1766020vwr(application, gson, vESDKABManager);
                }
            }
        }
        return LJI;
    }

    public C1766020vwr(Application application, Gson gson, VESDKABManager vESDKABManager) {
        LocalTestApi localTestApi;
        IVEExternalLibraryLoader vELibraryLoaderService;
        Object objExternalLibraryLoader;
        C1766150vx4 c1766150vx4 = C1766150vx4.LIZ;
        this.LIZLLL = new ReentrantLock();
        this.LIZJ = c1766150vx4;
        this.LJ = gson;
        this.LJFF = vESDKABManager;
        this.LIZ = application;
        if (ABManager.getInstance().getBooleanValue(true, "load_so_from_sdcard", 31744, false) && (localTestApi = (LocalTestApi) ServiceManager.get().getService(LocalTestApi.class)) != null && (vELibraryLoaderService = localTestApi.getVELibraryLoaderService()) != null && (objExternalLibraryLoader = vELibraryLoaderService.externalLibraryLoader(application)) != null && (objExternalLibraryLoader instanceof InterfaceC1765970vwm)) {
            NLE nle = NLE.LIZ;
            InterfaceC1765970vwm interfaceC1765970vwm = (InterfaceC1765970vwm) objExternalLibraryLoader;
            NLE.LIZLLL = new C1766060vwv(interfaceC1765970vwm);
            TENativeLibsLoader.setLibraryLoad(interfaceC1765970vwm);
        }
    }

    /* JADX WARN: Type inference failed for: r0v98, types: [X.0RuW] */
    public final void LIZLLL(C1765680vwJ c1765680vwJ, C1766080vwx c1766080vwx, C1765560vw7 c1765560vw7) {
        boolean zEnable;
        boolean zEnable2;
        int iIntValue;
        int iIntValue2;
        boolean zEnable3;
        int hDH265HWDecoderMinSide;
        boolean zEnable4;
        Byte bValueOf;
        Integer num;
        Integer num2;
        C704300RdB.LIZ(this.LIZ);
        C1766030vws c1766030vws = new C1766030vws(this.LJ, this.LJFF, c1765680vwJ, c1766080vwx, c1765560vw7);
        C704300RdB.LIZ = c1766030vws;
        c1766030vws.LJIIIZ.mkdirs();
        synchronized (C1764680vuh.LIZ) {
            if (!C1764680vuh.LIZIZ) {
                final C0R5O context = C704300RdB.LIZJ();
                final InterfaceC705590RfG interfaceC705590RfGLIZ = ((C1766030vws) C704300RdB.LIZJ()).LIZ();
                interfaceC705590RfGLIZ.LIZ("AVEnv initVESDK start");
                C1764680vuh.LIZ();
                VEMem vEMem = VEMem.getInstance();
                C704300RdB.LIZJ().getClass();
                vEMem.setIsLocalTest(false);
                VESDK.enableNewRecorder(true);
                ResourceFinder resourceFinder = ((C1766030vws) context).LIZJ;
                if (resourceFinder != null) {
                    VESDK.setEffectResourceFinder(resourceFinder);
                }
                InterfaceC1765640vwF interfaceC1765640vwF = ((C1766030vws) context).LIZLLL;
                if (interfaceC1765640vwF != null) {
                    VESDK.setCommonResourceFinder(interfaceC1765640vwF);
                }
                Intrinsics.checkNotNullParameter(context, "context");
                IESAppLogger.IESAppLoggerCallback iESAppLoggerCallback = (IESAppLogger.IESAppLoggerCallback) ((C1766030vws) context).LJIIIIZZ.getValue();
                if (iESAppLoggerCallback != null) {
                    IESAppLogger.sharedInstance().setAppLogCallback(((C1766030vws) C704300RdB.LIZJ()).LJIIJ, iESAppLoggerCallback, false);
                }
                VESDK.enableAsyncInitMonitor(true);
                VESDK.setABSetType(((C1766030vws) context).LJ);
                VESDK.init(C704300RdB.LIZIZ(), ((C1766030vws) context).LJIIIZ.getAbsolutePath());
                VESDK.setEffectAsynAPI(((Boolean) EnableEffectAsyncAPI.LIZ.getValue()).booleanValue());
                VESDK.setEnableStickerAmazing(true);
                int iIntValue3 = ((Number) EnableVECacheGLContext.LIZ.getValue()).intValue() | LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP;
                if (iIntValue3 > 0) {
                    VEEditor.setOptConfig(iIntValue3);
                }
                if (!Intrinsics.areEqual(C301700zU.LIZ(), "")) {
                    VESDK.setRuntimeConfig(C301700zU.LIZ());
                }
                VESDK.enableImport10BitByteVC1Video(EnableImport10BitByteVC1Video.getValue());
                C1766030vws c1766030vws2 = (C1766030vws) context;
                c1766030vws2.getClass();
                Boolean bool = C1766610vxo.LIZ;
                if (bool != null) {
                    zEnable = bool.booleanValue();
                } else {
                    zEnable = EnableH264HWDecoder.INSTANCE.enable();
                }
                VESDK.enableHDH264HWDecoder(zEnable, c1766030vws2.LIZIZ());
                if (bool == null) {
                    zEnable2 = EnableH264HWDecoder.INSTANCE.enable();
                } else {
                    zEnable2 = bool.booleanValue();
                }
                Map<String, Integer> map = C1766610vxo.LIZIZ;
                int hDH265HWDecoderHighFpsLowerLimit = 40;
                if (map != null && (num2 = map.get("higher_fps_threshold")) != null) {
                    iIntValue = num2.intValue();
                } else {
                    iIntValue = 40;
                }
                int hDH265HWDecoderHighFpsMinSide = 1070;
                if (map == null || (num = map.get("higher_fps_min_side_threshold")) == null) {
                    iIntValue2 = 1070;
                } else {
                    iIntValue2 = num.intValue();
                }
                VESDK.enableHighFpsH264HWDecoder(zEnable2, iIntValue, iIntValue2);
                VESDK.enableTTByteVC1Decoder(true);
                Boolean bool2 = C1766610vxo.LIZJ;
                if (bool2 != null) {
                    zEnable3 = bool2.booleanValue();
                } else {
                    zEnable3 = EnableHDH265HWDecoder.INSTANCE.enable();
                }
                Map<String, Integer> map2 = C1766610vxo.LIZLLL;
                if (map2 != null) {
                    Integer num3 = map2.get("lower_fps_min_side_threshold");
                    if (num3 != null) {
                        hDH265HWDecoderMinSide = num3.intValue();
                    } else {
                        hDH265HWDecoderMinSide = 1070;
                    }
                } else {
                    hDH265HWDecoderMinSide = HDH265HWDecoderMinSide.INSTANCE.getHDH265HWDecoderMinSide();
                }
                VESDK.enableHDByteVC1HWDecoder(zEnable3, hDH265HWDecoderMinSide);
                if (bool2 != null) {
                    zEnable4 = bool2.booleanValue();
                } else {
                    zEnable4 = EnableHDH265HWDecoder.INSTANCE.enable();
                }
                if (map2 != null) {
                    Integer num4 = map2.get("higher_fps_threshold");
                    if (num4 != null) {
                        hDH265HWDecoderHighFpsLowerLimit = num4.intValue();
                    }
                    Integer num5 = map2.get("higher_fps_min_side_threshold");
                    if (num5 != null) {
                        hDH265HWDecoderHighFpsMinSide = num5.intValue();
                    }
                } else {
                    hDH265HWDecoderHighFpsLowerLimit = HDH265HWDecoderHighFpsLowerLimit.INSTANCE.getHDH265HWDecoderHighFpsLowerLimit();
                    hDH265HWDecoderHighFpsMinSide = HDH265HWDecoderHighFpsMinSide.INSTANCE.getHDH265HWDecoderHighFpsMinSide();
                }
                VESDK.enableHighFpsByteVC1HWDecoder(zEnable4, hDH265HWDecoderHighFpsLowerLimit, hDH265HWDecoderHighFpsMinSide);
                VESDK.setUseNewEffectAlgorithmApi(true);
                if (((Boolean) SCreationConfig.LJJIIZ.getValue()).booleanValue()) {
                    TELogcat.setLogWriteFunction(interfaceC705590RfGLIZ.getALogSimpleWriteFuncAddr());
                }
                VESDK.registerLogger(new VELogProtocol() { // from class: X.0RfH
                    @Override // com.ss.android.vesdk.VELogProtocol
                    public final void logToLocal(int i, String str) {
                        if (i != 0) {
                            if (i != 1) {
                                if (i != 2) {
                                    if (i != 3) {
                                        if (i == 4) {
                                            InterfaceC705590RfG interfaceC705590RfG = interfaceC705590RfGLIZ;
                                            Intrinsics.checkNotNull(str);
                                            interfaceC705590RfG.logE(str);
                                            return;
                                        }
                                        return;
                                    }
                                    InterfaceC705590RfG interfaceC705590RfG2 = interfaceC705590RfGLIZ;
                                    Intrinsics.checkNotNull(str);
                                    interfaceC705590RfG2.LIZIZ(str);
                                    return;
                                }
                                InterfaceC705590RfG interfaceC705590RfG3 = interfaceC705590RfGLIZ;
                                Intrinsics.checkNotNull(str);
                                interfaceC705590RfG3.LIZ(str);
                                return;
                            }
                            InterfaceC705590RfG interfaceC705590RfG4 = interfaceC705590RfGLIZ;
                            Intrinsics.checkNotNull(str);
                            interfaceC705590RfG4.logD(str);
                            return;
                        }
                        InterfaceC705590RfG interfaceC705590RfG5 = interfaceC705590RfGLIZ;
                        Intrinsics.checkNotNull(str);
                        interfaceC705590RfG5.logD(str);
                    }
                }, false);
                int i = 5;
                if (C019J.LIZ()) {
                    bValueOf = (byte) 15;
                } else {
                    int iLIZ = ToolsALogEnableLevel.LIZ();
                    byte b = 7;
                    if (iLIZ != 2 && iLIZ != 3) {
                        b = iLIZ != 4 ? iLIZ != 5 ? (byte) 1 : (byte) 3 : (byte) 7;
                    }
                    bValueOf = Byte.valueOf(b);
                }
                if (bValueOf != null) {
                    VESDK.setLogLevel(bValueOf.byteValue());
                }
                if (ToolsALogEnableLevel.LIZ() > 2) {
                    int iLIZ2 = ToolsALogEnableLevel.LIZ();
                    if (iLIZ2 != 2) {
                        if (iLIZ2 != 3) {
                            if (iLIZ2 != 4) {
                                if (iLIZ2 != 5) {
                                    i = 6;
                                }
                            } else {
                                i = 4;
                            }
                        } else {
                            i = 3;
                        }
                    } else {
                        i = 2;
                    }
                    Integer numValueOf = Integer.valueOf(i);
                    if (numValueOf != null) {
                        VESDK.setEffectLogLevel(numValueOf.intValue());
                    }
                }
                VESDK.exceptionMonitorRegister(new InterfaceC1757400vix() { // from class: X.0vwu
                    @Override // X.InterfaceC1757400vix
                    public final void onException(Throwable th) {
                        InterfaceC1766070vww interfaceC1766070vww = (InterfaceC1766070vww) ((C1766030vws) context).LJII.getValue();
                        if (interfaceC1766070vww != null) {
                            Intrinsics.checkNotNull(th);
                            interfaceC1766070vww.ensureNotReachHere(th);
                        }
                    }
                });
                interfaceC705590RfGLIZ.LIZ("AVEnv initVESDK end");
                VESDK.setAppFiled(((C1766030vws) context).LJ);
                VESDK.monitorRegister((InterfaceC1766070vww) c1766030vws2.LJII.getValue());
                C704300RdB.LIZJ().getClass();
                C1764680vuh.LIZIZ = true;
            }
        }
        C715030RuU.LIZ = new C715010RuS(new InterfaceC715020RuT() { // from class: X.0RuW
        });
        if (((EffectAMGDiskCacheConfigModel) EffectAMGCacheConfig.LIZIZ.getValue()).getEnable()) {
            String strLJ = C2268221DjV.LIZ().LIZ().getFileProvider().LJ("effectamg");
            try {
                File file = new File(strLJ);
                if (!file.exists()) {
                    file.mkdirs();
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.por1.in.ves1", "afvesdkin", "java/lang/Throwable", ProfileManager.VERSION);
            }
            TEEffectUtils.setDiskCacheDirectory(strLJ);
        }
    }
}
