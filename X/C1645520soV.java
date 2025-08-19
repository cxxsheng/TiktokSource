package X;

import X.C0E5W;
import X.C1486800ogV;
import X.C1640740sgn;
import X.C1645650soi;
import X.InterfaceC1643320skx;
import Y.AConsumerS102S0100000_15;
import Y.AConsumerS119S0100000_32;
import android.text.TextUtils;
import com.bytedance.android.annie.api.bridge.IJSBridgeManager;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.browser.jsbridge.base.GetGiftDataResultModel;
import com.bytedance.android.live.browser.jsbridge.base.LiveGetEffectComposerInUsedResultModel;
import com.bytedance.android.live.browser.jsbridge.base.LiveGetSelectGiftInfoResultModel;
import com.bytedance.android.live.browser.jsbridge.base.SetEffectComposerResultModel;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.gift.IGiftService;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.live.profit.privilege.model.touch.FreqCtrlParams;
import com.bytedance.android.live.profit.privilege.model.touch.TouchPosition;
import com.bytedance.android.live.profit.privilege.model.touch.TouchPositionMeta;
import com.bytedance.android.live.revenue.platform.network.api.INetworkService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo;
import com.bytedance.android.livesdk.gift.model.GiftsDetailResponse;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.model.IGiftBuffInfo;
import com.bytedance.android.livesdk.gift.model.PluginInfo;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.topbar.diy.DIYGiftCardLocalInfo;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftCardDataStore;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftDialogStateDataStore;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.receiver.ChangeReceiverSource;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.receiver.GroupLiveReceiverService;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ClickLynxSeriesCard;
import com.bytedance.android.livesdk.gift.platform.business.effect.service.IGiftEffectInfoListener;
import com.bytedance.android.livesdk.gift.platform.business.jsbridge.methods.LiveGetGiftCommonInitDataResultModel;
import com.bytedance.android.livesdk.gift.platform.business.jsbridge.methods.SendGiftMethod;
import com.bytedance.android.livesdk.gift.platform.core.GiftContext;
import com.bytedance.android.livesdk.gift.platform.core.model.SendGiftSource;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftPanelScope;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftScope;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.GiftEventService;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Lists;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.ALambdaS9S1101100_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.reflect.TypesJVMKt;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0soV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1645520soV implements InterfaceC1417900mtN {
    public final InterfaceC1530005s7 a;
    public final DataCenter b;

    @Override // X.InterfaceC1417910mtO
    public final Map<String, InterfaceC1418390muA<Object, ?>> LIZ(IJSBridgeManager iJSBridgeManager) {
        return C1417660msz.LIZ(iJSBridgeManager);
    }

    @Override // X.InterfaceC1417910mtO
    public final Map<String, BaseStatelessMethod<Object, ?>> LIZIZ(IJSBridgeManager iJSBridgeManager) {
        return C1417660msz.LIZIZ(iJSBridgeManager);
    }

    @Override // X.InterfaceC1417900mtN
    public final Map<String, BaseStatelessMethod<?, ?>> LIZJ(IJSBridgeManager manager) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        final InterfaceC1530005s7 interfaceC1530005s7 = this.a;
        final InterfaceC1530005s7 interfaceC1530005s72 = this.a;
        final DataCenter dataCenter = this.b;
        final InterfaceC1530005s7 interfaceC1530005s73 = this.a;
        return MapsKt__MapsKt.mapOf(TuplesKt.to("dismissGiftPanel", new BaseStatelessMethod<Object, Object>(interfaceC1530005s7) { // from class: X.0soW
            public final InterfaceC1530005s7 a;

            {
                this.a = interfaceC1530005s7;
            }

            @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
            public final Object invoke(Object p0, CallContext p1) {
                Object objLJFF;
                Intrinsics.checkNotNullParameter(p0, "p0");
                Intrinsics.checkNotNullParameter(p1, "p1");
                C17ZK.j4.getClass();
                GiftPanelScope giftPanelScopeLIZ = C17ZJ.LIZ();
                if (giftPanelScopeLIZ != null) {
                    ScopeManager.LIZ.getClass();
                    objLJFF = ScopeManager.LJFF(giftPanelScopeLIZ, InterfaceC1651570syG.class);
                } else {
                    objLJFF = null;
                }
                InterfaceC1651570syG interfaceC1651570syG = (InterfaceC1651570syG) objLJFF;
                if (interfaceC1651570syG != null) {
                    interfaceC1651570syG.dismissGiftDialog("");
                }
                return null;
            }
        }), TuplesKt.to("getGiftGuestListData", new BaseStatelessMethod<Object, JSONObject>(interfaceC1530005s72, dataCenter) { // from class: X.0spi
            public final InterfaceC1530005s7 a;
            public final DataCenter b;

            {
                this.a = interfaceC1530005s72;
                this.b = dataCenter;
            }

            /* JADX WARN: Removed duplicated region for block: B:117:0x0206  */
            /* JADX WARN: Removed duplicated region for block: B:118:0x020b  */
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final org.json.JSONObject invoke(java.lang.Object r16, com.bytedance.ies.web.jsbridge2.CallContext r17) throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 604
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1646270spi.invoke(java.lang.Object, com.bytedance.ies.web.jsbridge2.CallContext):java.lang.Object");
            }
        }), TuplesKt.to("live.getGiftCommonInitData", new AbstractC1417000mrv<JsonObject, LiveGetGiftCommonInitDataResultModel>(interfaceC1530005s73) { // from class: X.0sxm
            public final InterfaceC1530005s7 a;

            {
                this.a = interfaceC1530005s73;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v3, types: [X.0sxn] */
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
            public final Object invoke(Object params, CallContext context) {
                C07VH c07vh;
                Number numberLIZ;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(context, "context");
                LiveGetGiftCommonInitDataResultModel liveGetGiftCommonInitDataResultModel = new LiveGetGiftCommonInitDataResultModel();
                liveGetGiftCommonInitDataResultModel.LIZIZ(LiveGetGiftCommonInitDataResultModel.Code.Success);
                GiftScope giftScopeLIZIZ = C1650630swk.LIZIZ();
                Number numberLIZIZ = null;
                if (giftScopeLIZIZ != null) {
                    ScopeManager.LIZ.getClass();
                    c07vh = (C07VH) ScopeManager.LJFF(giftScopeLIZIZ, C1644650sn6.class);
                } else {
                    c07vh = null;
                }
                C1644650sn6 c1644650sn6 = (C1644650sn6) c07vh;
                liveGetGiftCommonInitDataResultModel.LIZJ(new Object() { // from class: X.0sxn

                    @SerializedName("roomScene")
                    public Number LIZ;

                    @SerializedName("interactiveScene")
                    public Number LIZIZ;

                    public final void LIZ(Number number) {
                        this.LIZIZ = number;
                    }

                    public final void LIZIZ(Number number) {
                        this.LIZ = number;
                    }
                });
                C1651280sxn c1651280sxnLIZ = liveGetGiftCommonInitDataResultModel.LIZ();
                if (c1651280sxnLIZ != null) {
                    if (c1644650sn6 != null) {
                        numberLIZ = c1644650sn6.LIZ();
                    } else {
                        numberLIZ = null;
                    }
                    c1651280sxnLIZ.LIZ(numberLIZ);
                }
                C1651280sxn c1651280sxnLIZ2 = liveGetGiftCommonInitDataResultModel.LIZ();
                if (c1651280sxnLIZ2 != null) {
                    if (c1644650sn6 != null) {
                        numberLIZIZ = C1644650sn6.LIZIZ();
                    }
                    c1651280sxnLIZ2.LIZIZ(numberLIZIZ);
                }
                return liveGetGiftCommonInitDataResultModel;
            }
        }));
    }

    @Override // X.InterfaceC1417900mtN
    public final Map<String, BaseStatefulMethod.Provider> LIZLLL(IJSBridgeManager manager) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        return MapsKt__MapsKt.mapOf(TuplesKt.to("sendProps", new BaseStatefulMethod.Provider() { // from class: X.0soc
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new BaseStatefulMethod<JSONObject, JSONObject>() { // from class: X.0sod
                    public Disposable a;

                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                    public final void onDestroy() {
                        Disposable disposable;
                        super.onDestroy();
                        Disposable disposable2 = this.a;
                        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.a) != null) {
                            disposable.dispose();
                        }
                    }

                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                    public final void onTerminate() {
                        Disposable disposable;
                        Disposable disposable2 = this.a;
                        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.a) != null) {
                            disposable.dispose();
                        }
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                    public final void invoke(JSONObject jSONObject, CallContext context) {
                        JSONObject params = jSONObject;
                        Intrinsics.checkNotNullParameter(params, "params");
                        Intrinsics.checkNotNullParameter(context, "context");
                        long jOptLong = params.optLong("propID", 0L);
                        int iOptInt = params.optInt("count", 0);
                        String strOptString = params.optString("ref_id", "");
                        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                        String strOptString2 = params.optString("gift_source", "jsbpage");
                        Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                        if (jOptLong > 0 && iOptInt > 0) {
                            IGiftService iGiftService = (IGiftService) ServiceManager.LJIIJ(IGiftService.class);
                            long j = 0;
                            Object[] objArr = 0 == true ? 1 : 0;
                            Object[] objArr2 = 0 == true ? 1 : 0;
                            Object[] objArr3 = 0 == true ? 1 : 0;
                            Object[] objArr4 = 0 == true ? 1 : 0;
                            Object[] objArr5 = 0 == true ? 1 : 0;
                            Object[] objArr6 = 0 == true ? 1 : 0;
                            Object[] objArr7 = 0 == true ? 1 : 0;
                            Object[] objArr8 = 0 == true ? 1 : 0;
                            Object[] objArr9 = 0 == true ? 1 : 0;
                            Object[] objArr10 = 0 == true ? 1 : 0;
                            Object[] objArr11 = 0 == true ? 1 : 0;
                            Object[] objArr12 = 0 == true ? 1 : 0;
                            Object[] objArr13 = 0 == true ? 1 : 0;
                            Object[] objArr14 = 0 == true ? 1 : 0;
                            Object[] objArr15 = 0 == true ? 1 : 0;
                            Object[] objArr16 = 0 == true ? 1 : 0;
                            Object[] objArr17 = 0 == true ? 1 : 0;
                            Object[] objArr18 = 0 == true ? 1 : 0;
                            Object[] objArr19 = 0 == true ? 1 : 0;
                            Object[] objArr20 = 0 == true ? 1 : 0;
                            Object[] objArr21 = 0 == true ? 1 : 0;
                            Object[] objArr22 = 0 == true ? 1 : 0;
                            Object[] objArr23 = 0 == true ? 1 : 0;
                            Object[] objArr24 = 0 == true ? 1 : 0;
                            Object[] objArr25 = 0 == true ? 1 : 0;
                            Object[] objArr26 = 0 == true ? 1 : 0;
                            Object[] objArr27 = 0 == true ? 1 : 0;
                            Object[] objArr28 = 0 == true ? 1 : 0;
                            this.a = iGiftService.sendProp(new C1645340soD(jOptLong, SendGiftSource.JsbPage, null, objArr, 0, 0 == true ? 1 : 0, strOptString2, objArr2, objArr3, objArr4, 0 == true ? 1 : 0, objArr5, objArr6, 0 == true ? 1 : 0, objArr7, 0 == true ? 1 : 0, true, strOptString, j, objArr8, 0 == true ? 1 : 0, objArr9, 0 == true ? 1 : 0, 0 == true ? 1 : 0, objArr10, objArr11, objArr12, objArr13, objArr14, objArr15, objArr16, 0 == true ? 1 : 0, j, objArr17, objArr18, 0 == true ? 1 : 0, objArr19, objArr20, objArr21, objArr22, objArr23, objArr24, 0 == true ? 1 : 0, objArr25, objArr26, objArr27, objArr28, -196676, 262143), iOptInt).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 399), 175), new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 400), 175));
                        }
                    }
                };
            }
        }), TuplesKt.to("sendGift", new BaseStatefulMethod.Provider() { // from class: X.0soT
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new SendGiftMethod(this.a.a);
            }
        }), TuplesKt.to("setGiftTrayPosition", new BaseStatefulMethod.Provider() { // from class: X.0sof
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C21236117wq();
            }
        }), TuplesKt.to("saveGiftExtraDataToNative", new BaseStatefulMethod.Provider() { // from class: X.0mxP
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C1420390mxO();
            }
        }), TuplesKt.to("updateGiftDynamicOperationInfo", new BaseStatefulMethod.Provider() { // from class: X.0soY
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                final InterfaceC1530005s7 interfaceC1530005s7 = this.a.a;
                return new AbstractC1410810mhw<C17PA, Object>(interfaceC1530005s7) { // from class: X.17P9
                    public final InterfaceC1530005s7 a;

                    {
                        this.a = interfaceC1530005s7;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    public static void LJIIIIZZ(List list) {
                        long jLongValue;
                        Object obj;
                        long jLongValue2;
                        long jLongValue3;
                        Iterator it = list.iterator();
                        while (true) {
                            jLongValue = 0;
                            if (!it.hasNext()) {
                                break;
                            }
                            FreqCtrlParams freqCtrlParams = (FreqCtrlParams) it.next();
                            Long cur = freqCtrlParams.getCur();
                            if (cur != null) {
                                jLongValue3 = cur.longValue();
                            } else {
                                jLongValue3 = 0;
                            }
                            Long limit = freqCtrlParams.getLimit();
                            if (limit != null) {
                                jLongValue = limit.longValue();
                            }
                            if (jLongValue3 >= jLongValue) {
                                C1649330sue.LJJJJLI.setValue(null, C1649330sue.LIZ[48], null);
                            }
                        }
                        HashMap map = (HashMap) C1649330sue.LJJJJLL.getValue(null, C1649330sue.LIZ[49]);
                        try {
                            Iterator it2 = list.iterator();
                            while (it2.hasNext()) {
                                FreqCtrlParams freqCtrlParams2 = (FreqCtrlParams) it2.next();
                                String key = freqCtrlParams2.getKey();
                                Long duration = freqCtrlParams2.getDuration();
                                if (duration != null) {
                                    long jLongValue4 = duration.longValue();
                                    KProperty<Object>[] kPropertyArr = C17P6.LIZ;
                                    C17UM c17um = C17P6.LIZIZ;
                                    c17um.getClass();
                                    FlexModelBase flexModelBaseLIZ = C17UM.LIZ(freqCtrlParams2);
                                    if (flexModelBaseLIZ != null) {
                                        obj = flexModelBaseLIZ.get(c17um.LIZ);
                                    } else {
                                        obj = null;
                                    }
                                    Long l = (Long) obj;
                                    if (l != null) {
                                        jLongValue2 = l.longValue();
                                    } else {
                                        jLongValue2 = 0;
                                    }
                                    if (jLongValue4 > jLongValue && jLongValue2 == jLongValue) {
                                        Long lValueOf = Long.valueOf((System.currentTimeMillis() / 1000) + jLongValue4);
                                        c17um.getClass();
                                        FlexModelBase flexModelBaseLIZ2 = C17UM.LIZ(freqCtrlParams2);
                                        if (flexModelBaseLIZ2 != null) {
                                            flexModelBaseLIZ2.set(c17um.LIZ, lValueOf);
                                        }
                                    }
                                }
                                String json = GsonProtectorUtils.toJson(GsonHelper.get(), freqCtrlParams2);
                                if (key != null) {
                                    map.put(key, json);
                                }
                                jLongValue = 0;
                            }
                            Intrinsics.checkNotNullParameter(map, "<set-?>");
                            C1649330sue.LJJJJLL.setValue(null, C1649330sue.LIZ[49], map);
                        } catch (JsonParseException e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.bu.j.met1.upd3", "ulocfre1ctrli", "com/google/gson/JsonParseException", ProfileManager.VERSION);
                        } catch (JSONException e2) {
                            CatcherTrace.reportThrowable(e2, "c.b.a.li.gi.pla.bu.j.met1.upd3", "ulocfre1ctrli", "org/json/JSONException", ProfileManager.VERSION);
                        }
                    }

                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                    public final void invoke(Object obj, CallContext context) {
                        List<FreqCtrlParams> freqCtrlParamsList;
                        C17PA params = (C17PA) obj;
                        Intrinsics.checkNotNullParameter(params, "params");
                        Intrinsics.checkNotNullParameter(context, "context");
                        String strLIZ = params.LIZ();
                        if (strLIZ != null && strLIZ.length() != 0) {
                            try {
                                TouchPositionMeta meta = ((TouchPosition) ((ArrayList) GsonHelper.LIZ(TouchPosition.class, strLIZ)).get(0)).getMeta();
                                if (meta != null && (freqCtrlParamsList = meta.getFreqCtrlParamsList()) != null) {
                                    LJIIIIZZ(freqCtrlParamsList);
                                    return;
                                }
                                return;
                            } catch (JSONException e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.bu.j.met1.upd3", "inv1", "org/json/JSONException", ProfileManager.VERSION);
                                return;
                            }
                        }
                        C1649330sue.LJJJJLI.setValue(null, C1649330sue.LIZ[48], null);
                    }
                };
            }
        }), TuplesKt.to("captureAssemblyGift", new BaseStatefulMethod.Provider() { // from class: X.0soZ
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                final InterfaceC1530005s7 interfaceC1530005s7 = this.a.a;
                return new AbstractC1410710mhm<C1652230szK, Object>(interfaceC1530005s7) { // from class: X.0syr
                    public final InterfaceC1530005s7 a;

                    {
                        this.a = interfaceC1530005s7;
                    }

                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                    public final void invoke(Object obj, CallContext context) {
                        long jIntValue;
                        long diamondCount;
                        long jIntValue2;
                        long jIntValue3;
                        C1652230szK params = (C1652230szK) obj;
                        Intrinsics.checkNotNullParameter(params, "params");
                        Intrinsics.checkNotNullParameter(context, "context");
                        InterfaceC1530005s7 interfaceC1530005s72 = this.a;
                        if (interfaceC1530005s72 != null) {
                            ScopeManager.LIZ.getClass();
                            C1649750svK c1649750svK = (C1649750svK) ScopeManager.LJFF(interfaceC1530005s72, C1649750svK.class);
                            if (c1649750svK != null) {
                                DIYGiftCardLocalInfo dIYGiftCardLocalInfo = new DIYGiftCardLocalInfo();
                                if (!Lists.isEmpty(params.LJFF())) {
                                    InterfaceC1643320skx interfaceC1643320skx = c1649750svK.a;
                                    Integer numLIZIZ = params.LIZIZ();
                                    long jIntValue4 = 0;
                                    if (numLIZIZ != null) {
                                        jIntValue = numLIZIZ.intValue();
                                    } else {
                                        jIntValue = 0;
                                    }
                                    String strReplace = null;
                                    IGift iGiftH1 = interfaceC1643320skx.h1(jIntValue, null);
                                    if (iGiftH1 != null) {
                                        diamondCount = iGiftH1.getDiamondCount();
                                    } else {
                                        diamondCount = 0;
                                    }
                                    String strLJ = params.LJ();
                                    if (strLJ == null) {
                                        strLJ = "";
                                    }
                                    dIYGiftCardLocalInfo.setMainText(strLJ);
                                    String strLJII = params.LJII();
                                    if (strLJII == null) {
                                        strLJII = "";
                                    }
                                    dIYGiftCardLocalInfo.setSubText(strLJII);
                                    Integer numLJI = params.LJI();
                                    if (numLJI != null) {
                                        jIntValue2 = numLJI.intValue();
                                    } else {
                                        jIntValue2 = 0;
                                    }
                                    dIYGiftCardLocalInfo.setTotalDiamonds(jIntValue2 - diamondCount);
                                    String strLIZLLL = params.LIZLLL();
                                    if (strLIZLLL != null) {
                                        strReplace = StringsKt__StringsJVMKt.replace(strLIZLLL, "data:image/png;base64,", "", false);
                                    }
                                    dIYGiftCardLocalInfo.setLocalIconBitmap(strReplace);
                                    ArrayList arrayList = new ArrayList();
                                    List<C1658190t8w> listLJFF = params.LJFF();
                                    if (listLJFF != null) {
                                        for (C1658190t8w c1658190t8w : listLJFF) {
                                            PluginInfo pluginInfo = (PluginInfo) ((FlexModel) C21248617yr.LIZLLL(PluginInfo.class));
                                            Integer numLIZIZ2 = c1658190t8w.LIZIZ();
                                            if (numLIZIZ2 != null) {
                                                jIntValue3 = numLIZIZ2.intValue();
                                            } else {
                                                jIntValue3 = 0;
                                            }
                                            pluginInfo.setPluginId(jIntValue3);
                                            HashMap map = new HashMap();
                                            HashMap<String, String> mapLIZ = c1658190t8w.LIZ();
                                            if (mapLIZ != null) {
                                                for (Map.Entry<String, String> entry : mapLIZ.entrySet()) {
                                                    map.put(entry.getKey(), entry.getValue());
                                                }
                                            }
                                            pluginInfo.setItemPotentialValueHint(map);
                                            arrayList.add(pluginInfo);
                                        }
                                    }
                                    dIYGiftCardLocalInfo.setPluginsFlex(arrayList);
                                    dIYGiftCardLocalInfo.setGiftToolbarFrame(params.LIZJ());
                                    dIYGiftCardLocalInfo.setGiftCellFrame(params.LIZ());
                                    dIYGiftCardLocalInfo.setNewCard(true);
                                    Integer numLIZIZ3 = params.LIZIZ();
                                    if (numLIZIZ3 != null) {
                                        jIntValue4 = numLIZIZ3.intValue();
                                    }
                                    ArrayList<DIYGiftCardLocalInfo> arrayList2 = c1649750svK.c.get(String.valueOf(jIntValue4));
                                    if (arrayList2 == null) {
                                        arrayList2 = new ArrayList<>();
                                    }
                                    arrayList2.add(dIYGiftCardLocalInfo);
                                    c1649750svK.c.put(String.valueOf(jIntValue4), arrayList2);
                                }
                            }
                        }
                    }
                };
            }
        }), TuplesKt.to("playAlphaVideo", new BaseStatefulMethod.Provider() { // from class: X.0shH
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new AbstractC1409630mg2<C1641030shG, Object>(this.a.a) { // from class: X.0shF
                    public final InterfaceC1530005s7 a;

                    {
                        this.a = interfaceC1530005s7;
                    }

                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                    public final void invoke(Object obj, CallContext callContext) {
                        boolean z;
                        boolean zBooleanValue;
                        boolean zBooleanValue2;
                        C1641030shG params = (C1641030shG) obj;
                        Intrinsics.checkNotNullParameter(params, "params");
                        Intrinsics.checkNotNullParameter(callContext, "callContext");
                        String strLJ = params.LJ();
                        boolean zBooleanValue3 = true;
                        boolean zBooleanValue4 = false;
                        if (strLJ != null && strLJ.length() != 0) {
                            z = false;
                        } else {
                            z = true;
                        }
                        if (z) {
                            C1638910sdq.LIZIZ("PlayAlphaVideoMethod", "resourcePath is null or empty");
                            finishWithFailure();
                            return;
                        }
                        if (StringsKt__StringsJVMKt.startsWith$default(strLJ, "file:///", false, 2, null)) {
                            strLJ = strLJ.substring(7);
                            Intrinsics.checkNotNullExpressionValue(strLJ, "substring(...)");
                        } else if (StringsKt__StringsJVMKt.startsWith$default(strLJ, "file://", false, 2, null)) {
                            strLJ = strLJ.substring(6);
                            Intrinsics.checkNotNullExpressionValue(strLJ, "substring(...)");
                        }
                        Boolean boolLIZJ = params.LIZJ();
                        if (boolLIZJ != null) {
                            zBooleanValue = boolLIZJ.booleanValue();
                        } else {
                            zBooleanValue = false;
                        }
                        Boolean boolLIZLLL = params.LIZLLL();
                        if (boolLIZLLL != null) {
                            zBooleanValue2 = boolLIZLLL.booleanValue();
                        } else {
                            zBooleanValue2 = false;
                        }
                        Boolean boolLIZIZ = params.LIZIZ();
                        if (boolLIZIZ != null) {
                            zBooleanValue3 = boolLIZIZ.booleanValue();
                        }
                        Boolean boolLIZ = params.LIZ();
                        if (boolLIZ != null) {
                            zBooleanValue4 = boolLIZ.booleanValue();
                        }
                        C1639700sf7 c1639700sf7 = new C1639700sf7(strLJ, zBooleanValue, zBooleanValue2, zBooleanValue3, zBooleanValue4, params.LJFF());
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("mvi open, event is ");
                        sb.append(c1639700sf7);
                        C1638910sdq.LIZ("PlayAlphaVideoMethod", StringBuilderCache.release(sb));
                        InterfaceC1530005s7 interfaceC1530005s7 = this.a;
                        if (interfaceC1530005s7 == null) {
                            return;
                        }
                        ScopeManager.LIZ.getClass();
                        GiftEventService giftEventService = (GiftEventService) ScopeManager.LJFF(interfaceC1530005s7, GiftEventService.class);
                        if (giftEventService == null) {
                            return;
                        }
                        giftEventService.onEvent(c1639700sf7);
                    }
                };
            }
        }), TuplesKt.to("changeGiftReceiver", new BaseStatefulMethod.Provider() { // from class: X.0soa
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                final InterfaceC1530005s7 interfaceC1530005s7 = this.a.a;
                return new BaseStatefulMethod<JSONObject, Object>(interfaceC1530005s7) { // from class: X.0sov
                    public final InterfaceC1530005s7 a;

                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                    public final void onTerminate() {
                    }

                    {
                        this.a = interfaceC1530005s7;
                    }

                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                    public final void invoke(JSONObject jSONObject, CallContext context) {
                        List<String> listEmptyList;
                        boolean z;
                        IBaseUser iBaseUser;
                        JSONObject params = jSONObject;
                        Intrinsics.checkNotNullParameter(params, "params");
                        Intrinsics.checkNotNullParameter(context, "context");
                        try {
                            String string = JSONObjectProtectorUtils.getString(params, "user_id");
                            if (params.has("user_ids")) {
                                listEmptyList = GsonHelper.LIZ(String.class, JSONObjectProtectorUtils.getString(params, "user_ids"));
                            } else {
                                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                            }
                            if (params.has("user_ids")) {
                                z = JSONObjectProtectorUtils.getBoolean(params, "is_all_mic");
                            } else {
                                z = false;
                            }
                            Object objLJFF = null;
                            if (params.has("specified_user") && (iBaseUser = (IBaseUser) GsonHelper.get().fromJson(JSONObjectProtectorUtils.getString(params, "specified_user"), IBaseUser.class)) != null) {
                                GiftScope giftScopeLIZIZ = C1650630swk.LIZIZ();
                                if (giftScopeLIZIZ != null) {
                                    ScopeManager.LIZ.getClass();
                                    objLJFF = ScopeManager.LJFF(giftScopeLIZIZ, GroupLiveReceiverService.class);
                                }
                                GroupLiveReceiverService groupLiveReceiverService = (GroupLiveReceiverService) objLJFF;
                                if (groupLiveReceiverService != null && groupLiveReceiverService.LJII()) {
                                    groupLiveReceiverService.LIZIZ(iBaseUser, ChangeReceiverSource.ReceiverPanel);
                                }
                            } else if (!z) {
                                GiftScope giftScopeLIZIZ2 = C1650630swk.LIZIZ();
                                if (giftScopeLIZIZ2 != null) {
                                    ScopeManager.LIZ.getClass();
                                    objLJFF = ScopeManager.LJFF(giftScopeLIZIZ2, C1647180srB.class);
                                }
                                C1647180srB c1647180srB = (C1647180srB) objLJFF;
                                if (c1647180srB != null) {
                                    string.toString();
                                    c1647180srB.LIZ(string, ChangeReceiverSource.ReceiverPanel);
                                }
                            } else {
                                GiftScope giftScopeLIZIZ3 = C1650630swk.LIZIZ();
                                if (giftScopeLIZIZ3 != null) {
                                    ScopeManager.LIZ.getClass();
                                    objLJFF = ScopeManager.LJFF(giftScopeLIZIZ3, C1647370srU.class);
                                }
                                C1647370srU c1647370srU = (C1647370srU) objLJFF;
                                if (c1647370srU != null) {
                                    Intrinsics.checkNotNull(listEmptyList);
                                    c1647370srU.LIZJ(listEmptyList);
                                }
                            }
                            finishWithSuccess();
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.bu.j.met1.cha87", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                            finishWithFailure(e);
                        }
                    }
                };
            }
        }), TuplesKt.to("getGiftData", new BaseStatefulMethod.Provider() { // from class: X.0soA
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new AbstractC1411860mjd<C1645300so9, GetGiftDataResultModel>() { // from class: X.0so8
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                    public final void invoke(Object obj, CallContext context) {
                        InterfaceC1162204Zt<IRoom> room;
                        IRoom value;
                        C1645300so9 params = (C1645300so9) obj;
                        Intrinsics.checkNotNullParameter(params, "params");
                        Intrinsics.checkNotNullParameter(context, "context");
                        String strLIZ = params.LIZ();
                        List<String> listLIZIZ = params.LIZIZ();
                        if (strLIZ == null) {
                            if (listLIZIZ == null) {
                                listLIZIZ = CollectionsKt__CollectionsKt.emptyList();
                            }
                        } else {
                            listLIZIZ = CollectionsKt__CollectionsJVMKt.listOf(strLIZ);
                        }
                        final ArrayList arrayList = new ArrayList();
                        LinkedHashSet linkedHashSet = new LinkedHashSet();
                        for (String str : listLIZIZ) {
                            if (Long.parseLong(str) > 0) {
                                IGift iGiftFindGiftById = ((IGiftService) C1486800ogV.LIZ(IGiftService.class)).findGiftById(Long.parseLong(str));
                                if (iGiftFindGiftById == null) {
                                    linkedHashSet.add(str);
                                } else {
                                    arrayList.add(iGiftFindGiftById);
                                }
                            }
                        }
                        if (!linkedHashSet.isEmpty()) {
                            final String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(linkedHashSet, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
                            C17G4 c17g4LIZLLL = C1641370sho.LIZLLL();
                            if (c17g4LIZLLL != null && (room = c17g4LIZLLL.getRoom()) != null && (value = room.getValue()) != null) {
                                final long id = value.getId();
                                C17HY c17hy = C17HY.LIZ;
                                C1643180skj c1643180skj = new C1643180skj();
                                c17hy.getClass();
                                C1635670sYc c1635670sYc = new C1635670sYc(c1643180skj.LIZIZ);
                                c1635670sYc.LIZ("gift_ids", strJoinToString$default);
                                c1635670sYc.LIZ("room_id", Long.valueOf(id).toString());
                                Integer num = 2;
                                c1635670sYc.LIZ("fetch_from", num.toString());
                                Observable observableLJJIZ = ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).LJJIZ(c17hy.LIZIZ(), "/webcast/gift/detail/", TypesJVMKt.getJavaType(Reflection.typeOf(GiftsDetailResponse.class)), Extra.class, c1643180skj.LIZLLL, c1643180skj.LIZ, c1643180skj.LIZIZ, c1643180skj.LIZJ);
                                C1637570sbg c1637570sbg = RxUtil.LIZ;
                                final int i = 2;
                                observableLJJIZ.compose(new C945080aal()).subscribe(new AConsumerS119S0100000_32((Function1) new Function1<ExtraResponse<GiftsDetailResponse, Extra>, Unit>() { // from class: com.bytedance.android.livesdk.gift.platform.business.jsbridge.methods.GetGiftDataMethod$invoke$1$2
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Unit invoke(ExtraResponse<GiftsDetailResponse, Extra> extraResponse) {
                                        ExtraResponse<GiftsDetailResponse, Extra> extraResponse2 = extraResponse;
                                        InterfaceC1643320skx interfaceC1643320skx = (InterfaceC1643320skx) C1486800ogV.LIZ(InterfaceC1643320skx.class);
                                        List<? extends IGift> listEmptyList = extraResponse2.LIZJ.b;
                                        if (listEmptyList == null) {
                                            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                                        }
                                        interfaceC1643320skx.LLJILLL(listEmptyList);
                                        List<IGift> list = arrayList;
                                        List<? extends IGift> listEmptyList2 = extraResponse2.LIZJ.b;
                                        if (listEmptyList2 == null) {
                                            listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
                                        }
                                        list.addAll(listEmptyList2);
                                        GetGiftDataResultModel getGiftDataResultModel = new GetGiftDataResultModel();
                                        if (arrayList.size() == 1) {
                                            getGiftDataResultModel.LIZIZ(GsonProtectorUtils.toJsonTree(C0E5W.LIZJ, CollectionsKt___CollectionsKt.first((List) arrayList)));
                                        } else {
                                            getGiftDataResultModel.LIZIZ(GsonProtectorUtils.toJsonTree(C0E5W.LIZJ, arrayList));
                                        }
                                        getGiftDataResultModel.LIZ(GetGiftDataResultModel.Code.Success);
                                        C1645650soi.LJIJ(id, i, strJoinToString$default, null);
                                        String str2 = strJoinToString$default;
                                        C1640740sgn.LIZ.LJIIZILJ(id, i, str2, null);
                                        finishWithResult(getGiftDataResultModel);
                                        return Unit.INSTANCE;
                                    }
                                }, 209), new AConsumerS119S0100000_32((Function1) new ALambdaS9S1101100_32(this, strJoinToString$default, id, 2, 0), 209));
                                return;
                            }
                            return;
                        }
                        GetGiftDataResultModel getGiftDataResultModel = new GetGiftDataResultModel();
                        if (arrayList.size() == 1) {
                            getGiftDataResultModel.LIZIZ(GsonProtectorUtils.toJsonTree(C0E5W.LIZJ, CollectionsKt___CollectionsKt.first((List) arrayList)));
                        } else {
                            getGiftDataResultModel.LIZIZ(GsonProtectorUtils.toJsonTree(C0E5W.LIZJ, arrayList));
                        }
                        getGiftDataResultModel.LIZ(GetGiftDataResultModel.Code.Success);
                        finishWithResult(getGiftDataResultModel);
                    }
                };
            }
        }), TuplesKt.to("registerSendGiftEvent", new BaseStatefulMethod.Provider() { // from class: X.0sjj
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C1642550sji();
            }
        }), TuplesKt.to("TogetherSlotMethod", new BaseStatefulMethod.Provider() { // from class: X.0shX
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new AbstractC1410020mgf<C1641180shV, Object>(this.a.a) { // from class: X.0shU
                    public final InterfaceC1530005s7 a;

                    {
                        this.a = interfaceC1530005s7;
                    }

                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                    public final void invoke(Object obj, CallContext context) {
                        int iIntValue;
                        InterfaceC1616790s4A interfaceC1616790s4A;
                        C1641180shV params = (C1641180shV) obj;
                        Intrinsics.checkNotNullParameter(params, "params");
                        Intrinsics.checkNotNullParameter(context, "context");
                        ArrayList arrayList = new ArrayList();
                        List<C1641190shW> listLIZIZ = params.LIZIZ();
                        if (listLIZIZ != null) {
                            for (C1641190shW c1641190shW : listLIZIZ) {
                                List<Integer> listLIZ = c1641190shW.LIZ();
                                Integer numLIZIZ = c1641190shW.LIZIZ();
                                if (listLIZ != null && numLIZIZ != null) {
                                    arrayList.add(new C1640000sfb(listLIZ, numLIZIZ.intValue()));
                                }
                            }
                        }
                        String strLIZJ = params.LIZJ();
                        Integer numLIZ = params.LIZ();
                        if (numLIZ != null) {
                            iIntValue = numLIZ.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        C969740bEX c969740bEX = new C969740bEX(strLIZJ, arrayList, iIntValue);
                        GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
                        if (giftContextLIZIZ != null && (interfaceC1616790s4A = (InterfaceC1616790s4A) giftContextLIZIZ.W.LIZ(giftContextLIZIZ, GiftContext.p2[56])) != null) {
                            interfaceC1616790s4A.LIZ(c969740bEX);
                        }
                    }
                };
            }
        }), TuplesKt.to("createFakeGiftView", new BaseStatefulMethod.Provider() { // from class: X.0sgx
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new AbstractC1409640mg3<C1638590sdK, Object>(this.a.a) { // from class: X.0sdJ
                    public final InterfaceC1530005s7 a;

                    {
                        this.a = interfaceC1530005s7;
                    }

                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                    public final void invoke(Object obj, CallContext context) {
                        long jIntValue;
                        int iIntValue;
                        int size;
                        long jIntValue2;
                        long jValueOf;
                        String str;
                        C1638590sdK params = (C1638590sdK) obj;
                        Intrinsics.checkNotNullParameter(params, "params");
                        Intrinsics.checkNotNullParameter(context, "context");
                        InterfaceC15980067j.LJJLIL.getClass();
                        InterfaceC1640640sgd interfaceC1640640sgd = (InterfaceC1640640sgd) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1640640sgd.class);
                        String str2 = null;
                        if (interfaceC1640640sgd != null && interfaceC1640640sgd.tg(null)) {
                            return;
                        }
                        Integer numLJ = params.LJ();
                        if (numLJ != null) {
                            jIntValue = numLJ.intValue();
                        } else {
                            jIntValue = 0;
                        }
                        C1638570sdI c1638570sdI = new C1638570sdI(jIntValue);
                        Integer numLJIIIZ = params.LJIIIZ();
                        if (numLJIIIZ != null) {
                            iIntValue = numLJIIIZ.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        c1638570sdI.P = iIntValue;
                        List<String> listLJII = params.LJII();
                        if (listLJII != null) {
                            size = listLJII.size();
                        } else {
                            size = 0;
                        }
                        int iIntValue2 = 1;
                        if (size >= 2) {
                            IImageModel iImageModel = (IImageModel) ((FlexModel) C21248617yr.LIZLLL(IImageModel.class));
                            List<String> listLJII2 = params.LJII();
                            if (listLJII2 != null) {
                                str = listLJII2.get(1);
                            } else {
                                str = null;
                            }
                            Intrinsics.checkNotNull(str);
                            iImageModel.setUrls(CollectionsKt__CollectionsJVMKt.listOf(str));
                            c1638570sdI.Q = iImageModel;
                            IImageModel iImageModel2 = (IImageModel) ((FlexModel) C21248617yr.LIZLLL(IImageModel.class));
                            List<String> listLJII3 = params.LJII();
                            if (listLJII3 != null) {
                                str2 = listLJII3.get(0);
                            }
                            Intrinsics.checkNotNull(str2);
                            iImageModel2.setUrls(CollectionsKt__CollectionsJVMKt.listOf(str2));
                            c1638570sdI.S = iImageModel2;
                        } else if (size == 1) {
                            IImageModel iImageModel3 = (IImageModel) ((FlexModel) C21248617yr.LIZLLL(IImageModel.class));
                            List<String> listLJII4 = params.LJII();
                            if (listLJII4 != null) {
                                str2 = listLJII4.get(0);
                            }
                            Intrinsics.checkNotNull(str2);
                            iImageModel3.setUrls(CollectionsKt__CollectionsJVMKt.listOf(str2));
                            c1638570sdI.Q = iImageModel3;
                        }
                        String strLJIIIIZZ = params.LJIIIIZZ();
                        String str3 = "";
                        if (strLJIIIIZZ == null) {
                            strLJIIIIZZ = "";
                        }
                        c1638570sdI.T = strLJIIIIZZ;
                        String strLIZJ = params.LIZJ();
                        if (strLIZJ == null) {
                            strLIZJ = "";
                        }
                        c1638570sdI.U = strLIZJ;
                        Integer numLIZLLL = params.LIZLLL();
                        if (numLIZLLL != null) {
                            jIntValue2 = numLIZLLL.intValue();
                        } else {
                            jIntValue2 = 2000;
                        }
                        c1638570sdI.V = jIntValue2;
                        Integer numLIZIZ = params.LIZIZ();
                        if (numLIZIZ != null) {
                            iIntValue2 = numLIZIZ.intValue();
                        }
                        c1638570sdI.W = iIntValue2;
                        IImageModel iImageModel4 = (IImageModel) ((FlexModel) C21248617yr.LIZLLL(IImageModel.class));
                        String strLJI = params.LJI();
                        if (strLJI == null) {
                            strLJI = "";
                        }
                        iImageModel4.setUrls(Collections.singletonList(strLJI));
                        c1638570sdI.o = iImageModel4;
                        IImageModel iImageModel5 = (IImageModel) ((FlexModel) C21248617yr.LIZLLL(IImageModel.class));
                        String strLIZ = params.LIZ();
                        if (strLIZ != null) {
                            str3 = strLIZ;
                        }
                        iImageModel5.setUrls(Collections.singletonList(str3));
                        c1638570sdI.f3524X = iImageModel5;
                        if (params.LJFF() != null) {
                            jValueOf = Long.valueOf(r0.intValue());
                        } else {
                            jValueOf = 0L;
                        }
                        c1638570sdI.f3525Y = jValueOf;
                        c1638570sdI.R = params.LJIIJ();
                        C1638690sdU.LIZ().LJI(c1638570sdI);
                    }
                };
            }
        }), TuplesKt.to("selectGiftDynamicCard", new BaseStatefulMethod.Provider() { // from class: X.0soX
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new AbstractC1410040mgh<C1461620o1t, Object>(this.a.a) { // from class: X.0o1u
                    public final InterfaceC1530005s7 a;

                    {
                        this.a = interfaceC1530005s7;
                    }

                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                    public final void invoke(Object obj, CallContext context) {
                        long asLong;
                        JsonElement jsonElement;
                        C1642720sjz c1642720sjzLIZLLL;
                        C1461620o1t params = (C1461620o1t) obj;
                        Intrinsics.checkNotNullParameter(params, "params");
                        Intrinsics.checkNotNullParameter(context, "context");
                        JsonObject jsonObjectLIZ = params.LIZ();
                        if (jsonObjectLIZ != null && (jsonElement = jsonObjectLIZ.get("giftId")) != null) {
                            asLong = jsonElement.getAsLong();
                            if (asLong > 0) {
                                if (this.a != null && (c1642720sjzLIZLLL = C1641900sif.LIZLLL()) != null) {
                                    c1642720sjzLIZLLL.LIZ(new ClickLynxSeriesCard(asLong));
                                    return;
                                }
                                return;
                            }
                        } else {
                            asLong = -1;
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("giftId is ");
                        sb.append(asLong);
                        finishWithFailure(new Throwable(StringBuilderCache.release(sb)));
                    }
                };
            }
        }), TuplesKt.to("SetEffectEnable", new BaseStatefulMethod.Provider() { // from class: X.0QHV
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C0QHJ();
            }
        }), TuplesKt.to("SetEffectComposer", new BaseStatefulMethod.Provider() { // from class: X.0QH3
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C0QH1<C0QH0, SetEffectComposerResultModel>() { // from class: X.0QGz
                    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                    public final void invoke(Object obj, CallContext context) {
                        String[] strArr;
                        InterfaceC1162204Zt<C0QGH> interfaceC1162204ZtPl1;
                        C0QGH value;
                        String[] strArr2;
                        String[] strArr3;
                        Set<String> linkedHashSet;
                        InterfaceC1162204Zt<C0QGH> interfaceC1162204ZtPl12;
                        C0QGH value2;
                        String[] strArr4;
                        Set<String> mutableSet;
                        C0QH0 params = (C0QH0) obj;
                        Intrinsics.checkNotNullParameter(params, "params");
                        Intrinsics.checkNotNullParameter(context, "context");
                        boolean zLJIIZILJ = C1646440spz.LJIIZILJ();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("invoke, name = ");
                        sb.append(params.LIZIZ());
                        sb.append(", enableNewPkEffect = ");
                        sb.append(zLJIIZILJ);
                        C21223317um.LIZLLL("SetEffectComposerMethod", StringBuilderCache.release(sb));
                        final SetEffectComposerResultModel setEffectComposerResultModel = new SetEffectComposerResultModel();
                        setEffectComposerResultModel.LIZIZ(new C645630PDy());
                        String strLIZIZ = params.LIZIZ();
                        if (strLIZIZ != null) {
                            Object objLJFF = null;
                            String str = "default";
                            switch (strLIZIZ.hashCode()) {
                                case -860210598:
                                    if (strLIZIZ.equals("appendComposer")) {
                                        if (zLJIIZILJ) {
                                            StringBuilder sb2 = StringBuilderCache.get();
                                            sb2.append("appendComposerNew, channel = ");
                                            sb2.append(params.LIZ());
                                            C21223317um.LIZ("SetEffectComposerMethod", StringBuilderCache.release(sb2));
                                            GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
                                            if (giftContextLIZIZ != null && (interfaceC1162204ZtPl1 = giftContextLIZIZ.pl1()) != null && (value = interfaceC1162204ZtPl1.getValue()) != null) {
                                                boolean zLJI = C908410Zdc.LJI();
                                                StringBuilder sb3 = StringBuilderCache.get();
                                                sb3.append("isLiveCore = ");
                                                sb3.append(zLJI);
                                                C21223317um.LIZ("SetEffectComposerMethod", StringBuilderCache.release(sb3));
                                                List<String> listLIZJ = params.LIZJ();
                                                if (listLIZJ == null || (strArr2 = (String[]) listLIZJ.toArray(new String[0])) == null) {
                                                    strArr2 = new String[]{""};
                                                }
                                                List<String> listLJ = params.LJ();
                                                if (listLJ == null || (strArr3 = (String[]) listLJ.toArray(new String[0])) == null) {
                                                    strArr3 = new String[]{""};
                                                }
                                                InterfaceC907490Zc8 interfaceC907490Zc8 = new InterfaceC907490Zc8() { // from class: X.0PHM
                                                    @Override // X.InterfaceC907490Zc8
                                                    public final void onResult(int i) {
                                                        StringBuilder sb4 = StringBuilderCache.get();
                                                        sb4.append("appendComposer success, result = ");
                                                        sb4.append(i);
                                                        C21223317um.LIZLLL("SetEffectComposerMethod", StringBuilderCache.release(sb4));
                                                        finishWithSuccess();
                                                    }
                                                };
                                                String strLIZ = params.LIZ();
                                                GiftScope giftScopeLIZIZ = C1650630swk.LIZIZ();
                                                if (giftScopeLIZIZ != null) {
                                                    ScopeManager.LIZ.getClass();
                                                    objLJFF = ScopeManager.LJFF(giftScopeLIZIZ, C0QH2.class);
                                                }
                                                C0QH2 c0qh2 = (C0QH2) objLJFF;
                                                if (c0qh2 != null) {
                                                    String strLIZLLL = params.LIZLLL();
                                                    List nodePath = ArraysKt___ArraysKt.toList(strArr2);
                                                    Intrinsics.checkNotNullParameter(nodePath, "nodePath");
                                                    if (strLIZLLL != null) {
                                                        str = strLIZLLL;
                                                    }
                                                    Set set = (Set) ((LinkedHashMap) c0qh2.a).get(str);
                                                    if (set == null || (linkedHashSet = CollectionsKt___CollectionsKt.toMutableSet(set)) == null) {
                                                        linkedHashSet = new LinkedHashSet<>();
                                                    }
                                                    linkedHashSet.addAll(CollectionsKt___CollectionsKt.toSet(nodePath));
                                                    c0qh2.a.put(str, linkedHashSet);
                                                }
                                                if (!TextUtils.isEmpty(strLIZ) && !C1646440spz.LJII() && !TextUtils.equals(strLIZ, "renderFilter")) {
                                                    if (TextUtils.equals(strLIZ, "pk")) {
                                                        C0QHB c0qhbLIZJ = C908410Zdc.LIZJ();
                                                        if (c0qhbLIZJ != null) {
                                                            c0qhbLIZJ.LIZIZ(strArr2, strArr3);
                                                            break;
                                                        }
                                                    } else {
                                                        C0QHB c0qhbLIZJ2 = C908410Zdc.LIZJ();
                                                        if (c0qhbLIZJ2 != null) {
                                                            c0qhbLIZJ2.LIZ(strArr2, strArr3);
                                                        }
                                                        finishWithSuccess();
                                                        break;
                                                    }
                                                } else {
                                                    value.LIZJ(strArr2, strArr3, interfaceC907490Zc8, zLJI);
                                                    break;
                                                }
                                            } else {
                                                C21223317um.LIZJ(4, "SetEffectComposerMethod", "giftRenderFilter is null", null);
                                                finishWithFailure();
                                                break;
                                            }
                                        } else {
                                            StringBuilder sb4 = StringBuilderCache.get();
                                            sb4.append("appendComposer, channel = ");
                                            sb4.append(params.LIZ());
                                            C21223317um.LIZ("SetEffectComposerMethod", StringBuilderCache.release(sb4));
                                            if (!C908410Zdc.LJ()) {
                                                C21223317um.LIZJ(4, "SetEffectComposerMethod", "appendComposer, isInit() == false, return", null);
                                                finishWithSuccess();
                                                break;
                                            } else if (!C908410Zdc.LIZLLL()) {
                                                C21223317um.LIZJ(4, "SetEffectComposerMethod", "appendComposer, isEnable() == false, return", null);
                                                finishWithSuccess();
                                                break;
                                            } else {
                                                final String[] strArr5 = (String[]) ((ArrayList) C908410Zdc.LJFF(params.LIZJ())).toArray(new String[0]);
                                                List<String> listLJ2 = params.LJ();
                                                if (listLJ2 == null || (strArr = (String[]) listLJ2.toArray(new String[0])) == null) {
                                                    strArr = new String[]{""};
                                                }
                                                final String strLIZLLL2 = params.LIZLLL();
                                                if (strLIZLLL2 == null) {
                                                    strLIZLLL2 = "";
                                                }
                                                boolean zLJI2 = C908410Zdc.LJI();
                                                StringBuilder sb5 = StringBuilderCache.get();
                                                sb5.append("isLiveCore = ");
                                                sb5.append(zLJI2);
                                                C21223317um.LIZ("SetEffectComposerMethod", StringBuilderCache.release(sb5));
                                                if (zLJI2) {
                                                    C0QHB c0qhbLIZJ3 = C908410Zdc.LIZJ();
                                                    if (c0qhbLIZJ3 != null) {
                                                        c0qhbLIZJ3.LJFF(strArr5, strArr);
                                                    }
                                                    StringBuilder sb6 = StringBuilderCache.get();
                                                    sb6.append("appendComposer success, stickerHandler = ");
                                                    sb6.append(c0qhbLIZJ3);
                                                    C21223317um.LIZLLL("SetEffectComposerMethod", StringBuilderCache.release(sb6));
                                                    finishWithResult(setEffectComposerResultModel);
                                                    break;
                                                } else {
                                                    C0QHE c0qheLIZ = C908410Zdc.LIZ();
                                                    if (c0qheLIZ == null) {
                                                        C21223317um.LJ("SetEffectComposerMethod", "appendComposer, livePlayerClient is null, JSB will not return!", null);
                                                        break;
                                                    } else {
                                                        ((C906330ZaG) c0qheLIZ).LIZ(strArr5, strArr, new InterfaceC906470ZaU() { // from class: X.0PHN
                                                            @Override // X.InterfaceC906470ZaU
                                                            public final void onResult(int i) {
                                                                CopyOnWriteArrayList<String> copyOnWriteArrayList;
                                                                InterfaceC1702306eo<Map<String, CopyOnWriteArrayList<String>>> interfaceC1702306eoYl1;
                                                                Map<String, CopyOnWriteArrayList<String>> value3;
                                                                InterfaceC1702306eo<Map<String, CopyOnWriteArrayList<String>>> interfaceC1702306eoYl12;
                                                                Map<String, CopyOnWriteArrayList<String>> value4;
                                                                GiftContext giftContextLIZIZ2 = C1644670sn8.LIZIZ();
                                                                if (giftContextLIZIZ2 == null || (interfaceC1702306eoYl12 = giftContextLIZIZ2.yl1()) == null || (value4 = interfaceC1702306eoYl12.getValue()) == null || (copyOnWriteArrayList = value4.get(strLIZLLL2)) == null) {
                                                                    copyOnWriteArrayList = new CopyOnWriteArrayList<>();
                                                                    GiftContext giftContextLIZIZ3 = C1644670sn8.LIZIZ();
                                                                    if (giftContextLIZIZ3 != null && (interfaceC1702306eoYl1 = giftContextLIZIZ3.yl1()) != null && (value3 = interfaceC1702306eoYl1.getValue()) != null) {
                                                                        value3.put(strLIZLLL2, copyOnWriteArrayList);
                                                                    }
                                                                }
                                                                CollectionsKt__MutableCollectionsKt.addAll(copyOnWriteArrayList, strArr5);
                                                                C645630PDy c645630PDyLIZ = setEffectComposerResultModel.LIZ();
                                                                if (c645630PDyLIZ != null) {
                                                                    c645630PDyLIZ.LIZ(Integer.valueOf(i));
                                                                }
                                                                StringBuilder sb7 = StringBuilderCache.get();
                                                                sb7.append("appendComposer success, result = ");
                                                                sb7.append(i);
                                                                C21223317um.LIZLLL("SetEffectComposerMethod", StringBuilderCache.release(sb7));
                                                                finishWithResult(setEffectComposerResultModel);
                                                            }
                                                        });
                                                        break;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    break;
                                case 1389977506:
                                    if (strLIZIZ.equals("setComposer")) {
                                    }
                                    break;
                                case 1478557334:
                                    if (!strLIZIZ.equals("getComposer")) {
                                    }
                                    break;
                                case 2101172676:
                                    if (strLIZIZ.equals("removeComposer")) {
                                        if (zLJIIZILJ) {
                                            StringBuilder sb7 = StringBuilderCache.get();
                                            sb7.append("removeComposerNew, channel = ");
                                            sb7.append(params.LIZ());
                                            C21223317um.LIZ("SetEffectComposerMethod", StringBuilderCache.release(sb7));
                                            GiftContext giftContextLIZIZ2 = C1644670sn8.LIZIZ();
                                            if (giftContextLIZIZ2 != null && (interfaceC1162204ZtPl12 = giftContextLIZIZ2.pl1()) != null && (value2 = interfaceC1162204ZtPl12.getValue()) != null) {
                                                boolean zLJI3 = C908410Zdc.LJI();
                                                StringBuilder sb8 = StringBuilderCache.get();
                                                sb8.append("isLiveCore = ");
                                                sb8.append(zLJI3);
                                                C21223317um.LIZ("SetEffectComposerMethod", StringBuilderCache.release(sb8));
                                                List<String> listLIZJ2 = params.LIZJ();
                                                if (listLIZJ2 == null || (strArr4 = (String[]) listLIZJ2.toArray(new String[0])) == null) {
                                                    strArr4 = new String[]{""};
                                                }
                                                InterfaceC907490Zc8 interfaceC907490Zc82 = new InterfaceC907490Zc8() { // from class: X.0PHL
                                                    @Override // X.InterfaceC907490Zc8
                                                    public final void onResult(int i) {
                                                        StringBuilder sb9 = StringBuilderCache.get();
                                                        sb9.append("removeComposer success, result = ");
                                                        sb9.append(i);
                                                        C21223317um.LIZLLL("SetEffectComposerMethod", StringBuilderCache.release(sb9));
                                                        finishWithSuccess();
                                                    }
                                                };
                                                String strLIZ2 = params.LIZ();
                                                GiftScope giftScopeLIZIZ2 = C1650630swk.LIZIZ();
                                                if (giftScopeLIZIZ2 != null) {
                                                    ScopeManager.LIZ.getClass();
                                                    objLJFF = ScopeManager.LJFF(giftScopeLIZIZ2, C0QH2.class);
                                                }
                                                C0QH2 c0qh22 = (C0QH2) objLJFF;
                                                if (c0qh22 != null) {
                                                    String strLIZLLL3 = params.LIZLLL();
                                                    List nodePath2 = ArraysKt___ArraysKt.toList(strArr4);
                                                    Intrinsics.checkNotNullParameter(nodePath2, "nodePath");
                                                    if (strLIZLLL3 != null) {
                                                        str = strLIZLLL3;
                                                    }
                                                    Set set2 = (Set) ((LinkedHashMap) c0qh22.a).get(str);
                                                    if (set2 != null && (mutableSet = CollectionsKt___CollectionsKt.toMutableSet(set2)) != null) {
                                                        mutableSet.removeAll(CollectionsKt___CollectionsKt.toSet(nodePath2));
                                                        c0qh22.a.put(str, mutableSet);
                                                    }
                                                }
                                                if (!TextUtils.isEmpty(strLIZ2) && !C1646440spz.LJII() && !TextUtils.equals(strLIZ2, "renderFilter")) {
                                                    if (TextUtils.equals(strLIZ2, "pk")) {
                                                        C0QHB c0qhbLIZJ4 = C908410Zdc.LIZJ();
                                                        if (c0qhbLIZJ4 != null) {
                                                            c0qhbLIZJ4.LIZLLL(strArr4);
                                                            break;
                                                        }
                                                    } else {
                                                        C0QHB c0qhbLIZJ5 = C908410Zdc.LIZJ();
                                                        if (c0qhbLIZJ5 != null) {
                                                            c0qhbLIZJ5.LJI(strArr4);
                                                        }
                                                        finishWithSuccess();
                                                        break;
                                                    }
                                                } else {
                                                    value2.LIZLLL(strArr4, interfaceC907490Zc82, zLJI3);
                                                    break;
                                                }
                                            } else {
                                                C21223317um.LIZJ(4, "SetEffectComposerMethod", "giftRenderFilter is null", null);
                                                finishWithFailure();
                                                break;
                                            }
                                        } else {
                                            StringBuilder sb9 = StringBuilderCache.get();
                                            sb9.append("removeComposer, channel = ");
                                            sb9.append(params.LIZ());
                                            C21223317um.LIZ("SetEffectComposerMethod", StringBuilderCache.release(sb9));
                                            if (!C908410Zdc.LJ()) {
                                                C21223317um.LIZJ(4, "SetEffectComposerMethod", "removeComposer, isInit() == false, return", null);
                                                finishWithSuccess();
                                                break;
                                            } else if (!C908410Zdc.LIZLLL()) {
                                                C21223317um.LIZJ(4, "SetEffectComposerMethod", "removeComposer, isEnable() == false, return", null);
                                                finishWithSuccess();
                                                break;
                                            } else {
                                                String[] strArr6 = (String[]) ((ArrayList) C908410Zdc.LJFF(params.LIZJ())).toArray(new String[0]);
                                                boolean zLJI4 = C908410Zdc.LJI();
                                                StringBuilder sb10 = StringBuilderCache.get();
                                                sb10.append("isLiveCore = ");
                                                sb10.append(zLJI4);
                                                C21223317um.LIZ("SetEffectComposerMethod", StringBuilderCache.release(sb10));
                                                if (zLJI4) {
                                                    C0QHB c0qhbLIZJ6 = C908410Zdc.LIZJ();
                                                    if (c0qhbLIZJ6 != null) {
                                                        c0qhbLIZJ6.LJIIJ(strArr6);
                                                    }
                                                    StringBuilder sb11 = StringBuilderCache.get();
                                                    sb11.append("removeComposer success, stickerHandler = ");
                                                    sb11.append(c0qhbLIZJ6);
                                                    C21223317um.LIZLLL("SetEffectComposerMethod", StringBuilderCache.release(sb11));
                                                    finishWithResult(setEffectComposerResultModel);
                                                    break;
                                                } else {
                                                    C0QHE c0qheLIZ2 = C908410Zdc.LIZ();
                                                    if (c0qheLIZ2 == null) {
                                                        C21223317um.LJ("SetEffectComposerMethod", "removeComposer, livePlayerClient is null, JSB will not return!", null);
                                                        break;
                                                    } else {
                                                        ((C906330ZaG) c0qheLIZ2).LJII(strArr6, new InterfaceC906470ZaU() { // from class: X.0PHK
                                                            @Override // X.InterfaceC906470ZaU
                                                            public final void onResult(int i) {
                                                                C645630PDy c645630PDyLIZ = setEffectComposerResultModel.LIZ();
                                                                if (c645630PDyLIZ != null) {
                                                                    c645630PDyLIZ.LIZ(Integer.valueOf(i));
                                                                }
                                                                StringBuilder sb12 = StringBuilderCache.get();
                                                                sb12.append("removeComposer success, result = ");
                                                                sb12.append(i);
                                                                C21223317um.LIZLLL("SetEffectComposerMethod", StringBuilderCache.release(sb12));
                                                                finishWithResult(setEffectComposerResultModel);
                                                            }
                                                        });
                                                        break;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    break;
                            }
                        }
                    }
                };
            }
        }), TuplesKt.to("SendEffectMessage", new BaseStatefulMethod.Provider() { // from class: X.0QHC
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C0QHA<C0QH9, Object>() { // from class: X.0QH8
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                    public final void invoke(Object obj, CallContext context) {
                        int iIntValue;
                        int iIntValue2;
                        InterfaceC1162204Zt<C0QGH> interfaceC1162204ZtPl1;
                        C0QGH value;
                        int iIntValue3;
                        int iIntValue4;
                        int iIntValue5;
                        int iIntValue6;
                        C0QH9 params = (C0QH9) obj;
                        Intrinsics.checkNotNullParameter(params, "params");
                        Intrinsics.checkNotNullParameter(context, "context");
                        String str = "";
                        int iIntValue7 = 0;
                        if (C1646440spz.LJIIZILJ()) {
                            GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
                            if (giftContextLIZIZ != null && (interfaceC1162204ZtPl1 = giftContextLIZIZ.pl1()) != null && (value = interfaceC1162204ZtPl1.getValue()) != null) {
                                boolean zLJI = C908410Zdc.LJI();
                                String strLIZLLL = params.LIZLLL();
                                if (strLIZLLL == null) {
                                    strLIZLLL = "";
                                }
                                if ((TextUtils.equals(strLIZLLL, "pk") || TextUtils.equals(strLIZLLL, "ai_wish_gift")) && !C1646440spz.LJII()) {
                                    C0QHB c0qhbLIZJ = C908410Zdc.LIZJ();
                                    if (c0qhbLIZJ != null) {
                                        Integer numLJ = params.LJ();
                                        if (numLJ != null) {
                                            iIntValue3 = numLJ.intValue();
                                        } else {
                                            iIntValue3 = 0;
                                        }
                                        Integer numLIZ = params.LIZ();
                                        if (numLIZ != null) {
                                            iIntValue4 = numLIZ.intValue();
                                        } else {
                                            iIntValue4 = 0;
                                        }
                                        Integer numLIZIZ = params.LIZIZ();
                                        if (numLIZIZ != null) {
                                            iIntValue7 = numLIZIZ.intValue();
                                        }
                                        String strLIZJ = params.LIZJ();
                                        if (strLIZJ != null) {
                                            str = strLIZJ;
                                        }
                                        c0qhbLIZJ.LJIIIZ(iIntValue3, iIntValue4, iIntValue7, str);
                                    }
                                } else {
                                    Integer numLJ2 = params.LJ();
                                    if (numLJ2 != null) {
                                        iIntValue5 = numLJ2.intValue();
                                    } else {
                                        iIntValue5 = 0;
                                    }
                                    Integer numLIZ2 = params.LIZ();
                                    if (numLIZ2 != null) {
                                        iIntValue6 = numLIZ2.intValue();
                                    } else {
                                        iIntValue6 = 0;
                                    }
                                    Integer numLIZIZ2 = params.LIZIZ();
                                    if (numLIZIZ2 != null) {
                                        iIntValue7 = numLIZIZ2.intValue();
                                    }
                                    String strLIZJ2 = params.LIZJ();
                                    if (strLIZJ2 != null) {
                                        str = strLIZJ2;
                                    }
                                    value.LIZ(iIntValue5, iIntValue6, iIntValue7, str, zLJI);
                                }
                                finishWithSuccess();
                                return;
                            }
                            finishWithFailure();
                            return;
                        }
                        if (!C908410Zdc.LJ()) {
                            finishWithSuccess();
                            return;
                        }
                        if (!C908410Zdc.LIZLLL()) {
                            finishWithSuccess();
                            return;
                        }
                        try {
                            Integer numLJ3 = params.LJ();
                            if (numLJ3 != null) {
                                iIntValue = numLJ3.intValue();
                            } else {
                                iIntValue = 0;
                            }
                            Integer numLIZ3 = params.LIZ();
                            if (numLIZ3 != null) {
                                iIntValue2 = numLIZ3.intValue();
                            } else {
                                iIntValue2 = 0;
                            }
                            Integer numLIZIZ3 = params.LIZIZ();
                            if (numLIZIZ3 != null) {
                                iIntValue7 = numLIZIZ3.intValue();
                            }
                            String strLIZJ3 = params.LIZJ();
                            if (strLIZJ3 != null) {
                                str = strLIZJ3;
                            }
                            if (C908410Zdc.LJI()) {
                                C0QHB c0qhbLIZJ2 = C908410Zdc.LIZJ();
                                if (c0qhbLIZJ2 != null) {
                                    c0qhbLIZJ2.LJII(iIntValue, iIntValue2, iIntValue7, str);
                                }
                            } else {
                                C0QHE c0qheLIZ = C908410Zdc.LIZ();
                                if (c0qheLIZ != null) {
                                    c0qheLIZ.sendMessage(iIntValue, iIntValue2, iIntValue7, str);
                                }
                            }
                            finishWithSuccess();
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.a.l.bro1.j.ef.sen34", "senefme", "java/lang/Throwable", ProfileManager.VERSION);
                            finishWithFailure();
                        }
                    }
                };
            }
        }), TuplesKt.to("refreshGiftPanelContent", new BaseStatefulMethod.Provider() { // from class: X.0muv
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C1418850muu();
            }
        }), TuplesKt.to("live.requireGiftEffectLynxView", new BaseStatefulMethod.Provider() { // from class: X.0sob
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new AbstractC1409560mfv<C17ME, Object>() { // from class: X.17MD
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                    public final void invoke(Object obj, CallContext context) {
                        C07VH c07vh;
                        int iIntValue;
                        int iIntValue2;
                        boolean zBooleanValue;
                        float fLJIIL;
                        C17ME params = (C17ME) obj;
                        Intrinsics.checkNotNullParameter(params, "params");
                        Intrinsics.checkNotNullParameter(context, "context");
                        GiftScope giftScopeLIZIZ = C1650630swk.LIZIZ();
                        Object obj2 = null;
                        if (giftScopeLIZIZ != null) {
                            ScopeManager.LIZ.getClass();
                            c07vh = (C07VH) ScopeManager.LJFF(giftScopeLIZIZ, C17MF.class);
                        } else {
                            c07vh = null;
                        }
                        C17MF c17mf = (C17MF) c07vh;
                        if (c17mf != null) {
                            Integer numLIZ = params.LIZ();
                            boolean zBooleanValue2 = false;
                            if (numLIZ != null) {
                                iIntValue = numLIZ.intValue();
                            } else {
                                iIntValue = 0;
                            }
                            Integer numLJI = params.LJI();
                            if (numLJI != null) {
                                iIntValue2 = numLJI.intValue();
                            } else {
                                iIntValue2 = 0;
                            }
                            Boolean boolLIZJ = params.LIZJ();
                            if (boolLIZJ != null) {
                                zBooleanValue = boolLIZJ.booleanValue();
                            } else {
                                zBooleanValue = false;
                            }
                            String strLIZLLL = params.LIZLLL();
                            if (strLIZLLL == null) {
                                strLIZLLL = "";
                            }
                            Boolean boolLJFF = params.LJFF();
                            if (boolLJFF != null) {
                                zBooleanValue2 = boolLJFF.booleanValue();
                            }
                            String strLIZIZ = params.LIZIZ();
                            String strLJ = params.LJ();
                            DataCenter dataCenter = c17mf.a.getDataCenter();
                            if (dataCenter != null) {
                                obj2 = dataCenter.get("data_is_portrait", (String) Boolean.TRUE);
                            }
                            if (!((ArrayList) c17mf.c).isEmpty() && Intrinsics.areEqual(obj2, Boolean.TRUE)) {
                                if (iIntValue != 0) {
                                    if (iIntValue == 1) {
                                        Iterator it = ((ArrayList) c17mf.c).iterator();
                                        while (it.hasNext()) {
                                            IGiftEffectInfoListener iGiftEffectInfoListener = (IGiftEffectInfoListener) it.next();
                                            if (C1503405np.LIZIZ && C1503405np.LIZJ && C1503405np.LIZJ()) {
                                                fLJIIL = UtilityKotlinExtentionsKt.LJIIL(C1503405np.LIZ(c17mf.b)) + 128.0f;
                                            } else {
                                                fLJIIL = 128.0f;
                                            }
                                            iGiftEffectInfoListener.LIZIZ(iIntValue2, zBooleanValue, fLJIIL, strLIZLLL, zBooleanValue2, strLIZIZ, strLJ);
                                        }
                                        return;
                                    }
                                    return;
                                }
                                Iterator it2 = ((ArrayList) c17mf.c).iterator();
                                while (it2.hasNext()) {
                                    ((IGiftEffectInfoListener) it2.next()).LIZ(iIntValue2, strLIZIZ, strLJ);
                                }
                            }
                        }
                    }
                };
            }
        }), TuplesKt.to("live.getEffectComposerInUsed", new BaseStatefulMethod.Provider() { // from class: X.0mvV
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new AbstractC1414840moR<JsonObject, LiveGetEffectComposerInUsedResultModel>() { // from class: X.0mvS
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r1v2, types: [X.0mvT, java.lang.Object] */
                    /* JADX WARN: Type inference failed for: r5v0, types: [X.0mvU] */
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                    public final void invoke(Object params, CallContext context) {
                        Object objLJFF;
                        Intrinsics.checkNotNullParameter(params, "params");
                        Intrinsics.checkNotNullParameter(context, "context");
                        LiveGetEffectComposerInUsedResultModel liveGetEffectComposerInUsedResultModel = new LiveGetEffectComposerInUsedResultModel();
                        liveGetEffectComposerInUsedResultModel.LIZ(LiveGetEffectComposerInUsedResultModel.Code.Success);
                        ?? r5 = new Object() { // from class: X.0mvU

                            @SerializedName("effects")
                            public List<C1419200mvT> LIZ;

                            public final void LIZ(List<C1419200mvT> list) {
                                this.LIZ = list;
                            }
                        };
                        GiftScope giftScopeLIZIZ = C1650630swk.LIZIZ();
                        ArrayList arrayList = null;
                        if (giftScopeLIZIZ != null) {
                            ScopeManager.LIZ.getClass();
                            objLJFF = ScopeManager.LJFF(giftScopeLIZIZ, C0QH2.class);
                        } else {
                            objLJFF = null;
                        }
                        C0QH2 c0qh2 = (C0QH2) objLJFF;
                        if (c0qh2 != null) {
                            Map<String, Set<String>> map = c0qh2.a;
                            ArrayList arrayList2 = new ArrayList(map.size());
                            for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
                                arrayList2.add(new C780502uW((String) entry.getKey(), CollectionsKt___CollectionsKt.toList((Iterable) entry.getValue())));
                            }
                            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                            Iterator it = arrayList2.iterator();
                            while (it.hasNext()) {
                                C780502uW c780502uW = (C780502uW) it.next();
                                ?? r1 = new Object() { // from class: X.0mvT

                                    @SerializedName("nodePathList")
                                    public List<String> LIZ;

                                    @SerializedName(Scene.SCENE_SERVICE)
                                    public String LIZIZ;

                                    public final void LIZ(List<String> list) {
                                        this.LIZ = list;
                                    }

                                    public final void LIZIZ(String str) {
                                        this.LIZIZ = str;
                                    }
                                };
                                r1.LIZ(c780502uW.LIZIZ);
                                r1.LIZIZ(c780502uW.LIZ);
                                arrayList.add(r1);
                            }
                        }
                        r5.LIZ(arrayList);
                        liveGetEffectComposerInUsedResultModel.LIZIZ(r5);
                        finishWithResult(liveGetEffectComposerInUsedResultModel);
                    }
                };
            }
        }), TuplesKt.to("live.getSelectGiftInfo", new BaseStatefulMethod.Provider() { // from class: X.0soe
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new AbstractC1414870moU<JsonObject, LiveGetSelectGiftInfoResultModel>() { // from class: X.0szC
                    /* JADX WARN: Type inference failed for: r2v10, types: [X.0t0q] */
                    /* JADX WARN: Type inference failed for: r2v7, types: [X.0t8v, java.lang.Object] */
                    /* JADX WARN: Type inference failed for: r5v0, types: [X.0szj] */
                    /* JADX WARN: Type inference failed for: r6v0, types: [X.0szP] */
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                    public final void invoke(Object params, CallContext context) {
                        Object objLJFF;
                        IGift iGiftLJIIJ;
                        String str;
                        Object objLJFF2;
                        C1653170t0q c1653170t0q;
                        Object objLJFF3;
                        DIYGiftCardInfo dIYGiftCardInfoLJIIIIZZ;
                        String str2;
                        String localIconBitmap;
                        List<String> urls;
                        IGiftBuffInfo iGiftBuffInfoLJIIJJI;
                        String str3;
                        List<String> urls2;
                        List<String> urls3;
                        Intrinsics.checkNotNullParameter(params, "params");
                        Intrinsics.checkNotNullParameter(context, "context");
                        LiveGetSelectGiftInfoResultModel liveGetSelectGiftInfoResultModel = new LiveGetSelectGiftInfoResultModel();
                        liveGetSelectGiftInfoResultModel.LIZ(LiveGetSelectGiftInfoResultModel.Code.Success);
                        C17ZK.j4.getClass();
                        GiftPanelScope giftPanelScopeLIZ = C17ZJ.LIZ();
                        C1652280szP c1652280szP = null;
                        ArrayList arrayList = null;
                        c1652480szj = null;
                        C1652480szj c1652480szj = null;
                        c1652280szP = null;
                        if (giftPanelScopeLIZ != null) {
                            ScopeManager.LIZ.getClass();
                            objLJFF = ScopeManager.LJFF(giftPanelScopeLIZ, GiftDialogStateDataStore.class);
                        } else {
                            objLJFF = null;
                        }
                        GiftDialogStateDataStore giftDialogStateDataStore = (GiftDialogStateDataStore) objLJFF;
                        if (giftDialogStateDataStore != null && (iGiftLJIIJ = giftDialogStateDataStore.LJIIJ()) != null) {
                            ?? r6 = new Object() { // from class: X.0szP

                                @SerializedName("name")
                                public String LIZ;

                                @SerializedName("giftId")
                                public Number LIZIZ;

                                @SerializedName("icon")
                                public String LIZJ;

                                @SerializedName("diamondCount")
                                public Number LIZLLL;

                                @SerializedName("type")
                                public Number LJ;

                                @SerializedName("describe")
                                public String LJFF;

                                @SerializedName("buffInfo")
                                public C1653170t0q LJI;

                                @SerializedName("diyCardInfo")
                                public C1652480szj LJII;

                                public final void LIZ(C1653170t0q c1653170t0q2) {
                                    this.LJI = c1653170t0q2;
                                }

                                public final void LIZIZ(String str4) {
                                    this.LJFF = str4;
                                }

                                public final void LIZJ(Number number) {
                                    this.LIZLLL = number;
                                }

                                public final void LIZLLL(C1652480szj c1652480szj2) {
                                    this.LJII = c1652480szj2;
                                }

                                public final void LJ(Number number) {
                                    this.LIZIZ = number;
                                }

                                public final void LJFF(String str4) {
                                    this.LIZJ = str4;
                                }

                                public final void LJI(String str4) {
                                    this.LIZ = str4;
                                }

                                public final void LJII(Number number) {
                                    this.LJ = number;
                                }
                            };
                            r6.LJ(Long.valueOf(iGiftLJIIJ.getId()));
                            r6.LJI(iGiftLJIIJ.getName());
                            IImageModel image = iGiftLJIIJ.getImage();
                            if (image != null && (urls3 = image.getUrls()) != null) {
                                str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urls3);
                            } else {
                                str = null;
                            }
                            r6.LJFF(str);
                            r6.LIZJ(Integer.valueOf(iGiftLJIIJ.getDiamondCount()));
                            r6.LJII(Integer.valueOf(iGiftLJIIJ.getType()));
                            r6.LIZIZ(iGiftLJIIJ.getDescribe());
                            GiftPanelScope giftPanelScopeLIZ2 = C17ZJ.LIZ();
                            if (giftPanelScopeLIZ2 != null) {
                                ScopeManager.LIZ.getClass();
                                objLJFF2 = ScopeManager.LJFF(giftPanelScopeLIZ2, GiftCardDataStore.class);
                            } else {
                                objLJFF2 = null;
                            }
                            GiftCardDataStore giftCardDataStore = (GiftCardDataStore) objLJFF2;
                            if (giftCardDataStore != null && (iGiftBuffInfoLJIIJJI = giftCardDataStore.LJIIJJI()) != null) {
                                IImageModel image2 = ((IGiftService) C1486800ogV.LIZ(IGiftService.class)).findGiftById(iGiftBuffInfoLJIIJJI.getBuffGiftId()).getImage();
                                if (image2 != null && (urls2 = image2.getUrls()) != null) {
                                    str3 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urls2);
                                } else {
                                    str3 = null;
                                }
                                ?? r2 = new Object() { // from class: X.0t0q

                                    @SerializedName("buffLevel")
                                    public Number LIZ;

                                    @SerializedName("buffGiftId")
                                    public Number LIZIZ;

                                    @SerializedName("buffDiamondCount")
                                    public Number LIZJ;

                                    @SerializedName("buffIcon")
                                    public String LIZLLL;

                                    public final void LIZ(Number number) {
                                        this.LIZJ = number;
                                    }

                                    public final void LIZIZ(Number number) {
                                        this.LIZIZ = number;
                                    }

                                    public final void LIZJ(String str4) {
                                        this.LIZLLL = str4;
                                    }

                                    public final void LIZLLL(Number number) {
                                        this.LIZ = number;
                                    }
                                };
                                r2.LIZLLL(Integer.valueOf(iGiftBuffInfoLJIIJJI.getBuffLevel()));
                                r2.LIZIZ(Long.valueOf(iGiftBuffInfoLJIIJJI.getBuffGiftId()));
                                r2.LIZ(Long.valueOf(iGiftBuffInfoLJIIJJI.getBuffDiamondCount()));
                                r2.LIZJ(str3);
                                c1653170t0q = r2;
                            } else {
                                c1653170t0q = null;
                            }
                            r6.LIZ(c1653170t0q);
                            GiftPanelScope giftPanelScopeLIZ3 = C17ZJ.LIZ();
                            if (giftPanelScopeLIZ3 != null) {
                                ScopeManager.LIZ.getClass();
                                objLJFF3 = ScopeManager.LJFF(giftPanelScopeLIZ3, GiftCardDataStore.class);
                            } else {
                                objLJFF3 = null;
                            }
                            GiftCardDataStore giftCardDataStore2 = (GiftCardDataStore) objLJFF3;
                            if (giftCardDataStore2 != null && (dIYGiftCardInfoLJIIIIZZ = giftCardDataStore2.LJIIIIZZ()) != null) {
                                ?? r5 = new Object() { // from class: X.0szj

                                    @SerializedName("mainText")
                                    public String LIZ;

                                    @SerializedName("subText")
                                    public String LIZIZ;

                                    @SerializedName("giftCellIcon")
                                    public String LIZJ;

                                    @SerializedName("localIconBitmap")
                                    public String LIZLLL;

                                    @SerializedName("totalDiamonds")
                                    public Number LJ;

                                    @SerializedName("cardName")
                                    public String LJFF;

                                    @SerializedName("plugins")
                                    public List<C1658180t8v> LJI;

                                    public final void LIZ(String str4) {
                                        this.LJFF = str4;
                                    }

                                    public final void LIZIZ(String str4) {
                                        this.LIZJ = str4;
                                    }

                                    public final void LIZJ(String str4) {
                                        this.LIZLLL = str4;
                                    }

                                    public final void LIZLLL(String str4) {
                                        this.LIZ = str4;
                                    }

                                    public final void LJ(List<C1658180t8v> list) {
                                        this.LJI = list;
                                    }

                                    public final void LJFF(String str4) {
                                        this.LIZIZ = str4;
                                    }

                                    public final void LJI(Number number) {
                                        this.LJ = number;
                                    }
                                };
                                r5.LIZLLL(dIYGiftCardInfoLJIIIIZZ.getMainText());
                                r5.LJFF(dIYGiftCardInfoLJIIIIZZ.getSubText());
                                IImageModel giftCellIcon = dIYGiftCardInfoLJIIIIZZ.getGiftCellIcon();
                                if (giftCellIcon != null && (urls = giftCellIcon.getUrls()) != null) {
                                    str2 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urls);
                                } else {
                                    str2 = null;
                                }
                                r5.LIZIZ(str2);
                                if (dIYGiftCardInfoLJIIIIZZ instanceof DIYGiftCardLocalInfo) {
                                    localIconBitmap = ((DIYGiftCardLocalInfo) dIYGiftCardInfoLJIIIIZZ).getLocalIconBitmap();
                                } else {
                                    localIconBitmap = null;
                                }
                                r5.LIZJ(localIconBitmap);
                                r5.LJI(Long.valueOf(dIYGiftCardInfoLJIIIIZZ.getTotalDiamonds()));
                                r5.LIZ(dIYGiftCardInfoLJIIIIZZ.getCardName());
                                ArrayList<PluginInfo> arrayListLJFF = C1651930syq.LJFF(dIYGiftCardInfoLJIIIIZZ);
                                if (!arrayListLJFF.isEmpty()) {
                                    arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayListLJFF, 10));
                                    Iterator<PluginInfo> it = arrayListLJFF.iterator();
                                    while (it.hasNext()) {
                                        PluginInfo next = it.next();
                                        ?? r22 = new Object() { // from class: X.0t8v

                                            @SerializedName("pluginId")
                                            public Number LIZ;

                                            @SerializedName("itemPotentialValueHint")
                                            public String LIZIZ;

                                            public final void LIZ(String str4) {
                                                this.LIZIZ = str4;
                                            }

                                            public final void LIZIZ(Number number) {
                                                this.LIZ = number;
                                            }
                                        };
                                        r22.LIZIZ(Long.valueOf(next.getPluginId()));
                                        r22.LIZ(GsonProtectorUtils.toJson(C0E5W.LIZJ, next.getItemPotentialValueHint()));
                                        arrayList.add(r22);
                                    }
                                }
                                r5.LJ(arrayList);
                                c1652480szj = r5;
                            }
                            r6.LIZLLL(c1652480szj);
                            c1652280szP = r6;
                        }
                        liveGetSelectGiftInfoResultModel.LIZIZ(c1652280szP);
                        finishWithResult(liveGetSelectGiftInfoResultModel);
                    }
                };
            }
        }));
    }

    public C1645520soV(GiftScope giftScope, DataCenter dataCenter) {
        this.a = giftScope;
        this.b = dataCenter;
    }
}
