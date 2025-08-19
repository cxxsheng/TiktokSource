package com.bytedance.android.live.effect.sticker.presenter;

import X.C1431560nFP;
import X.C1431860nFt;
import X.C1432480nGt;
import X.C1434170nJc;
import X.C1435430nLe;
import X.C1435470nLi;
import X.C1621630sBy;
import X.C303110Bne;
import X.InterfaceC1423760n2p;
import X.InterfaceC1427370n8e;
import X.InterfaceC1427840n9P;
import X.InterfaceC1432230nGU;
import X.InterfaceC1432320nGd;
import X.InterfaceC1434870nKk;
import X.InterfaceC1436080nMh;
import X.InterfaceC1436340nN7;
import X.InterfaceC1436350nN8;
import X.InterfaceC1436400nND;
import X.InterfaceC1436430nNG;
import Y.AOSubscribeS371S0200000_30;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.NewBroadcastMonitor;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.effect.base.EffectDataFetchCacheType;
import com.bytedance.android.live.effect.base.setting.LiveEffectSettings;
import com.bytedance.android.live.effect.beauty.smallitem.LiveBeautyMultiCategoryHelper$fetchCategoryEffect$2;
import com.bytedance.android.live.effect.sticker.presenter.LiveStickerDataManager;
import com.bytedance.android.live.effect.sticker.presenter.LiveStickerDataManager$fetchAllSticker$fetchEffectChannelListener$1$onSuccess$1;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.EffectManager;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.ICheckChannelListener;
import com.ss.android.ugc.effectmanager.effect.listener.IEffectDownloadProgressListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchCategoryEffectListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchCategoryInfoListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchFavoriteList;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchPanelInfoListener;
import com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel;
import com.ss.android.ugc.effectmanager.effect.model.CategoryInfoModelList;
import com.ss.android.ugc.effectmanager.effect.model.CategoryPageModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryResponse;
import com.ss.android.ugc.effectmanager.effect.model.EffectChannelResponse;
import com.ss.android.ugc.effectmanager.effect.model.PanelInfoModel;
import com.ss.android.ugc.effectmanager.effect.model.net.FetchFavoriteListResponse;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes25.dex */
public final class LiveStickerDataManager implements InterfaceC1432230nGU {
    public final LiveEffectContextFactoryDelegate$Type LIZ;
    public final Map<String, EffectChannelResponse> LIZIZ;
    public final Map<String, Integer> LIZJ;
    public final Map<String, EffectChannelResponse> LIZLLL;
    public final Map<String, PanelInfoModel> LJ;
    public final Map<String, CopyOnWriteArrayList<InterfaceC1427370n8e>> LJFF;
    public final Map<String, Map<String, CategoryInfoModelList>> LJI;
    public final Map<String, Map<String, CategoryPageModel>> LJII;
    public final Map<String, List<Effect>> LJIIIIZZ;
    public final Map<String, Long> LJIIIZ;
    public final List<Long> LJIIJ;
    public final Lazy LJIIJJI;

    public final EffectManager LJJII() {
        return (EffectManager) this.LJIIJJI.getValue();
    }

    @Override // X.InterfaceC1432230nGU
    public final boolean LJI(long j) {
        return ((ArrayList) this.LJIIJ).contains(Long.valueOf(j));
    }

    @Override // X.InterfaceC1432230nGU
    public final boolean LIZJ(String panel) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        if (((List) ((LinkedHashMap) this.LJIIIIZZ).get(panel)) == null || !(!r0.isEmpty())) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1432230nGU
    public final List<Effect> LIZLLL(String panel) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        List<Effect> list = (List) ((LinkedHashMap) this.LJIIIIZZ).get(panel);
        if (list == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return list;
    }

    @Override // X.InterfaceC1432230nGU
    public final long LJII(String panel) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        Long l = (Long) ((LinkedHashMap) this.LJIIIZ).get(panel);
        if (l != null) {
            return l.longValue();
        }
        return 0L;
    }

    @Override // X.InterfaceC1432230nGU
    public final void LJIIJ(long j) {
        if (!((ArrayList) this.LJIIJ).contains(Long.valueOf(j))) {
            ((ArrayList) this.LJIIJ).add(Long.valueOf(j));
        }
    }

    public LiveStickerDataManager(LiveEffectContextFactoryDelegate$Type type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = type;
        this.LIZIZ = new LinkedHashMap();
        this.LIZJ = new LinkedHashMap();
        this.LIZLLL = new LinkedHashMap();
        this.LJ = new LinkedHashMap();
        this.LJFF = new LinkedHashMap();
        this.LJI = new LinkedHashMap();
        this.LJII = new LinkedHashMap();
        this.LJIIIIZZ = new LinkedHashMap();
        this.LJIIIZ = new LinkedHashMap();
        this.LJIIJ = new ArrayList();
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 515));
    }

    @Override // X.InterfaceC1432230nGU
    public final int LJIIL(String panel) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        if (!Intrinsics.areEqual(panel, C1431860nFt.LJIIIIZZ) && !Intrinsics.areEqual(panel, "beauty")) {
            if (Intrinsics.areEqual(panel, "livebody")) {
                Integer value = LiveEffectSettings.LIVE_BODY_BEAUTY_AB_GROUP.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                return value.intValue();
            }
            if (Intrinsics.areEqual(panel, C1431860nFt.LJIIJ)) {
                Integer value2 = LiveEffectSettings.LIVE_MAKEUP_AB_GROUP.getValue();
                Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
                return value2.intValue();
            }
            if (!Intrinsics.areEqual(panel, C1431860nFt.LIZ) && !Intrinsics.areEqual(panel, C1431860nFt.LJIIJJI)) {
                if (Intrinsics.areEqual(panel, "style")) {
                    Integer value3 = LiveEffectSettings.LIVE_ANCHOR_BEAUTY_TEMPLATE_AB_GROUP.getValue();
                    Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
                    return value3.intValue();
                }
                if (Intrinsics.areEqual(panel, "beautyclassify")) {
                    Integer value4 = LiveEffectSettings.LIVE_ANCHOR_CLASSIFY_BEAUTY_AB_GROUP.getValue();
                    Intrinsics.checkNotNullExpressionValue(value4, "getValue(...)");
                    return value4.intValue();
                }
                if (Intrinsics.areEqual(panel, "live_adjustment")) {
                    Integer value5 = LiveEffectSettings.LIVE_ANCHOR_AV_ADJUST_COLOR_AB_GROUP.getValue();
                    Intrinsics.checkNotNullExpressionValue(value5, "getValue(...)");
                    return value5.intValue();
                }
                if (Intrinsics.areEqual(panel, "live_camera_move")) {
                    Integer value6 = LiveEffectSettings.LIVE_ANCHOR_CAMERA_MOVEMENT_AB_GROUP.getValue();
                    Intrinsics.checkNotNullExpressionValue(value6, "getValue(...)");
                    return value6.intValue();
                }
                return 0;
            }
            Integer value7 = LiveEffectSettings.LIVE_FILTER_AB_GROUP.getValue();
            Intrinsics.checkNotNullExpressionValue(value7, "getValue(...)");
            return value7.intValue();
        }
        Integer value8 = LiveEffectSettings.LIVE_SMALL_BEAUTY_AB_GROUP.getValue();
        Intrinsics.checkNotNullExpressionValue(value8, "getValue(...)");
        return value8.intValue();
    }

    @Override // X.InterfaceC1432230nGU
    public final void LJIIJJI(String panel, List<? extends Effect> allSticker) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(allSticker, "allSticker");
        C1435430nLe.LIZJ(this.LIZ).LLLLJI(panel, allSticker, new LiveStickerDataManager$restoreSaveNode$1(this));
    }

    @Override // X.InterfaceC1432230nGU
    public final void LJIILJJIL(final C1434170nJc c1434170nJc, final String panel) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        this.LJ.containsKey(panel);
        LJJII().fetchPanelInfo(panel, false, "", 0, 0, true, null, new IFetchPanelInfoListener() { // from class: X.0nMo
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchPanelInfoListener
            public final void onFail(ExceptionResult exceptionResult) {
                int errorCode;
                String msg;
                InterfaceC1436340nN7 interfaceC1436340nN7 = c1434170nJc;
                if (interfaceC1436340nN7 != null) {
                    interfaceC1436340nN7.LIZ();
                }
                String str = panel;
                if (exceptionResult != null) {
                    errorCode = exceptionResult.getErrorCode();
                    msg = exceptionResult.getMsg();
                } else {
                    errorCode = -1;
                    msg = null;
                }
                C1436050nMe.LJ(errorCode, str, msg);
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(PanelInfoModel panelInfoModel) {
                PanelInfoModel panelInfoModel2 = panelInfoModel;
                if (panelInfoModel2 != null && !panelInfoModel2.getCategoryList().isEmpty()) {
                    this.LJ.put(panel, panelInfoModel2);
                    InterfaceC1436340nN7 interfaceC1436340nN7 = c1434170nJc;
                    if (interfaceC1436340nN7 != null) {
                        interfaceC1436340nN7.LIZIZ(panelInfoModel2, EffectDataFetchCacheType.NoCache);
                    }
                    C1436050nMe.LJFF(panel, panelInfoModel2.getCategoryList());
                    return;
                }
                InterfaceC1436340nN7 interfaceC1436340nN72 = c1434170nJc;
                if (interfaceC1436340nN72 != null) {
                    interfaceC1436340nN72.LIZ();
                }
                C1436050nMe.LJ(1000, panel, "fetchPanelInfo empty result");
            }
        });
    }

    @Override // X.InterfaceC1432230nGU
    public final void LJIIZILJ(String panel, InterfaceC1427370n8e listener) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(listener, "listener");
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) ((LinkedHashMap) this.LJFF).get(panel);
        if (copyOnWriteArrayList != null) {
            copyOnWriteArrayList.remove(listener);
        }
    }

    @Override // X.InterfaceC1432230nGU
    public final void LJIJJ(final C1432480nGt listener, final String panel) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(listener, "listener");
        LJJII().fetchFavoriteList(panel, new IFetchFavoriteList() { // from class: X.0nMn
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchFavoriteList
            public final void onFailed(ExceptionResult exceptionResult) {
                int errorCode;
                String panel2 = panel;
                if (exceptionResult != null) {
                    errorCode = exceptionResult.getErrorCode();
                } else {
                    errorCode = -1;
                }
                Intrinsics.checkNotNullParameter(panel2, "panel");
                C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.SERVICE_ANCHOR_GET_FAVORITE_STICKER, null, null, null);
                c944660aa5LIZJ.LJIILIIL(errorCode);
                c944660aa5LIZJ.LIZJ(panel2);
                c944660aa5LIZJ.LIZ().LIZ();
                listener.onFail();
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(FetchFavoriteListResponse fetchFavoriteListResponse) {
                List<Effect> listEmptyList;
                FetchFavoriteListResponse fetchFavoriteListResponse2 = fetchFavoriteListResponse;
                EffectCategoryResponse effectCategoryResponse = new EffectCategoryResponse("", "", "", null, null, null, null, new ArrayList(), new ArrayList(), null, new ArrayList(), false, null);
                if (fetchFavoriteListResponse2 == null || (listEmptyList = fetchFavoriteListResponse2.getEffects()) == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                effectCategoryResponse.setTotalEffects(listEmptyList);
                effectCategoryResponse.setTagsUpdateTime("0");
                listener.LIZ(effectCategoryResponse);
                String panel2 = panel;
                Intrinsics.checkNotNullParameter(panel2, "panel");
                C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.SERVICE_ANCHOR_GET_FAVORITE_STICKER, null, null, null);
                c944660aa5LIZJ.LJIILIIL(0);
                c944660aa5LIZJ.LIZJ(panel2);
                c944660aa5LIZJ.LIZ().LIZ();
            }
        });
    }

    @Override // X.InterfaceC1432230nGU
    public final EffectCategoryModel LJIILLIIL(String panel, PanelInfoModel panelInfo) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(panelInfo, "panelInfo");
        int iLJIIIZ = LJIIIZ(panel, "");
        for (EffectCategoryModel effectCategoryModel : panelInfo.getCategoryList()) {
            String extra = effectCategoryModel.getExtra();
            if (extra != null) {
                try {
                    JsonElement jsonElement = GsonProtectorUtils.parse(new JsonParser(), extra).getAsJsonObject().get("ab_group");
                    if (jsonElement != null && (numValueOf = Integer.valueOf(jsonElement.getAsInt())) != null && numValueOf.intValue() == iLJIIIZ) {
                        return effectCategoryModel;
                    }
                } catch (JsonParseException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.ef.st.pre.LiveStickerDataManager", "filcatfpanibabgr", "com/google/gson/JsonParseException", ProfileManager.VERSION);
                    ALogger.e("LiveStickerDataManager", e);
                } catch (ClassCastException e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.a.l.ef.st.pre.LiveStickerDataManager", "filcatfpanibabgr", "java/lang/ClassCastException", ProfileManager.VERSION);
                    ALogger.e("LiveStickerDataManager", e2);
                } catch (IllegalStateException e3) {
                    CatcherTrace.reportThrowable(e3, "c.b.a.l.ef.st.pre.LiveStickerDataManager", "filcatfpanibabgr", "java/lang/IllegalStateException", ProfileManager.VERSION);
                    ALogger.e("LiveStickerDataManager", e3);
                }
            }
        }
        return null;
    }

    @Override // X.InterfaceC1432230nGU
    public final void LJIJ(String panel, InterfaceC1427370n8e listener) {
        CopyOnWriteArrayList copyOnWriteArrayList;
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (((LinkedHashMap) this.LJFF).get(panel) == null) {
            Map<String, CopyOnWriteArrayList<InterfaceC1427370n8e>> map = this.LJFF;
            CopyOnWriteArrayList<InterfaceC1427370n8e> copyOnWriteArrayList2 = new CopyOnWriteArrayList<>();
            copyOnWriteArrayList2.add(listener);
            map.put(panel, copyOnWriteArrayList2);
        } else {
            CopyOnWriteArrayList copyOnWriteArrayList3 = (CopyOnWriteArrayList) ((LinkedHashMap) this.LJFF).get(panel);
            if ((copyOnWriteArrayList3 == null || !copyOnWriteArrayList3.contains(listener)) && (copyOnWriteArrayList = (CopyOnWriteArrayList) ((LinkedHashMap) this.LJFF).get(panel)) != null) {
                copyOnWriteArrayList.add(listener);
            }
        }
        PanelInfoModel panelInfoModel = (PanelInfoModel) ((LinkedHashMap) this.LJ).get(panel);
        if (panelInfoModel != null) {
            listener.LIZ(panelInfoModel);
        }
    }

    public final List LJJIFFI(EffectChannelResponse response, String panel) {
        int asInt;
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(response, "response");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (response.getCategoryResponseList().isEmpty()) {
            return response.getAllCategoryEffects();
        }
        Iterator<EffectCategoryResponse> it = response.getCategoryResponseList().iterator();
        while (true) {
            asInt = 0;
            if (!it.hasNext()) {
                break;
            }
            EffectCategoryResponse next = it.next();
            String extra = next.getExtra();
            if (extra != null) {
                try {
                    JsonElement jsonElement = GsonProtectorUtils.parse(new JsonParser(), extra).getAsJsonObject().get("ab_group");
                    if (jsonElement != null) {
                        asInt = jsonElement.getAsInt();
                    }
                } catch (JsonParseException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.ef.st.pre.LiveStickerDataManager", "filabgr", "com/google/gson/JsonParseException", ProfileManager.VERSION);
                    ALogger.e("LiveStickerDataManager", e);
                } catch (ClassCastException e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.a.l.ef.st.pre.LiveStickerDataManager", "filabgr", "java/lang/ClassCastException", ProfileManager.VERSION);
                    ALogger.e("LiveStickerDataManager", e2);
                } catch (IllegalStateException e3) {
                    CatcherTrace.reportThrowable(e3, "c.b.a.l.ef.st.pre.LiveStickerDataManager", "filabgr", "java/lang/IllegalStateException", ProfileManager.VERSION);
                    ALogger.e("LiveStickerDataManager", e3);
                }
            }
            if (asInt == 0 && arrayList2.isEmpty()) {
                arrayList2.addAll(next.getTotalEffects());
            }
            if (asInt == LJIIIZ(panel, "") && arrayList.isEmpty()) {
                arrayList.addAll(next.getTotalEffects());
                asInt = 1;
                break;
            }
        }
        if (asInt == 0) {
            return arrayList2;
        }
        return arrayList;
    }

    @Override // X.InterfaceC1432230nGU
    public final int LJIIIZ(String panel, String forceModeKey) {
        Integer value;
        Map map;
        Integer num;
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(forceModeKey, "forceModeKey");
        if (C1435430nLe.LIZIZ(this.LIZ).LJ().LIZ()) {
            if (!Intrinsics.areEqual(panel, C1431860nFt.LJIIIIZZ) && !Intrinsics.areEqual(panel, "beauty")) {
                if (Intrinsics.areEqual(panel, "livebody")) {
                    value = LiveEffectSettings.LIVE_BODY_BEAUTY_AB_GROUP.getValue();
                } else if (Intrinsics.areEqual(panel, C1431860nFt.LJIIJ)) {
                    value = LiveEffectSettings.LIVE_MAKEUP_AB_GROUP.getValue();
                } else if (!Intrinsics.areEqual(panel, C1431860nFt.LIZ) && !Intrinsics.areEqual(panel, C1431860nFt.LJIIJJI)) {
                    if (Intrinsics.areEqual(panel, "style")) {
                        value = LiveEffectSettings.LIVE_ANCHOR_BEAUTY_TEMPLATE_AB_GROUP.getValue();
                    } else if (Intrinsics.areEqual(panel, "beautyclassify")) {
                        value = LiveEffectSettings.LIVE_ANCHOR_CLASSIFY_BEAUTY_AB_GROUP.getValue();
                    } else if (Intrinsics.areEqual(panel, "live_adjustment")) {
                        value = LiveEffectSettings.LIVE_ANCHOR_AV_ADJUST_COLOR_AB_GROUP.getValue();
                    } else if (Intrinsics.areEqual(panel, "live_camera_move")) {
                        value = LiveEffectSettings.LIVE_ANCHOR_CAMERA_MOVEMENT_AB_GROUP.getValue();
                    } else {
                        value = 0;
                    }
                } else {
                    value = LiveEffectSettings.LIVE_FILTER_AB_GROUP.getValue();
                }
            } else {
                value = LiveEffectSettings.LIVE_SMALL_BEAUTY_AB_GROUP.getValue();
            }
            if (forceModeKey.length() <= 0) {
                forceModeKey = (String) InterfaceC1432320nGd.LJJJJZ.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).first;
            }
            C1435470nLi c1435470nLiLJ = C1435430nLe.LIZIZ(this.LIZ).LJ();
            Intrinsics.checkNotNull(forceModeKey);
            BeautyModeInfo beautyModeInfoLJIIIZ = c1435470nLiLJ.LJIIIZ(forceModeKey);
            if (beautyModeInfoLJIIIZ != null && (map = (Map) beautyModeInfoLJIIIZ.LJFF.getValue()) != null && (num = (Integer) map.get(panel)) != null) {
                return num.intValue();
            }
            Intrinsics.checkNotNull(value);
            return value.intValue();
        }
        return LJIIL(panel);
    }

    @Override // X.InterfaceC1432230nGU
    public final void LJFF(final C1431560nFP c1431560nFP, final Sticker sticker, final String panel) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        LJIIIIZZ(sticker, false, new InterfaceC1436430nNG() { // from class: X.0nMp
            @Override // X.InterfaceC1436430nNG
            public final void LIZ(boolean z) {
                if (z) {
                    Scheduler schedulerMainThread = AndroidSchedulers.mainThread();
                    final InterfaceC1436390nNC interfaceC1436390nNC = c1431560nFP;
                    final Sticker sticker2 = sticker;
                    Intrinsics.checkNotNull(schedulerMainThread.scheduleDirect(new Runnable() { // from class: X.0nN6
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            InterfaceC1436390nNC interfaceC1436390nNC2 = interfaceC1436390nNC;
                            if (interfaceC1436390nNC2 != null) {
                                interfaceC1436390nNC2.LIZLLL(sticker2);
                            }
                        }
                    }));
                    return;
                }
                LiveStickerDataManager liveStickerDataManager = this.LIZ;
                final String str = panel;
                final Sticker sticker3 = sticker;
                final InterfaceC1436390nNC interfaceC1436390nNC2 = c1431560nFP;
                liveStickerDataManager.getClass();
                if (sticker3 != null && sticker3.getEffect() != null) {
                    Effect effect = sticker3.getEffect();
                    if (effect == null) {
                        return;
                    }
                    liveStickerDataManager.LJJII().fetchEffect(effect, new IEffectDownloadProgressListener() { // from class: X.0nMq
                        @Override // com.ss.android.ugc.effectmanager.effect.listener.IEffectDownloadProgressListener
                        public final void onProgress(Effect effect2, int i, long j) {
                        }

                        @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                        public final void onStart(Effect effect2) {
                            Scheduler schedulerMainThread2 = AndroidSchedulers.mainThread();
                            final InterfaceC1436390nNC interfaceC1436390nNC3 = interfaceC1436390nNC2;
                            final Sticker sticker4 = sticker3;
                            schedulerMainThread2.scheduleDirect(new Runnable(sticker4) { // from class: X.0nNB
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    InterfaceC1436390nNC interfaceC1436390nNC4 = this.a;
                                    if (interfaceC1436390nNC4 != null) {
                                        interfaceC1436390nNC4.onDownloadStart();
                                    }
                                }
                            });
                        }

                        @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                        public final void onSuccess(Effect effect2) {
                            final Effect response = effect2;
                            Intrinsics.checkNotNullParameter(response, "response");
                            Scheduler schedulerMainThread2 = AndroidSchedulers.mainThread();
                            final InterfaceC1436390nNC interfaceC1436390nNC3 = interfaceC1436390nNC2;
                            final String str2 = str;
                            schedulerMainThread2.scheduleDirect(new Runnable() { // from class: X.0nHk
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    Sticker stickerLIZIZ;
                                    InterfaceC1436390nNC interfaceC1436390nNC4 = interfaceC1436390nNC3;
                                    if (interfaceC1436390nNC4 != null) {
                                        if (LiveEffectSettings.LIVE_EFFECT_FIX_STICKER_CONVERT_WITH_PANEL.getValue().booleanValue()) {
                                            stickerLIZIZ = C1434660nKP.LIZLLL(response, str2);
                                        } else {
                                            stickerLIZIZ = C1434660nKP.LIZIZ(response);
                                        }
                                        Intrinsics.checkNotNull(stickerLIZIZ);
                                        interfaceC1436390nNC4.LIZLLL(stickerLIZIZ);
                                    }
                                }
                            });
                        }

                        @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                        public final void onFail(Effect effect2, final ExceptionResult e) {
                            Intrinsics.checkNotNullParameter(e, "e");
                            Scheduler schedulerMainThread2 = AndroidSchedulers.mainThread();
                            final InterfaceC1436390nNC interfaceC1436390nNC3 = interfaceC1436390nNC2;
                            final Sticker sticker4 = sticker3;
                            schedulerMainThread2.scheduleDirect(new Runnable(sticker4, e) { // from class: X.0nMw
                                public CallbackRunnable _d_p;
                                public final /* synthetic */ ExceptionResult b;

                                {
                                    this.b = e;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    InterfaceC1436390nNC interfaceC1436390nNC4 = this.a;
                                    if (interfaceC1436390nNC4 != null) {
                                        this.b.getErrorCode();
                                        interfaceC1436390nNC4.LIZJ();
                                    }
                                }
                            });
                        }
                    });
                    return;
                }
                AndroidSchedulers.mainThread().scheduleDirect(new Runnable(sticker3) { // from class: X.0nN5
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC1436390nNC interfaceC1436390nNC3 = this.a;
                        if (interfaceC1436390nNC3 != null) {
                            interfaceC1436390nNC3.LIZJ();
                        }
                    }
                });
            }
        });
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.0nNF] */
    @Override // X.InterfaceC1432230nGU
    public final void LJIIIIZZ(Sticker sticker, boolean z, final InterfaceC1436430nNG listener) {
        Scheduler schedulerIo;
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Effect effect = sticker.getEffect();
        final ?? r2 = new InterfaceC1436430nNG() { // from class: X.0nNF
            @Override // X.InterfaceC1436430nNG
            public final void LIZ(boolean z2) {
                listener.LIZ(z2);
            }
        };
        if (effect == null) {
            r2.LIZ(false);
            return;
        }
        Observable observableSubscribeOn = Observable.create(new AOSubscribeS371S0200000_30(this, effect, 4)).subscribeOn(Schedulers.io());
        if (z) {
            schedulerIo = AndroidSchedulers.mainThread();
        } else {
            schedulerIo = Schedulers.io();
        }
        observableSubscribeOn.observeOn(schedulerIo).subscribe(new C303110Bne<Boolean>() { // from class: X.0nMx
            @Override // X.C303110Bne, io.reactivex.Observer
            public final void onError(Throwable error) {
                Intrinsics.checkNotNullParameter(error, "error");
                r2.LIZ(false);
            }

            @Override // X.C303110Bne, io.reactivex.Observer
            public final void onNext(Object obj) {
                r2.LIZ(((Boolean) obj).booleanValue());
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [X.0nMj, com.ss.android.ugc.effectmanager.effect.listener.IFetchCategoryEffectListener] */
    /* JADX WARN: Type inference failed for: r9v0, types: [X.0nKl] */
    @Override // X.InterfaceC1432230nGU
    public final void LJIILIIL(final String panel, final String category, final LiveBeautyMultiCategoryHelper$fetchCategoryEffect$2 liveBeautyMultiCategoryHelper$fetchCategoryEffect$2) {
        CategoryPageModel categoryPageModel;
        CategoryEffectModel categoryEffects;
        List<Effect> effects;
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(category, "category");
        final ?? r9 = new InterfaceC1434870nKk() { // from class: X.0nKl
            @Override // X.InterfaceC1434870nKk
            public final void LIZ() {
                InterfaceC1434870nKk interfaceC1434870nKk = liveBeautyMultiCategoryHelper$fetchCategoryEffect$2;
                if (interfaceC1434870nKk != null) {
                    interfaceC1434870nKk.LIZ();
                }
            }

            @Override // X.InterfaceC1434870nKk
            public final void LIZIZ(List<Effect> effectList, EffectDataFetchCacheType cacheType) {
                Intrinsics.checkNotNullParameter(effectList, "effectList");
                Intrinsics.checkNotNullParameter(cacheType, "cacheType");
                InterfaceC1434870nKk interfaceC1434870nKk = liveBeautyMultiCategoryHelper$fetchCategoryEffect$2;
                if (interfaceC1434870nKk != null) {
                    interfaceC1434870nKk.LIZIZ(effectList, cacheType);
                }
            }
        };
        Map map = (Map) ((LinkedHashMap) this.LJII).get(panel);
        if (map != null && (categoryPageModel = (CategoryPageModel) map.get(category)) != null && (categoryEffects = categoryPageModel.getCategoryEffects()) != null && (effects = categoryEffects.getEffects()) != null) {
            r9.LIZIZ(effects, EffectDataFetchCacheType.HitLiveCache);
            return;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        final ?? r8 = new IFetchCategoryEffectListener() { // from class: X.0nMj
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchCategoryEffectListener
            public final void onFail(ExceptionResult exceptionResult) throws JSONException {
                int errorCode;
                String msg;
                InterfaceC1434870nKk interfaceC1434870nKk = r9;
                if (interfaceC1434870nKk != null) {
                    interfaceC1434870nKk.LIZ();
                }
                String str = panel;
                String str2 = category;
                if (exceptionResult != null) {
                    errorCode = exceptionResult.getErrorCode();
                    msg = exceptionResult.getMsg();
                } else {
                    errorCode = -1;
                    msg = null;
                }
                C1436050nMe.LIZIZ(errorCode, str, str2, msg);
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(CategoryPageModel categoryPageModel2) throws JSONException {
                CategoryEffectModel categoryEffects2;
                List<Effect> effects2;
                EffectDataFetchCacheType effectDataFetchCacheType;
                CategoryPageModel categoryPageModel3 = categoryPageModel2;
                if (categoryPageModel3 != null && (categoryEffects2 = categoryPageModel3.getCategoryEffects()) != null && (effects2 = categoryEffects2.getEffects()) != null) {
                    CategoryEffectModel categoryEffects3 = categoryPageModel3.getCategoryEffects();
                    if (categoryEffects3 != null) {
                        List<Effect> collectEffects = categoryEffects3.getCollectEffects();
                        List<Effect> effects3 = categoryEffects3.getEffects();
                        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(effects3, 10));
                        for (Effect effect : effects3) {
                            if (!collectEffects.isEmpty()) {
                                ArrayList arrayList2 = new ArrayList();
                                List<String> children = effect.getChildren();
                                if (children != null) {
                                    for (Object obj : children) {
                                        Iterator<T> it = collectEffects.iterator();
                                        while (true) {
                                            if (it.hasNext()) {
                                                Object next = it.next();
                                                if (Intrinsics.areEqual(((Effect) next).getEffectId(), obj)) {
                                                    if (next != null) {
                                                        arrayList2.add(next);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                effect.setChildEffects(arrayList2);
                            }
                            arrayList.add(effect);
                        }
                    }
                    if (((LinkedHashMap) this.LJII).get(panel) == null) {
                        Map<String, Map<String, CategoryPageModel>> map2 = this.LJII;
                        String str = panel;
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        linkedHashMap.put(category, categoryPageModel3);
                        map2.put(str, linkedHashMap);
                    } else {
                        Map map3 = (Map) ((LinkedHashMap) this.LJII).get(panel);
                        if (map3 != null) {
                            map3.put(category, categoryPageModel3);
                        }
                    }
                    InterfaceC1434870nKk interfaceC1434870nKk = r9;
                    if (atomicBoolean.get()) {
                        effectDataFetchCacheType = EffectDataFetchCacheType.HitEPCache;
                    } else {
                        effectDataFetchCacheType = EffectDataFetchCacheType.NoCache;
                    }
                    if (interfaceC1434870nKk != null) {
                        interfaceC1434870nKk.LIZIZ(effects2, effectDataFetchCacheType);
                    }
                    C1436050nMe.LIZJ(System.currentTimeMillis() - jCurrentTimeMillis, effects2, panel, category);
                    return;
                }
                InterfaceC1434870nKk interfaceC1434870nKk2 = r9;
                if (interfaceC1434870nKk2 != null) {
                    interfaceC1434870nKk2.LIZ();
                }
                C1436050nMe.LIZIZ(1000, panel, category, "fetchCategoryEffect empty result");
            }
        };
        if (NetworkUtils.isNetworkAvailable(C1621630sBy.LJI())) {
            LJJII().checkCategoryIsUpdate(panel, category, new ICheckChannelListener() { // from class: X.0nMt
                public final /* synthetic */ int LJ = 0;
                public final /* synthetic */ int LJFF = 0;
                public final /* synthetic */ int LJI = 0;
                public final /* synthetic */ String LJII = "0";

                @Override // com.ss.android.ugc.effectmanager.effect.listener.ICheckChannelListener
                public final void checkChannelFailed(ExceptionResult exceptionResult) {
                    atomicBoolean.set(false);
                    this.LJJII().fetchCategoryEffect(panel, category, this.LJ, this.LJFF, this.LJI, this.LJII, r8);
                }

                @Override // com.ss.android.ugc.effectmanager.effect.listener.ICheckChannelListener
                public final void checkChannelSuccess(boolean z) {
                    if (z) {
                        atomicBoolean.set(false);
                        this.LJJII().fetchCategoryEffect(panel, category, this.LJ, this.LJFF, this.LJI, this.LJII, r8);
                    } else {
                        atomicBoolean.set(true);
                        this.LJJII().fetchCategoryEffectFromCache(panel, category, this.LJ, this.LJFF, this.LJI, this.LJII, r8);
                    }
                }
            });
        } else {
            atomicBoolean.set(true);
            LJJII().fetchCategoryEffectFromCache(panel, category, 0, 0, 0, "0", r8);
        }
    }

    @Override // X.InterfaceC1432230nGU
    public final void LIZ(Sticker sticker, String panel, String category) {
        List<? extends Effect> arrayList;
        String effect_id;
        CategoryPageModel categoryPageModel;
        CategoryEffectModel categoryEffects;
        CategoryPageModel categoryPageModel2;
        CategoryEffectModel categoryEffects2;
        List<Effect> effects;
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        if (sticker.getEffect() == null) {
            return;
        }
        Map map = (Map) ((LinkedHashMap) this.LJII).get(panel);
        if (map == null || (categoryPageModel2 = (CategoryPageModel) map.get(category)) == null || (categoryEffects2 = categoryPageModel2.getCategoryEffects()) == null || (effects = categoryEffects2.getEffects()) == null || (arrayList = CollectionsKt___CollectionsKt.toMutableList((Collection) effects)) == null) {
            arrayList = new ArrayList<>();
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((Effect) it.next()).getEffect_id());
        }
        Effect effect = sticker.getEffect();
        if (effect != null) {
            effect_id = effect.getEffect_id();
        } else {
            effect_id = null;
        }
        if (CollectionsKt___CollectionsKt.contains(arrayList2, effect_id)) {
            return;
        }
        Effect effect2 = sticker.getEffect();
        Intrinsics.checkNotNull(effect2);
        arrayList.add(0, effect2);
        Map map2 = (Map) ((LinkedHashMap) this.LJII).get(panel);
        if (map2 != null && (categoryPageModel = (CategoryPageModel) map2.get(category)) != null && (categoryEffects = categoryPageModel.getCategoryEffects()) != null) {
            categoryEffects.setEffects(arrayList);
        }
    }

    @Override // X.InterfaceC1432230nGU
    public final void LJIJI(String panel, String category, int i, InterfaceC1423760n2p interfaceC1423760n2p) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(category, "category");
        LJJI(panel, category, i, interfaceC1423760n2p);
    }

    public final void LJJ(final AtomicBoolean atomicBoolean, final String str, final IFetchEffectChannelListener iFetchEffectChannelListener, boolean z) {
        atomicBoolean.set(z);
        if (z) {
            LJJII().fetchEffectList(str, false, iFetchEffectChannelListener);
        } else {
            LJJII().fetchEffectListFromCache(str, new IFetchEffectChannelListener() { // from class: X.0nMv
                @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                public final void onSuccess(EffectChannelResponse effectChannelResponse) {
                    iFetchEffectChannelListener.onSuccess(effectChannelResponse);
                }

                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener
                public final void onFail(ExceptionResult exceptionResult) {
                    this.LJJ(atomicBoolean, str, iFetchEffectChannelListener, true);
                }
            });
        }
    }

    public static final void LJIL(LiveStickerDataManager liveStickerDataManager, String str, boolean z, InterfaceC1436400nND interfaceC1436400nND) {
        EffectChannelResponse effectChannelResponse = (EffectChannelResponse) ((LinkedHashMap) liveStickerDataManager.LIZIZ).get(str);
        if (effectChannelResponse != null) {
            if (z) {
                C1435430nLe.LIZJ(liveStickerDataManager.LIZ).LLLLJI(str, effectChannelResponse.getAllCategoryEffects(), new LiveStickerDataManager$fetchAllSticker$onCacheReady$1$1(liveStickerDataManager));
            }
            EffectDataFetchCacheType effectDataFetchCacheType = EffectDataFetchCacheType.HitLiveCache;
            if (interfaceC1436400nND != null) {
                interfaceC1436400nND.onSyncStickersSuccess(effectChannelResponse);
            }
            if (interfaceC1436400nND instanceof InterfaceC1436350nN8) {
                ((InterfaceC1436350nN8) interfaceC1436400nND).LIZ(effectChannelResponse, effectDataFetchCacheType);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [X.0nMm, com.ss.android.ugc.effectmanager.effect.listener.IFetchCategoryEffectListener] */
    public final void LJJI(final String panel, final String category, final int i, final InterfaceC1423760n2p interfaceC1423760n2p) {
        CategoryPageModel categoryPageModel;
        CategoryEffectModel categoryEffects;
        List<Effect> effects;
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(category, "category");
        Map map = (Map) ((LinkedHashMap) this.LJII).get(panel);
        if (map != null && (categoryPageModel = (CategoryPageModel) map.get(category)) != null && (categoryEffects = categoryPageModel.getCategoryEffects()) != null && (effects = categoryEffects.getEffects()) != null) {
            EffectDataFetchCacheType effectDataFetchCacheType = EffectDataFetchCacheType.HitLiveCache;
            if (interfaceC1423760n2p != null) {
                interfaceC1423760n2p.LIZIZ(effects, effectDataFetchCacheType);
                return;
            }
            return;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        final ?? r8 = new IFetchCategoryEffectListener() { // from class: X.0nMm
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchCategoryEffectListener
            public final void onFail(ExceptionResult exceptionResult) throws JSONException {
                int errorCode;
                String msg;
                InterfaceC1423760n2p interfaceC1423760n2p2 = interfaceC1423760n2p;
                if (interfaceC1423760n2p2 != null) {
                    interfaceC1423760n2p2.LIZ();
                }
                String str = panel;
                String str2 = category;
                if (exceptionResult != null) {
                    errorCode = exceptionResult.getErrorCode();
                    msg = exceptionResult.getMsg();
                } else {
                    errorCode = -1;
                    msg = null;
                }
                C1436050nMe.LIZIZ(errorCode, str, str2, msg);
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(CategoryPageModel categoryPageModel2) throws JSONException {
                CategoryEffectModel categoryEffects2;
                List<Effect> effects2;
                EffectDataFetchCacheType effectDataFetchCacheType2;
                CategoryPageModel categoryPageModel3 = categoryPageModel2;
                if (categoryPageModel3 != null && (categoryEffects2 = categoryPageModel3.getCategoryEffects()) != null && (effects2 = categoryEffects2.getEffects()) != null) {
                    if (((LinkedHashMap) this.LJII).get(panel) == null) {
                        Map<String, Map<String, CategoryPageModel>> map2 = this.LJII;
                        String str = panel;
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        linkedHashMap.put(category, categoryPageModel3);
                        map2.put(str, linkedHashMap);
                    } else {
                        Map map3 = (Map) ((LinkedHashMap) this.LJII).get(panel);
                        if (map3 != null) {
                            map3.put(category, categoryPageModel3);
                        }
                    }
                    InterfaceC1423760n2p interfaceC1423760n2p2 = interfaceC1423760n2p;
                    if (atomicBoolean.get()) {
                        effectDataFetchCacheType2 = EffectDataFetchCacheType.HitEPCache;
                    } else {
                        effectDataFetchCacheType2 = EffectDataFetchCacheType.NoCache;
                    }
                    if (interfaceC1423760n2p2 != null) {
                        interfaceC1423760n2p2.LIZIZ(effects2, effectDataFetchCacheType2);
                    }
                    C1436050nMe.LIZJ(System.currentTimeMillis() - jCurrentTimeMillis, effects2, panel, category);
                    return;
                }
                InterfaceC1423760n2p interfaceC1423760n2p3 = interfaceC1423760n2p;
                if (interfaceC1423760n2p3 != null) {
                    interfaceC1423760n2p3.LIZ();
                }
                C1436050nMe.LIZIZ(1000, panel, category, "fetchCategoryEffect empty result");
            }
        };
        if (NetworkUtils.isNetworkAvailable(C1621630sBy.LJI())) {
            LJJII().checkCategoryIsUpdate(panel, category, new ICheckChannelListener() { // from class: X.0nMs
                public final /* synthetic */ int LJFF = 0;
                public final /* synthetic */ int LJI = 0;
                public final /* synthetic */ String LJII = "0";

                @Override // com.ss.android.ugc.effectmanager.effect.listener.ICheckChannelListener
                public final void checkChannelFailed(ExceptionResult exceptionResult) {
                    atomicBoolean.set(false);
                    this.LJJII().fetchCategoryEffect(panel, category, i, this.LJFF, this.LJI, this.LJII, r8);
                }

                @Override // com.ss.android.ugc.effectmanager.effect.listener.ICheckChannelListener
                public final void checkChannelSuccess(boolean z) {
                    if (z) {
                        atomicBoolean.set(false);
                        this.LJJII().fetchCategoryEffect(panel, category, i, this.LJFF, this.LJI, this.LJII, r8);
                    } else {
                        atomicBoolean.set(true);
                        this.LJJII().fetchCategoryEffectFromCache(panel, category, i, this.LJFF, this.LJI, this.LJII, r8);
                    }
                }
            });
        } else {
            atomicBoolean.set(true);
            LJJII().fetchCategoryEffectFromCache(panel, category, i, 0, 0, "0", r8);
        }
    }

    @Override // X.InterfaceC1432230nGU
    public final void LJIJJLI(final String panel, final String categoryKey, List<Integer> categoryIds, boolean z, final InterfaceC1436080nMh interfaceC1436080nMh) {
        Map map;
        CategoryInfoModelList categoryInfoModelList;
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(categoryKey, "categoryKey");
        Intrinsics.checkNotNullParameter(categoryIds, "categoryIds");
        if (this.LJI.containsKey(panel) && (map = (Map) ((LinkedHashMap) this.LJI).get(panel)) != null && map.containsKey(categoryKey) && !z) {
            Map map2 = (Map) ((LinkedHashMap) this.LJI).get(panel);
            if (map2 != null && (categoryInfoModelList = (CategoryInfoModelList) map2.get(categoryKey)) != null) {
                interfaceC1436080nMh.LIZIZ(categoryInfoModelList, EffectDataFetchCacheType.HitLiveCache);
                return;
            }
            return;
        }
        LJJII().fetchCategoryInfo(panel, categoryIds, null, new IFetchCategoryInfoListener() { // from class: X.0nMg
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchCategoryInfoListener
            public final void onFail(ExceptionResult exceptionResult) {
                int errorCode;
                String msg;
                InterfaceC1436080nMh interfaceC1436080nMh2 = interfaceC1436080nMh;
                if (interfaceC1436080nMh2 != null) {
                    interfaceC1436080nMh2.LIZ();
                }
                String str = panel;
                if (exceptionResult != null) {
                    errorCode = exceptionResult.getErrorCode();
                    msg = exceptionResult.getMsg();
                } else {
                    errorCode = -1;
                    msg = null;
                }
                C1436050nMe.LJ(errorCode, str, msg);
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(CategoryInfoModelList categoryInfoModelList2) {
                List<EffectCategoryModel> categoryList;
                CategoryInfoModelList categoryInfoModelList3 = categoryInfoModelList2;
                if (categoryInfoModelList3 != null && (categoryList = categoryInfoModelList3.getCategoryList()) != null && !categoryList.isEmpty()) {
                    if (((LinkedHashMap) this.LJI).get(panel) == null) {
                        this.LJI.put(panel, new LinkedHashMap());
                    }
                    Map map3 = (Map) ((LinkedHashMap) this.LJI).get(panel);
                    if (map3 != null) {
                        map3.put(categoryKey, categoryInfoModelList3);
                    }
                    InterfaceC1436080nMh interfaceC1436080nMh2 = interfaceC1436080nMh;
                    if (interfaceC1436080nMh2 != null) {
                        interfaceC1436080nMh2.LIZIZ(categoryInfoModelList3, EffectDataFetchCacheType.NoCache);
                        return;
                    }
                    return;
                }
                InterfaceC1436080nMh interfaceC1436080nMh3 = interfaceC1436080nMh;
                if (interfaceC1436080nMh3 == null) {
                    return;
                }
                interfaceC1436080nMh3.LIZ();
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.0nMi, com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener] */
    @Override // X.InterfaceC1432230nGU
    public final void LIZIZ(final String panel, final InterfaceC1436400nND interfaceC1436400nND, final boolean z, final boolean z2, boolean z3, final boolean z4) {
        EffectChannelResponse effectChannelResponse;
        Intrinsics.checkNotNullParameter(panel, "panel");
        if (z4 && !z3) {
            if (this.LIZIZ.containsKey(panel)) {
                int iLJIIIZ = LJIIIZ(panel, "");
                Integer num = (Integer) ((LinkedHashMap) this.LIZJ).get(panel);
                if (num != null && num.intValue() == iLJIIIZ) {
                    LJIL(this, panel, z, interfaceC1436400nND);
                    return;
                }
                if (this.LIZLLL.containsKey(panel)) {
                    EffectChannelResponse effectChannelResponse2 = (EffectChannelResponse) ((LinkedHashMap) this.LIZLLL).get(panel);
                    if (effectChannelResponse2 != null && (effectChannelResponse = (EffectChannelResponse) ((LinkedHashMap) this.LIZIZ).get(panel)) != null) {
                        effectChannelResponse.setAllCategoryEffects(LJJIFFI(effectChannelResponse2, panel));
                    }
                    this.LIZJ.put(panel, Integer.valueOf(iLJIIIZ));
                    LJIL(this, panel, z, interfaceC1436400nND);
                    return;
                }
            }
        } else if (this.LIZIZ.containsKey(panel) && !z3) {
            LJIL(this, panel, z, interfaceC1436400nND);
            return;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        final AtomicBoolean atomicBoolean = new AtomicBoolean();
        final ?? r3 = new IFetchEffectChannelListener() { // from class: X.0nMi
            /* JADX WARN: Removed duplicated region for block: B:12:? A[RETURN, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:9:0x0017  */
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onFail(com.ss.android.ugc.effectmanager.common.task.ExceptionResult r4) {
                /*
                    r3 = this;
                    java.lang.String r2 = r1
                    if (r4 == 0) goto L1b
                    int r1 = r4.getErrorCode()
                    java.lang.String r0 = r4.getMsg()
                    if (r0 != 0) goto L10
                Le:
                    java.lang.String r0 = ""
                L10:
                    X.C1436050nMe.LIZLLL(r1, r2, r0)
                    X.0nND r0 = r9
                    if (r0 == 0) goto L1a
                    r0.onSyncStickersFailed()
                L1a:
                    return
                L1b:
                    r1 = -1
                    goto Le
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1436090nMi.onFail(com.ss.android.ugc.effectmanager.common.task.ExceptionResult):void");
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(EffectChannelResponse effectChannelResponse3) throws JSONException {
                EffectDataFetchCacheType effectDataFetchCacheType;
                EffectChannelResponse effectChannelResponse4 = effectChannelResponse3;
                if (effectChannelResponse4 == null || (effectChannelResponse4.getCategoryResponseList().isEmpty() && effectChannelResponse4.getAllCategoryEffects().isEmpty())) {
                    C1436050nMe.LIZLLL(1000, panel, "Empty effect list");
                    return;
                }
                if (z2) {
                    if (z4) {
                        this.LIZLLL.put(panel, effectChannelResponse4);
                        LiveStickerDataManager liveStickerDataManager = this;
                        Map<String, Integer> map = liveStickerDataManager.LIZJ;
                        String str = panel;
                        map.put(str, Integer.valueOf(liveStickerDataManager.LJIIIZ(str, "")));
                    }
                    effectChannelResponse4.setAllCategoryEffects(this.LJJIFFI(effectChannelResponse4, panel));
                    if (effectChannelResponse4.getAllCategoryEffects().isEmpty()) {
                        C1436050nMe.LIZLLL(1000, panel, "Empty effect list after filter");
                        return;
                    }
                }
                this.LIZIZ.put(panel, effectChannelResponse4);
                if (atomicBoolean.get()) {
                    String panel2 = panel;
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    Intrinsics.checkNotNullParameter(panel2, "panel");
                    C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.SERVICE_FETCH_EFFECT_LIST, null, null, null);
                    c944660aa5LIZJ.LJIILIIL(0);
                    c944660aa5LIZJ.LIZJ(panel2);
                    c944660aa5LIZJ.LJI(jCurrentTimeMillis2, "duration");
                    c944660aa5LIZJ.LIZ().LIZ();
                }
                if (z) {
                    C1435430nLe.LIZJ(this.LIZ).LLLLJI(panel, effectChannelResponse4.getAllCategoryEffects(), new LiveStickerDataManager$fetchAllSticker$fetchEffectChannelListener$1$onSuccess$1(this));
                }
                InterfaceC1436400nND interfaceC1436400nND2 = interfaceC1436400nND;
                if (atomicBoolean.get()) {
                    effectDataFetchCacheType = EffectDataFetchCacheType.NoCache;
                } else {
                    effectDataFetchCacheType = EffectDataFetchCacheType.HitEPCache;
                }
                if (interfaceC1436400nND2 != null) {
                    interfaceC1436400nND2.onSyncStickersSuccess(effectChannelResponse4);
                }
                if (!(interfaceC1436400nND2 instanceof InterfaceC1436350nN8)) {
                    return;
                }
                ((InterfaceC1436350nN8) interfaceC1436400nND2).LIZ(effectChannelResponse4, effectDataFetchCacheType);
            }
        };
        if (NetworkUtils.isNetworkAvailable(C1621630sBy.LJI())) {
            if (z3) {
                LJJ(atomicBoolean, panel, r3, true);
                return;
            } else {
                LJJII().checkedEffectListUpdate(panel, new ICheckChannelListener() { // from class: X.0nMu
                    @Override // com.ss.android.ugc.effectmanager.effect.listener.ICheckChannelListener
                    public final void checkChannelFailed(ExceptionResult exceptionResult) {
                        this.LIZ.LJJ(atomicBoolean, panel, r3, true);
                    }

                    @Override // com.ss.android.ugc.effectmanager.effect.listener.ICheckChannelListener
                    public final void checkChannelSuccess(boolean z5) {
                        this.LIZ.LJJ(atomicBoolean, panel, r3, z5);
                    }
                });
                return;
            }
        }
        LJJ(atomicBoolean, panel, r3, false);
    }

    @Override // X.InterfaceC1432230nGU
    public final void LJIILL(final String panel, String categoryKey, int i, int i2, String version, Map map, final InterfaceC1427840n9P interfaceC1427840n9P) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(categoryKey, "categoryKey");
        Intrinsics.checkNotNullParameter(version, "version");
        LJJII().fetchCategoryEffect(panel, categoryKey, CameraPositionSearchWaitTime.DEFAULT, i, i2, version, map, new IFetchCategoryEffectListener() { // from class: X.0nMl
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchCategoryEffectListener
            public final void onFail(ExceptionResult exceptionResult) {
                C1436050nMe.LJI(1001, panel);
                InterfaceC1427840n9P interfaceC1427840n9P2 = interfaceC1427840n9P;
                if (interfaceC1427840n9P2 != null) {
                    interfaceC1427840n9P2.LIZ();
                }
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(CategoryPageModel categoryPageModel) {
                List<Effect> effects;
                List<Effect> listEmptyList;
                CategoryEffectModel categoryEffects;
                CategoryPageModel categoryPageModel2 = categoryPageModel;
                if (categoryPageModel2 != null && (categoryEffects = categoryPageModel2.getCategoryEffects()) != null) {
                    effects = categoryEffects.getEffects();
                } else {
                    effects = null;
                }
                Map<String, List<Effect>> map2 = this.LIZ.LJIIIIZZ;
                String str = panel;
                if (effects == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                } else {
                    listEmptyList = effects;
                }
                map2.put(str, listEmptyList);
                if (effects != null && !effects.isEmpty()) {
                    InterfaceC1427840n9P interfaceC1427840n9P2 = interfaceC1427840n9P;
                    if (interfaceC1427840n9P2 != null) {
                        interfaceC1427840n9P2.LIZIZ(effects);
                    }
                    this.LIZ.LJIIIZ.put(panel, Long.valueOf(System.currentTimeMillis()));
                    String panel2 = panel;
                    Intrinsics.checkNotNullParameter(panel2, "panel");
                    C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.SERVICE_ANCHOR_GET_CAMPAIGN_STICKER, null, null, null);
                    c944660aa5LIZJ.LJIILIIL(0);
                    c944660aa5LIZJ.LIZJ(panel2);
                    c944660aa5LIZJ.LJIIIIZZ("", MiPushMessage.KEY_EXTRA);
                    c944660aa5LIZJ.LIZ().LIZ();
                    return;
                }
                C1436050nMe.LJI(1000, panel);
                InterfaceC1427840n9P interfaceC1427840n9P3 = interfaceC1427840n9P;
                if (interfaceC1427840n9P3 == null) {
                    return;
                }
                interfaceC1427840n9P3.LIZ();
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [X.0nMk, com.ss.android.ugc.effectmanager.effect.listener.IFetchPanelInfoListener] */
    @Override // X.InterfaceC1432230nGU
    public final void LJ(final int i, final int i2, final InterfaceC1436340nN7 interfaceC1436340nN7, final String panel, final String category, final boolean z, boolean z2, final boolean z3) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(category, "category");
        if (this.LJ.containsKey(panel) && !z2) {
            PanelInfoModel panelInfoModel = (PanelInfoModel) ((LinkedHashMap) this.LJ).get(panel);
            if (panelInfoModel != null) {
                if (interfaceC1436340nN7 != null) {
                    interfaceC1436340nN7.LIZIZ(panelInfoModel, EffectDataFetchCacheType.HitLiveCache);
                }
                if (LiveEffectSettings.LIVE_EFFECT_ENABLE_PERMEATE_STICKER_STRATEGY_UPGRADE.getValue().booleanValue()) {
                    List listEmptyList = (CopyOnWriteArrayList) ((LinkedHashMap) this.LJFF).get(panel);
                    if (listEmptyList == null) {
                        listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                    }
                    Iterator it = listEmptyList.iterator();
                    while (it.hasNext()) {
                        ((InterfaceC1427370n8e) it.next()).LIZ(panelInfoModel);
                    }
                    return;
                }
                return;
            }
            return;
        }
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        final ?? r10 = new IFetchPanelInfoListener() { // from class: X.0nMk
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchPanelInfoListener
            public final void onFail(ExceptionResult exceptionResult) {
                int errorCode;
                String msg;
                InterfaceC1436340nN7 interfaceC1436340nN72 = interfaceC1436340nN7;
                if (interfaceC1436340nN72 != null) {
                    interfaceC1436340nN72.LIZ();
                }
                String str = panel;
                if (exceptionResult != null) {
                    errorCode = exceptionResult.getErrorCode();
                    msg = exceptionResult.getMsg();
                } else {
                    errorCode = -1;
                    msg = null;
                }
                C1436050nMe.LJ(errorCode, str, msg);
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(PanelInfoModel panelInfoModel2) {
                EffectDataFetchCacheType effectDataFetchCacheType;
                PanelInfoModel panelInfoModel3 = panelInfoModel2;
                if (panelInfoModel3 != null && !panelInfoModel3.getCategoryList().isEmpty()) {
                    this.LJ.put(panel, panelInfoModel3);
                    InterfaceC1436340nN7 interfaceC1436340nN72 = interfaceC1436340nN7;
                    if (interfaceC1436340nN72 != null) {
                        if (atomicBoolean.get()) {
                            effectDataFetchCacheType = EffectDataFetchCacheType.HitEPCache;
                        } else {
                            effectDataFetchCacheType = EffectDataFetchCacheType.NoCache;
                        }
                        interfaceC1436340nN72.LIZIZ(panelInfoModel3, effectDataFetchCacheType);
                    }
                    if (LiveEffectSettings.LIVE_EFFECT_ENABLE_PERMEATE_STICKER_STRATEGY_UPGRADE.getValue().booleanValue()) {
                        List listEmptyList2 = (CopyOnWriteArrayList) ((LinkedHashMap) this.LJFF).get(panel);
                        if (listEmptyList2 == null) {
                            listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
                        }
                        Iterator it2 = listEmptyList2.iterator();
                        while (it2.hasNext()) {
                            ((InterfaceC1427370n8e) it2.next()).LIZ(panelInfoModel3);
                        }
                    }
                    C1436050nMe.LJFF(panel, panelInfoModel3.getCategoryList());
                    return;
                }
                InterfaceC1436340nN7 interfaceC1436340nN73 = interfaceC1436340nN7;
                if (interfaceC1436340nN73 != null) {
                    interfaceC1436340nN73.LIZ();
                }
                C1436050nMe.LJ(1000, panel, "fetchPanelInfo empty result");
            }
        };
        if (NetworkUtils.isNetworkAvailable(C1621630sBy.LJI())) {
            if (z2) {
                atomicBoolean.set(false);
                LJJII().fetchPanelInfo(panel, z, category, i, i2, r10);
                return;
            } else {
                LJJII().checkPanelIsUpdate(panel, new ICheckChannelListener() { // from class: X.0nMr
                    @Override // com.ss.android.ugc.effectmanager.effect.listener.ICheckChannelListener
                    public final void checkChannelFailed(ExceptionResult exceptionResult) {
                        atomicBoolean.set(false);
                        this.LJJII().fetchPanelInfo(panel, z, category, i, i2, r10);
                    }

                    @Override // com.ss.android.ugc.effectmanager.effect.listener.ICheckChannelListener
                    public final void checkChannelSuccess(boolean z4) {
                        if (!z4 && !z3) {
                            atomicBoolean.set(true);
                            this.LJJII().fetchPanelInfoFromCache(panel, z, category, i, i2, r10);
                            return;
                        }
                        atomicBoolean.set(false);
                        if (z3) {
                            this.LJJII().fetchPanelInfo(panel, z, category, i, i2, true, null, r10);
                        } else {
                            this.LJJII().fetchPanelInfo(panel, z, category, i, i2, r10);
                        }
                    }
                });
                return;
            }
        }
        atomicBoolean.set(true);
        LJJII().fetchPanelInfoFromCache(panel, z, category, i, i2, r10);
    }
}
