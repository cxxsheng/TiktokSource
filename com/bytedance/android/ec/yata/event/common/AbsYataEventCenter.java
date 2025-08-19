package com.bytedance.android.ec.yata.event.common;

import X.C0E64;
import X.C0E6Y;
import X.C1GLU;
import X.C363060E5d;
import X.C363340E6f;
import X.C363390E6k;
import X.C363660E7l;
import X.InterfaceC20318814Vr;
import X.InterfaceC20326114Ym;
import X.InterfaceC352200Dkd;
import X.InterfaceC353190DmE;
import X.InterfaceC357650DtQ;
import com.bytedance.android.ec.yata.common.biz.IYaTaInstance;
import com.bytedance.android.ec.yata.common.biz.ability.YataBtmChain;
import com.bytedance.android.ec.yata.common.error.YataErrorManager;
import com.bytedance.android.ec.yata.common.expr.IExprFunctionAbility;
import com.bytedance.android.ec.yata.common.expr.IYataExprFunction;
import com.bytedance.android.ec.yata.common.expr.YataExprResult;
import com.bytedance.android.ec.yata.common.log.YaTaLog;
import com.bytedance.android.ec.yata.common.patch.PatchInfo;
import com.bytedance.android.ec.yata.common.protocol.Strategy;
import com.bytedance.android.ec.yata.common.protocol.YataProtocol;
import com.bytedance.android.ec.yata.common.protocol.data.NodeData;
import com.bytedance.android.ec.yata.event.ability.adjust.AdjustEventSubscribe;
import com.bytedance.android.ec.yata.event.ability.adjust.AdjustExprEventSubscribe;
import com.bytedance.android.ec.yata.event.ability.confirm.ConfirmEventSubscribe;
import com.bytedance.android.ec.yata.event.ability.protocol.ApplyProtocolEventSubscribe;
import com.bytedance.android.ec.yata.event.ability.request.RequestEventSubscribe;
import com.bytedance.android.ec.yata.event.ability.toast.ToastEventSubscribe;
import com.bytedance.android.ec.yata.event.ability.tracker.TrackerEventSubscribe;
import com.bytedance.android.ec.yata.event.ability.uplink.UplinkEventSubscribe;
import com.bytedance.android.ec.yata.event.common.AbsYataEventCenter;
import com.bytedance.android.ec.yata.event.common.YataExprHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes53.dex */
public abstract class AbsYataEventCenter {
    public InterfaceC357650DtQ LIZ;
    public InterfaceC353190DmE LIZIZ;
    public final Map<String, InterfaceC352200Dkd> LIZJ = new LinkedHashMap();
    public final String LIZLLL = "localDataLock";
    public final Map<String, Object> LJ = new LinkedHashMap();
    public final ConcurrentHashMap<String, YataProtocol> LJFF = new ConcurrentHashMap<>();

    public void LIZIZ() {
    }

    public abstract IExprFunctionAbility LIZLLL();

    public abstract IYaTaInstance LJ();

    public abstract InterfaceC20326114Ym LJFF();

    public abstract C1GLU LJI();

    public abstract void LJII(C363390E6k c363390E6k);

    public abstract void LJIIIIZZ(String str, InterfaceC20318814Vr interfaceC20318814Vr);

    public abstract void LJIIJJI(C1GLU c1glu);

    public final void LJIIJ() {
        IExprFunctionAbility iExprFunctionAbilityLIZLLL = LIZLLL();
        iExprFunctionAbilityLIZLLL.register("yataReduce", new YataReduceExprFunction(LJ(), new ALambdaS838S0100000_7(this, 95)));
        iExprFunctionAbilityLIZLLL.register("getAllNodes", new GetAllNodesExprFunction(LJ()));
        final IYaTaInstance iYaTaInstanceLJ = LJ();
        iExprFunctionAbilityLIZLLL.register("getNodesByNodeName", new IYataExprFunction(iYaTaInstanceLJ) { // from class: X.0E6g
            public final IYaTaInstance LIZ;

            {
                this.LIZ = iYaTaInstanceLJ;
            }

            @Override // com.bytedance.android.ec.yata.common.expr.IYataExprFunction
            public final Object execute(List<? extends Object> list) {
                Object objFirstOrNull;
                Object obj = null;
                if (list != null) {
                    objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull(list);
                } else {
                    objFirstOrNull = null;
                }
                if (objFirstOrNull instanceof String) {
                    obj = objFirstOrNull;
                }
                String str = (String) obj;
                if (str != null && !StringsKt__StringsKt.isBlank(str)) {
                    List<C0E6Y> listLJIJ = this.LIZ.LJIJ(str);
                    if (listLJIJ == null) {
                        listLJIJ = CollectionsKt__CollectionsKt.emptyList();
                    }
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJIJ, 10));
                    Iterator<T> it = listLJIJ.iterator();
                    while (it.hasNext()) {
                        arrayList.add(C363380E6j.LIZ((C0E6Y) it.next()));
                    }
                    return arrayList;
                }
                return CollectionsKt__CollectionsKt.emptyList();
            }
        });
        iExprFunctionAbilityLIZLLL.register("getNodesByExpr", new GetNodesByExprExprFunction(LJ()));
    }

    public final void LJIIIZ() {
        LJIIIIZZ("toast", new ToastEventSubscribe(LJ()));
        LJIIIIZZ("tracker", new TrackerEventSubscribe(LJ()));
        final IYaTaInstance iYaTaInstanceLJ = LJ();
        LJIIIIZZ("openSchema", new C0E64(iYaTaInstanceLJ) { // from class: X.0E6d
            public final IYaTaInstance LIZ;

            @Override // X.C0E64, X.InterfaceC20318814Vr
            public final C363730E7s LIZ() {
                return new C363730E7s(true, CollectionsKt__CollectionsJVMKt.listOf("bcm"));
            }

            {
                this.LIZ = iYaTaInstanceLJ;
            }

            @Override // X.C0E64
            public final C0E66 LIZJ(C0E62 c0e62) {
                boolean z;
                YaTaLog.INSTANCE.d("openSchema_OpenSchemaEventSubscribe", AFLambdaS303S0000000_7.get$arr$(186));
                Map<String, Object> mapLJJII = c0e62.LJJII();
                if (mapLJJII != null && !mapLJJII.isEmpty()) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    YaTaLog.LIZJ("openSchema_OpenSchemaEventSubscribe", AFLambdaS303S0000000_7.get$arr$(187));
                    YataErrorManager yataErrorManagerLIZLLL = this.LIZ.LIZLLL();
                    C363660E7l c363660E7lLIZLLL = C363640E7j.LIZLLL();
                    c363660E7lLIZLLL.LIZ("openSchema_mis_fields");
                    C363340E6f.LIZ(c363660E7lLIZLLL, c0e62);
                    c363660E7lLIZLLL.LJIIIZ = true;
                    c363660E7lLIZLLL.LJIIJ = "openSchema_mis_fields";
                    yataErrorManagerLIZLLL.LIZIZ(c363660E7lLIZLLL);
                    return C0E67.LIZIZ(false, false, "openSchema_mis_fields", null, 59);
                }
                Object obj = mapLJJII.get("schema");
                if (!(obj instanceof String)) {
                    obj = null;
                }
                String str = (String) obj;
                if (str != null && str.length() != 0) {
                    Object obj2 = mapLJJII.get("schema");
                    if (obj2 != null) {
                        String str2 = (String) obj2;
                        IYaTaInstance iYaTaInstance = this.LIZ;
                        Object obj3 = mapLJJII.get("btm");
                        if (!(obj3 instanceof String)) {
                            obj3 = null;
                        }
                        String str3 = (String) obj3;
                        if (str3 != null && str3.length() != 0) {
                            Object obj4 = mapLJJII.get("bcm");
                            if (!(obj4 instanceof Map)) {
                                obj4 = null;
                            }
                            iYaTaInstance.LJ().LJI().LIZ(iYaTaInstance.LJI(), str2, str3, (Map) obj4);
                        } else {
                            try {
                                Object obj5 = mapLJJII.get("btm_chain");
                                if (obj5 != null) {
                                    JsonElement jsonTree = C363130E5k.LIZ().toJsonTree(obj5);
                                    Intrinsics.checkExpressionValueIsNotNull(jsonTree, "YataGsonUtils.getGson().toJsonTree(fieldsBtm)");
                                    YataBtmChain btmParams = (YataBtmChain) C363130E5k.LIZ().fromJson((JsonElement) jsonTree.getAsJsonObject(), YataBtmChain.class);
                                    InterfaceC357660DtR interfaceC357660DtRLIZLLL = iYaTaInstance.LJ().LIZLLL();
                                    Intrinsics.checkExpressionValueIsNotNull(btmParams, "btmParams");
                                    interfaceC357660DtRLIZLLL.LIZJ(btmParams);
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.e.y.ev.abi.openschema.OpenSchemaEventSubscribe", "handlerBtmAndBcmParams", "java/lang/Exception", ProfileManager.VERSION);
                                YataErrorManager yataErrorManagerLIZLLL2 = iYaTaInstance.LIZLLL();
                                C363660E7l c363660E7lLJ = C363640E7j.LJ();
                                c363660E7lLJ.LIZ("openSchema_btm_params_parse_error");
                                C363340E6f.LIZ(c363660E7lLJ, c0e62);
                                c363660E7lLJ.LJ(e);
                                c363660E7lLJ.LJIIIZ = true;
                                c363660E7lLJ.LJIIJ = "openSchema btm_chain解析Crash";
                                yataErrorManagerLIZLLL2.LIZIZ(c363660E7lLJ);
                            }
                            try {
                                Object obj6 = mapLJJII.get("bcm_unit_params");
                                if (obj6 != null) {
                                    if (!(obj6 instanceof Map)) {
                                        obj6 = null;
                                    }
                                    iYaTaInstance.LJ().LIZLLL().LIZIZ((Map) obj6);
                                }
                            } catch (Exception e2) {
                                CatcherTrace.reportThrowable(e2, "c.b.a.e.y.ev.abi.openschema.OpenSchemaEventSubscribe", "handlerBtmAndBcmParams", "java/lang/Exception", ProfileManager.VERSION);
                                YataErrorManager yataErrorManagerLIZLLL3 = iYaTaInstance.LIZLLL();
                                C363660E7l c363660E7lLJ2 = C363640E7j.LJ();
                                c363660E7lLJ2.LIZ("openSchema_bcm_unit_parse_error");
                                C363340E6f.LIZ(c363660E7lLJ2, c0e62);
                                c363660E7lLJ2.LJ(e2);
                                c363660E7lLJ2.LJIIIZ = true;
                                c363660E7lLJ2.LJIIJ = "openSchema bcm_unit_params解析Crash";
                                yataErrorManagerLIZLLL3.LIZIZ(c363660E7lLJ2);
                            }
                            iYaTaInstance.LJ().LJI().openSchema(iYaTaInstance.LJI(), str2);
                        }
                        return C0E67.LIZJ(false, null, null, 7);
                    }
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.String");
                }
                YaTaLog.LIZJ("openSchema_OpenSchemaEventSubscribe", AFLambdaS303S0000000_7.get$arr$(188));
                YataErrorManager yataErrorManagerLIZLLL4 = this.LIZ.LIZLLL();
                C363660E7l c363660E7lLIZLLL2 = C363640E7j.LIZLLL();
                c363660E7lLIZLLL2.LIZ("openSchema_mis_schema");
                C363340E6f.LIZ(c363660E7lLIZLLL2, c0e62);
                c363660E7lLIZLLL2.LJIIIZ = true;
                c363660E7lLIZLLL2.LJIIJ = "openSchema_mis_schema";
                yataErrorManagerLIZLLL4.LIZIZ(c363660E7lLIZLLL2);
                return C0E67.LIZIZ(false, false, "openSchema_mis_schema", null, 59);
            }
        });
        LJIIIIZZ("adjust", new AdjustEventSubscribe(LJ()));
        LJIIIIZZ("adjustExpr", new AdjustExprEventSubscribe(LJ()));
        LJIIIIZZ("uplink", new UplinkEventSubscribe(LJ()));
        LJIIIIZZ("request", new RequestEventSubscribe(LJ()));
        LJIIIIZZ("confirm", new ConfirmEventSubscribe(LJ()));
        final IYaTaInstance iYaTaInstanceLJ2 = LJ();
        LJIIIIZZ("saveProtocol", new C0E64(iYaTaInstanceLJ2) { // from class: X.0E6T
            public final IYaTaInstance LIZ;

            @Override // X.C0E64, X.InterfaceC20318814Vr
            public final C363730E7s LIZ() {
                return new C363730E7s(true, CollectionsKt__CollectionsKt.emptyList());
            }

            {
                this.LIZ = iYaTaInstanceLJ2;
            }

            @Override // X.C0E64
            public final C0E66 LIZJ(C0E62 c0e62) {
                Object obj;
                boolean z;
                YataProtocol yataProtocolLIZJ;
                Map<String, Object> mapLJJII = c0e62.LJJII();
                if (mapLJJII != null) {
                    obj = mapLJJII.get("key");
                } else {
                    obj = null;
                }
                if (!(obj instanceof String)) {
                    obj = null;
                }
                String str = (String) obj;
                if (str != null && !StringsKt__StringsKt.isBlank(str)) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    YataErrorManager yataErrorManagerLIZLLL = this.LIZ.LIZLLL();
                    C363660E7l c363660E7lLIZLLL = C363640E7j.LIZLLL();
                    c363660E7lLIZLLL.LIZ("save_protocol_miss_key");
                    C363340E6f.LIZ(c363660E7lLIZLLL, c0e62);
                    c363660E7lLIZLLL.LJIIIIZZ("key", str);
                    c363660E7lLIZLLL.LJIIIZ = true;
                    c363660E7lLIZLLL.LJIIJ = "save_protocol_miss_key";
                    yataErrorManagerLIZLLL.LIZIZ(c363660E7lLIZLLL);
                    return C0E67.LIZIZ(false, false, "save_protocol_miss_key", null, 59);
                }
                YataProtocol yataProtocolLIZIZ = this.LIZ.LJIJJ().LIZIZ();
                if (yataProtocolLIZIZ != null && (yataProtocolLIZJ = yataProtocolLIZIZ.LIZJ(1)) != null) {
                    this.LIZ.LJIIJJI().LJFF.put(str, yataProtocolLIZJ);
                    return C0E67.LIZJ(false, null, null, 7);
                }
                YataErrorManager yataErrorManagerLIZLLL2 = this.LIZ.LIZLLL();
                C363660E7l c363660E7l = new C363660E7l(2005, "EVENT_SAVE_PROTOCOL_ERROR");
                c363660E7l.LIZ("protocol_is_null");
                C363340E6f.LIZ(c363660E7l, c0e62);
                c363660E7l.LJIIIIZZ("key", str);
                c363660E7l.LJIIIZ = true;
                c363660E7l.LJIIJ = "saveProtocol  本地没有协议无法Copy";
                c363660E7l.LIZJ();
                yataErrorManagerLIZLLL2.LIZIZ(c363660E7l);
                return C0E67.LIZIZ(false, false, "protocol_is_null", null, 59);
            }
        });
        LJIIIIZZ("applyProtocol", new ApplyProtocolEventSubscribe(LJ()));
        final IYaTaInstance iYaTaInstanceLJ3 = LJ();
        LJIIIIZZ("saveLocal", new C0E64(iYaTaInstanceLJ3) { // from class: X.0E7g
            public final IYaTaInstance LIZ;

            @Override // X.C0E64, X.InterfaceC20318814Vr
            public final C363730E7s LIZ() {
                return new C363730E7s(true, CollectionsKt__CollectionsKt.emptyList());
            }

            {
                this.LIZ = iYaTaInstanceLJ3;
            }

            @Override // X.C0E64
            public final C0E66 LIZJ(C0E62 c0e62) {
                Object obj;
                boolean z;
                ArrayList arrayList;
                String message;
                C363660E7l c363660E7l;
                Map<String, Object> mapLJJII = c0e62.LJJII();
                if (mapLJJII != null) {
                    obj = mapLJJII.get("update_list");
                } else {
                    obj = null;
                }
                if (!(obj instanceof List)) {
                    obj = null;
                }
                List<Map> list = (List) obj;
                if (list != null && !list.isEmpty()) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    return C0E67.LIZJ(false, null, null, 7);
                }
                Map<String, Object> mapLJIIJ = this.LIZ.LJIIJ();
                Map<String, Object> mapLJ = c0e62.LJ();
                for (Map map : list) {
                    IYaTaInstance iYaTaInstance = this.LIZ;
                    Object obj2 = map.get("filter");
                    if (!(obj2 instanceof List)) {
                        obj2 = null;
                    }
                    C2406171J1g c2406171J1gLIZ = YataExprHelper.LIZ(iYaTaInstance, c0e62, (List) obj2, mapLJ);
                    if (c2406171J1gLIZ.LIZ) {
                        return C0E67.LIZIZ(false, false, c2406171J1gLIZ.LIZIZ, null, 59);
                    }
                    if (c2406171J1gLIZ.LIZJ) {
                        Object obj3 = map.get("operations");
                        if (!(obj3 instanceof List)) {
                            obj3 = null;
                        }
                        List<Map> list2 = (List) obj3;
                        if (list2 != null) {
                            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                            for (Map map2 : list2) {
                                PatchInfo patchInfo = new PatchInfo();
                                patchInfo.putAll(map2);
                                arrayList.add(patchInfo);
                            }
                        } else {
                            arrayList = null;
                        }
                        C363650E7k c363650E7kLIZ = new C363620E7h(this.LIZ.LJIIJJI().LIZLLL(), arrayList, mapLJIIJ, mapLJ).LIZ();
                        if (c363650E7kLIZ.LIZ) {
                            mapLJIIJ = c363650E7kLIZ.LIZIZ;
                            if (mapLJIIJ == null) {
                                mapLJIIJ = MapsKt__MapsKt.emptyMap();
                            }
                        } else {
                            YataExprResult yataExprResult = c363650E7kLIZ.LIZJ;
                            if (yataExprResult != null) {
                                YataErrorManager yataErrorManagerLIZLLL = this.LIZ.LIZLLL();
                                C363660E7l c363660E7lLJI = C363640E7j.LJI();
                                c363660E7lLJI.LIZ("saveLocal_value_expr_error");
                                C363340E6f.LIZ(c363660E7lLJI, c0e62);
                                c363660E7lLJI.LJFF(yataExprResult);
                                c363660E7lLJI.LJIIIZ = true;
                                c363660E7lLJI.LJIIJ = "saveLocal表达式执行异常";
                                yataErrorManagerLIZLLL.LIZIZ(c363660E7lLJI);
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("表达式异常 expr=");
                                sb.append(yataExprResult.LIZLLL);
                                sb.append("  errorMsg=");
                                Throwable th = yataExprResult.LJ;
                                if (th != null) {
                                    message = th.getMessage();
                                } else {
                                    message = null;
                                }
                                sb.append(message);
                                return C0E67.LIZIZ(false, false, StringBuilderCache.release(sb), null, 59);
                            }
                            C0E6L c0e6l = c363650E7kLIZ.LIZLLL;
                            if (c0e6l == null) {
                                continue;
                            } else {
                                if (c0e6l.LIZ) {
                                    if (c0e6l.LJI) {
                                        c363660E7l = C363640E7j.LJ();
                                        c363660E7l.LIZ("saveLocal_patch_crash");
                                        c363660E7l.LIZJ();
                                    } else {
                                        c363660E7l = new C363660E7l(2009, "EVENT_SAVE_LOCAL_ERROR");
                                        c363660E7l.LIZ("saveLocal_patch_error");
                                    }
                                    YataErrorManager yataErrorManagerLIZLLL2 = this.LIZ.LIZLLL();
                                    c363660E7l.LJIIIZ(c0e6l.LJFF);
                                    C363340E6f.LIZ(c363660E7l, c0e62);
                                    c363660E7l.LJIIIIZZ("detail", c0e6l.LJ);
                                    c363660E7l.LJIIIZ = true;
                                    c363660E7l.LJIIJ = "saveLocal执行Patch失败";
                                    yataErrorManagerLIZLLL2.LIZIZ(c363660E7l);
                                }
                                if (!c0e6l.LIZIZ) {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("patch异常 ");
                                    sb2.append(c0e6l.LJ);
                                    return C0E67.LIZIZ(false, false, StringBuilderCache.release(sb2), null, 59);
                                }
                            }
                        }
                    }
                }
                AbsYataEventCenter absYataEventCenterLJIIJJI = this.LIZ.LJIIJJI();
                synchronized (absYataEventCenterLJIIJJI.LIZLLL) {
                    ((LinkedHashMap) absYataEventCenterLJIIJJI.LJ).clear();
                    absYataEventCenterLJIIJJI.LJ.putAll(mapLJIIJ);
                }
                return C0E67.LIZJ(false, null, null, 7);
            }
        });
    }

    public final void LIZJ(Strategy strategy) {
        YaTaLog.INSTANCE.d("AbsYataEventCenter", new ALambdaS838S0100000_7(strategy, 94));
        if (Intrinsics.areEqual(strategy, Strategy.Adjust.INSTANCE)) {
            return;
        }
        LJ().LJIJI(new ALambdaS891S0100000_7(this, 43));
    }

    public final void LIZ(C363660E7l c363660E7l, C363390E6k c363390E6k) {
        boolean z;
        Map<String, List<C363060E5d>> mapLJII;
        List<C363060E5d> list;
        String str = c363390E6k.LIZLLL;
        if (Intrinsics.areEqual(str, "__SLC_UNKNOWN__")) {
            return;
        }
        boolean z2 = false;
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            YataErrorManager yataErrorManagerLIZLLL = LJ().LIZLLL();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(c363390E6k.LJFF);
            sb.append('_');
            sb.append(c363390E6k.LJI);
            sb.append(":trigger_null_or_empty");
            c363660E7l.LIZ(StringBuilderCache.release(sb));
            C363340E6f.LIZIZ(c363660E7l, c363390E6k);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(c363390E6k.LJFF);
            sb2.append('_');
            sb2.append(c363390E6k.LJI);
            sb2.append(":trigger_null_or_empty");
            String strRelease = StringBuilderCache.release(sb2);
            c363660E7l.LJIIIZ = true;
            c363660E7l.LJIIJ = strRelease;
            yataErrorManagerLIZLLL.LIZIZ(c363660E7l);
            return;
        }
        String str2 = c363390E6k.LIZJ;
        if (str2 != null && str2.length() != 0) {
            String str3 = c363390E6k.LIZJ;
            if (str3 == null || str3.length() == 0) {
                z2 = true;
            }
            C0E6Y c0e6yLJIIZILJ = null;
            if (!z2) {
                c0e6yLJIIZILJ = c363390E6k.LIZ.LJIIZILJ(c363390E6k.LIZJ);
            }
            if (c0e6yLJIIZILJ == null) {
                if (!Intrinsics.areEqual(c363390E6k.LJFF, "slice_on_exposure") && !Intrinsics.areEqual(str, "AutoExposure")) {
                    YataErrorManager yataErrorManagerLIZLLL2 = LJ().LIZLLL();
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(c363390E6k.LJFF);
                    sb3.append('_');
                    sb3.append(c363390E6k.LJI);
                    sb3.append(":render_node_null");
                    c363660E7l.LIZ(StringBuilderCache.release(sb3));
                    C363340E6f.LIZIZ(c363660E7l, c363390E6k);
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("节点");
                    sb4.append(c363390E6k.LIZJ);
                    sb4.append("不存在");
                    String strRelease2 = StringBuilderCache.release(sb4);
                    c363660E7l.LJIIIZ = true;
                    c363660E7l.LJIIJ = strRelease2;
                    c363660E7l.LJIIL = true;
                    c363660E7l.LJIILIIL = 500L;
                    yataErrorManagerLIZLLL2.LIZIZ(c363660E7l);
                    return;
                }
                return;
            }
            if (!Intrinsics.areEqual(c363390E6k.LJFF, "slice_on_exposure")) {
                NodeData nodeData = c0e6yLJIIZILJ.getNodeInfo().getNodeData();
                if (nodeData != null && (mapLJII = nodeData.LJII()) != null && (list = mapLJII.get(str)) != null) {
                    list.isEmpty();
                    return;
                }
                YataErrorManager yataErrorManagerLIZLLL3 = LJ().LIZLLL();
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append(c363390E6k.LJFF);
                sb5.append('_');
                sb5.append(c363390E6k.LJI);
                sb5.append(":event_list_null");
                c363660E7l.LIZ(StringBuilderCache.release(sb5));
                C363340E6f.LIZIZ(c363660E7l, c363390E6k);
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("事件链");
                sb6.append(str);
                sb6.append("不存在");
                String strRelease3 = StringBuilderCache.release(sb6);
                c363660E7l.LJIIIZ = true;
                c363660E7l.LJIIJ = strRelease3;
                yataErrorManagerLIZLLL3.LIZIZ(c363660E7l);
                return;
            }
            return;
        }
        YataErrorManager yataErrorManagerLIZLLL4 = LJ().LIZLLL();
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append(c363390E6k.LJFF);
        sb7.append('_');
        sb7.append(c363390E6k.LJI);
        sb7.append(":node_key_empty");
        c363660E7l.LIZ(StringBuilderCache.release(sb7));
        C363340E6f.LIZIZ(c363660E7l, c363390E6k);
        c363660E7l.LJIIIZ = true;
        c363660E7l.LJIIJ = "节点key参数为空";
        yataErrorManagerLIZLLL4.LIZIZ(c363660E7l);
    }
}
