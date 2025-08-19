package X;

import X.InterfaceC1434220nJh;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.effect.base.EffectDataFetchCacheType;
import com.bytedance.android.live.effect.base.setting.LiveEffectSettings;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.ss.android.ugc.effectmanager.effect.model.CategoryInfoModelList;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import com.ss.android.ugc.effectmanager.effect.model.PanelInfoModel;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0nJe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1434190nJe {
    public static final /* synthetic */ int LJ = 0;
    public final LiveEffectContextFactoryDelegate$Type LIZ;
    public final Map<String, List<EffectCategoryModel>> LIZIZ;
    public final Map<String, Map<String, List<Sticker>>> LIZJ;
    public final Map<String, Map<String, List<Effect>>> LIZLLL;

    public C1434190nJe(LiveEffectContextFactoryDelegate$Type type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = type;
        LiveEffectSettings.LIVE_EFFECT_BEAUTY_PANEL_UPGRADE_CONFIG.getValue().getClass();
        this.LIZIZ = new LinkedHashMap();
        this.LIZJ = new LinkedHashMap();
        this.LIZLLL = new LinkedHashMap();
    }

    public final void LIZ(LiveEffectContextFactoryDelegate$Type type, String panel, List<? extends EffectCategoryModel> models, InterfaceC1434220nJh interfaceC1434220nJh) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(models, "models");
        List<String> list = LiveEffectContext.LJII;
        LIZIZ(panel, models, C1435400nLb.LIZ(type).LIZIZ(), interfaceC1434220nJh);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1, types: [com.bytedance.android.live.effect.beauty.smallitem.LiveBeautyMultiCategoryHelper$fetchCategoryEffect$2] */
    /* JADX WARN: Type inference failed for: r4v0, types: [X.0nJf] */
    public final void LIZIZ(final String panel, final List<? extends EffectCategoryModel> models, final InterfaceC1433310nIE iLiveEffectService, final InterfaceC1434220nJh interfaceC1434220nJh) {
        List list;
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(models, "models");
        Intrinsics.checkNotNullParameter(iLiveEffectService, "iLiveEffectService");
        C1479200oUF.LIZ.startRecord("beauty_multi_load_effects");
        final Ref.IntRef intRef = new Ref.IntRef();
        Iterator<T> it = models.iterator();
        while (it.hasNext()) {
            final String key = ((EffectCategoryModel) it.next()).getKey();
            final ?? r4 = new InterfaceC1434220nJh() { // from class: X.0nJf
                @Override // X.InterfaceC1434220nJh
                public final void onError() {
                    InterfaceC1434220nJh interfaceC1434220nJh2 = interfaceC1434220nJh;
                    if (interfaceC1434220nJh2 != null) {
                        interfaceC1434220nJh2.onError();
                    }
                }

                @Override // X.InterfaceC1434220nJh
                public final void LIZ(List<Sticker> stickerList, List<Integer> list2) {
                    List list3;
                    Collection collectionValues;
                    Intrinsics.checkNotNullParameter(stickerList, "stickerList");
                    Ref.IntRef intRef2 = intRef;
                    int i = intRef2.element + 1;
                    intRef2.element = i;
                    if (i == models.size()) {
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = new ArrayList();
                        ArrayList arrayList3 = new ArrayList();
                        Map map = (Map) ((LinkedHashMap) this.LIZLLL).get(panel);
                        if (map != null && (collectionValues = map.values()) != null) {
                            Iterator it2 = collectionValues.iterator();
                            while (it2.hasNext()) {
                                arrayList3.addAll((List) it2.next());
                            }
                        }
                        if (Intrinsics.areEqual(panel, "beautyclassify")) {
                            iLiveEffectService.LJIIJ().LJIIJJI(C1431860nFt.LJIIIIZZ, arrayList3);
                        }
                        List<EffectCategoryModel> list4 = models;
                        C1434190nJe c1434190nJe = this;
                        String str = panel;
                        for (EffectCategoryModel effectCategoryModel : list4) {
                            Map map2 = (Map) ((LinkedHashMap) c1434190nJe.LIZJ).get(str);
                            if (map2 != null && (list3 = (List) map2.get(effectCategoryModel.getKey())) != null) {
                                arrayList.addAll(list3);
                                arrayList2.add(Integer.valueOf(list3.size()));
                            }
                        }
                        InterfaceC1434220nJh interfaceC1434220nJh2 = interfaceC1434220nJh;
                        if (interfaceC1434220nJh2 != null) {
                            interfaceC1434220nJh2.LIZ(arrayList, arrayList2);
                        }
                    }
                }
            };
            Map map = (Map) ((LinkedHashMap) this.LIZJ).get(panel);
            if (map != null && (list = (List) map.get(key)) != null) {
                r4.LIZ(list, null);
            } else {
                iLiveEffectService.LJIIJ().LJIILIIL(panel, key, new InterfaceC1434870nKk() { // from class: com.bytedance.android.live.effect.beauty.smallitem.LiveBeautyMultiCategoryHelper$fetchCategoryEffect$2
                    @Override // X.InterfaceC1434870nKk
                    public final void LIZ() {
                        InterfaceC1434220nJh interfaceC1434220nJh2 = r4;
                        if (interfaceC1434220nJh2 != null) {
                            interfaceC1434220nJh2.onError();
                        }
                        ALogger.i("LiveBeautyMultiCategoryHelper", "on fetchCategoryEffect fail");
                    }

                    /* JADX WARN: Removed duplicated region for block: B:35:0x010d  */
                    /* JADX WARN: Removed duplicated region for block: B:95:0x013c A[SYNTHETIC] */
                    /* JADX WARN: Type inference failed for: r3v1, types: [X.0nJj] */
                    @Override // X.InterfaceC1434870nKk
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void LIZIZ(java.util.List<? extends com.ss.android.ugc.effectmanager.effect.model.Effect> r22, com.bytedance.android.live.effect.base.EffectDataFetchCacheType r23) throws org.json.JSONException {
                        /*
                            Method dump skipped, instructions count: 654
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.effect.beauty.smallitem.LiveBeautyMultiCategoryHelper$fetchCategoryEffect$2.LIZIZ(java.util.List, com.bytedance.android.live.effect.base.EffectDataFetchCacheType):void");
                    }
                });
            }
        }
        C1479200oUF.LIZ.LIZ("beauty_multi_load_effects");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0nJc] */
    public final void LIZJ(final String panel, LiveEffectContextFactoryDelegate$Type type, final WeakReference<InterfaceC1434210nJg> weakReference, boolean z) {
        List<? extends EffectCategoryModel> list;
        InterfaceC1434210nJg interfaceC1434210nJg;
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(type, "type");
        List<String> list2 = LiveEffectContext.LJII;
        final InterfaceC1433310nIE interfaceC1433310nIELIZIZ = C1435400nLb.LIZ(type).LIZIZ();
        if (!z && (list = (List) ((LinkedHashMap) this.LIZIZ).get(panel)) != null) {
            if (weakReference != null && (interfaceC1434210nJg = weakReference.get()) != null) {
                interfaceC1434210nJg.onSuccess(list);
            }
            LIZIZ(panel, list, interfaceC1433310nIELIZIZ, null);
            return;
        }
        interfaceC1433310nIELIZIZ.LJIIJ().LJIILJJIL(new InterfaceC1436340nN7() { // from class: X.0nJc
            @Override // X.InterfaceC1436340nN7
            public final void LIZ() {
                InterfaceC1434210nJg interfaceC1434210nJg2;
                WeakReference<InterfaceC1434210nJg> weakReference2 = weakReference;
                if (weakReference2 != null && (interfaceC1434210nJg2 = weakReference2.get()) != null) {
                    interfaceC1434210nJg2.onError();
                }
            }

            @Override // X.InterfaceC1436340nN7
            public final void LIZIZ(PanelInfoModel panelInfo, EffectDataFetchCacheType cacheType) {
                InterfaceC1434210nJg interfaceC1434210nJg2;
                InterfaceC1434210nJg interfaceC1434210nJg3;
                Intrinsics.checkNotNullParameter(panelInfo, "panelInfo");
                Intrinsics.checkNotNullParameter(cacheType, "cacheType");
                ALogger.i("LiveBeautyMultiCategoryHelper", "on loadSmallItemBeautyData FetchSuccess");
                final C1434190nJe c1434190nJe = this.LIZ;
                final String str = panel;
                final InterfaceC1433310nIE interfaceC1433310nIE = interfaceC1433310nIELIZIZ;
                final WeakReference<InterfaceC1434210nJg> weakReference2 = weakReference;
                c1434190nJe.getClass();
                if (!panelInfo.getCategory_list().isEmpty()) {
                    List<String> list3 = LiveEffectContext.LJII;
                    EffectCategoryModel effectCategoryModelLJIILLIIL = C1435400nLb.LIZ(c1434190nJe.LIZ).LIZIZ().LJIIJ().LJIILLIIL(str, panelInfo);
                    if (effectCategoryModelLJIILLIIL == null) {
                        if (weakReference2 != null && (interfaceC1434210nJg3 = weakReference2.get()) != null) {
                            interfaceC1434210nJg3.onError();
                            return;
                        }
                        return;
                    }
                    interfaceC1433310nIE.LJIIJ().LJIJJLI(str, effectCategoryModelLJIILLIIL.getKey(), effectCategoryModelLJIILLIIL.getChildren_categories(), true, new InterfaceC1436080nMh() { // from class: X.0nJd
                        @Override // X.InterfaceC1436080nMh
                        public final void LIZ() {
                            InterfaceC1434210nJg interfaceC1434210nJg4;
                            ALogger.i("LiveBeautyMultiCategoryHelper", "on getCatetoryInfo fail");
                            WeakReference<InterfaceC1434210nJg> weakReference3 = weakReference2;
                            if (weakReference3 != null && (interfaceC1434210nJg4 = weakReference3.get()) != null) {
                                interfaceC1434210nJg4.onError();
                            }
                        }

                        @Override // X.InterfaceC1436080nMh
                        public final void LIZIZ(CategoryInfoModelList categoryInfoModelList, EffectDataFetchCacheType cacheType2) {
                            InterfaceC1434210nJg interfaceC1434210nJg4;
                            Intrinsics.checkNotNullParameter(categoryInfoModelList, "categoryInfoModelList");
                            Intrinsics.checkNotNullParameter(cacheType2, "cacheType");
                            List<EffectCategoryModel> categoryList = categoryInfoModelList.getCategoryList();
                            if (categoryList != null) {
                                C1434190nJe c1434190nJe2 = c1434190nJe;
                                String str2 = str;
                                InterfaceC1433310nIE interfaceC1433310nIE2 = interfaceC1433310nIE;
                                WeakReference<InterfaceC1434210nJg> weakReference3 = weakReference2;
                                c1434190nJe2.LIZIZ.put(str2, categoryList);
                                c1434190nJe2.LIZIZ(str2, categoryList, interfaceC1433310nIE2, null);
                                if (weakReference3 != null && (interfaceC1434210nJg4 = weakReference3.get()) != null) {
                                    interfaceC1434210nJg4.onSuccess(categoryList);
                                }
                            }
                            ALogger.i("LiveBeautyMultiCategoryHelper", "on getCatetoryInfo FetchSuccess");
                        }
                    });
                    return;
                }
                if (weakReference2 == null || (interfaceC1434210nJg2 = weakReference2.get()) == null) {
                    return;
                }
                interfaceC1434210nJg2.onError();
            }
        }, panel);
    }
}
