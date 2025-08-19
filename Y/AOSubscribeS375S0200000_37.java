package Y;

import X.C0S1H;
import X.C1098190eZi;
import X.C1875090ymm;
import X.C1875110ymo;
import X.C1875260yn3;
import X.C1875270yn4;
import X.C1900580zRt;
import X.C1900620zRx;
import X.C1900900zSP;
import X.C2268221DjV;
import X.C542870LAs;
import X.C567980M9h;
import X.InterfaceC1875210ymy;
import X.InterfaceC1875220ymz;
import X.InterfaceC1900680zS3;
import X.InterfaceC1900920zSR;
import X.InterfaceC1900930zSS;
import X.InterfaceC567990M9i;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.creationkit.domainservice.model.Asset;
import com.bytedance.creationkit.domainservice.model.MaterialFeatureBean;
import com.bytedance.creationkit.domainservice.recommend.NetRecommend;
import com.bytedance.creativex.stickpoint.core.CXStickPointMusic;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateRecommendData;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateRecommendList;
import com.bytedance.locallife.poi.poidetail.container.plugin.perf.PoiPerfGsonOptPlugin;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.newdetail.plugin.GsonOptimizePlugin;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.repository.params.GenericTemplateFetcherRequest;
import com.ss.android.ugc.gamora.editor.effectsticker.RetryFetchPanelName;
import com.ss.android.ugc.gamora.editor.effectsticker.fetcher.DefaultGenericTemplateRepository;
import com.ss.android.ugc.gamora.editor.effectsticker.mob.EditEffectPanelPerfMonitor;
import com.ss.android.ugc.gamora.editor.effectsticker.mob.PanelEndStage;
import com.ss.android.ugc.gamora.editor.effectsticker.utils.AppGenericTemplateService;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.vesdk.VEListener;
import com.ss.android.vesdk.VEVideoEncodeSettings;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.internal.ALambdaS974S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public class AOSubscribeS375S0200000_37 implements ObservableOnSubscribe {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter observableEmitter) {
        switch (this.$t) {
            case 0:
                subscribe$0(this, observableEmitter);
                break;
            case 1:
                subscribe$1(this, observableEmitter);
                break;
            case 2:
                subscribe$2(this, observableEmitter);
                break;
            case 3:
                subscribe$3(this, observableEmitter);
                break;
            case 4:
                subscribe$4(this, observableEmitter);
                break;
            case 5:
                subscribe$5(this, observableEmitter);
                break;
            case 6:
                subscribe$6(this, observableEmitter);
                break;
        }
    }

    public static final void subscribe$2(AOSubscribeS375S0200000_37 aOSubscribeS375S0200000_37, final ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        ((C1900580zRt) aOSubscribeS375S0200000_37.l0).LIZLLL.LIZ(new InterfaceC1900680zS3() { // from class: X.0zRn
            @Override // X.InterfaceC1900680zS3
            public final void LIZIZ(CXStickPointMusic musicModel, boolean z) {
                Intrinsics.checkNotNullParameter(musicModel, "musicModel");
            }

            @Override // X.InterfaceC1900680zS3
            public final void LIZ(CXStickPointMusic musicModel, boolean z) {
                Intrinsics.checkNotNullParameter(musicModel, "musicModel");
                if (z) {
                    emitter.onNext(musicModel);
                    emitter.onComplete();
                } else {
                    emitter.onError(new IllegalStateException("music download failed"));
                }
            }
        }, (CXStickPointMusic) aOSubscribeS375S0200000_37.l1);
    }

    public static final void subscribe$3(AOSubscribeS375S0200000_37 aOSubscribeS375S0200000_37, ObservableEmitter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((PoiPerfGsonOptPlugin) aOSubscribeS375S0200000_37.l0).LJI().f7976m.getAdapter((Class) aOSubscribeS375S0200000_37.l1);
    }

    public static final void subscribe$4(AOSubscribeS375S0200000_37 aOSubscribeS375S0200000_37, ObservableEmitter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((GsonOptimizePlugin) aOSubscribeS375S0200000_37.l0).LJ().n.getAdapter((Class) aOSubscribeS375S0200000_37.l1);
    }

    public static final void subscribe$0(AOSubscribeS375S0200000_37 aOSubscribeS375S0200000_37, ObservableEmitter emitter) {
        Object next;
        C1875090ymm this$0 = (C1875090ymm) aOSubscribeS375S0200000_37.l0;
        C1875110ymo this$1 = (C1875110ymo) aOSubscribeS375S0200000_37.l1;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(this$1, "this$1");
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        NetRecommend netRecommend = new NetRecommend(this$0.LIZ, this$1.LIZIZ);
        AndroidSchedulers.mainThread().scheduleDirect(new ARunnableS373S0100000_37(this$1, 5));
        try {
            List<Asset> list = this$1.LIZ;
            ArrayList arrayList = new ArrayList();
            for (Asset asset : list) {
                Iterator it = ((CopyOnWriteArrayList) this$1.LJII).iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (Intrinsics.areEqual(((MaterialFeatureBean) next).getAsset().getLocalId(), asset.getLocalId())) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                MaterialFeatureBean materialFeatureBean = (MaterialFeatureBean) next;
                if (materialFeatureBean != null) {
                    arrayList.add(materialFeatureBean);
                }
            }
            netRecommend.LIZ(arrayList, new ALambdaS974S0100000_37(emitter, (ObservableEmitter<CKGenericTemplateRecommendData>) 4));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cre8.dom1.co.rec152", "renet9", "java/lang/Throwable", ProfileManager.VERSION);
            emitter.tryOnError(th);
        }
    }

    public static final void subscribe$1(AOSubscribeS375S0200000_37 aOSubscribeS375S0200000_37, final ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        FileUtils.LJIJ((String) ((C1900580zRt) aOSubscribeS375S0200000_37.l0).LJIIIZ.getValue());
        FileUtils.ensureDirExists(new File((String) ((C1900580zRt) aOSubscribeS375S0200000_37.l0).LJIIIZ.getValue()));
        String absolutePath = new File((String) ((C1900580zRt) aOSubscribeS375S0200000_37.l0).LJIIIZ.getValue(), C542870LAs.LIZIZ("synthesis")).getAbsolutePath();
        C0S1H c0s1h = ((C1900580zRt) aOSubscribeS375S0200000_37.l0).LJIIL;
        if (c0s1h == null) {
            Intrinsics.throwUninitializedPropertyAccessException("veEditor");
            c0s1h = null;
        }
        C1900580zRt c1900580zRt = (C1900580zRt) aOSubscribeS375S0200000_37.l0;
        c1900580zRt.getClass();
        VEVideoEncodeSettings.Builder builder = new VEVideoEncodeSettings.Builder(2);
        C1900620zRx c1900620zRx = c1900580zRt.LIZIZ;
        builder.setVideoRes(c1900620zRx.LIZ, c1900620zRx.LIZIZ);
        c1900580zRt.LIZIZ.getClass();
        builder.setResizeMode(1);
        builder.setEncodeProfile(c1900580zRt.LIZIZ.LIZJ);
        c1900580zRt.LIZIZ.getClass();
        builder.setSupportHwEnc(true);
        c1900580zRt.LIZIZ.getClass();
        builder.setFps(30);
        c1900580zRt.LIZIZ.getClass();
        builder.setBps(4194304);
        builder.setExternalSettings(c1900580zRt.LIZIZ.LJFF);
        VEVideoEncodeSettings vEVideoEncodeSettingsBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(vEVideoEncodeSettingsBuild, "with(...)");
        Intrinsics.checkNotNull(absolutePath);
        final C1900900zSP c1900900zSP = new C1900900zSP(c0s1h, vEVideoEncodeSettingsBuild, absolutePath);
        c1900900zSP.LIZLLL.add(new InterfaceC1900930zSS() { // from class: X.0zSQ
            @Override // X.InterfaceC1900930zSS
            public final void onComplete(String outputVideoPath) {
                Intrinsics.checkNotNullParameter(outputVideoPath, "outputVideoPath");
                emitter.onNext(outputVideoPath);
                emitter.onComplete();
            }
        });
        c1900900zSP.LJ.add(new InterfaceC1900920zSR() { // from class: X.02h1
            @Override // X.InterfaceC1900920zSR
            public final void LIZ(int i, int i2, float f, String str) {
                ObservableEmitter<String> observableEmitter = emitter;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("compile exception: [");
                sb.append(i);
                sb.append("][");
                sb.append(i2);
                sb.append("][");
                sb.append(f);
                sb.append("][");
                sb.append(str);
                sb.append(']');
                observableEmitter.onError(new IllegalStateException(StringBuilderCache.release(sb)));
            }
        });
        C567980M9h c567980M9h = (C567980M9h) aOSubscribeS375S0200000_37.l1;
        VEListener.VEEditorCompileListener vEEditorCompileListener = new VEListener.VEEditorCompileListener() { // from class: X.0zSO
            @Override // com.ss.android.vesdk.VEListener.VEEditorCompileListener
            public final void onCompileDone() {
                C1900900zSP c1900900zSP2 = c1900900zSP;
                String str = c1900900zSP2.LIZJ;
                if (!c1900900zSP2.LJI.get()) {
                    Iterator<InterfaceC1900930zSS> it = c1900900zSP2.LIZLLL.iterator();
                    while (it.hasNext()) {
                        it.next().onComplete(str);
                    }
                }
                C1900900zSP c1900900zSP3 = c1900900zSP;
                if (c1900900zSP3.LJI.compareAndSet(false, true)) {
                    c1900900zSP3.LIZ.destroy();
                }
            }

            @Override // com.ss.android.vesdk.VEListener.VEEditorCompileListener
            public final void onCompileProgress(float f) {
                C1900900zSP c1900900zSP2 = c1900900zSP;
                if (!c1900900zSP2.LJI.get()) {
                    Iterator<InterfaceC1900940zST> it = c1900900zSP2.LJFF.iterator();
                    while (it.hasNext()) {
                        it.next().LIZ();
                    }
                }
            }

            @Override // com.ss.android.vesdk.VEListener.VEEditorCompileListener
            public final void onCompileError(int i, int i2, float f, String str) {
                C1900900zSP c1900900zSP2 = c1900900zSP;
                if (!c1900900zSP2.LJI.get()) {
                    Iterator<InterfaceC1900920zSR> it = c1900900zSP2.LJ.iterator();
                    while (it.hasNext()) {
                        it.next().LIZ(i, i2, f, str);
                    }
                }
                C1900900zSP c1900900zSP3 = c1900900zSP;
                if (c1900900zSP3.LJI.compareAndSet(false, true)) {
                    c1900900zSP3.LIZ.destroy();
                }
            }
        };
        if (c567980M9h != null && c567980M9h.LIZIZ()) {
            return;
        }
        c1900900zSP.LIZ.LJLLILLLL(c1900900zSP.LIZJ, null, c1900900zSP.LIZIZ, vEEditorCompileListener);
        if (c567980M9h == null) {
            return;
        }
        c567980M9h.LIZJ(new InterfaceC567990M9i() { // from class: X.0zSN
            @Override // X.InterfaceC567990M9i
            public final void onCancel() {
                C1900900zSP c1900900zSP2 = c1900900zSP;
                if (c1900900zSP2.LJI.compareAndSet(false, true)) {
                    c1900900zSP2.LIZ.destroy();
                }
            }
        });
    }

    public static final void subscribe$5(AOSubscribeS375S0200000_37 aOSubscribeS375S0200000_37, final ObservableEmitter emitter) {
        C1875260yn3 c1875260yn3LIZ;
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        DefaultGenericTemplateRepository defaultGenericTemplateRepository = (DefaultGenericTemplateRepository) aOSubscribeS375S0200000_37.l0;
        GenericTemplateFetcherRequest genericTemplateFetcherRequest = (GenericTemplateFetcherRequest) aOSubscribeS375S0200000_37.l1;
        defaultGenericTemplateRepository.getClass();
        String str = genericTemplateFetcherRequest.LJIIJ;
        if (Intrinsics.areEqual(str, RetryFetchPanelName.MULTI_PHOTO.getValue())) {
            c1875260yn3LIZ = defaultGenericTemplateRepository.LJ.invoke();
        } else if (Intrinsics.areEqual(str, RetryFetchPanelName.MULTI_WITH_VIDEO.getValue())) {
            c1875260yn3LIZ = defaultGenericTemplateRepository.LJFF.invoke();
        } else {
            c1875260yn3LIZ = C1875260yn3.LIZ(defaultGenericTemplateRepository.LJ(), C1875270yn4.LIZ(defaultGenericTemplateRepository.LJ().LIZIZ, genericTemplateFetcherRequest.getImageUrl(), null, 55));
        }
        C1098190eZi c1098190eZi = C1098190eZi.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetchGenericTemplatePanel extractFrameStrategy = ");
        sb.append(c1875260yn3LIZ);
        ToolsLogUtil.i(c1098190eZi, StringBuilderCache.release(sb));
        C2268221DjV.LIZ().LJJJLZIJ();
        AppGenericTemplateService appGenericTemplateService = AppGenericTemplateService.LIZ;
        List<Asset> listInvoke = ((DefaultGenericTemplateRepository) aOSubscribeS375S0200000_37.l0).LIZ.invoke();
        final DefaultGenericTemplateRepository defaultGenericTemplateRepository2 = (DefaultGenericTemplateRepository) aOSubscribeS375S0200000_37.l0;
        final GenericTemplateFetcherRequest genericTemplateFetcherRequest2 = (GenericTemplateFetcherRequest) aOSubscribeS375S0200000_37.l1;
        appGenericTemplateService.LJJ(listInvoke, c1875260yn3LIZ, new InterfaceC1875220ymz() { // from class: X.0ynX
            @Override // X.InterfaceC1875210ymy
            public final void LIZJ() {
                ToolsLogUtil.d(C1098190eZi.LIZIZ, "fetchGenericTemplatePanel onRecommendRequestStart");
                defaultGenericTemplateRepository2.LIZJ.LJII.put("time_stamp_fetch_recommend_list_data_start", String.valueOf(System.currentTimeMillis()));
            }

            @Override // X.InterfaceC1875150yms
            public final void onCancel() {
                ToolsLogUtil.d(C1098190eZi.LIZIZ, "fetchGenericTemplatePanel onCancel");
                if (emitter.isDisposed()) {
                    return;
                }
                emitter.onError(new Throwable("onCancel"));
            }

            @Override // X.InterfaceC1875150yms
            public final void LIZIZ() {
                defaultGenericTemplateRepository2.LIZJ.LJII.put("time_stamp_extract_frame_start", String.valueOf(System.currentTimeMillis()));
                defaultGenericTemplateRepository2.LIZJ.LJII.put("time_stamp_feature_extract_start", String.valueOf(System.currentTimeMillis()));
            }

            @Override // X.InterfaceC1875210ymy
            public final void LIZ(CKGenericTemplateRecommendData response) {
                Set<String> setKeySet;
                Intrinsics.checkNotNullParameter(response, "response");
                HashMap<String, CKGenericTemplateRecommendList> data_map = response.getData_map();
                C1098190eZi c1098190eZi2 = C1098190eZi.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("fetchGenericTemplatePanel data key: ");
                if (data_map != null) {
                    setKeySet = data_map.keySet();
                } else {
                    setKeySet = null;
                }
                sb2.append(setKeySet);
                ToolsLogUtil.d(c1098190eZi2, StringBuilderCache.release(sb2));
                if (emitter.isDisposed()) {
                    return;
                }
                GenericTemplateFetcherRequest genericTemplateFetcherRequest3 = genericTemplateFetcherRequest2;
                DefaultGenericTemplateRepository defaultGenericTemplateRepository3 = defaultGenericTemplateRepository2;
                ObservableEmitter<CKGenericTemplateRecommendData> observableEmitter = emitter;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("fetchGenericTemplatePanel onRecommendFinish request = ");
                sb3.append(genericTemplateFetcherRequest3);
                ToolsLogUtil.i(c1098190eZi2, StringBuilderCache.release(sb3));
                defaultGenericTemplateRepository3.LIZJ.LJII.put("time_stamp_fetch_recommend_list_data_end", String.valueOf(System.currentTimeMillis()));
                observableEmitter.onNext(response);
                observableEmitter.onComplete();
            }

            @Override // X.InterfaceC1875150yms
            public final void LIZLLL(List<MaterialFeatureBean> featureList) {
                Boolean bool;
                Intrinsics.checkNotNullParameter(featureList, "featureList");
                defaultGenericTemplateRepository2.LIZJ.LJII.put("time_stamp_extract_frame_end", String.valueOf(System.currentTimeMillis()));
                defaultGenericTemplateRepository2.LIZJ.LJII.put("time_stamp_feature_extract_end", String.valueOf(System.currentTimeMillis()));
                defaultGenericTemplateRepository2.LIZJ.LJIILL = C1875580ynZ.LIZIZ(featureList);
                EditEffectPanelPerfMonitor editEffectPanelPerfMonitor = defaultGenericTemplateRepository2.LIZJ;
                int i = C1875570ynY.LIZ[C1875580ynZ.LIZJ(featureList).ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        bool = null;
                    } else {
                        bool = Boolean.FALSE;
                    }
                } else {
                    bool = Boolean.TRUE;
                }
                editEffectPanelPerfMonitor.LJIIL = bool;
            }

            @Override // X.InterfaceC1875150yms
            public final void LJ(Asset asset, boolean z) {
                Intrinsics.checkNotNullParameter(asset, "asset");
                C1098190eZi c1098190eZi2 = C1098190eZi.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("fetchGenericTemplatePanel onExtractFinish : ");
                sb2.append(asset);
                sb2.append(", isFromCache: ");
                sb2.append(z);
                ToolsLogUtil.d(c1098190eZi2, StringBuilderCache.release(sb2));
            }

            @Override // X.InterfaceC1875150yms
            public final void onError(int i, String errorMsg) {
                Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                C1098190eZi c1098190eZi2 = C1098190eZi.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("fetchGenericTemplatePanel onFail : ");
                sb2.append(i);
                sb2.append(", failedResult: ");
                sb2.append(errorMsg);
                ToolsLogUtil.e(c1098190eZi2, StringBuilderCache.release(sb2));
                defaultGenericTemplateRepository2.LIZJ.LJIIL(i, System.currentTimeMillis(), PanelEndStage.WAIT_RECOMMEND_LIST.getValue(), errorMsg);
                if (emitter.isDisposed()) {
                    return;
                }
                emitter.onError(new Throwable(errorMsg));
            }
        });
    }

    public static final void subscribe$6(AOSubscribeS375S0200000_37 aOSubscribeS375S0200000_37, final ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        C1875260yn3 c1875260yn3LJ = ((DefaultGenericTemplateRepository) aOSubscribeS375S0200000_37.l0).LJ();
        final DefaultGenericTemplateRepository defaultGenericTemplateRepository = (DefaultGenericTemplateRepository) aOSubscribeS375S0200000_37.l0;
        InterfaceC1875210ymy interfaceC1875210ymy = new InterfaceC1875210ymy() { // from class: X.0ynW
            @Override // X.InterfaceC1875210ymy
            public final void LIZJ() {
                defaultGenericTemplateRepository.LIZJ.LJII.put("time_stamp_fetch_recommend_list_data_start", String.valueOf(System.currentTimeMillis()));
                ToolsLogUtil.d(C1098190eZi.LIZIZ, "editSlide -- fetchGenericTemplatePanelWithFeatures onRecommendRequestStart");
            }

            @Override // X.InterfaceC1875210ymy
            public final void LIZ(CKGenericTemplateRecommendData response) {
                ArrayList arrayList;
                Intrinsics.checkNotNullParameter(response, "response");
                HashMap<String, CKGenericTemplateRecommendList> data_map = response.getData_map();
                Integer numValueOf = null;
                if (data_map != null) {
                    arrayList = new ArrayList();
                    Iterator<Map.Entry<String, CKGenericTemplateRecommendList>> it = data_map.entrySet().iterator();
                    while (it.hasNext()) {
                        List<CKGenericTemplateModel> template = it.next().getValue().getTemplate();
                        if (template == null) {
                            template = CollectionsKt__CollectionsKt.emptyList();
                        }
                        CollectionsKt__MutableCollectionsKt.addAll(arrayList, template);
                    }
                } else {
                    arrayList = null;
                }
                if (emitter.isDisposed()) {
                    return;
                }
                C1098190eZi c1098190eZi = C1098190eZi.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("editSlide - fetchGenericTemplatePanelWithFeatures, onSuccess dataList size = ");
                if (arrayList != null) {
                    numValueOf = Integer.valueOf(arrayList.size());
                }
                sb.append(numValueOf);
                ToolsLogUtil.i(c1098190eZi, StringBuilderCache.release(sb));
                defaultGenericTemplateRepository.LIZJ.LJII.put("time_stamp_fetch_recommend_list_data_end", String.valueOf(System.currentTimeMillis()));
                emitter.onNext(response);
                emitter.onComplete();
            }

            @Override // X.InterfaceC1875210ymy
            public final void onError(int i, String errorMsg) {
                Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                C1098190eZi c1098190eZi = C1098190eZi.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("editSlide - fetchGenericTemplatePanelWithFeatures onFail : code: ");
                sb.append(i);
                sb.append(", errMsg: ");
                sb.append(errorMsg);
                ToolsLogUtil.e(c1098190eZi, StringBuilderCache.release(sb));
                defaultGenericTemplateRepository.LIZJ.LJIIL(i, System.currentTimeMillis(), PanelEndStage.WAIT_RECOMMEND_LIST.getValue(), errorMsg);
                if (emitter.isDisposed()) {
                    return;
                }
                ObservableEmitter<CKGenericTemplateRecommendData> observableEmitter = emitter;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(i);
                sb2.append(" - ");
                sb2.append(errorMsg);
                observableEmitter.onError(new Throwable(StringBuilderCache.release(sb2)));
            }
        };
        List list = (List) ((Pair) defaultGenericTemplateRepository.LJII.getValue()).getFirst();
        String str = (String) ((Pair) ((DefaultGenericTemplateRepository) aOSubscribeS375S0200000_37.l0).LJII.getValue()).getSecond();
        ToolsLogBusiness.FeatureAnalysis featureAnalysis = ToolsLogBusiness.FeatureAnalysis.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("xhgg -- fetchGenericTemplatePanelWithFeatures: ");
        sb.append(list);
        ToolsLogUtil.i(featureAnalysis, StringBuilderCache.release(sb));
        if (str.length() > 0) {
            C2268221DjV.LIZ().LJJJLZIJ();
            AppGenericTemplateService.LIZ.LJJI(str, c1875260yn3LJ, interfaceC1875210ymy);
        } else if (!list.isEmpty()) {
            C2268221DjV.LIZ().LJJJLZIJ();
            AppGenericTemplateService.LIZ.LJJIFFI((List) ((Pair) ((DefaultGenericTemplateRepository) aOSubscribeS375S0200000_37.l0).LJII.getValue()).getFirst(), c1875260yn3LJ, interfaceC1875210ymy);
        } else {
            ToolsLogUtil.e(C1098190eZi.LIZIZ, "fetchGenericTemplatePanelWithFeatures but beanList and string are both empty, fetchGenericTemplatePanel instead");
            ((DefaultGenericTemplateRepository) aOSubscribeS375S0200000_37.l0).LJFF((GenericTemplateFetcherRequest) aOSubscribeS375S0200000_37.l1);
        }
    }

    public AOSubscribeS375S0200000_37(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj2;
        this.l1 = obj;
    }
}
