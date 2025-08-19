package com.bytedance.android.livesdk.dynamicstrategy.impl;

import X.C1594080rTX;
import X.C1594420rU5;
import X.C1619770s8y;
import X.C1619810s92;
import X.C1619940s9F;
import X.C1619960s9H;
import X.C1620000s9L;
import X.C1620020s9N;
import X.C1620030s9O;
import X.C2213501BdR;
import X.C515530K3o;
import X.C782780UgT;
import X.C929960aCN;
import X.C944720aaB;
import X.InterfaceC1619950s9G;
import X.InterfaceC1620450sA4;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.lifecycle.LiveData;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.BaseMonitor;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.android.live.strategy.api.IStrategyService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$LIVE_MODEL_RATE_ANCHOR;
import com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$LIVE_MODEL_RATE_AUDIENCE;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.dynamicstrategy.api.IDynamicStrategyContext;
import com.bytedance.android.livesdk.dynamicstrategy.api.IDynamicStrategyService;
import com.bytedance.android.livesdk.dynamicstrategy.api.entity.NFA;
import com.bytedance.android.livesdk.dynamicstrategy.api.utils.DynamicStrategyMonitor;
import com.bytedance.android.livesdk.dynamicstrategy.impl.express.exception.SimpleExpressException;
import com.bytedance.android.livesdk.dynamicstrategy.impl.live.factor.AIAutoReplyShowAction;
import com.bytedance.android.livesdk.dynamicstrategy.impl.live.factor.BatchMsgShowAction;
import com.bytedance.android.livesdk.dynamicstrategy.impl.live.factor.LiveDanmakuCountLevel;
import com.bytedance.android.livesdk.dynamicstrategy.impl.live.factor.LiveDanmakuHotRate;
import com.bytedance.android.livesdk.dynamicstrategy.impl.live.factor.LivePublicScreenHotState;
import com.bytedance.android.livesdk.dynamicstrategy.impl.live.factor.LivePublicScreenMessageFansRate;
import com.bytedance.android.livesdk.dynamicstrategy.impl.live.factor.LivePublicScreenMessageHotRate;
import com.bytedance.android.livesdk.dynamicstrategy.impl.live.factor.LivePublicScreenMessageLongRate;
import com.bytedance.android.livesdk.dynamicstrategy.impl.live.factor.LivePublicScreenMessageMeanLength;
import com.bytedance.android.livesdk.dynamicstrategy.impl.live.factor.LivePublicScreenWidthState;
import com.bytedance.android.livesdk.dynamicstrategy.impl.live.factor.LiveRoomAudienceNumber;
import com.bytedance.android.livesdk.dynamicstrategy.impl.live.factor.LiveRoomTypeFactor;
import com.bytedance.android.livesdk.dynamicstrategy.impl.live.factor.LiveUserAge;
import com.bytedance.android.livesdk.dynamicstrategy.impl.live.factor.LiveUserCommentAction;
import com.bytedance.android.livesdk.dynamicstrategy.impl.live.factor.LiveUserFollowState;
import com.bytedance.android.livesdk.dynamicstrategy.impl.live.factor.LiveUserGender;
import com.bytedance.android.livesdk.dynamicstrategy.impl.live.factor.LiveUserWatchMonth;
import com.bytedance.android.livesdk.dynamicstrategy.impl.source.DynamicStrategyFetcher;
import com.bytedance.android.livesdk.dynamicstrategy.impl.state.cloud.CloudFactorStore;
import com.bytedance.android.livesdk.room.api.IBackendHandler;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.ws.LiveWsConnectState;
import com.bytedance.android.livesdkapi.ws.LiveWsMessage;
import com.bytedance.android.livesdkapi.ws.host.LiveHostWsMessageBridge;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes27.dex */
public class DynamicStrategyService implements IDynamicStrategyService {
    public static final C1619940s9F Companion = new Object() { // from class: X.0s9F
    };
    public static boolean isFirstTimeCreateContext = true;

    @Override // com.bytedance.android.livesdk.dynamicstrategy.api.IDynamicStrategyService
    public Map<String, C1619810s92> getMockFeature() {
        return CloudFactorStore.LJ;
    }

    @Override // com.bytedance.android.livesdk.dynamicstrategy.api.IDynamicStrategyService
    public IBackendHandler getFeatureBackendHandler() {
        return new IBackendHandler() { // from class: X.0aCM
            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final String LIZIZ() {
                return "DynamicStrategyRoomFactorData";
            }

            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final /* synthetic */ boolean LIZJ() {
                return IBackendHandler.CC.$default$isList(this);
            }

            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final boolean LJFF() {
                return true;
            }

            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final String getPath() {
                return "backend_strategy_features_request";
            }

            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final /* synthetic */ boolean isPBWithoutBody() {
                return IBackendHandler.CC.$default$isPBWithoutBody(this);
            }

            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final /* synthetic */ boolean returnOriginalResponse() {
                return IBackendHandler.CC.$default$returnOriginalResponse(this);
            }

            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final Class<?> LIZLLL() {
                return C1619710s8s.class;
            }

            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final boolean enable() {
                Boolean value = C929960aCN.LIZ.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                return value.booleanValue();
            }

            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final JSONObject LIZ(Bundle bundle) throws JSONException {
                String anchorId;
                InterfaceC1591810rPs roomDataContext;
                InterfaceC1162204Zt<IRoom> room;
                IRoom value;
                JSONObject jSONObject = new JSONObject();
                BaseMonitor.LJIILLIIL(jSONObject, "open", true);
                IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
                if (iRoomContextService == null || (roomDataContext = iRoomContextService.getRoomDataContext(null, 0L)) == null || (room = roomDataContext.getRoom()) == null || (value = room.getValue()) == null || (anchorId = value.getAnchorId()) == null) {
                    anchorId = "";
                }
                BaseMonitor.LJIILJJIL(jSONObject, "anchor_id", anchorId);
                return jSONObject;
            }
        };
    }

    public DynamicStrategyService() {
        ServiceManager.registerService(IDynamicStrategyService.class, this);
    }

    @Override // com.bytedance.android.livesdk.dynamicstrategy.api.IDynamicStrategyService
    public void init() {
        new Runnable() { // from class: X.0s9A
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1619350s8I config = C1619280s8B.LIZ.getValue();
                Intrinsics.checkNotNull(config);
                Intrinsics.checkNotNullParameter(config, "config");
                C1620030s9O.LJI("DynamicStrategy_switch_info", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("enable", Boolean.valueOf(config.LIZIZ())), TuplesKt.to("ast_scene", config.LIZ())));
                if (!config.LIZIZ()) {
                    return;
                }
                LiveHostWsMessageBridge.LIZ().registerDynamicStrategyListener(new C1DG2() { // from class: X.0s9C
                    @Override // X.C1DG2
                    public void onReceiveConnectEvent(LiveWsConnectState liveWsConnectState, JSONObject jSONObject) {
                    }

                    @Override // X.C1DG2
                    public final void LIZ(LiveWsMessage liveWsMessage) {
                        C1620030s9O.LJI("DynamicStrategy_message", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("status", "frontier_message")));
                        DynamicStrategyFetcher.INSTANCE.updateStrategyWhenMessageNotify(null);
                    }
                });
                RunnableC1619880s99 runnableC1619880s99 = RunnableC1619880s99.a;
                Long value = new SettingKey<Long>() { // from class: X.04Tj
                }.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                long jLongValue = value.longValue();
                if (jLongValue > 0) {
                    MainThreadPostUtils.LIZJ(runnableC1619880s99, jLongValue);
                } else {
                    runnableC1619880s99.run();
                }
            }
        }.run();
    }

    @Override // com.bytedance.android.livesdk.dynamicstrategy.api.IDynamicStrategyService
    public IDynamicStrategyContext getGlobalStrategyContext() {
        C1594420rU5 c1594420rU5 = new AbsDynamicStrategyContext() { // from class: X.0rU5
            {
                IDynamicStrategyContext.Scope scope = IDynamicStrategyContext.Scope.GLOBAL;
            }

            @Override // com.bytedance.android.livesdk.dynamicstrategy.impl.AbsDynamicStrategyContext
            public final List<AbstractC1620380s9x<? extends Object>> al1() {
                return C1439860nSn.LIZ();
            }

            @Override // com.bytedance.android.livesdk.dynamicstrategy.impl.AbsDynamicStrategyContext
            public final InterfaceC1620630sAM bl1(String strategyName) {
                Intrinsics.checkNotNullParameter(strategyName, "strategyName");
                return C1619340s8H.LIZ(null, strategyName);
            }
        };
        synchronized (c1594420rU5) {
            if (!c1594420rU5.f) {
                c1594420rU5.onInit();
                c1594420rU5.f = true;
            }
        }
        return c1594420rU5;
    }

    @Override // com.bytedance.android.livesdk.dynamicstrategy.api.IDynamicStrategyService
    public void mockFeature(C1619810s92 feature) {
        Intrinsics.checkNotNullParameter(feature, "feature");
        String str = feature.LIZ;
        if (str != null) {
            CloudFactorStore.LJ.put(str, feature);
        }
    }

    @Override // com.bytedance.android.livesdk.dynamicstrategy.api.IDynamicStrategyService
    public InterfaceC1620450sA4 parseStrategy(String strategy) {
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        return C1620020s9N.LIZLLL(strategy);
    }

    @Override // com.bytedance.android.livesdk.dynamicstrategy.api.IDynamicStrategyService
    public InterfaceC1620450sA4 parseStrategyRule(C1619770s8y strategyRule) {
        Intrinsics.checkNotNullParameter(strategyRule, "strategyRule");
        return C1620020s9N.LIZJ(strategyRule);
    }

    @Override // com.bytedance.android.livesdk.dynamicstrategy.api.IDynamicStrategyService
    public void updateDynamicStrategyInfo(boolean z) {
        DynamicStrategyFetcher.INSTANCE.updateStrategyWhenUserChanged(null, z);
        if (C929960aCN.LIZ.getValue().booleanValue()) {
            CloudFactorStore.LIZLLL();
        }
    }

    @Override // com.bytedance.android.livesdk.dynamicstrategy.api.IDynamicStrategyService
    public C1619770s8y getDynamicStrategyRule(String strategyName) {
        Object next;
        Intrinsics.checkNotNullParameter(strategyName, "strategyName");
        Iterator it = C782780UgT.LIZ().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (TextUtils.equals(((C1619770s8y) next).LIZIZ, strategyName)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        return (C1619770s8y) next;
    }

    @Override // com.bytedance.android.livesdk.dynamicstrategy.api.IDynamicStrategyService
    public C1620000s9L parseScene(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Map<String, C1620000s9L> map = C1619960s9H.LIZ;
        C1620000s9L c1620000s9LLIZ = (C1620000s9L) ((LinkedHashMap) C1619960s9H.LIZ).get(scene);
        if (c1620000s9LLIZ == null) {
            Iterator it = ((ArrayList) C1619960s9H.LIZIZ).iterator();
            while (it.hasNext()) {
                c1620000s9LLIZ = ((InterfaceC1619950s9G) it.next()).LIZ();
                if (c1620000s9LLIZ != null) {
                    C1619960s9H.LIZ.put(scene, c1620000s9LLIZ);
                }
            }
            return null;
        }
        return c1620000s9LLIZ;
    }

    @Override // com.bytedance.android.livesdk.dynamicstrategy.api.IDynamicStrategyService
    public IDynamicStrategyContext createLiveRoomStrategyContext(final DataCenter dataCenter) throws JSONException {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        long jCurrentTimeMillis = System.currentTimeMillis();
        AbsDynamicStrategyContext absDynamicStrategyContext = new AbsDynamicStrategyContext(dataCenter) { // from class: X.0rU4
            public final DataCenter h;

            @Override // com.bytedance.android.livesdk.dynamicstrategy.impl.AbsDynamicStrategyContext
            public final List<AbstractC1620380s9x<? extends Object>> al1() {
                NFA nfa;
                AbstractC1439930nSu abstractC1439930nSuLIZ;
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(C1439860nSn.LIZ());
                final DataCenter dataCenter2 = this.h;
                Intrinsics.checkNotNullParameter(dataCenter2, "dataCenter");
                ArrayList arrayList2 = new ArrayList();
                List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC1620380s9x[]{new AbstractC1620380s9x<Long>(dataCenter2) { // from class: X.0r3m
                    public final DataCenter b;

                    @Override // X.AbstractC1620380s9x
                    public final String LIZIZ() {
                        return "room_id";
                    }

                    @Override // X.AbstractC1620380s9x
                    public final void LIZLLL() {
                    }

                    @Override // X.AbstractC1620380s9x
                    public final void LJ() {
                    }

                    @Override // X.AbstractC1620380s9x
                    public final Long LIZ() {
                        long roomId;
                        IRoom iRoomSafeRoom = DataCenterMiddlewareExKt.safeRoom(this.b);
                        if (iRoomSafeRoom != null) {
                            roomId = iRoomSafeRoom.getRoomId();
                        } else {
                            roomId = 0;
                        }
                        return Long.valueOf(roomId);
                    }

                    {
                        Intrinsics.checkNotNullParameter(dataCenter2, "dataCenter");
                        this.b = dataCenter2;
                    }
                }, new AbstractC1620380s9x<Boolean>(dataCenter2) { // from class: X.0rU7
                    public final DataCenter b;

                    @Override // X.AbstractC1620380s9x
                    public final String LIZIZ() {
                        return "is_anchor";
                    }

                    @Override // X.AbstractC1620380s9x
                    public final void LIZLLL() {
                    }

                    @Override // X.AbstractC1620380s9x
                    public final void LJ() {
                    }

                    @Override // X.AbstractC1620380s9x
                    public final Boolean LIZ() {
                        return Boolean.valueOf(DataCenterMiddlewareExKt.isMiddlewareAnchor(this.b, false));
                    }

                    {
                        Intrinsics.checkNotNullParameter(dataCenter2, "dataCenter");
                        this.b = dataCenter2;
                    }
                }, new AbstractC1620380s9x<Integer>(DataCenterMiddlewareExKt.isMiddlewareAnchor(dataCenter2, false)) { // from class: X.0oai
                    public final boolean b;

                    @Override // X.AbstractC1620380s9x
                    public final String LIZIZ() {
                        return "live_device_performance";
                    }

                    @Override // X.AbstractC1620380s9x
                    public final void LIZLLL() {
                    }

                    @Override // X.AbstractC1620380s9x
                    public final void LJ() {
                    }

                    @Override // X.AbstractC1620380s9x
                    public final Integer LIZ() {
                        int iIntValue;
                        if (!this.b) {
                            Integer value = LiveConfigSettingKeysCollection$LIVE_MODEL_RATE_AUDIENCE.INSTANCE.getValue();
                            Intrinsics.checkNotNull(value);
                            iIntValue = value.intValue();
                        } else {
                            Integer value2 = LiveConfigSettingKeysCollection$LIVE_MODEL_RATE_ANCHOR.INSTANCE.getValue();
                            Intrinsics.checkNotNull(value2);
                            iIntValue = value2.intValue();
                        }
                        return Integer.valueOf(iIntValue);
                    }

                    {
                        this.b = z;
                    }
                }, new LiveUserAge(), new LiveUserGender(), new LiveUserWatchMonth(), new LiveUserFollowState(dataCenter2), new LiveUserCommentAction(), new C293380BVd(dataCenter2), new AIAutoReplyShowAction(), new BatchMsgShowAction(), new C0BT8(dataCenter2), new LivePublicScreenWidthState(), new LivePublicScreenHotState(dataCenter2), new LiveDanmakuCountLevel(dataCenter2), new LivePublicScreenMessageLongRate(dataCenter2), new LivePublicScreenMessageHotRate(dataCenter2), new LiveDanmakuHotRate(dataCenter2), new LivePublicScreenMessageFansRate(dataCenter2), new LiveRoomTypeFactor(dataCenter2), new LivePublicScreenMessageMeanLength(dataCenter2), new LiveRoomAudienceNumber(dataCenter2), new AbstractC1620380s9x<Integer>(dataCenter2) { // from class: X.0B0I
                    public final DataCenter b;

                    @Override // X.AbstractC1620380s9x
                    public final String LIZIZ() {
                        return "live_enter_type";
                    }

                    @Override // X.AbstractC1620380s9x
                    public final void LIZLLL() {
                    }

                    @Override // X.AbstractC1620380s9x
                    public final void LJ() {
                    }

                    @Override // X.AbstractC1620380s9x
                    public final Integer LIZ() {
                        int i;
                        Object obj = this.b.get("data_live_enter_type_correct", "");
                        if (Intrinsics.areEqual(obj, "click")) {
                            i = 1;
                        } else if (Intrinsics.areEqual(obj, "draw")) {
                            i = 2;
                        } else {
                            i = 0;
                        }
                        return Integer.valueOf(i);
                    }

                    {
                        Intrinsics.checkNotNullParameter(dataCenter2, "dataCenter");
                        this.b = dataCenter2;
                    }
                }, new C0BUI(dataCenter2), new C0BTA(dataCenter2), new C1610440rtv(dataCenter2), new C0BUL(dataCenter2), new AbstractC1620380s9x<Integer>(dataCenter2) { // from class: X.0rN6
                    public final DataCenter b;

                    @Override // X.AbstractC1620380s9x
                    public final String LIZIZ() {
                        return "live_enter_room_scene";
                    }

                    @Override // X.AbstractC1620380s9x
                    public final void LIZLLL() {
                    }

                    @Override // X.AbstractC1620380s9x
                    public final void LJ() {
                    }

                    @Override // X.AbstractC1620380s9x
                    public final Integer LIZ() {
                        if (((Boolean) this.b.get("data_longer_video_within_live_type", (String) Boolean.FALSE)).booleanValue() && C06DG.LIZ.LIZJ()) {
                            return 1;
                        }
                        return 0;
                    }

                    {
                        Intrinsics.checkNotNullParameter(dataCenter2, "dataCenter");
                        this.b = dataCenter2;
                    }
                }, new AbstractC1620380s9x<Integer>() { // from class: X.0Unx
                    public final Integer b = new SettingKey<Integer>() { // from class: X.0Unw
                    }.getValue();

                    @Override // X.AbstractC1620380s9x
                    public final String LIZIZ() {
                        return "live_component_strategy_experiment";
                    }

                    @Override // X.AbstractC1620380s9x
                    public final void LIZLLL() {
                    }

                    @Override // X.AbstractC1620380s9x
                    public final void LJ() {
                    }

                    @Override // X.AbstractC1620380s9x
                    public final Integer LIZ() {
                        Integer experimentValue = this.b;
                        Intrinsics.checkNotNullExpressionValue(experimentValue, "experimentValue");
                        return experimentValue;
                    }
                }, new AbstractC1620380s9x<Integer>() { // from class: X.0ApC
                    @Override // X.AbstractC1620380s9x
                    public final String LIZIZ() {
                        return "live_factor_activeness";
                    }

                    @Override // X.AbstractC1620380s9x
                    public final void LIZLLL() {
                    }

                    @Override // X.AbstractC1620380s9x
                    public final void LJ() {
                    }

                    @Override // X.AbstractC1620380s9x
                    public final Integer LIZ() {
                        LiveData factor;
                        Integer num;
                        IStrategyService iStrategyService = (IStrategyService) ServiceManager.getService(IStrategyService.class);
                        int iIntValue = -1;
                        if (iStrategyService != null && (factor = iStrategyService.getFactor("factor_activeness", (String) (-1), false, true)) != null && (num = (Integer) factor.getValue()) != null) {
                            iIntValue = num.intValue();
                        }
                        return Integer.valueOf(iIntValue);
                    }
                }, new AbstractC1620380s9x<Integer>() { // from class: X.0ApE
                    @Override // X.AbstractC1620380s9x
                    public final String LIZIZ() {
                        return "live_factor_consume";
                    }

                    @Override // X.AbstractC1620380s9x
                    public final void LIZLLL() {
                    }

                    @Override // X.AbstractC1620380s9x
                    public final void LJ() {
                    }

                    @Override // X.AbstractC1620380s9x
                    public final Integer LIZ() {
                        LiveData factor;
                        Integer num;
                        IStrategyService iStrategyService = (IStrategyService) ServiceManager.getService(IStrategyService.class);
                        int iIntValue = -1;
                        if (iStrategyService != null && (factor = iStrategyService.getFactor("factor_consume", (String) (-1), false, true)) != null && (num = (Integer) factor.getValue()) != null) {
                            iIntValue = num.intValue();
                        }
                        return Integer.valueOf(iIntValue);
                    }
                }, new AbstractC1620380s9x<Integer>() { // from class: X.0ApA
                    @Override // X.AbstractC1620380s9x
                    public final String LIZIZ() {
                        return "lucky_bag_strategy_user";
                    }

                    @Override // X.AbstractC1620380s9x
                    public final void LIZLLL() {
                    }

                    @Override // X.AbstractC1620380s9x
                    public final void LJ() {
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // X.AbstractC1620380s9x
                    public final Integer LIZ() {
                        int iBooleanValue;
                        LiveData factor$default;
                        Boolean bool;
                        IStrategyService iStrategyService = (IStrategyService) ServiceManager.getService(IStrategyService.class);
                        if (iStrategyService != null && (factor$default = IStrategyService.DefaultImpls.getFactor$default(iStrategyService, "lucky_bag_strategy_user", Boolean.FALSE, false, false, 12, null)) != null && (bool = (Boolean) factor$default.getValue()) != null) {
                            iBooleanValue = bool.booleanValue();
                        } else {
                            iBooleanValue = 0;
                        }
                        return Integer.valueOf(iBooleanValue);
                    }
                }, new C1578140r3p(dataCenter2) { // from class: X.0r3r
                    public final DataCenter c;

                    @Override // X.C1578140r3p, X.AbstractC1620380s9x
                    public final String LIZIZ() {
                        return "feat_coin_lottery_amount";
                    }

                    @Override // X.C1578140r3p, X.AbstractC1620380s9x
                    public final Integer LIZ() {
                        return 0;
                    }

                    @Override // X.C1578140r3p, X.AbstractC1620380s9x
                    public final void LIZLLL() {
                        this.c.observe("data_lottery_interest_count", this);
                    }

                    @Override // X.C1578140r3p, X.AbstractC1620380s9x
                    public final void LJ() {
                        this.c.removeObserver("data_lottery_interest_count", this);
                    }

                    @Override // X.C1578140r3p
                    public final Integer LJI() {
                        return 0;
                    }

                    @Override // X.C1578140r3p, androidx.lifecycle.Observer
                    public final /* bridge */ /* synthetic */ void onChanged(Object obj) {
                        LJII((KVData) obj);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(dataCenter2);
                        Intrinsics.checkNotNullParameter(dataCenter2, "dataCenter");
                        this.c = dataCenter2;
                    }

                    @Override // X.C1578140r3p
                    public final void LJII(KVData kVData) {
                        if (kVData != null && !TextUtils.isEmpty(kVData.getKey()) && TextUtils.equals(kVData.getKey(), "data_lottery_interest_count")) {
                            long jLongValue = 0;
                            Long l = (Long) kVData.getData(0L);
                            if (l != null) {
                                jLongValue = l.longValue();
                            }
                            int i = (int) jLongValue;
                            if (C1414600mo3.LIZ.getValue().booleanValue()) {
                                LJIIIIZZ(i, "feat_coin_lottery_amount");
                            } else {
                                LJFF(Integer.valueOf(i));
                            }
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("count = ");
                            sb.append(i);
                            ALogger.i("LiveLotteryTermInterestFactor", StringBuilderCache.release(sb));
                        }
                    }
                }, new C1578140r3p(dataCenter2) { // from class: X.0r3s
                    public final DataCenter c;

                    @Override // X.C1578140r3p, X.AbstractC1620380s9x
                    public final String LIZIZ() {
                        return "feat_redpack_amount";
                    }

                    @Override // X.C1578140r3p, X.AbstractC1620380s9x
                    public final Integer LIZ() {
                        return 0;
                    }

                    @Override // X.C1578140r3p, X.AbstractC1620380s9x
                    public final void LIZLLL() {
                        this.c.observe("data_redpack_interest_count", this);
                    }

                    @Override // X.C1578140r3p, X.AbstractC1620380s9x
                    public final void LJ() {
                        this.c.removeObserver("data_redpack_interest_count", this);
                    }

                    @Override // X.C1578140r3p
                    public final Integer LJI() {
                        return 0;
                    }

                    @Override // X.C1578140r3p, androidx.lifecycle.Observer
                    public final /* bridge */ /* synthetic */ void onChanged(Object obj) {
                        LJII((KVData) obj);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(dataCenter2);
                        Intrinsics.checkNotNullParameter(dataCenter2, "dataCenter");
                        this.c = dataCenter2;
                    }

                    @Override // X.C1578140r3p
                    public final void LJII(KVData kVData) {
                        if (kVData != null && !TextUtils.isEmpty(kVData.getKey()) && TextUtils.equals(kVData.getKey(), "data_redpack_interest_count")) {
                            long jLongValue = 0;
                            Long l = (Long) kVData.getData(0L);
                            if (l != null) {
                                jLongValue = l.longValue();
                            }
                            int i = (int) jLongValue;
                            if (C1414600mo3.LIZ.getValue().booleanValue()) {
                                LJIIIIZZ(i, "feat_redpack_amount");
                            } else {
                                LJFF(Integer.valueOf(i));
                            }
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("count = ");
                            sb.append(i);
                            ALogger.i("LiveRedpackTermInterestFactor", StringBuilderCache.release(sb));
                        }
                    }
                }, new AbstractC1620380s9x<Integer>() { // from class: X.0Ap8
                    public final Double b = new SettingKey<Double>() { // from class: X.05zP
                        {
                            Double.valueOf(0.25d);
                        }
                    }.getValue();
                    public final Double c = new SettingKey<Double>() { // from class: X.05zO
                        {
                            Double.valueOf(0.55d);
                        }
                    }.getValue();

                    @Override // X.AbstractC1620380s9x
                    public final String LIZIZ() {
                        return "live_realtime_performance";
                    }

                    @Override // X.AbstractC1620380s9x
                    public final void LIZLLL() {
                    }

                    @Override // X.AbstractC1620380s9x
                    public final void LJ() {
                    }

                    @Override // X.AbstractC1620380s9x
                    public final Integer LIZ() {
                        float fFloatValue;
                        InterfaceC912590ZkM featureManager;
                        InterfaceC912590ZkM featureManager2;
                        try {
                            IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
                            float fFloatValue2 = -1.0f;
                            if (iFeatureService != null && (featureManager2 = iFeatureService.getFeatureManager()) != null) {
                                fFloatValue = ((Number) featureManager2.getFeature("cpu_rate", Float.valueOf(-1.0f))).floatValue();
                            } else {
                                fFloatValue = -1.0f;
                            }
                            IFeatureService iFeatureService2 = (IFeatureService) ServiceManager.getService(IFeatureService.class);
                            if (iFeatureService2 != null && (featureManager = iFeatureService2.getFeatureManager()) != null) {
                                fFloatValue2 = ((Number) featureManager.getFeature("memory_available_rate", Float.valueOf(-1.0f))).floatValue();
                            }
                            if (fFloatValue >= 0.0f && fFloatValue2 >= 0.0f) {
                                double d = ((1 - fFloatValue2) * 0.1d) + (fFloatValue * 0.9d);
                                if (d <= this.b.doubleValue()) {
                                    return 3;
                                }
                                if (d <= this.c.doubleValue()) {
                                    return 2;
                                }
                                return 1;
                            }
                            return -1;
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.a.li.dyn1.im.l.fac8.liv491", "gfac1inva", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                            return -1;
                        }
                    }
                }, new AbstractC1620380s9x<Integer>(dataCenter2) { // from class: X.0rU6
                    public final DataCenter b;

                    @Override // X.AbstractC1620380s9x
                    public final String LIZIZ() {
                        return "live_user_type";
                    }

                    @Override // X.AbstractC1620380s9x
                    public final void LIZLLL() {
                    }

                    @Override // X.AbstractC1620380s9x
                    public final void LJ() {
                    }

                    @Override // X.AbstractC1620380s9x
                    public final Integer LIZ() {
                        return Integer.valueOf(DataCenterMiddlewareExKt.isMiddlewareAnchor(this.b, false) ? 1 : 0);
                    }

                    {
                        Intrinsics.checkNotNullParameter(dataCenter2, "dataCenter");
                        this.b = dataCenter2;
                    }
                }});
                if (listListOf != null) {
                    arrayList2.addAll(listListOf);
                }
                if (C1439860nSn.LIZ.booleanValue()) {
                    List<C1619810s92> listLIZ = CloudFactorStore.LIZ();
                    ArrayList arrayList3 = new ArrayList();
                    for (C1619810s92 c1619810s92 : listLIZ) {
                        Intrinsics.checkNotNullParameter(c1619810s92, "<this>");
                        if (c1619810s92.LJFF == 6 && (nfa = c1619810s92.LJI) != null && nfa.d == 3 && (abstractC1439930nSuLIZ = C1620500sA9.LIZ(c1619810s92)) != null) {
                            arrayList3.add(abstractC1439930nSuLIZ);
                        }
                    }
                    List list = CollectionsKt___CollectionsKt.toList(arrayList3);
                    if (list != null) {
                        arrayList2.addAll(list);
                    }
                }
                List<C1439790nSg<?, ?>> list2 = C1439860nSn.LIZJ;
                ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                Iterator<T> it = list2.iterator();
                while (it.hasNext()) {
                    C1439790nSg c1439790nSg = (C1439790nSg) it.next();
                    Intrinsics.checkNotNull(c1439790nSg, "null cannot be cast to non-null type com.bytedance.android.livesdk.dynamicstrategy.impl.DynamicFeatureFactory.MixFeature<kotlin.Any, kotlin.Any>");
                    arrayList4.add(new C1439780nSf(c1439790nSg));
                }
                List list3 = CollectionsKt___CollectionsKt.toList(arrayList4);
                if (list3 != null) {
                    arrayList2.addAll(list3);
                }
                if (C1439860nSn.LIZIZ.booleanValue()) {
                    List<C1439760nSd<?>> list4 = C1439860nSn.LIZLLL;
                    ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list4, 10));
                    Iterator<T> it2 = list4.iterator();
                    while (it2.hasNext()) {
                        C1439760nSd c1439760nSd = (C1439760nSd) it2.next();
                        Intrinsics.checkNotNull(c1439760nSd, "null cannot be cast to non-null type com.bytedance.android.livesdk.dynamicstrategy.impl.DynamicFeatureFactory.MixJSBFeature<kotlin.Any>");
                        arrayList5.add(new C1439750nSc(c1439760nSd, dataCenter2, c1439760nSd.LIZ));
                    }
                    List list5 = CollectionsKt___CollectionsKt.toList(arrayList5);
                    if (list5 != null) {
                        arrayList2.addAll(list5);
                    }
                }
                arrayList.addAll(arrayList2);
                return arrayList;
            }

            @Override // com.bytedance.android.livesdk.dynamicstrategy.impl.AbsDynamicStrategyContext
            public final InterfaceC1620630sAM bl1(String strategyName) {
                Intrinsics.checkNotNullParameter(strategyName, "strategyName");
                List<String> list = C1619340s8H.LIZ;
                return C1619340s8H.LIZ(this.h, strategyName);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(String.valueOf(DataCenterMiddlewareExKt.middlewareRoom(dataCenter).getRoomId()), IDynamicStrategyContext.Scope.LIVE_ROOM);
                Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                this.h = dataCenter;
            }
        };
        synchronized (absDynamicStrategyContext) {
            if (!absDynamicStrategyContext.f) {
                absDynamicStrategyContext.onInit();
                absDynamicStrategyContext.f = true;
            }
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        String roomId = String.valueOf(DataCenterMiddlewareExKt.middlewareRoom(dataCenter).getRoomId());
        String contextTag = String.valueOf(hashCode());
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(contextTag, "contextTag");
        C1620030s9O.LJI("DynamicStrategy_cost", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("type", "context init"), TuplesKt.to("room_id", roomId), TuplesKt.to("context_tag", contextTag), TuplesKt.to("cost", String.valueOf(jCurrentTimeMillis2))));
        boolean z = isFirstTimeCreateContext;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("isFirst", z);
        C944720aaB c944720aaBLIZ = DynamicStrategyMonitor.LIZ(DynamicStrategyMonitor.Event.StrategyContextInitContext);
        c944720aaBLIZ.LIZIZ(jSONObject);
        c944720aaBLIZ.LJII(jCurrentTimeMillis2);
        c944720aaBLIZ.LIZ().LIZ();
        isFirstTimeCreateContext = false;
        return absDynamicStrategyContext;
    }

    @Override // com.bytedance.android.livesdk.dynamicstrategy.api.IDynamicStrategyService
    public boolean executeScene(C1620000s9L scene, Map<String, ? extends Object> context) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(context, "context");
        return C1619960s9H.LIZ(scene, context);
    }

    @Override // com.bytedance.android.livesdk.dynamicstrategy.api.IDynamicStrategyService
    public C1594080rTX executeStrategy(InterfaceC1620450sA4 strategy, Map<String, ? extends Object> context) {
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        Intrinsics.checkNotNullParameter(context, "context");
        return C1620020s9N.LIZIZ(strategy, context);
    }

    @Override // com.bytedance.android.livesdk.dynamicstrategy.api.IDynamicStrategyService
    public void sendNfaEvent(String eventKey, Map<String, String> eventParams) {
        Intrinsics.checkNotNullParameter(eventKey, "eventKey");
        Intrinsics.checkNotNullParameter(eventParams, "eventParams");
        C515530K3o.a.onNewEvent(eventKey, eventParams);
    }

    @Override // com.bytedance.android.livesdk.dynamicstrategy.api.IDynamicStrategyService
    public Object executeExpress(String express, Map<String, ? extends Object> context) throws JSONException {
        Intrinsics.checkNotNullParameter(express, "express");
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            return C2213501BdR.LIZ(express, context);
        } catch (SimpleExpressException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.dyn1.im.dyn45", "exeexp25", "com/bytedance/android/livesdk/dynamicstrategy/impl/express/exception/SimpleExpressException", ProfileManager.VERSION);
            C1620030s9O.LJFF("external_call ", express, e);
            String message = e.getMessage();
            if (message == null) {
                message = "express error";
            }
            DynamicStrategyMonitor.LIZLLL("external_call", "unknown", express, message);
            return null;
        }
    }
}
