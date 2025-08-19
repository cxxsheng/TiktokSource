package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.creationkit.domainservice.RecommendImpl;
import com.bytedance.creationkit.domainservice.extractor.VEFeatureExtractor;
import com.bytedance.creationkit.domainservice.mob.Mob$NPErrorCode;
import com.bytedance.creationkit.domainservice.model.Asset;
import com.bytedance.creationkit.domainservice.model.ILAFeatureInfoWrapper;
import com.bytedance.creationkit.domainservice.model.MaterialFeatureBean;
import com.bytedance.creationkit.domainservice.model.VEFeatureInfoWrapper;
import com.bytedance.creationkit.jni.LogLevel;
import com.bytedance.creationkit.jni.LoggerListener;
import com.bytedance.creationkit.jni.NPApplyTarget;
import com.bytedance.creationkit.jni.NPDynamicSlotInfo;
import com.bytedance.creationkit.jni.NPError;
import com.bytedance.creationkit.jni.NPFollowShootParam;
import com.bytedance.creationkit.jni.NPGenericTemplateApplyCallback;
import com.bytedance.creationkit.jni.NPGenericTemplateInfo;
import com.bytedance.creationkit.jni.NPGenericTemplatePreprocessMaterialCallback;
import com.bytedance.creationkit.jni.NPGenericTemplatePresetProcessCallback;
import com.bytedance.creationkit.jni.NPGenericTemplateService;
import com.bytedance.creationkit.jni.NPGenericTemplateServiceConfig;
import com.bytedance.creationkit.jni.NPLogger;
import com.bytedance.creationkit.jni.NPPreprocessParams;
import com.bytedance.creationkit.jni.NPPreset;
import com.bytedance.creationkit.jni.NPRecommendScene;
import com.bytedance.creationkit.jni.NPThreadPoolExecutor;
import com.bytedance.creationkit.jni.ResourcePriorityStrategy;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.ies.nle.editor_jni.NLEAlgorithmPath;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.vesdk.clipparam.VEAlgorithmPath;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yoM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1876070yoM {
    public static final /* synthetic */ int LIZLLL = 0;
    public final NPGenericTemplateService LIZ;
    public RecommendImpl LIZIZ;
    public final TransmitHandler LIZJ;

    public final RecommendImpl LJII() {
        RecommendImpl recommendImpl = this.LIZIZ;
        if (recommendImpl != null) {
            return recommendImpl;
        }
        "must call init() first!".toString();
        throw new IllegalArgumentException("must call init() first!");
    }

    static {
        if (C1876120yoR.LJ == null) {
            C1879580yu1 c1879580yu1 = C1879580yu1.LIZ;
            if (C1876120yoR.LIZIZ && c1879580yu1 != null) {
                NPThreadPoolExecutor.setAndroidExecutor(c1879580yu1);
            }
            C1876120yoR.LJ = c1879580yu1;
        }
        if (C1876120yoR.LIZLLL == null) {
            LoggerListener loggerListener = new LoggerListener() { // from class: X.0yoT
                @Override // com.bytedance.creationkit.jni.LoggerListener
                public final void onLog(LogLevel logLevel, String str) {
                    if (logLevel != null) {
                        int[] iArr = C1876250yoe.LIZ;
                        logLevel.ordinal();
                    }
                }
            };
            if (C1876120yoR.LIZIZ) {
                NPLogger.obtain().setDelegate(loggerListener);
            }
            C1876120yoR.LIZLLL = loggerListener;
        }
    }

    public static NLEAlgorithmPath LIZJ(VEAlgorithmPath vEAlgorithmPath) {
        NLEAlgorithmPath nLEAlgorithmPath = new NLEAlgorithmPath();
        nLEAlgorithmPath.LJIIJJI(vEAlgorithmPath.getMode());
        nLEAlgorithmPath.LJIILJJIL(vEAlgorithmPath.getType());
        nLEAlgorithmPath.LJIIIIZZ(vEAlgorithmPath.getVeBeatsPath());
        nLEAlgorithmPath.LJIIIZ(vEAlgorithmPath.getDownBeatsPath());
        nLEAlgorithmPath.LJIIL(vEAlgorithmPath.getNoStrengthBeatsPath());
        nLEAlgorithmPath.LJIILIIL(vEAlgorithmPath.getOnlineBeatsPath());
        nLEAlgorithmPath.LJIIJ(vEAlgorithmPath.getManMadePath());
        return nLEAlgorithmPath;
    }

    public final MaterialFeatureBean LJIIIIZZ(Asset asset) {
        Intrinsics.checkNotNullParameter(asset, "asset");
        LJII();
        if (RecommendImpl.LJ) {
            if (RecommendImpl.LJ) {
                InterfaceC1874890ymS interfaceC1874890ymSLIZ = VEFeatureExtractor.VEFeatureDatabase.LIZ();
                String localId = asset.getLocalId();
                Intrinsics.checkNotNullExpressionValue(localId, "asset.localId");
                if (interfaceC1874890ymSLIZ.LIZIZ(localId) != null) {
                    InterfaceC1874890ymS interfaceC1874890ymSLIZ2 = VEFeatureExtractor.VEFeatureDatabase.LIZ();
                    String localId2 = asset.getLocalId();
                    Intrinsics.checkNotNullExpressionValue(localId2, "asset.localId");
                    return new MaterialFeatureBean(asset, new VEFeatureInfoWrapper(interfaceC1874890ymSLIZ2.LIZIZ(localId2), false, false, false, 0, 0L, 0L), new ILAFeatureInfoWrapper(null, false, false, false, 0L, false, false, false, false, false, false), 0L);
                }
                C1874860ymP.LIZ("asset_feature_info_repository ", Intrinsics.stringPlus("getSingleFrameFeatureFromDB not ready, asset = ", asset.getLocalId()));
                return null;
            }
            throw new RuntimeException("RecommendImpl have not bean initialized");
        }
        throw new RuntimeException("RecommendImpl have not bean initialized");
    }

    public C1876070yoM(NPRecommendScene scene, Context context) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(context, "context");
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "GenericTemplateService_<init>_mainHandler");
        this.LIZJ = transmitHandler;
        NPGenericTemplateServiceConfig nPGenericTemplateServiceConfig = new NPGenericTemplateServiceConfig();
        nPGenericTemplateServiceConfig.setRecommendScene(scene);
        this.LIZ = new NPGenericTemplateService(nPGenericTemplateServiceConfig);
    }

    public final void LIZLLL(List materials, C1875260yn3 c1875260yn3, C1875200ymx callback) {
        Intrinsics.checkNotNullParameter(materials, "materials");
        Intrinsics.checkNotNullParameter(callback, "callback");
        RecommendImpl recommendImplLJII = LJII();
        if (RecommendImpl.LJ) {
            ((InterfaceC1875170ymu) recommendImplLJII.LIZJ.getValue()).LIZJ(materials, c1875260yn3, callback);
            return;
        }
        throw new RuntimeException("RecommendImpl have not bean initialized");
    }

    public final void LJ(CKGenericTemplateModel templateModel, ResourcePriorityStrategy strategy, NPGenericTemplatePresetProcessCallback callback) {
        Intrinsics.checkNotNullParameter(templateModel, "templateModel");
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        Intrinsics.checkNotNullParameter(callback, "callback");
        NPGenericTemplateInfo nPGenericTemplateInfoLIZLLL = C1879550yty.LIZLLL(templateModel);
        NPGenericTemplateService nPGenericTemplateService = this.LIZ;
        if (nPGenericTemplateService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("templateService");
            nPGenericTemplateService = null;
        }
        nPGenericTemplateService.fetchGenericTemplate(nPGenericTemplateInfoLIZLLL, strategy, callback);
        callback.delete();
    }

    public final InterfaceC1875160ymt LJFF(List<? extends Asset> materials, C1875260yn3 requestModel, InterfaceC1875220ymz callback) {
        Intrinsics.checkNotNullParameter(materials, "materials");
        Intrinsics.checkNotNullParameter(requestModel, "requestModel");
        Intrinsics.checkNotNullParameter(callback, "callback");
        RecommendImpl recommendImplLJII = LJII();
        if (RecommendImpl.LJ) {
            return ((InterfaceC1875170ymu) recommendImplLJII.LIZJ.getValue()).LIZIZ(materials, requestModel, false, callback);
        }
        throw new RuntimeException("RecommendImpl have not bean initialized");
    }

    public final ArrayList<NPDynamicSlotInfo> LJI(NPApplyTarget target, CKGenericTemplateModel templateModel, boolean z) {
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(templateModel, "templateModel");
        NPGenericTemplateInfo nPGenericTemplateInfoLIZLLL = C1879550yty.LIZLLL(templateModel);
        NPGenericTemplateService nPGenericTemplateService = this.LIZ;
        if (nPGenericTemplateService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("templateService");
            nPGenericTemplateService = null;
        }
        ArrayList<NPDynamicSlotInfo> mutableSlotInfos = nPGenericTemplateService.getMutableSlotInfos(target, nPGenericTemplateInfoLIZLLL, z);
        Intrinsics.checkNotNullExpressionValue(mutableSlotInfos, "templateService.getMutab…o, deduplicateCloneSlots)");
        return mutableSlotInfos;
    }

    public final boolean LJIIIZ(CKGenericTemplateModel templateModel, NPApplyTarget nPApplyTarget, ArrayList<NPFollowShootParam> arrayList, String preProcessPath) {
        Intrinsics.checkNotNullParameter(templateModel, "templateModel");
        Intrinsics.checkNotNullParameter(preProcessPath, "preProcessPath");
        NPGenericTemplateInfo nPGenericTemplateInfoLIZLLL = C1879550yty.LIZLLL(templateModel);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        NPGenericTemplateService nPGenericTemplateService = this.LIZ;
        if (nPGenericTemplateService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("templateService");
            nPGenericTemplateService = null;
        }
        return nPGenericTemplateService.isTemplateNeedPreprocess(nPGenericTemplateInfoLIZLLL, nPApplyTarget, arrayList, preProcessPath);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long LJIIJ(CKGenericTemplateModel templateModel, ArrayList arrayList, ArrayList arrayList2, NPGenericTemplatePreprocessMaterialCallback nPGenericTemplatePreprocessMaterialCallback) {
        ArrayList arrayList3 = arrayList2;
        Intrinsics.checkNotNullParameter(templateModel, "templateModel");
        NPGenericTemplateInfo nPGenericTemplateInfoLIZLLL = C1879550yty.LIZLLL(templateModel);
        if (arrayList3 == null) {
            arrayList3 = new ArrayList();
        }
        NPGenericTemplateService nPGenericTemplateService = this.LIZ;
        NPGenericTemplateService nPGenericTemplateService2 = nPGenericTemplateService;
        if (nPGenericTemplateService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("templateService");
            nPGenericTemplateService2 = 0;
        }
        long jPreprocessGenericTemplate = nPGenericTemplateService2.preprocessGenericTemplate(nPGenericTemplateInfoLIZLLL, arrayList, arrayList3, nPGenericTemplatePreprocessMaterialCallback, "", true);
        nPGenericTemplatePreprocessMaterialCallback.delete();
        return jPreprocessGenericTemplate;
    }

    public final void LJIIJJI(NPApplyTarget target, CKGenericTemplateModel templateModel, NPDynamicSlotInfo npDynamicSlotInfo, boolean z) {
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(templateModel, "templateModel");
        Intrinsics.checkNotNullParameter(npDynamicSlotInfo, "npDynamicSlotInfo");
        NPGenericTemplateInfo nPGenericTemplateInfoLIZLLL = C1879550yty.LIZLLL(templateModel);
        NPGenericTemplateService nPGenericTemplateService = this.LIZ;
        if (nPGenericTemplateService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("templateService");
            nPGenericTemplateService = null;
        }
        nPGenericTemplateService.updateMutableSlotInfo(target, nPGenericTemplateInfoLIZLLL, npDynamicSlotInfo, z);
    }

    public static void LIZ(final C1876070yoM c1876070yoM, CKGenericTemplateModel templateModel, final NPApplyTarget nPApplyTarget, ArrayList arrayList, final NPGenericTemplateApplyCallback nPGenericTemplateApplyCallback) {
        final ArrayList arrayList2 = arrayList;
        final boolean z = false;
        final boolean z2 = true;
        Intrinsics.checkNotNullParameter(templateModel, "templateModel");
        if (nPApplyTarget != null) {
            NPGenericTemplateInfo nPGenericTemplateInfoLIZLLL = C1879550yty.LIZLLL(templateModel);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
            }
            NPGenericTemplatePresetProcessCallback nPGenericTemplatePresetProcessCallback = new NPGenericTemplatePresetProcessCallback() { // from class: X.0yoN
                @Override // com.bytedance.creationkit.jni.NPGenericTemplatePresetProcessCallback
                public final void onFailure(NPError nPError) {
                    NPGenericTemplateApplyCallback nPGenericTemplateApplyCallback2 = nPGenericTemplateApplyCallback;
                    if (nPGenericTemplateApplyCallback2 != null) {
                        nPGenericTemplateApplyCallback2.onFailure(nPError);
                    }
                }

                @Override // com.bytedance.creationkit.jni.NPGenericTemplatePresetProcessCallback
                public final void onProgress(float f) {
                    NPGenericTemplateApplyCallback nPGenericTemplateApplyCallback2 = nPGenericTemplateApplyCallback;
                    if (nPGenericTemplateApplyCallback2 != null) {
                        nPGenericTemplateApplyCallback2.onProgress(f);
                    }
                }

                @Override // com.bytedance.creationkit.jni.NPGenericTemplatePresetProcessCallback
                public final void onSuccess(final NPPreset nPPreset) {
                    NPGenericTemplateApplyCallback nPGenericTemplateApplyCallback2;
                    if (nPPreset == null) {
                        NPError nPError = new NPError("GenericTemplate_apply", Mob$NPErrorCode.InvalidPresetTarget.getValue(), "preset is null");
                        NPGenericTemplateApplyCallback nPGenericTemplateApplyCallback3 = nPGenericTemplateApplyCallback;
                        if (nPGenericTemplateApplyCallback3 != null) {
                            nPGenericTemplateApplyCallback3.onFailure(nPError);
                            return;
                        }
                        return;
                    }
                    try {
                        if (z) {
                            final C1876070yoM c1876070yoM2 = c1876070yoM;
                            TransmitHandler transmitHandler = c1876070yoM2.LIZJ;
                            final NPApplyTarget nPApplyTarget2 = nPApplyTarget;
                            final ArrayList<NPFollowShootParam> arrayList3 = arrayList2;
                            final NPGenericTemplateApplyCallback nPGenericTemplateApplyCallback4 = nPGenericTemplateApplyCallback;
                            final boolean z3 = z2;
                            transmitHandler.post(new Runnable() { // from class: X.0yoO
                                @Override // java.lang.Runnable
                                public final void run() {
                                    C1876070yoM this$0 = c1876070yoM2;
                                    NPPreset nPPreset2 = nPPreset;
                                    NPApplyTarget nPApplyTarget3 = nPApplyTarget2;
                                    ArrayList<NPFollowShootParam> actualFollowShootParams = arrayList3;
                                    NPGenericTemplateApplyCallback nPGenericTemplateApplyCallback5 = nPGenericTemplateApplyCallback4;
                                    boolean z4 = z3;
                                    Intrinsics.checkNotNullParameter(this$0, "this$0");
                                    Intrinsics.checkNotNullParameter(actualFollowShootParams, "$actualFollowShootParams");
                                    NPGenericTemplateService nPGenericTemplateService = this$0.LIZ;
                                    if (nPGenericTemplateService == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("templateService");
                                        nPGenericTemplateService = null;
                                    }
                                    nPGenericTemplateService.applyGenericTemplate(nPPreset2, nPApplyTarget3, actualFollowShootParams, nPGenericTemplateApplyCallback5);
                                    if (z4 && nPGenericTemplateApplyCallback5 != null) {
                                        nPGenericTemplateApplyCallback5.delete();
                                    }
                                }
                            });
                            return;
                        }
                        NPGenericTemplateService nPGenericTemplateService = c1876070yoM.LIZ;
                        if (nPGenericTemplateService == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("templateService");
                            nPGenericTemplateService = null;
                        }
                        nPGenericTemplateService.applyGenericTemplate(nPPreset, nPApplyTarget, arrayList2, nPGenericTemplateApplyCallback);
                        if (!z2 || (nPGenericTemplateApplyCallback2 = nPGenericTemplateApplyCallback) == null) {
                            return;
                        }
                        nPGenericTemplateApplyCallback2.delete();
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.cre8.applicationservice.GenericTemplateService$applyGenericTemplate$presetCallback$1", "osu", "java/lang/Exception", ProfileManager.VERSION);
                        NPError nPError2 = new NPError("GenericTemplate_apply", Mob$NPErrorCode.ApplyPresetFail.getValue(), "apply preset fail ");
                        NPGenericTemplateApplyCallback nPGenericTemplateApplyCallback5 = nPGenericTemplateApplyCallback;
                        if (nPGenericTemplateApplyCallback5 != null) {
                            nPGenericTemplateApplyCallback5.onFailure(nPError2);
                        }
                        NPGenericTemplateApplyCallback nPGenericTemplateApplyCallback6 = nPGenericTemplateApplyCallback;
                        if (nPGenericTemplateApplyCallback6 == null) {
                            return;
                        }
                        nPGenericTemplateApplyCallback6.delete();
                    }
                }
            };
            NPGenericTemplateService nPGenericTemplateService = c1876070yoM.LIZ;
            if (nPGenericTemplateService == null) {
                Intrinsics.throwUninitializedPropertyAccessException("templateService");
                nPGenericTemplateService = null;
            }
            nPGenericTemplateService.fetchPresetByTemplateInfo(nPGenericTemplateInfoLIZLLL, nPGenericTemplatePresetProcessCallback);
            nPGenericTemplatePresetProcessCallback.delete();
        }
    }

    public final long LIZIZ(CKGenericTemplateModel templateModel, NPApplyTarget nPApplyTarget, NPGenericTemplateApplyCallback nPGenericTemplateApplyCallback, NPPreprocessParams preprocessParams, ArrayList<NPFollowShootParam> arrayList) {
        ArrayList<NPFollowShootParam> arrayList2 = arrayList;
        Intrinsics.checkNotNullParameter(templateModel, "templateModel");
        Intrinsics.checkNotNullParameter(preprocessParams, "preprocessParams");
        NPGenericTemplateInfo nPGenericTemplateInfoLIZLLL = C1879550yty.LIZLLL(templateModel);
        if (arrayList2 == null) {
            arrayList2 = new ArrayList<>();
        }
        NPGenericTemplateService nPGenericTemplateService = this.LIZ;
        if (nPGenericTemplateService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("templateService");
            nPGenericTemplateService = null;
        }
        return nPGenericTemplateService.applyGenericTemplateWithPreprocess(nPGenericTemplateInfoLIZLLL, nPApplyTarget, preprocessParams, arrayList2, nPGenericTemplateApplyCallback);
    }
}
