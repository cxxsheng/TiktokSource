package X;

import com.bytedance.android.annie.api.bridge.IJSBridgeManager;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.profit.privilege.ProfitCheckConfig;
import com.bytedance.android.live.profit.privilege.model.ProfitCheckType;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONObject;

/* renamed from: X.0mtu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1418230mtu implements InterfaceC1417900mtN, C07VH {
    public final C17AI a;
    public Disposable b;

    @Override // X.C07VH
    public final void onStart() {
        this.b = this.a.qk(this);
    }

    @Override // X.C07VH
    public final void onStop() {
        Disposable disposable = this.b;
        if (disposable == null) {
            Intrinsics.throwUninitializedPropertyAccessException("disposable");
            disposable = null;
        }
        disposable.dispose();
    }

    @Override // X.InterfaceC1417910mtO
    public final Map<String, InterfaceC1418390muA<Object, ?>> LIZ(IJSBridgeManager iJSBridgeManager) {
        return C1417660msz.LIZ(iJSBridgeManager);
    }

    @Override // X.InterfaceC1417910mtO
    public final Map<String, BaseStatelessMethod<Object, ?>> LIZIZ(IJSBridgeManager iJSBridgeManager) {
        return C1417660msz.LIZIZ(iJSBridgeManager);
    }

    public C1418230mtu(C17AI hybridService) {
        Intrinsics.checkNotNullParameter(hybridService, "hybridService");
        this.a = hybridService;
    }

    @Override // X.InterfaceC1417900mtN
    public final Map<String, BaseStatelessMethod<?, ?>> LIZJ(IJSBridgeManager manager) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        return MapsKt__MapsKt.emptyMap();
    }

    @Override // X.InterfaceC1417900mtN
    public final Map<String, BaseStatefulMethod.Provider> LIZLLL(IJSBridgeManager manager) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        return MapsKt__MapsKt.mapOf(TuplesKt.to("reportProfitCheckTaskData", new BaseStatefulMethod.Provider() { // from class: X.0mtv
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new AbstractC1410280mh5<C1420610mxk, Object>() { // from class: X.0mxi
                    public final Map<String, Object> LJIIIIZZ(String str) {
                        try {
                            Map<String, Object> mutableMap = MapsKt__MapsKt.toMutableMap(C784530UjI.LIZ(new JSONObject(str)));
                            mutableMap.remove("room_id");
                            mutableMap.remove("roomId");
                            mutableMap.remove("user_id");
                            mutableMap.remove("userId");
                            return mutableMap;
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.l.pro9.pro57.j.rep26", "patad", "java/lang/Exception", ProfileManager.VERSION);
                            finishWithFailure();
                            return null;
                        }
                    }

                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                    public final void invoke(Object obj, CallContext context) {
                        String strLIZLLL;
                        Map<String, ? extends Object> mutableMap;
                        String strLJ;
                        Map<String, ? extends Object> mapLJIIIIZZ;
                        String strLIZ;
                        Map<String, ? extends Object> mapLJIIIIZZ2;
                        String strLIZJ;
                        Map<String, ? extends Object> mapLJIIIIZZ3;
                        String strLJI;
                        Map<String, ? extends Object> mapLJIIIIZZ4;
                        String strLJFF;
                        Map<String, ? extends Object> mapLJIIIIZZ5;
                        String strLIZIZ;
                        Map<String, ? extends Object> mapLJIIIIZZ6;
                        C1420610mxk params = (C1420610mxk) obj;
                        Intrinsics.checkNotNullParameter(params, "params");
                        Intrinsics.checkNotNullParameter(context, "context");
                        C1420600mxj c1420600mxjLIZ = params.LIZ();
                        if (c1420600mxjLIZ != null && (strLIZIZ = c1420600mxjLIZ.LIZIZ()) != null && (mapLJIIIIZZ6 = LJIIIIZZ(strLIZIZ)) != null) {
                            ((InterfaceC1413680mmZ) C1486650ogG.LIZJ(InterfaceC1413680mmZ.class)).z(ProfitCheckType.EXHIBITION_INFO, mapLJIIIIZZ6, null);
                        }
                        C1420600mxj c1420600mxjLIZ2 = params.LIZ();
                        if (c1420600mxjLIZ2 != null && (strLJFF = c1420600mxjLIZ2.LJFF()) != null && (mapLJIIIIZZ5 = LJIIIIZZ(strLJFF)) != null) {
                            ((InterfaceC1413680mmZ) C1486650ogG.LIZJ(InterfaceC1413680mmZ.class)).z(ProfitCheckType.GRADE_LEVEL, mapLJIIIIZZ5, null);
                        }
                        C1420600mxj c1420600mxjLIZ3 = params.LIZ();
                        if (c1420600mxjLIZ3 != null && (strLJI = c1420600mxjLIZ3.LJI()) != null && (mapLJIIIIZZ4 = LJIIIIZZ(strLJI)) != null) {
                            ((InterfaceC1413680mmZ) C1486650ogG.LIZJ(InterfaceC1413680mmZ.class)).z(ProfitCheckType.WISH_LIST, mapLJIIIIZZ4, null);
                        }
                        C1420600mxj c1420600mxjLIZ4 = params.LIZ();
                        if (c1420600mxjLIZ4 != null && (strLIZJ = c1420600mxjLIZ4.LIZJ()) != null && (mapLJIIIIZZ3 = LJIIIIZZ(strLIZJ)) != null) {
                            ((InterfaceC1413680mmZ) C1486650ogG.LIZJ(InterfaceC1413680mmZ.class)).z(ProfitCheckType.FANS_CLUB_PAGE, mapLJIIIIZZ3, null);
                        }
                        C1420600mxj c1420600mxjLIZ5 = params.LIZ();
                        if (c1420600mxjLIZ5 != null && (strLIZ = c1420600mxjLIZ5.LIZ()) != null && (mapLJIIIIZZ2 = LJIIIIZZ(strLIZ)) != null) {
                            ((InterfaceC1413680mmZ) C1486650ogG.LIZJ(InterfaceC1413680mmZ.class)).z(ProfitCheckType.AUDIENCE_RANK_LIST, mapLJIIIIZZ2, null);
                        }
                        C1420600mxj c1420600mxjLIZ6 = params.LIZ();
                        if (c1420600mxjLIZ6 != null && (strLJ = c1420600mxjLIZ6.LJ()) != null && (mapLJIIIIZZ = LJIIIIZZ(strLJ)) != null) {
                            ((InterfaceC1413680mmZ) C1486650ogG.LIZJ(InterfaceC1413680mmZ.class)).z(ProfitCheckType.LINK_MIC_CONTRIBUTE_RANK_LIST, mapLJIIIIZZ, null);
                        }
                        C1420600mxj c1420600mxjLIZ7 = params.LIZ();
                        if (c1420600mxjLIZ7 != null && (strLIZLLL = c1420600mxjLIZ7.LIZLLL()) != null) {
                            try {
                                Map<String, Object> mapLJIIIIZZ7 = LJIIIIZZ(strLIZLLL);
                                if (mapLJIIIIZZ7 != null && (mutableMap = MapsKt__MapsKt.toMutableMap(mapLJIIIIZZ7)) != null) {
                                    String strValueOf = String.valueOf(mutableMap.remove("EventName"));
                                    long j = Long.parseLong(String.valueOf(mutableMap.remove("OriginType")));
                                    InterfaceC1413680mmZ interfaceC1413680mmZ = (InterfaceC1413680mmZ) C1486650ogG.LIZJ(InterfaceC1413680mmZ.class);
                                    ProfitCheckType profitCheckType = ProfitCheckType.GENERAL_TASK;
                                    profitCheckType.setTypeName(strValueOf);
                                    profitCheckType.setIndex(j);
                                    interfaceC1413680mmZ.z(profitCheckType, mutableMap, null);
                                }
                                Result.m1866constructorimpl(Unit.INSTANCE);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.a.l.pro9.pro57.j.rep26", "rgenta", "java/lang/Throwable", ProfileManager.VERSION);
                                Result.m1866constructorimpl(ResultKt.createFailure(th));
                            }
                        }
                        finishWithSuccess();
                    }
                };
            }
        }), TuplesKt.to("getProfitReportConfig", new BaseStatefulMethod.Provider() { // from class: X.0mmY
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new AbstractC1410270mh4<C1413030mlW, Object>() { // from class: X.0mmX
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                    public final void invoke(Object obj, CallContext context) {
                        C1413030mlW params = (C1413030mlW) obj;
                        Intrinsics.checkNotNullParameter(params, "params");
                        Intrinsics.checkNotNullParameter(context, "context");
                        if (params.LIZ() == null) {
                            finishWithFailure();
                        }
                        try {
                            ProfitCheckConfig profitCheckConfig = (ProfitCheckConfig) GsonHelper.get().fromJson(params.LIZ(), ProfitCheckConfig.class);
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            linkedHashMap.put("trace_id", String.valueOf(System.currentTimeMillis() + Random.Default.nextLong()));
                            InterfaceC1413680mmZ interfaceC1413680mmZ = (InterfaceC1413680mmZ) C1486650ogG.LIZJ(InterfaceC1413680mmZ.class);
                            Intrinsics.checkNotNull(profitCheckConfig);
                            interfaceC1413680mmZ.LLLI(linkedHashMap, profitCheckConfig);
                            finishWithSuccess();
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.l.pro9.pro57.j.get34", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                            finishWithFailure();
                        }
                    }
                };
            }
        }), TuplesKt.to("live.reenterRoom", new BaseStatefulMethod.Provider() { // from class: X.0mtw
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new AbstractC1410150mgs<C1419610mw8, Object>() { // from class: X.0mw7
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                    public final void invoke(Object obj, CallContext context) {
                        long jLongValue;
                        Long longOrNull;
                        C1419610mw8 params = (C1419610mw8) obj;
                        Intrinsics.checkNotNullParameter(params, "params");
                        Intrinsics.checkNotNullParameter(context, "context");
                        try {
                            String idString = ((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).getCurrentUser().getIdString();
                            String strLJ = params.LJ();
                            if (strLJ != null && C1419620mw9.LIZ(strLJ)) {
                                PluginProperty<Map<String, String>> pluginProperty = LivePluginProperties.LIVE_PRIVILEGE_TOAST_TEXT;
                                Map<String, String> mapLIZ = pluginProperty.LIZ();
                                Intrinsics.checkNotNull(mapLIZ);
                                mapLIZ.put(idString, strLJ);
                                C289910BHu.LJ(pluginProperty, mapLIZ);
                            }
                            InterfaceC1635730sYi interfaceC1635730sYiLJIIIIZZ = C1635900sYz.LJIIIIZZ();
                            if (interfaceC1635730sYiLJIIIIZZ != null) {
                                String strLIZIZ = params.LIZIZ();
                                if (strLIZIZ != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(strLIZIZ)) != null) {
                                    jLongValue = longOrNull.longValue();
                                } else {
                                    jLongValue = 0;
                                }
                                String strLIZLLL = params.LIZLLL();
                                String strLIZJ = params.LIZJ();
                                if (strLIZJ == null) {
                                    strLIZJ = C1419670mwE.LIZIZ(R.string.__res_0x7f11ac92, new Object[0]);
                                }
                                interfaceC1635730sYiLJIIIIZZ.Rk1(jLongValue, strLIZLLL, strLIZJ, params.LIZ());
                            }
                            finishWithSuccess();
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.l.pro9.pro57.j.ReEnterRoomMethod", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                            finishWithFailure();
                        }
                    }
                };
            }
        }));
    }
}
