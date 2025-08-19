package com.bytedance.android.live.messagewindow.framework.context;

import X.AbstractC1625090sHY;
import X.AbstractC1625410sI4;
import X.C0AE7;
import X.C0AE9;
import X.C0ZPJ;
import X.C1471820oIL;
import X.C1471830oIM;
import X.C1623960sFj;
import X.C1626040sJ5;
import X.C1626160sJH;
import X.C1627510sLS;
import X.C263000ACh;
import X.C263020ACj;
import X.C274780Aj3;
import X.C784510UjG;
import X.InterfaceC1623900sFd;
import X.InterfaceC1626060sJ7;
import X.InterfaceC1626180sJJ;
import X.InterfaceC1626260sJR;
import Y.AConsumerS119S0100000_32;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.core.monitor.SafetyGuard;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.openplatform.api.IMiddlewareOpenPlatformAnchorService;
import com.bytedance.android.live.openplatform.api.IMiddlewareOpenPlatformAudienceService;
import com.bytedance.android.live.room.api.messagewindow.container.MsgWindowPosition;
import com.bytedance.android.live.room.api.messagewindow.model.CommonCardInitScene;
import com.bytedance.android.live.room.api.messagewindow.monitor.CardAlogParamsBuilder;
import com.bytedance.android.live.room.api.messagewindow.service.dependenceproxy.IMsgWindowProxyService;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.log.model.LiveAdLog;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.LiveDSLModel;
import com.bytedance.android.livesdkapi.service.ILiveUxTracer;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes27.dex */
public final class CommonCardContext extends C1627510sLS implements InterfaceC1626060sJ7 {
    public static final /* synthetic */ int l = 0;
    public final DataCenter b;
    public final CompositeDisposable c;
    public Map<Integer, C0AE9> d;
    public Map<Integer, C0AE7> e;
    public Map<Integer, Pair<AbstractC1625090sHY, InterfaceC1626180sJJ>> f;
    public final Map<MsgWindowPosition, Map<Integer, Pair<AbstractC1625090sHY, InterfaceC1626180sJJ>>> g;
    public final Map<C784510UjG, Map<Integer, Pair<AbstractC1625090sHY, InterfaceC1626180sJJ>>> h;
    public Map<AbstractC1625090sHY, C1626160sJH> i;
    public final Map<Integer, C1471820oIL> j;
    public boolean k;

    @Override // X.InterfaceC1626060sJ7
    public final Map<MsgWindowPosition, Map<Integer, Pair<AbstractC1625090sHY, InterfaceC1626180sJJ>>> AW() {
        return this.g;
    }

    @Override // X.InterfaceC1626060sJ7
    public final Map<Integer, C0AE7> Jq0() {
        return this.e;
    }

    @Override // X.InterfaceC1626060sJ7
    public final Map<Integer, C1471820oIL> Kb0() {
        return this.j;
    }

    @Override // X.InterfaceC1626060sJ7
    public final Map<AbstractC1625090sHY, C1626160sJH> NO() {
        return this.i;
    }

    @Override // X.InterfaceC1626060sJ7
    public final Map<Integer, C0AE9> getBottomRightCardData() {
        return this.d;
    }

    @Override // X.InterfaceC1626060sJ7
    public final boolean getHasInitialized() {
        return this.k;
    }

    @Override // X.InterfaceC1626060sJ7
    public final Map<Integer, Pair<AbstractC1625090sHY, InterfaceC1626180sJJ>> kh1() {
        return this.f;
    }

    @Override // X.InterfaceC1626060sJ7
    public final Map<C784510UjG, Map<Integer, Pair<AbstractC1625090sHY, InterfaceC1626180sJJ>>> mW() {
        return this.h;
    }

    @Override // X.InterfaceC1626060sJ7
    public final Pair<String, BaseStatefulMethod.Provider> Hs0() {
        return TuplesKt.to("registerWrds", new BaseStatefulMethod.Provider() { // from class: X.0sFn
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return ((IBaseBrowserService) ServiceManager.LJIIJ(IBaseBrowserService.class)).provideRegisterWRDSMethod(this.a.b);
            }
        });
    }

    @Override // X.InterfaceC1626060sJ7
    public final void Wc0(Map<Integer, C0AE7> map) {
        this.e = map;
    }

    @Override // X.InterfaceC1626060sJ7
    public final void setHasInitialized(boolean z) {
        this.k = true;
    }

    @Override // X.InterfaceC1626060sJ7
    public final void xx0(Map<Integer, C0AE9> map) {
        this.d = map;
    }

    @Override // X.InterfaceC1626060sJ7
    public final void NO0(Map<AbstractC1625090sHY, C1626160sJH> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.i = map;
    }

    @Override // X.InterfaceC1626060sJ7
    public final void mR(Map<Integer, Pair<AbstractC1625090sHY, InterfaceC1626180sJJ>> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.f = map;
    }

    @Override // X.InterfaceC1626060sJ7
    public final Pair<String, BaseStatelessMethod<JSONObject, JSONObject>> I41(final Function1<? super Boolean, Unit> execute) {
        Intrinsics.checkNotNullParameter(execute, "execute");
        return TuplesKt.to("commonCardHide", new BaseStatelessMethod<JSONObject, JSONObject>() { // from class: X.06oa
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
            public final JSONObject invoke(JSONObject jSONObject, CallContext context) throws JSONException {
                JSONObject params = jSONObject;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(context, "context");
                execute.invoke(Boolean.valueOf(params.optBoolean("activeClose")));
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
    }

    @Override // X.InterfaceC1626060sJ7
    public final Pair<String, BaseStatelessMethod<JSONObject, JSONObject>> UI(final Function1<? super Boolean, Unit> execute) {
        Intrinsics.checkNotNullParameter(execute, "execute");
        return TuplesKt.to("preLoadingResult", new BaseStatelessMethod<JSONObject, JSONObject>() { // from class: X.06gY
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
            public final JSONObject invoke(JSONObject jSONObject, CallContext context) throws JSONException {
                JSONObject params = jSONObject;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(context, "context");
                execute.invoke(Boolean.valueOf(params.optBoolean("result")));
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
    }

    @Override // X.InterfaceC1626060sJ7
    public final Pair<String, BaseStatelessMethod<JSONObject, JSONObject>> o70(final Function1<? super Boolean, Unit> execute) {
        Intrinsics.checkNotNullParameter(execute, "execute");
        return TuplesKt.to("commonCardClose", new BaseStatelessMethod<JSONObject, JSONObject>() { // from class: X.06oZ
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
            public final JSONObject invoke(JSONObject jSONObject, CallContext context) throws JSONException {
                JSONObject params = jSONObject;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(context, "context");
                execute.invoke(Boolean.valueOf(params.optBoolean("activeClose")));
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
    }

    @Override // X.InterfaceC1626060sJ7
    public final Pair<String, BaseStatelessMethod<JSONObject, JSONObject>> ow0(final Function0<Unit> execute) {
        Intrinsics.checkNotNullParameter(execute, "execute");
        return TuplesKt.to("commonCardShow", new BaseStatelessMethod<JSONObject, JSONObject>() { // from class: X.06gx
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
            public final JSONObject invoke(JSONObject params, CallContext context) throws JSONException {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(context, "context");
                execute.invoke();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("code", 1);
                return jSONObject;
            }
        });
    }

    @Override // X.InterfaceC1626060sJ7
    public final Map<String, Object> c60(C0AE7 c0ae7) throws JSONException {
        String dslData;
        IRoom iRoom;
        InterfaceC1626260sJR liveRoomEventParamUtils;
        String strLIZ;
        String strLIZLLL;
        String strLIZIZ;
        String requestId;
        String string;
        String idString;
        String currentUserIdStr;
        Integer num;
        String adId;
        String strOptString;
        IMsgWindowProxyService iMsgWindowProxyService;
        C0ZPJ vSRoomLog;
        Map<String, String> mapLIZ;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        IRoom iRoomMiddlewareRoom;
        IBaseUser owner;
        IRoom iRoomMiddlewareRoom2;
        IRoom iRoomMiddlewareRoom3;
        C263000ACh c263000ACh;
        LiveDSLModel liveDSLModel;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (c0ae7 != null && (c263000ACh = c0ae7.e) != null && (liveDSLModel = c263000ACh.b) != null) {
            dslData = liveDSLModel.getDslData();
        } else {
            dslData = null;
        }
        linkedHashMap.put("container_payload", dslData);
        DataCenter dataCenter = this.b;
        String str = "";
        if (dataCenter == null) {
            iRoom = null;
        } else {
            try {
                iRoom = (IRoom) dataCenter.get("data_room", (String) null);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.mes3.fra1.uti.com88", "gexcomp", "java/lang/Exception", ProfileManager.VERSION);
                SafetyGuard.ensureNotReachHere(e, (String) null);
            }
        }
        IMsgWindowProxyService iMsgWindowProxyService2 = (IMsgWindowProxyService) ServiceManager.getService(IMsgWindowProxyService.class);
        if (iMsgWindowProxyService2 != null) {
            liveRoomEventParamUtils = iMsgWindowProxyService2.getLiveRoomEventParamUtils();
        } else {
            liveRoomEventParamUtils = null;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("request_page", "bottom_right");
        if (liveRoomEventParamUtils == null || (strLIZ = liveRoomEventParamUtils.LIZ()) == null) {
            strLIZ = "";
        }
        jSONObject.put("enter_from_merge", strLIZ);
        if (liveRoomEventParamUtils == null || (strLIZLLL = liveRoomEventParamUtils.LIZLLL()) == null) {
            strLIZLLL = "";
        }
        jSONObject.put("enter_method", strLIZLLL);
        if (liveRoomEventParamUtils == null || (strLIZIZ = liveRoomEventParamUtils.LIZIZ()) == null) {
            strLIZIZ = "";
        }
        jSONObject.put("action_type", strLIZIZ);
        if (dataCenter == null || (iRoomMiddlewareRoom3 = DataCenterMiddlewareExKt.middlewareRoom(dataCenter)) == null || (requestId = iRoomMiddlewareRoom3.getRequestId()) == null) {
            requestId = "";
        }
        jSONObject.put("request_id", requestId);
        if (dataCenter == null || (iRoomMiddlewareRoom2 = DataCenterMiddlewareExKt.middlewareRoom(dataCenter)) == null || (string = Long.valueOf(iRoomMiddlewareRoom2.getId()).toString()) == null) {
            string = "";
        }
        jSONObject.put("room_id", string);
        if (dataCenter == null || (iRoomMiddlewareRoom = DataCenterMiddlewareExKt.middlewareRoom(dataCenter)) == null || (owner = iRoomMiddlewareRoom.getOwner()) == null || (idString = owner.getIdString()) == null) {
            idString = "";
        }
        jSONObject.put("anchor_id", idString);
        IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
        if (iMiddlewareUserService == null || (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) == null || (currentUserIdStr = iMiddlewareUserCenterUser.getCurrentUserIdStr()) == null) {
            currentUserIdStr = "";
        }
        jSONObject.put("user_id", currentUserIdStr);
        if (c0ae7 != null) {
            num = c0ae7.b;
        } else {
            num = null;
        }
        jSONObject.put("card_type", num);
        LiveAdLog liveAdLogInst = LiveAdLog.inst();
        if (liveAdLogInst != null) {
            adId = liveAdLogInst.getAdId();
        } else {
            adId = null;
        }
        jSONObject.put("ad_id", adId);
        JSONObject jSONObjectLIZIZ = C1626040sJ5.LIZIZ();
        if (jSONObjectLIZIZ != null) {
            strOptString = jSONObjectLIZIZ.optString("clickid");
        } else {
            strOptString = null;
        }
        jSONObject.put("click_id", strOptString);
        Map<String, String> map = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class).getMap();
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                jSONObject.put(entry.getKey(), entry.getValue());
            }
        }
        Map<String, String> map2 = MiddlewareLiveLogger.inst().getFilter(IRoom.class).getMap();
        if (map2 != null) {
            for (Map.Entry<String, String> entry2 : map2.entrySet()) {
                jSONObject.put(entry2.getKey(), entry2.getValue());
            }
        }
        if (iRoom != null && (iMsgWindowProxyService = (IMsgWindowProxyService) ServiceManager.getService(IMsgWindowProxyService.class)) != null && (vSRoomLog = iMsgWindowProxyService.getVSRoomLog()) != null && (mapLIZ = vSRoomLog.LIZ(iRoom)) != null) {
            for (Map.Entry<String, String> entry3 : mapLIZ.entrySet()) {
                jSONObject.put(entry3.getKey(), entry3.getValue());
            }
        }
        JSONObject jSONObjectLIZIZ2 = C1626040sJ5.LIZIZ();
        if (jSONObjectLIZIZ2 != null) {
            for (Map.Entry entry4 : ((HashMap) C1626040sJ5.LJ(jSONObjectLIZIZ2)).entrySet()) {
                jSONObject.put((String) entry4.getKey(), entry4.getValue());
            }
        }
        Map<String, String> map3 = MiddlewareLiveLogger.inst().getFilter(LiveAdLog.class).getMap();
        if (map3 != null) {
            for (Map.Entry<String, String> entry5 : map3.entrySet()) {
                jSONObject.put(entry5.getKey(), entry5.getValue());
            }
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        str = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        linkedHashMap.put(MiPushMessage.KEY_EXTRA, str);
        InterfaceC1623900sFd interfaceC1623900sFdLIZ = C1623960sFj.LIZ();
        if (interfaceC1623900sFdLIZ != null) {
            CardAlogParamsBuilder cardAlogParamsBuilder = new CardAlogParamsBuilder();
            cardAlogParamsBuilder.LIZLLL("CommonCardContext");
            cardAlogParamsBuilder.LIZJ("generateTopRightCardData");
            cardAlogParamsBuilder.LIZ(linkedHashMap.toString(), "cardData");
            interfaceC1623900sFdLIZ.LIZ(cardAlogParamsBuilder.LIZIZ());
        }
        return linkedHashMap;
    }

    @Override // X.InterfaceC1626060sJ7
    public final void MT(C1626160sJH commonCard, CompositeDisposable cd) {
        Intrinsics.checkNotNullParameter(commonCard, "commonCard");
        Intrinsics.checkNotNullParameter(cd, "cd");
        cd.clear();
        InterfaceC1623900sFd interfaceC1623900sFdLIZ = C1623960sFj.LIZ();
        if (interfaceC1623900sFdLIZ != null) {
            CardAlogParamsBuilder cardAlogParamsBuilder = new CardAlogParamsBuilder();
            cardAlogParamsBuilder.LIZLLL("CommonCardContext");
            cardAlogParamsBuilder.LIZJ("commonCard release");
            cardAlogParamsBuilder.LIZ(Integer.valueOf(commonCard.LIZ), "type");
            interfaceC1623900sFdLIZ.LIZ(cardAlogParamsBuilder.LIZIZ());
        }
    }

    public CommonCardContext(DataCenter dataCenter, C1627510sLS roomContext) {
        Intrinsics.checkNotNullParameter(roomContext, "roomContext");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.b = dataCenter;
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.c = compositeDisposable;
        this.d = new LinkedHashMap();
        this.e = new LinkedHashMap();
        this.f = new LinkedHashMap();
        this.g = new LinkedHashMap();
        this.h = new LinkedHashMap();
        this.i = new LinkedHashMap();
        this.j = new LinkedHashMap();
        RxUtilKt.LIZIZ(Yk1().subscribe(new Action() { // from class: X.0sJ8
            @Override // io.reactivex.functions.Action
            public final void run() {
                Map<Integer, C0AE9> map = this.a.d;
                if (map != null) {
                    map.clear();
                }
                for (Map.Entry<Integer, Pair<AbstractC1625090sHY, InterfaceC1626180sJJ>> entry : this.a.f.entrySet()) {
                    entry.getValue().getFirst().dismiss();
                    entry.getValue().getSecond().reset();
                }
                this.a.f.clear();
                Iterator it = ((LinkedHashMap) this.a.g).entrySet().iterator();
                while (it.hasNext()) {
                    for (Map.Entry entry2 : ((Map) ((Map.Entry) it.next()).getValue()).entrySet()) {
                        ((AbstractC1625090sHY) ((Pair) entry2.getValue()).getFirst()).dismiss();
                        ((InterfaceC1626180sJJ) ((Pair) entry2.getValue()).getSecond()).reset();
                    }
                }
                ((LinkedHashMap) this.a.g).clear();
                Iterator it2 = ((LinkedHashMap) this.a.h).entrySet().iterator();
                while (it2.hasNext()) {
                    for (Map.Entry entry3 : ((Map) ((Map.Entry) it2.next()).getValue()).entrySet()) {
                        ((AbstractC1625090sHY) ((Pair) entry3.getValue()).getFirst()).dismiss();
                        ((InterfaceC1626180sJJ) ((Pair) entry3.getValue()).getSecond()).reset();
                    }
                }
                ((LinkedHashMap) this.a.h).clear();
                Map<AbstractC1625090sHY, C1626160sJH> map2 = this.a.i;
                if (map2 != null) {
                    map2.clear();
                }
                Map<Integer, C1471820oIL> map3 = this.a.j;
                if (map3 != null) {
                    ((LinkedHashMap) map3).clear();
                }
                this.a.k = false;
                InterfaceC1623900sFd interfaceC1623900sFdLIZ = C1623960sFj.LIZ();
                if (interfaceC1623900sFdLIZ != null) {
                    CardAlogParamsBuilder cardAlogParamsBuilder = new CardAlogParamsBuilder();
                    cardAlogParamsBuilder.LIZLLL("CommonCardContext");
                    cardAlogParamsBuilder.LIZJ("CommonCardContext onClear");
                    interfaceC1623900sFdLIZ.LIZ(cardAlogParamsBuilder.LIZIZ());
                }
                this.a.c.clear();
            }
        }), compositeDisposable);
    }

    @Override // X.InterfaceC1626060sJ7
    public final void IV(HybridCard hybridCard, Observable<AbstractC1625410sI4> observable) {
        String ownerUserIdString;
        Disposable disposableSubscribe;
        IRoom iRoom;
        IMiddlewareUserCenter iMiddlewareUserCenterUser = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user();
        DataCenter dataCenter = this.b;
        if (dataCenter == null || (iRoom = (IRoom) dataCenter.get("data_room", (String) null)) == null || (ownerUserIdString = iRoom.getOwnerUserIdString()) == null) {
            ownerUserIdString = "0";
        }
        Disposable disposableSubscribe2 = iMiddlewareUserCenterUser.followStateChanged(ownerUserIdString).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(hybridCard, 37), 30));
        if (disposableSubscribe2 != null) {
            RxUtilKt.LIZIZ(disposableSubscribe2, this.c);
        }
        if (observable != null && (disposableSubscribe = observable.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(hybridCard, 38), 30))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.c);
        }
    }

    @Override // X.InterfaceC1626060sJ7
    public final CompositeDisposable zu(AbstractC1625090sHY card, C1471830oIM commonCardEvent) {
        Intrinsics.checkNotNullParameter(card, "card");
        Intrinsics.checkNotNullParameter(commonCardEvent, "commonCardEvent");
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        Disposable disposableSubscribe = card.LJIIJ().subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(commonCardEvent, 33), 30));
        RxUtilKt.LIZIZ(disposableSubscribe, this.c);
        compositeDisposable.add(disposableSubscribe);
        Disposable disposableSubscribe2 = card.LJIIJJI().subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(commonCardEvent, 34), 30));
        RxUtilKt.LIZIZ(disposableSubscribe2, this.c);
        compositeDisposable.add(disposableSubscribe2);
        compositeDisposable.add(card.LIZIZ().subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(commonCardEvent, 35), 30)));
        compositeDisposable.add(card.LJIJ().subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(commonCardEvent, 36), 30)));
        return compositeDisposable;
    }

    @Override // X.InterfaceC1626060sJ7
    public final Map<String, Object> el0(C0AE9 c0ae9, CommonCardInitScene initScene) throws JSONException {
        String str;
        Integer num;
        long timeStamp;
        IRoom iRoom;
        String strLIZ;
        String strLIZLLL;
        String strLIZIZ;
        String requestId;
        String string;
        String idString;
        String currentUserIdStr;
        Long l2;
        boolean zBooleanValue;
        Integer num2;
        String adId;
        String creativeId;
        String strOptString;
        String logExtra;
        boolean z;
        String strLIZJ;
        long jCurrentTimeMillis;
        long jUptimeMillis;
        IMiddlewareOpenPlatformAudienceService iMiddlewareOpenPlatformAudienceService;
        Map<String, Object> miniAppCommonCardExtraParams;
        Map<String, Object> miniAppCommonCardExtraParams2;
        IMsgWindowProxyService iMsgWindowProxyService;
        C0ZPJ vSRoomLog;
        Map<String, String> mapLIZ;
        Boolean bool;
        C263020ACj c263020ACj;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        IRoom iRoomMiddlewareRoom;
        IBaseUser owner;
        IRoom iRoomMiddlewareRoom2;
        IRoom iRoomMiddlewareRoom3;
        C263020ACj c263020ACj2;
        Intrinsics.checkNotNullParameter(initScene, "initScene");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        InterfaceC1626260sJR liveRoomEventParamUtils = null;
        if (c0ae9 != null && (c263020ACj2 = c0ae9.d) != null) {
            str = c263020ACj2.j;
        } else {
            str = null;
        }
        linkedHashMap.put("container_payload", str);
        if (c0ae9 != null) {
            num = c0ae9.a;
        } else {
            num = null;
        }
        DataCenter dataCenter = this.b;
        ILiveUxTracer iLiveUxTracer = (ILiveUxTracer) ServiceManager.getService(ILiveUxTracer.class);
        if (iLiveUxTracer != null) {
            timeStamp = iLiveUxTracer.getTimeStamp("enter_room", "start");
        } else {
            timeStamp = 0;
        }
        String str2 = "";
        if (dataCenter == null) {
            iRoom = null;
        } else {
            try {
                iRoom = (IRoom) dataCenter.get("data_room", (String) null);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.mes3.fra1.uti.com88", "gexcomp", "java/lang/Exception", ProfileManager.VERSION);
                SafetyGuard.ensureNotReachHere(e, (String) null);
            }
        }
        IMsgWindowProxyService iMsgWindowProxyService2 = (IMsgWindowProxyService) ServiceManager.getService(IMsgWindowProxyService.class);
        if (iMsgWindowProxyService2 != null) {
            liveRoomEventParamUtils = iMsgWindowProxyService2.getLiveRoomEventParamUtils();
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("request_page", "bottom_right");
        if (liveRoomEventParamUtils == null || (strLIZ = liveRoomEventParamUtils.LIZ()) == null) {
            strLIZ = "";
        }
        jSONObject.put("enter_from_merge", strLIZ);
        if (liveRoomEventParamUtils == null || (strLIZLLL = liveRoomEventParamUtils.LIZLLL()) == null) {
            strLIZLLL = "";
        }
        jSONObject.put("enter_method", strLIZLLL);
        if (liveRoomEventParamUtils == null || (strLIZIZ = liveRoomEventParamUtils.LIZIZ()) == null) {
            strLIZIZ = "";
        }
        jSONObject.put("action_type", strLIZIZ);
        if (dataCenter == null || (iRoomMiddlewareRoom3 = DataCenterMiddlewareExKt.middlewareRoom(dataCenter)) == null || (requestId = iRoomMiddlewareRoom3.getRequestId()) == null) {
            requestId = "";
        }
        jSONObject.put("request_id", requestId);
        if (dataCenter == null || (iRoomMiddlewareRoom2 = DataCenterMiddlewareExKt.middlewareRoom(dataCenter)) == null || (string = Long.valueOf(iRoomMiddlewareRoom2.getId()).toString()) == null) {
            string = "";
        }
        jSONObject.put("room_id", string);
        if (dataCenter == null || (iRoomMiddlewareRoom = DataCenterMiddlewareExKt.middlewareRoom(dataCenter)) == null || (owner = iRoomMiddlewareRoom.getOwner()) == null || (idString = owner.getIdString()) == null) {
            idString = "";
        }
        jSONObject.put("anchor_id", idString);
        IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
        if (iMiddlewareUserService == null || (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) == null || (currentUserIdStr = iMiddlewareUserCenterUser.getCurrentUserIdStr()) == null) {
            currentUserIdStr = "";
        }
        jSONObject.put("user_id", currentUserIdStr);
        if (c0ae9 != null && (c263020ACj = c0ae9.d) != null) {
            l2 = c263020ACj.e;
        } else {
            l2 = null;
        }
        jSONObject.put("duration_ms", String.valueOf(l2));
        if (c0ae9 != null && (bool = c0ae9.g) != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        jSONObject.put("is_preloading", zBooleanValue);
        if (c0ae9 != null) {
            num2 = c0ae9.a;
        } else {
            num2 = null;
        }
        jSONObject.put("card_type", num2);
        LiveAdLog liveAdLogInst = LiveAdLog.inst();
        if (liveAdLogInst != null) {
            adId = liveAdLogInst.getAdId();
        } else {
            adId = null;
        }
        jSONObject.put("ad_id", adId);
        LiveAdLog liveAdLogInst2 = LiveAdLog.inst();
        if (liveAdLogInst2 != null) {
            creativeId = liveAdLogInst2.getCreativeId();
        } else {
            creativeId = null;
        }
        jSONObject.put("cid", creativeId);
        JSONObject jSONObjectLIZIZ = C1626040sJ5.LIZIZ();
        if (jSONObjectLIZIZ != null) {
            strOptString = jSONObjectLIZIZ.optString("clickid");
        } else {
            strOptString = null;
        }
        jSONObject.put("click_id", strOptString);
        LiveAdLog liveAdLogInst3 = LiveAdLog.inst();
        if (liveAdLogInst3 != null) {
            logExtra = liveAdLogInst3.getLogExtra();
        } else {
            logExtra = null;
        }
        jSONObject.put("log_extra", logExtra);
        if (initScene == CommonCardInitScene.ROOM_ENTER) {
            z = true;
        } else {
            z = false;
        }
        jSONObject.put("is_enter_room_scene", z);
        if (liveRoomEventParamUtils != null) {
            strLIZJ = liveRoomEventParamUtils.LIZJ();
        } else {
            strLIZJ = null;
        }
        jSONObject.put("is_ad_channel", strLIZJ);
        if (timeStamp > 0) {
            jCurrentTimeMillis = (System.currentTimeMillis() - SystemClock.uptimeMillis()) + timeStamp;
        } else {
            jCurrentTimeMillis = 0;
        }
        jSONObject.put("enter_room_timestamp", jCurrentTimeMillis);
        if (timeStamp > 0) {
            jUptimeMillis = SystemClock.uptimeMillis() - timeStamp;
        } else {
            jUptimeMillis = 0;
        }
        jSONObject.put("enter_room_duration", jUptimeMillis);
        Map<String, String> map = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class).getMap();
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                jSONObject.put(entry.getKey(), entry.getValue());
            }
        }
        Map<String, String> map2 = MiddlewareLiveLogger.inst().getFilter(IRoom.class).getMap();
        if (map2 != null) {
            for (Map.Entry<String, String> entry2 : map2.entrySet()) {
                jSONObject.put(entry2.getKey(), entry2.getValue());
            }
        }
        if (iRoom != null && (iMsgWindowProxyService = (IMsgWindowProxyService) ServiceManager.getService(IMsgWindowProxyService.class)) != null && (vSRoomLog = iMsgWindowProxyService.getVSRoomLog()) != null && (mapLIZ = vSRoomLog.LIZ(iRoom)) != null) {
            for (Map.Entry<String, String> entry3 : mapLIZ.entrySet()) {
                jSONObject.put(entry3.getKey(), entry3.getValue());
            }
        }
        JSONObject jSONObjectLIZIZ2 = C1626040sJ5.LIZIZ();
        if (jSONObjectLIZIZ2 != null) {
            for (Map.Entry entry4 : ((HashMap) C1626040sJ5.LJ(jSONObjectLIZIZ2)).entrySet()) {
                jSONObject.put((String) entry4.getKey(), entry4.getValue());
            }
        }
        Map<String, String> map3 = MiddlewareLiveLogger.inst().getFilter(LiveAdLog.class).getMap();
        if (map3 != null) {
            for (Map.Entry<String, String> entry5 : map3.entrySet()) {
                jSONObject.put(entry5.getKey(), entry5.getValue());
            }
        }
        if (num == null || num.intValue() != 1) {
            if (num != null && num.intValue() == 9) {
                IMiddlewareOpenPlatformAnchorService iMiddlewareOpenPlatformAnchorService = (IMiddlewareOpenPlatformAnchorService) ServiceManager.getService(IMiddlewareOpenPlatformAnchorService.class);
                if (iMiddlewareOpenPlatformAnchorService != null && (miniAppCommonCardExtraParams2 = iMiddlewareOpenPlatformAnchorService.getMiniAppCommonCardExtraParams(num.intValue())) != null) {
                    for (Map.Entry<String, Object> entry6 : miniAppCommonCardExtraParams2.entrySet()) {
                        jSONObject.put(entry6.getKey(), entry6.getValue());
                    }
                }
            } else if (num != null && num.intValue() == 10 && (iMiddlewareOpenPlatformAudienceService = (IMiddlewareOpenPlatformAudienceService) ServiceManager.getService(IMiddlewareOpenPlatformAudienceService.class)) != null && (miniAppCommonCardExtraParams = iMiddlewareOpenPlatformAudienceService.getMiniAppCommonCardExtraParams(num.intValue())) != null) {
                for (Map.Entry<String, Object> entry7 : miniAppCommonCardExtraParams.entrySet()) {
                    jSONObject.put(entry7.getKey(), entry7.getValue());
                }
            }
        } else {
            C1626040sJ5.LIZ(dataCenter, c0ae9, jSONObject);
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        str2 = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        linkedHashMap.put(MiPushMessage.KEY_EXTRA, str2);
        InterfaceC1623900sFd interfaceC1623900sFdLIZ = C1623960sFj.LIZ();
        if (interfaceC1623900sFdLIZ != null) {
            CardAlogParamsBuilder cardAlogParamsBuilder = new CardAlogParamsBuilder();
            cardAlogParamsBuilder.LIZLLL("CommonCardContext");
            cardAlogParamsBuilder.LIZJ("generateCardData");
            cardAlogParamsBuilder.LIZ(linkedHashMap.toString(), "cardData");
            interfaceC1623900sFdLIZ.LIZ(cardAlogParamsBuilder.LIZIZ());
        }
        return linkedHashMap;
    }
}
