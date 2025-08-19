package X;

import bytekn.foundation.io.file.FileManager;
import com.byted.mgl.merge.local.BuildConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel;
import com.ss.android.ugc.effectmanager.effect.model.CategoryInfoModelList;
import com.ss.android.ugc.effectmanager.effect.model.CheckUpdateVersionModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.PanelInfoModel;
import com.ss.ugc.effectplatform.EffectConfig;
import com.ss.ugc.effectplatform.bridge.jsonconverter.IJsonConverter;
import com.ss.ugc.effectplatform.bridge.network.ByteReadStream;
import com.ss.ugc.effectplatform.bridge.network.HTTPMethod;
import com.ss.ugc.effectplatform.bridge.network.NetRequest;
import com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener;
import com.ss.ugc.effectplatform.model.CategoryInfoResponse;
import com.ss.ugc.effectplatform.model.ExceptionResult;
import com.ss.ugc.effectplatform.model.net.InfoStickerEffect;
import com.ss.ugc.effectplatform.model.net.PanelInfoPagingResponse;
import com.ss.ugc.effectplatform.model.net.PanelInfoResponse;
import com.ss.ugc.effectplatform.model.net.QueryCustomizedEffectsData;
import com.ss.ugc.effectplatform.model.net.QueryCustomizedEffectsResponse;
import com.ss.ugc.effectplatform.model.net.QueryInfoStickerListModel;
import com.ss.ugc.effectplatform.model.net.QueryInfoStickerResponse;
import com.ss.ugc.effectplatform.task.BaseNetworkTask;
import com.ss.ugc.effectplatform.task.FetchCategoryEffectCacheTask;
import com.ss.ugc.effectplatform.task.FetchCategoryEffectTask;
import com.ss.ugc.effectplatform.task.FetchCategoryInfoCacheTask;
import com.ss.ugc.effectplatform.task.FetchCategoryPagingEffectCacheTask;
import com.ss.ugc.effectplatform.task.FetchCategoryPagingEffectTask;
import com.ss.ugc.effectplatform.task.FetchDownloadedEffectListTask;
import com.ss.ugc.effectplatform.task.FetchPanelEffectListCacheTask;
import com.ss.ugc.effectplatform.task.FetchPanelEffectListTask;
import com.ss.ugc.effectplatform.task.FetchPanelInfoCacheTask;
import com.ss.ugc.effectplatform.task.FetchPanelInfoPagingCacheTask;
import com.ss.ugc.effectplatform.task.FetchPanelInfoTask;
import com.ss.ugc.effectplatform.task.QueryInfoStickerListCacheTask;
import com.ss.ugc.effectplatform.util.EffectRequestUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.1FfR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2316661FfR {
    public final EffectConfig LIZ;

    public C2316661FfR(EffectConfig effectConfig) {
        Intrinsics.checkNotNullParameter(effectConfig, "effectConfig");
        this.LIZ = effectConfig;
    }

    public final void LJ(String str, IEffectPlatformBaseListener iEffectPlatformBaseListener) {
        String strLIZ = C2316971Ffw.LIZ();
        if (iEffectPlatformBaseListener != null) {
            this.LIZ.LJJJ.LIZIZ(strLIZ, iEffectPlatformBaseListener);
        }
        FetchDownloadedEffectListTask fetchDownloadedEffectListTask = new FetchDownloadedEffectListTask(this.LIZ, str, strLIZ);
        C2316561FfH c2316561FfH = this.LIZ.LJJIIZ;
        if (c2316561FfH != null) {
            c2316561FfH.LIZ(fetchDownloadedEffectListTask);
        }
    }

    public final void LJIIIIZZ(final String panel, final Map<String, String> map, final IEffectPlatformBaseListener<QueryCustomizedEffectsData> iEffectPlatformBaseListener) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        final String strLIZ = C2316971Ffw.LIZ();
        this.LIZ.LJJJ.LIZIZ(strLIZ, new IEffectPlatformBaseListener<QueryCustomizedEffectsData>() { // from class: X.0G8V
            /* JADX WARN: Removed duplicated region for block: B:15:0x0046  */
            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onSuccess(com.ss.ugc.effectplatform.model.net.QueryCustomizedEffectsData r11) {
                /*
                    Method dump skipped, instructions count: 272
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0G8V.onSuccess(java.lang.Object):void");
            }

            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            public final void onFail(QueryCustomizedEffectsData queryCustomizedEffectsData, ExceptionResult exception) {
                Intrinsics.checkNotNullParameter(exception, "exception");
                IEffectPlatformBaseListener<QueryCustomizedEffectsData> iEffectPlatformBaseListener2 = iEffectPlatformBaseListener;
                if (iEffectPlatformBaseListener2 != null) {
                    iEffectPlatformBaseListener2.onFail(queryCustomizedEffectsData, exception);
                }
            }
        });
        C2316561FfH c2316561FfH = this.LIZ.LJJIIZ;
        if (c2316561FfH != null) {
            final EffectConfig effectConfig = this.LIZ;
            c2316561FfH.LIZ(new BaseNetworkTask<QueryCustomizedEffectsData, QueryCustomizedEffectsResponse>(effectConfig, panel, strLIZ, map) { // from class: X.1Fe9
                public final EffectConfig LJIILLIIL;
                public final String LJIIZILJ;
                public final Map<String, String> LJIJ;

                @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                public final int LJIIJJI() {
                    return BuildConfig.VERSION_CODE;
                }

                @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                public final int LJIIL() {
                    return this.LJIILLIIL.LJIJ;
                }

                @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                public final NetRequest LJIIIZ() {
                    EffectRequestUtil effectRequestUtil = EffectRequestUtil.INSTANCE;
                    EffectConfig effectConfig2 = this.LJIILLIIL;
                    effectRequestUtil.getClass();
                    HashMap mapLIZ = EffectRequestUtil.LIZ(effectConfig2, true, true);
                    mapLIZ.put("panel", this.LJIIZILJ);
                    Map<String, String> map2 = this.LJIJ;
                    if (map2 != null) {
                        mapLIZ.putAll(map2);
                    }
                    return new NetRequest(C423000GbX.LIZ(mapLIZ, ((Object) this.LJIILLIIL.LJJIIZI) + ((Object) this.LJIILLIIL.LIZ) + "/customized"), null, HTTPMethod.GET, null, null, null, null, 250);
                }

                @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                public final AbstractC2317351FgY LJIL(IJsonConverter jsonConverter, String responseString) {
                    Intrinsics.checkNotNullParameter(jsonConverter, "jsonConverter");
                    Intrinsics.checkNotNullParameter(responseString, "responseString");
                    return (AbstractC2317351FgY) jsonConverter.LIZ.convertJsonToObj(responseString, QueryCustomizedEffectsResponse.class);
                }

                @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                public final void LJIILL(String str, String str2, ExceptionResult exceptionResult) {
                    Intrinsics.checkNotNullParameter(exceptionResult, "exceptionResult");
                    exceptionResult.LIZ(str, this.LJIILLIIL.LJJIIZI, str2);
                    super.LJIILL(str, str2, exceptionResult);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(effectConfig.LJIL.LIZ, effectConfig.LJIJJLI, effectConfig.LJJJ, strLIZ, effectConfig.LJJJIL);
                    Intrinsics.checkNotNullParameter(effectConfig, "effectConfig");
                    Intrinsics.checkNotNullParameter(panel, "panel");
                    Intrinsics.checkNotNullParameter(strLIZ, "taskFlag");
                    this.LJIILLIIL = effectConfig;
                    this.LJIIZILJ = panel;
                    this.LJIJ = map;
                }

                @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                public final void LJIIZILJ(long j, long j2, long j3, AbstractC2317351FgY abstractC2317351FgY) {
                    List<String> url_prefix;
                    List<Effect> effects;
                    List<Effect> effects2;
                    QueryCustomizedEffectsResponse result = (QueryCustomizedEffectsResponse) abstractC2317351FgY;
                    Intrinsics.checkNotNullParameter(result, "result");
                    QueryCustomizedEffectsData data = result.getData();
                    if (data != null && (effects2 = data.getEffects()) != null) {
                        for (Effect effect : effects2) {
                            effect.setId(StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(effect.getId(), "\"", "_", false, 4, (Object) null), "/", "_", false, 4, (Object) null));
                        }
                    }
                    C2314821FcT c2314821FcT = C2314821FcT.LIZ;
                    QueryCustomizedEffectsData data2 = result.getData();
                    List<Effect> effects3 = null;
                    if (data2 == null) {
                        url_prefix = null;
                    } else {
                        url_prefix = data2.getUrl_prefix();
                    }
                    QueryCustomizedEffectsData data3 = result.getData();
                    if (data3 == null) {
                        effects = null;
                    } else {
                        effects = data3.getEffects();
                    }
                    c2314821FcT.getClass();
                    C2314821FcT.LJIIIIZZ(url_prefix, effects);
                    String str = this.LJIILLIIL.LJIIIZ;
                    QueryCustomizedEffectsData data4 = result.getData();
                    if (data4 != null) {
                        effects3 = data4.getEffects();
                    }
                    C2314821FcT.LJ(str, effects3);
                    super.LJIIZILJ(j, j2, j3, result);
                }
            });
        }
    }

    public final void LJFF(String panel, boolean z, Map map, IEffectPlatformBaseListener iEffectPlatformBaseListener) {
        InterfaceC2316841Ffj fetchPanelEffectListTask;
        Intrinsics.checkNotNullParameter(panel, "panel");
        String strLIZ = C2316971Ffw.LIZ();
        this.LIZ.LJJJ.LIZIZ(strLIZ, iEffectPlatformBaseListener);
        if (z) {
            fetchPanelEffectListTask = new FetchPanelEffectListCacheTask(this.LIZ, panel, strLIZ, map);
        } else {
            fetchPanelEffectListTask = new FetchPanelEffectListTask(this.LIZ, panel, strLIZ, map);
        }
        C2316561FfH c2316561FfH = this.LIZ.LJJIIZ;
        if (c2316561FfH != null) {
            c2316561FfH.LIZ(fetchPanelEffectListTask);
        }
    }

    public final void LIZ(String str, String str2, int i, Map map, IEffectPlatformBaseListener iEffectPlatformBaseListener) {
        String strLIZ = C2316971Ffw.LIZ();
        if (iEffectPlatformBaseListener != null) {
            this.LIZ.LJJJ.LIZIZ(strLIZ, iEffectPlatformBaseListener);
        }
        C2316431Ff4 c2316431Ff4 = new C2316431Ff4(this.LIZ, strLIZ, str, str2, i, map);
        C2316561FfH c2316561FfH = this.LIZ.LJJIIZ;
        if (c2316561FfH != null) {
            c2316561FfH.LIZ(c2316431Ff4);
        }
    }

    public final void LIZJ(final String panel, final List categoryIds, boolean z, final Map map, IEffectPlatformBaseListener iEffectPlatformBaseListener) {
        InterfaceC2316841Ffj fetchCategoryInfoCacheTask;
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(categoryIds, "categoryIds");
        final String strLIZ = C2316971Ffw.LIZ();
        if (iEffectPlatformBaseListener != null) {
            this.LIZ.LJJJ.LIZIZ(strLIZ, iEffectPlatformBaseListener);
        }
        if (z) {
            fetchCategoryInfoCacheTask = new FetchCategoryInfoCacheTask(this.LIZ, panel, strLIZ, categoryIds);
        } else {
            final EffectConfig effectConfig = this.LIZ;
            fetchCategoryInfoCacheTask = new BaseNetworkTask<CategoryInfoModelList, CategoryInfoResponse>(effectConfig, panel, strLIZ, categoryIds, map) { // from class: X.1FgK
                public final EffectConfig LJIILLIIL;
                public final String LJIIZILJ;
                public final List<Integer> LJIJ;
                public final Map<String, String> LJIJI;
                public final C2317631Fh0<Long> LJIJJ;

                @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                public final int LJIIJJI() {
                    return BuildConfig.VERSION_CODE;
                }

                @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                public final int LJIIL() {
                    return this.LJIILLIIL.LJIJ;
                }

                @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                public final NetRequest LJIIIZ() {
                    EffectRequestUtil effectRequestUtil = EffectRequestUtil.INSTANCE;
                    EffectConfig effectConfig2 = this.LJIILLIIL;
                    effectRequestUtil.getClass();
                    HashMap mapLIZ = EffectRequestUtil.LIZ(effectConfig2, true, true);
                    mapLIZ.put("panel", this.LJIIZILJ);
                    IJsonConverter iJsonConverter = this.LJIILLIIL.LJIJJLI;
                    if (iJsonConverter != null) {
                        String strConvertObjToJson = iJsonConverter.LIZ.convertObjToJson(this.LJIJ);
                        if (strConvertObjToJson != null) {
                            mapLIZ.put("category_ids", strConvertObjToJson);
                        }
                    }
                    Map<String, String> map2 = this.LJIJI;
                    if (map2 != null) {
                        mapLIZ.putAll(map2);
                    }
                    return new NetRequest(C423000GbX.LIZ(mapLIZ, ((Object) this.LJIILLIIL.LJJIIZI) + ((Object) this.LJIILLIIL.LIZ) + "/category/info"), null, HTTPMethod.GET, null, null, null, null, 250);
                }

                @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                public final AbstractC2317351FgY LJIJJLI(IJsonConverter jsonConverter, ByteReadStream stream) {
                    Intrinsics.checkNotNullParameter(jsonConverter, "jsonConverter");
                    Intrinsics.checkNotNullParameter(stream, "stream");
                    return (AbstractC2317351FgY) jsonConverter.LIZ.convertJsonToObj(stream, CategoryInfoResponse.class);
                }

                @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                public final AbstractC2317351FgY LJIL(IJsonConverter jsonConverter, String responseString) {
                    Intrinsics.checkNotNullParameter(jsonConverter, "jsonConverter");
                    Intrinsics.checkNotNullParameter(responseString, "responseString");
                    return (AbstractC2317351FgY) jsonConverter.LIZ.convertJsonToObj(responseString, CategoryInfoResponse.class);
                }

                @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                public final void LJIILL(String str, String str2, ExceptionResult exceptionResult) {
                    Intrinsics.checkNotNullParameter(exceptionResult, "exceptionResult");
                    C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
                    String strStringPlus = Intrinsics.stringPlus("Failed: ", exceptionResult);
                    c2318031Fhe.getClass();
                    C2318031Fhe.LIZIZ("FetchCategoryInfoTask", strStringPlus, null);
                    exceptionResult.LIZ(str, this.LJIILLIIL.LJJIIZI, str2);
                    super.LJIILL(str, str2, exceptionResult);
                    EffectConfig effectConfig2 = this.LJIILLIIL;
                    InterfaceC965670b7y interfaceC965670b7y = effectConfig2.LJJ.LIZ;
                    if (interfaceC965670b7y != null) {
                        C2314631FcA.LIZIZ(interfaceC965670b7y, false, "category_info", effectConfig2, MapsKt__MapsKt.mapOf(TuplesKt.to("log_id", this.LJIILL), TuplesKt.to("panel", this.LJIIZILJ), TuplesKt.to("error_code", Integer.valueOf(exceptionResult.LIZ))), exceptionResult.LIZIZ);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(effectConfig.LJIL.LIZ, effectConfig.LJIJJLI, effectConfig.LJJJ, strLIZ, effectConfig.LJJJIL);
                    Intrinsics.checkNotNullParameter(effectConfig, "effectConfig");
                    Intrinsics.checkNotNullParameter(panel, "panel");
                    Intrinsics.checkNotNullParameter(strLIZ, "taskFlag");
                    Intrinsics.checkNotNullParameter(categoryIds, "categoryIds");
                    this.LJIILLIIL = effectConfig;
                    this.LJIIZILJ = panel;
                    this.LJIJ = categoryIds;
                    this.LJIJI = map;
                    this.LJIJJ = new C2317631Fh0<>(0L);
                }

                /* JADX WARN: Removed duplicated region for block: B:17:0x0057 A[Catch: Exception -> 0x0081, TryCatch #0 {Exception -> 0x0081, blocks: (B:5:0x0028, B:11:0x0037, B:13:0x003d, B:15:0x0049, B:16:0x004d, B:17:0x0057, B:19:0x005d, B:21:0x0065, B:23:0x0073, B:24:0x0077), top: B:31:0x0028 }] */
                @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LJIJ(long r24, long r26, long r28, java.lang.String r30, X.AbstractC2317351FgY r31) {
                    /*
                        Method dump skipped, instructions count: 290
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C2317211FgK.LJIJ(long, long, long, java.lang.String, X.1FgY):void");
                }
            };
        }
        C2316561FfH c2316561FfH = this.LIZ.LJJIIZ;
        if (c2316561FfH != null) {
            c2316561FfH.LIZ(fetchCategoryInfoCacheTask);
        }
    }

    public final void LJIIIZ(final String panel, final Integer num, final Integer num2, final Map map, boolean z, IEffectPlatformBaseListener iEffectPlatformBaseListener) {
        InterfaceC2316841Ffj queryInfoStickerListCacheTask;
        Intrinsics.checkNotNullParameter(panel, "panel");
        final String strLIZ = C2316971Ffw.LIZ();
        if (iEffectPlatformBaseListener != null) {
            this.LIZ.LJJJ.LIZIZ(strLIZ, iEffectPlatformBaseListener);
        }
        if (z) {
            queryInfoStickerListCacheTask = new QueryInfoStickerListCacheTask(this.LIZ, panel, num, num2, strLIZ);
        } else {
            final EffectConfig effectConfig = this.LIZ;
            queryInfoStickerListCacheTask = new BaseNetworkTask<QueryInfoStickerResponse, QueryInfoStickerResponse>(effectConfig, num, num2, panel, strLIZ, map) { // from class: X.1FgF
                public final EffectConfig LJIILLIIL;
                public final String LJIIZILJ;
                public final Integer LJIJ;
                public final Integer LJIJI;
                public final Map<String, String> LJIJJ;

                @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                public final NetRequest LJIIIZ() {
                    EffectRequestUtil effectRequestUtil = EffectRequestUtil.INSTANCE;
                    EffectConfig effectConfig2 = this.LJIILLIIL;
                    effectRequestUtil.getClass();
                    HashMap mapLIZ = EffectRequestUtil.LIZ(effectConfig2, true, true);
                    mapLIZ.put("panel", this.LJIIZILJ);
                    Integer num3 = this.LJIJ;
                    if (num3 != null) {
                        mapLIZ.put("count", String.valueOf(num3.intValue()));
                    }
                    Integer num4 = this.LJIJI;
                    if (num4 != null) {
                        mapLIZ.put("cursor", String.valueOf(num4.intValue()));
                    }
                    if (this.LJIJJ != null && (!r0.isEmpty())) {
                        mapLIZ.putAll(this.LJIJJ);
                    }
                    return new NetRequest(C423000GbX.LIZ(mapLIZ, ((Object) this.LJIILLIIL.LJJIIZI) + ((Object) this.LJIILLIIL.LIZ) + "/sticker/list"), null, HTTPMethod.GET, null, null, null, null, 250);
                }

                @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                public final AbstractC2317351FgY LJIL(IJsonConverter jsonConverter, String responseString) {
                    Intrinsics.checkNotNullParameter(jsonConverter, "jsonConverter");
                    Intrinsics.checkNotNullParameter(responseString, "responseString");
                    return (AbstractC2317351FgY) jsonConverter.LIZ.convertJsonToObj(responseString, QueryInfoStickerResponse.class);
                }

                @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                public final void LJIIZILJ(long j, long j2, long j3, AbstractC2317351FgY abstractC2317351FgY) {
                    List<InfoStickerEffect> effects;
                    String version;
                    String strConvertObjToJson;
                    InterfaceC2315181Fd3 interfaceC2315181Fd3;
                    String strConvertObjToJson2;
                    InterfaceC2315181Fd3 interfaceC2315181Fd32;
                    QueryInfoStickerResponse result = (QueryInfoStickerResponse) abstractC2317351FgY;
                    Intrinsics.checkNotNullParameter(result, "result");
                    QueryInfoStickerListModel data = result.getData();
                    List<InfoStickerEffect> collection = null;
                    if (data != null && data.getVersion() != null) {
                        String strLJ = C2317171FgG.LJ(this.LJIJ, this.LJIJI, this.LJIILLIIL.LJFF, this.LJIIZILJ);
                        try {
                            IJsonConverter iJsonConverter = this.LJIILLIIL.LJIJJLI;
                            if (iJsonConverter != null && (strConvertObjToJson2 = iJsonConverter.LIZ.convertObjToJson(result)) != null && (interfaceC2315181Fd32 = (InterfaceC2315181Fd3) C2317341FgX.LIZ(this.LJIILLIIL.LJJIII)) != null) {
                                interfaceC2315181Fd32.save(strLJ, strConvertObjToJson2);
                            }
                            CheckUpdateVersionModel checkUpdateVersionModel = new CheckUpdateVersionModel(null, null, null);
                            QueryInfoStickerListModel data2 = result.getData();
                            if (data2 == null) {
                                version = null;
                            } else {
                                version = data2.getVersion();
                            }
                            checkUpdateVersionModel.setVersion(version);
                            IJsonConverter iJsonConverter2 = this.LJIILLIIL.LJIJJLI;
                            if (iJsonConverter2 != null && (strConvertObjToJson = iJsonConverter2.LIZ.convertObjToJson(checkUpdateVersionModel)) != null && (interfaceC2315181Fd3 = (InterfaceC2315181Fd3) C2317341FgX.LIZ(this.LJIILLIIL.LJJIII)) != null) {
                                String str = this.LJIIZILJ;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append((Object) str);
                                FileManager.LIZ.getClass();
                                sb.append(FileManager.LJFF);
                                sb.append("info_sticker_version");
                                interfaceC2315181Fd3.save(StringBuilderCache.release(sb), strConvertObjToJson);
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.u.eff1.ta.QueryInfoStickerListTask", "sares1", "java/lang/Exception", ProfileManager.VERSION);
                            C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
                            String strStringPlus = Intrinsics.stringPlus("Exception: ", e);
                            c2318031Fhe.getClass();
                            C2318031Fhe.LIZIZ("QueryInfoStickerListTask", strStringPlus, null);
                        }
                    }
                    C2314821FcT c2314821FcT = C2314821FcT.LIZ;
                    String str2 = this.LJIILLIIL.LJIIIZ;
                    QueryInfoStickerListModel data3 = result.getData();
                    if (data3 == null) {
                        effects = null;
                    } else {
                        effects = data3.getEffects();
                    }
                    c2314821FcT.getClass();
                    C2314821FcT.LJI(str2, effects);
                    String str3 = this.LJIILLIIL.LJIIIZ;
                    QueryInfoStickerListModel data4 = result.getData();
                    if (data4 != null) {
                        collection = data4.getCollection();
                    }
                    C2314821FcT.LJI(str3, collection);
                    super.LJIIZILJ(j, j2, j3, result);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(effectConfig.LJIL.LIZ, effectConfig.LJIJJLI, effectConfig.LJJJ, strLIZ, effectConfig.LJJJIL);
                    Intrinsics.checkNotNullParameter(effectConfig, "effectConfig");
                    Intrinsics.checkNotNullParameter(panel, "panel");
                    Intrinsics.checkNotNullParameter(strLIZ, "taskId");
                    this.LJIILLIIL = effectConfig;
                    this.LJIIZILJ = panel;
                    this.LJIJ = num;
                    this.LJIJI = num2;
                    this.LJIJJ = map;
                }
            };
        }
        C2316561FfH c2316561FfH = this.LIZ.LJJIIZ;
        if (c2316561FfH != null) {
            c2316561FfH.LIZ(queryInfoStickerListCacheTask);
        }
    }

    public final void LIZIZ(String panel, String str, int i, int i2, int i3, String str2, boolean z, Map map, IEffectPlatformBaseListener iEffectPlatformBaseListener) {
        InterfaceC2316841Ffj fetchCategoryEffectTask;
        Intrinsics.checkNotNullParameter(panel, "panel");
        String strLIZ = C2316971Ffw.LIZ();
        if (iEffectPlatformBaseListener != null) {
            this.LIZ.LJJJ.LIZIZ(strLIZ, iEffectPlatformBaseListener);
        }
        if (z) {
            fetchCategoryEffectTask = new FetchCategoryEffectCacheTask(this.LIZ, panel, strLIZ, str, i, i2, i3);
        } else {
            fetchCategoryEffectTask = new FetchCategoryEffectTask(this.LIZ, panel, strLIZ, str, i, i2, i3, str2, map);
        }
        C2316561FfH c2316561FfH = this.LIZ.LJJIIZ;
        if (c2316561FfH != null) {
            c2316561FfH.LIZ(fetchCategoryEffectTask);
        }
    }

    public final void LIZLLL(String panel, String str, int i, int i2, int i3, String str2, boolean z, Map map, IEffectPlatformBaseListener iEffectPlatformBaseListener) {
        InterfaceC2316841Ffj fetchCategoryPagingEffectTask;
        Intrinsics.checkNotNullParameter(panel, "panel");
        String strLIZ = C2316971Ffw.LIZ();
        if (iEffectPlatformBaseListener != null) {
            this.LIZ.LJJJ.LIZIZ(strLIZ, iEffectPlatformBaseListener);
        }
        if (z) {
            fetchCategoryPagingEffectTask = new FetchCategoryPagingEffectCacheTask(this.LIZ, panel, strLIZ, str, i, i2, i3);
        } else {
            fetchCategoryPagingEffectTask = new FetchCategoryPagingEffectTask(this.LIZ, panel, strLIZ, str, i, i2, i3, str2, map);
        }
        C2316561FfH c2316561FfH = this.LIZ.LJJIIZ;
        if (c2316561FfH != null) {
            c2316561FfH.LIZ(fetchCategoryPagingEffectTask);
        }
    }

    public final void LJI(String panel, boolean z, String str, int i, int i2, boolean z2, boolean z3, Map map, IEffectPlatformBaseListener iEffectPlatformBaseListener) {
        InterfaceC2316841Ffj fetchPanelInfoTask;
        Intrinsics.checkNotNullParameter(panel, "panel");
        String strLIZ = C2316971Ffw.LIZ();
        if (iEffectPlatformBaseListener != null) {
            this.LIZ.LJJJ.LIZIZ(strLIZ, iEffectPlatformBaseListener);
        }
        if (z2) {
            fetchPanelInfoTask = new FetchPanelInfoCacheTask(this.LIZ, panel, strLIZ, z, str, i, i2);
        } else {
            fetchPanelInfoTask = new FetchPanelInfoTask(this.LIZ, panel, strLIZ, z, str, i, i2, z3, map);
        }
        C2316561FfH c2316561FfH = this.LIZ.LJJIIZ;
        if (c2316561FfH != null) {
            c2316561FfH.LIZ(fetchPanelInfoTask);
        }
    }

    public final void LJII(final String panel, final String str, final int i, final int i2, final int i3, final String str2, boolean z, final Map map, IEffectPlatformBaseListener iEffectPlatformBaseListener) {
        InterfaceC2316841Ffj fetchPanelInfoPagingCacheTask;
        Intrinsics.checkNotNullParameter(panel, "panel");
        final String strLIZ = C2316971Ffw.LIZ();
        if (iEffectPlatformBaseListener != null) {
            this.LIZ.LJJJ.LIZIZ(strLIZ, iEffectPlatformBaseListener);
        }
        if (z) {
            fetchPanelInfoPagingCacheTask = new FetchPanelInfoPagingCacheTask(this.LIZ, panel, strLIZ, str, i, i2, i3, str2);
        } else {
            final EffectConfig effectConfig = this.LIZ;
            fetchPanelInfoPagingCacheTask = new BaseNetworkTask<PanelInfoModel, PanelInfoPagingResponse>(effectConfig, panel, strLIZ, str, i, i2, i3, str2, map) { // from class: X.1FgH
                public final EffectConfig LJIILLIIL;
                public final String LJIIZILJ;
                public final String LJIJ;
                public final int LJIJI;
                public final int LJIJJ;
                public final int LJIJJLI;
                public final String LJIL;
                public final Map<String, String> LJJ;
                public final C2317631Fh0<Long> LJJI;
                public final boolean LJJIFFI;

                @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                public final int LJIIJJI() {
                    return BuildConfig.VERSION_CODE;
                }

                @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                public final int LJIIL() {
                    return this.LJIILLIIL.LJIJ;
                }

                @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                public final NetRequest LJIIIZ() {
                    EffectRequestUtil effectRequestUtil = EffectRequestUtil.INSTANCE;
                    EffectConfig effectConfig2 = this.LJIILLIIL;
                    effectRequestUtil.getClass();
                    HashMap mapLIZ = EffectRequestUtil.LIZ(effectConfig2, true, true);
                    mapLIZ.put("panel", this.LJIIZILJ);
                    String str3 = this.LJIJ;
                    if (str3 == null) {
                        str3 = "all";
                    }
                    mapLIZ.put("category", str3);
                    mapLIZ.put("cursor", String.valueOf(this.LJIJJ));
                    mapLIZ.put("count", String.valueOf(this.LJIJI));
                    mapLIZ.put("sorting_position", String.valueOf(this.LJIJJLI));
                    String str4 = this.LJIL;
                    if (str4 == null) {
                        str4 = "0";
                    }
                    mapLIZ.put("version", str4);
                    String str5 = this.LJIILLIIL.LJJIIJZLJL;
                    if (str5 != null) {
                        mapLIZ.put("test_status", str5);
                    }
                    C2314561Fc3.LIZ(mapLIZ);
                    Map<String, String> map2 = this.LJJ;
                    if (map2 != null) {
                        mapLIZ.putAll(map2);
                    }
                    return new NetRequest(C423000GbX.LIZ(mapLIZ, ((Object) this.LJIILLIIL.LJJIIZI) + ((Object) this.LJIILLIIL.LIZ) + "/panel/infoAndCategoryEffectsPaged"), null, HTTPMethod.GET, null, null, null, null, 250);
                }

                @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                public final AbstractC2317351FgY LJIJJLI(IJsonConverter jsonConverter, ByteReadStream stream) {
                    Intrinsics.checkNotNullParameter(jsonConverter, "jsonConverter");
                    Intrinsics.checkNotNullParameter(stream, "stream");
                    return (AbstractC2317351FgY) jsonConverter.LIZ.convertJsonToObj(stream, PanelInfoPagingResponse.class);
                }

                @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                public final AbstractC2317351FgY LJIL(IJsonConverter jsonConverter, String responseString) {
                    Intrinsics.checkNotNullParameter(jsonConverter, "jsonConverter");
                    Intrinsics.checkNotNullParameter(responseString, "responseString");
                    return (AbstractC2317351FgY) jsonConverter.LIZ.convertJsonToObj(responseString, PanelInfoPagingResponse.class);
                }

                @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                public final void LJIILL(String str3, String str4, ExceptionResult exceptionResult) {
                    Intrinsics.checkNotNullParameter(exceptionResult, "exceptionResult");
                    exceptionResult.LIZ(str3, this.LJIILLIIL.LJJIIZI, str4);
                    super.LJIILL(str3, str4, exceptionResult);
                    EffectConfig effectConfig2 = this.LJIILLIIL;
                    InterfaceC965670b7y interfaceC965670b7y = effectConfig2.LJJ.LIZ;
                    if (interfaceC965670b7y != null) {
                        C2314631FcA.LIZIZ(interfaceC965670b7y, false, "panel_paged", effectConfig2, MapsKt__MapsKt.mapOf(TuplesKt.to("log_id", this.LJIILL), TuplesKt.to("panel", this.LJIIZILJ), TuplesKt.to("error_code", Integer.valueOf(exceptionResult.LIZ))), exceptionResult.LIZIZ);
                    }
                }

                @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                public final void LJIIZILJ(long j, long j2, long j3, AbstractC2317351FgY abstractC2317351FgY) {
                    String version;
                    String strConvertObjToJson;
                    InterfaceC2315181Fd3 interfaceC2315181Fd3;
                    String strConvertObjToJson2;
                    long jSave;
                    String rec_id;
                    PanelInfoPagingResponse result = (PanelInfoPagingResponse) abstractC2317351FgY;
                    Intrinsics.checkNotNullParameter(result, "result");
                    PanelInfoModel responseData = result.getResponseData();
                    if (responseData != null) {
                        CategoryEffectModel category_effects = responseData.getCategory_effects();
                        if (category_effects != null) {
                            ArrayList arrayList = new ArrayList();
                            arrayList.addAll(category_effects.getCategory_effects());
                            arrayList.addAll(category_effects.getCollection());
                            arrayList.addAll(category_effects.getCategory_effects());
                            C2314561Fc3.LIZIZ(this.LJIILLIIL, arrayList, responseData.getUrl_prefix());
                            C2314821FcT c2314821FcT = C2314821FcT.LIZ;
                            String str3 = this.LJIILLIIL.LJIIIZ;
                            String str4 = this.LJIIZILJ;
                            List<Effect> category_effects2 = category_effects.getCategory_effects();
                            c2314821FcT.getClass();
                            C2314821FcT.LIZLLL(str3, str4, category_effects2);
                            C2314821FcT.LIZLLL(this.LJIILLIIL.LJIIIZ, this.LJIIZILJ, category_effects.getCollection());
                            C2314821FcT.LIZLLL(this.LJIILLIIL.LJIIIZ, this.LJIIZILJ, category_effects.getBind_effects());
                            if (this.LJIILLIIL.LJIJJ == 2) {
                                C2314821FcT.LJIIIIZZ(responseData.getUrl_prefix(), category_effects.getCategory_effects());
                                C2314821FcT.LJIIIIZZ(responseData.getUrl_prefix(), category_effects.getCollection());
                                C2314821FcT.LJIIIIZZ(responseData.getUrl_prefix(), category_effects.getBind_effects());
                                PanelInfoModel.Extra extra = responseData.getExtra();
                                if (extra != null && (rec_id = extra.getRec_id()) != null) {
                                    C2314821FcT.LJFF(rec_id, category_effects.getCategory_effects());
                                    C2314821FcT.LJFF(rec_id, category_effects.getCollection());
                                    C2314821FcT.LJFF(rec_id, category_effects.getBind_effects());
                                }
                            }
                        }
                        PanelInfoResponse panelInfoResponse = result.getPanelInfoResponse();
                        if (panelInfoResponse != null) {
                            String strLJIIIIZZ = C2317171FgG.LJIIIIZZ(this.LJIILLIIL.LJFF, this.LJIIZILJ, this.LJIJJ, this.LJIJI, this.LJIJJLI, this.LJIJ, this.LJIL, this.LJJIFFI);
                            try {
                                IJsonConverter iJsonConverter = this.LJIILLIIL.LJIJJLI;
                                if (iJsonConverter != null && (strConvertObjToJson2 = iJsonConverter.LIZ.convertObjToJson(panelInfoResponse)) != null) {
                                    C2317631Fh0<Long> c2317631Fh0 = this.LJJI;
                                    InterfaceC2315181Fd3 interfaceC2315181Fd32 = (InterfaceC2315181Fd3) C2317341FgX.LIZ(this.LJIILLIIL.LJJIII);
                                    if (interfaceC2315181Fd32 == null) {
                                        jSave = 0;
                                    } else {
                                        jSave = interfaceC2315181Fd32.save(strLJIIIIZZ, strConvertObjToJson2);
                                    }
                                    C2317341FgX.LIZIZ(c2317631Fh0, Long.valueOf(jSave / 1024));
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.u.eff1.ta.FetchPanelInfoPagingTask", "saveEffectList", "java/lang/Exception", ProfileManager.VERSION);
                                C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
                                String strStringPlus = Intrinsics.stringPlus("Exception: ", e);
                                c2318031Fhe.getClass();
                                C2318031Fhe.LIZIZ("NewFetchPanelInfoTask", strStringPlus, null);
                            }
                            try {
                                PanelInfoModel responseData2 = panelInfoResponse.getResponseData();
                                if (responseData2 == null) {
                                    version = null;
                                } else {
                                    version = responseData2.getVersion();
                                }
                                FetchPanelInfoTask.Version version2 = new FetchPanelInfoTask.Version(version);
                                IJsonConverter iJsonConverter2 = this.LJIILLIIL.LJIJJLI;
                                if (iJsonConverter2 != null && (strConvertObjToJson = iJsonConverter2.LIZ.convertObjToJson(version2)) != null && (interfaceC2315181Fd3 = (InterfaceC2315181Fd3) C2317341FgX.LIZ(this.LJIILLIIL.LJJIII)) != null) {
                                    interfaceC2315181Fd3.save(C2317171FgG.LJIIIZ(this.LJIIZILJ), strConvertObjToJson);
                                }
                            } catch (Exception e2) {
                                CatcherTrace.reportThrowable(e2, "c.s.u.eff1.ta.FetchPanelInfoPagingTask", "saveEffectList", "java/lang/Exception", ProfileManager.VERSION);
                                C2318031Fhe c2318031Fhe2 = C2318031Fhe.LIZ;
                                String strStringPlus2 = Intrinsics.stringPlus("Json Exception: ", e2);
                                c2318031Fhe2.getClass();
                                C2318031Fhe.LIZIZ("FetchPanelInfoPagingTask", strStringPlus2, null);
                            }
                        }
                        super.LJIIZILJ(j, j2, j3, result);
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        EffectConfig effectConfig2 = this.LJIILLIIL;
                        InterfaceC965670b7y interfaceC965670b7y = effectConfig2.LJJ.LIZ;
                        if (interfaceC965670b7y != null) {
                            C2314631FcA.LIZIZ(interfaceC965670b7y, true, "panel_paged", effectConfig2, MapsKt__MapsKt.mapOf(TuplesKt.to("log_id", this.LJIILL), TuplesKt.to("panel", this.LJIIZILJ), TuplesKt.to("duration", Long.valueOf(jCurrentTimeMillis - j)), TuplesKt.to("network_time", Long.valueOf(j2 - j)), TuplesKt.to("json_time", Long.valueOf(j3 - j2)), TuplesKt.to("io_time", Long.valueOf(jCurrentTimeMillis - j3)), TuplesKt.to("size", this.LJJI.LIZ)), "");
                        }
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(effectConfig.LJIL.LIZ, effectConfig.LJIJJLI, effectConfig.LJJJ, strLIZ, effectConfig.LJJJIL, effectConfig.LJJJJZI);
                    Intrinsics.checkNotNullParameter(effectConfig, "effectConfig");
                    Intrinsics.checkNotNullParameter(panel, "panel");
                    Intrinsics.checkNotNullParameter(strLIZ, "taskFlag");
                    this.LJIILLIIL = effectConfig;
                    this.LJIIZILJ = panel;
                    this.LJIJ = str;
                    this.LJIJI = i;
                    this.LJIJJ = i2;
                    this.LJIJJLI = i3;
                    this.LJIL = str2;
                    this.LJJ = map;
                    this.LJJI = new C2317631Fh0<>(0L);
                    this.LJJIFFI = true;
                }
            };
        }
        C2316561FfH c2316561FfH = this.LIZ.LJJIIZ;
        if (c2316561FfH != null) {
            c2316561FfH.LIZ(fetchPanelInfoPagingCacheTask);
        }
    }
}
