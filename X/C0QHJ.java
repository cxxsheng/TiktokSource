package X;

import Y.AConsumerS102S0100000_15;
import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.base.SetEffectEnableResultModel;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.revlink.api.ILinkService;
import com.bytedance.android.livesdk.gift.platform.core.GiftContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS140S1100000_15;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0QHJ, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0QHJ extends C0QHO<C0QHQ, SetEffectEnableResultModel> {
    public final C17AI a = (C17AI) C1486800ogV.LIZ(C17AI.class);
    public final CompositeDisposable b = new CompositeDisposable();
    public final C0QHW c = new InterfaceC906470ZaU() { // from class: X.0QHW
        @Override // X.InterfaceC906470ZaU
        public final void onResult(int i) {
        }
    };

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
        this.b.dispose();
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onDestroy() {
        super.onDestroy();
        this.b.dispose();
    }

    public final void LJIIIIZZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fail: ");
        sb.append(str);
        C21223317um.LIZJ(4, "SetEffectEnableMethod", StringBuilderCache.release(sb), null);
        SetEffectEnableResultModel setEffectEnableResultModel = new SetEffectEnableResultModel();
        setEffectEnableResultModel.LIZ(SetEffectEnableResultModel.Code.Failed);
        setEffectEnableResultModel.LIZJ(str);
        finishWithResult(setEffectEnableResultModel);
    }

    public final void LJIIIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("finish: ");
        sb.append(str);
        C21223317um.LIZLLL("SetEffectEnableMethod", StringBuilderCache.release(sb));
        SetEffectEnableResultModel setEffectEnableResultModel = new SetEffectEnableResultModel();
        setEffectEnableResultModel.LIZ(SetEffectEnableResultModel.Code.Success);
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("message", str);
        setEffectEnableResultModel.LIZIZ(jsonObject);
        finishWithResult(setEffectEnableResultModel);
    }

    public final void LJIIL(C0QHQ params) {
        String strLIZIZ;
        InterfaceC1162204Zt<C0QGH> interfaceC1162204ZtPl1;
        final C0QGH value;
        String strLIZIZ2;
        boolean zAreEqual;
        Intrinsics.checkNotNullParameter(params, "params");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setUpNew, enable = ");
        sb.append(params.LIZ());
        sb.append(", scene = ");
        C0QHS c0qhsLIZIZ = params.LIZIZ();
        Integer numLIZJ = null;
        if (c0qhsLIZIZ != null) {
            strLIZIZ = c0qhsLIZIZ.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        sb.append(strLIZIZ);
        C21223317um.LIZLLL("SetEffectEnableMethod", StringBuilderCache.release(sb));
        GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
        if (giftContextLIZIZ != null && (interfaceC1162204ZtPl1 = giftContextLIZIZ.pl1()) != null && (value = interfaceC1162204ZtPl1.getValue()) != null) {
            final boolean zLJI = C908410Zdc.LJI();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("isLiveCore = ");
            sb2.append(zLJI);
            C21223317um.LIZ("SetEffectEnableMethod", StringBuilderCache.release(sb2));
            if (zLJI) {
                InterfaceC20989816yD liveCore = ((ILinkService) C1486800ogV.LIZ(ILinkService.class)).getLiveCore();
                if (liveCore == null) {
                    LJIIIIZZ("liveCore is null");
                    return;
                }
                value.LJ(new C20993716yq(liveCore));
            }
            C0QHS c0qhsLIZIZ2 = params.LIZIZ();
            if (c0qhsLIZIZ2 == null || (strLIZIZ2 = c0qhsLIZIZ2.LIZIZ()) == null) {
                strLIZIZ2 = "";
            }
            C0QHS c0qhsLIZIZ3 = params.LIZIZ();
            if (c0qhsLIZIZ3 != null) {
                numLIZJ = c0qhsLIZIZ3.LIZJ();
            }
            Boolean boolLIZ = params.LIZ();
            Boolean bool = Boolean.TRUE;
            boolean zAreEqual2 = false;
            if (Intrinsics.areEqual(boolLIZ, bool)) {
                value.LJII(true, new InterfaceC671950QHe() { // from class: X.0QHU
                    @Override // X.InterfaceC671950QHe
                    public final void onMessageReceived(int i, long j, long j2, String str) {
                        this.LIZ.LJIIJ(i, j, j2, str);
                    }
                }, new InterfaceC907490Zc8() { // from class: X.0QHK
                    @Override // X.InterfaceC907490Zc8
                    public final void onResult(int i) throws JSONException {
                        Map<String, C0QHT> mapJj0;
                        Pair<Integer, Integer> pair;
                        C0QHP linkRegionService = ((ILinkService) C1486650ogG.LIZJ(ILinkService.class)).getLinkRegionService();
                        if (zLJI) {
                            if (linkRegionService == null || (pair = linkRegionService.lg()) == null) {
                                pair = new Pair<>(0, 0);
                            }
                            value.LJI(pair.getFirst().intValue(), pair.getSecond().intValue(), zLJI);
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("setMixOutput, surfaceSize = ");
                            sb3.append(pair);
                            C21223317um.LIZ("SetEffectEnableMethod", StringBuilderCache.release(sb3));
                        }
                        if (linkRegionService != null) {
                            mapJj0 = linkRegionService.jj0();
                        } else {
                            mapJj0 = null;
                        }
                        JSONObject jSONObject = new JSONObject();
                        JSONArray jSONArray = new JSONArray();
                        if (mapJj0 != null) {
                            for (Map.Entry<String, C0QHT> entry : mapJj0.entrySet()) {
                                JSONObject jSONObject2 = new JSONObject();
                                jSONObject2.put("areaKey", entry.getValue().LIZ);
                                jSONObject2.put("x", Float.valueOf(entry.getValue().LIZIZ));
                                jSONObject2.put("y", Float.valueOf(entry.getValue().LIZJ));
                                jSONObject2.put("w", Float.valueOf(entry.getValue().LIZLLL));
                                jSONObject2.put("h", Float.valueOf(entry.getValue().LJ));
                                jSONArray.put(jSONObject2);
                            }
                        }
                        jSONObject.put("LiveGrids", jSONArray);
                        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("renderCache = ");
                        sb4.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                        C21223317um.LIZ("SetEffectEnableMethod", StringBuilderCache.release(sb4));
                        value.LJIIJJI(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, zLJI);
                        if (i == 0) {
                            C0QHJ c0qhj = this;
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("enable success, callback result = ");
                            sb5.append(i);
                            c0qhj.LJIIIZ(StringBuilderCache.release(sb5));
                            return;
                        }
                        C0QHJ c0qhj2 = this;
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append("enable failure, callback result = ");
                        sb6.append(i);
                        c0qhj2.LJIIIIZZ(StringBuilderCache.release(sb6));
                    }
                }, zLJI, strLIZIZ2, false);
                LJIILIIL(this, "giftRenderFilter.setEnable");
            } else {
                InterfaceC907490Zc8 interfaceC907490Zc8 = new InterfaceC907490Zc8() { // from class: X.0QHR
                    @Override // X.InterfaceC907490Zc8
                    public final void onResult(int i) {
                        C0QHJ c0qhj = this.LIZ;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("disable success, callback result = ");
                        sb3.append(i);
                        c0qhj.LJIIIZ(StringBuilderCache.release(sb3));
                    }
                };
                C0QHS c0qhsLIZIZ4 = params.LIZIZ();
                if (c0qhsLIZIZ4 != null) {
                    zAreEqual = Intrinsics.areEqual(c0qhsLIZIZ4.LIZ(), bool);
                } else {
                    zAreEqual = false;
                }
                value.LJII(false, null, interfaceC907490Zc8, zLJI, strLIZIZ2, zAreEqual);
                LJIILIIL(this, "giftRenderFilter.setEnable");
            }
            if (numLIZJ != null && numLIZJ.intValue() != 0) {
                boolean z = true;
                if (numLIZJ.intValue() != 1) {
                    z = false;
                }
                C0QHS c0qhsLIZIZ5 = params.LIZIZ();
                if (c0qhsLIZIZ5 != null) {
                    zAreEqual2 = Intrinsics.areEqual(c0qhsLIZIZ5.LIZ(), bool);
                }
                value.LJIIIZ(strLIZIZ2, z, zLJI, zAreEqual2);
                return;
            }
            return;
        }
        LJIIIIZZ("giftRenderFilter is null");
    }

    public final void LJIIJJI(C0QHQ params) {
        String strLIZIZ;
        final String strLIZIZ2;
        Integer numLIZJ;
        boolean zAreEqual;
        GiftContext giftContextLIZIZ;
        InterfaceC1162204Zt<C0QGH> interfaceC1162204ZtPl1;
        C0QGH value;
        GiftContext giftContextLIZIZ2;
        InterfaceC1702306eo<Map<String, CopyOnWriteArrayList<String>>> interfaceC1702306eoYl1;
        Map<String, CopyOnWriteArrayList<String>> value2;
        CopyOnWriteArrayList<String> copyOnWriteArrayList;
        InterfaceC1702306eo<Map<String, CopyOnWriteArrayList<String>>> interfaceC1702306eoYl12;
        Map<String, CopyOnWriteArrayList<String>> value3;
        CopyOnWriteArrayList<String> copyOnWriteArrayList2;
        String[] strArr;
        InterfaceC1162204Zt<C0QGH> interfaceC1162204ZtPl12;
        Intrinsics.checkNotNullParameter(params, "params");
        boolean zLJ = C908410Zdc.LJ();
        boolean zLJI = C908410Zdc.LJI();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setUp, enable = ");
        sb.append(params.LIZ());
        sb.append(", scene = ");
        C0QHS c0qhsLIZIZ = params.LIZIZ();
        C0QGH value4 = null;
        if (c0qhsLIZIZ != null) {
            strLIZIZ = c0qhsLIZIZ.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        sb.append(strLIZIZ);
        sb.append(", isInit = ");
        sb.append(zLJ);
        sb.append(", isLiveCore = ");
        sb.append(zLJI);
        C21223317um.LIZLLL("SetEffectEnableMethod", StringBuilderCache.release(sb));
        final C0QHP linkRegionService = ((ILinkService) C1486800ogV.LIZ(ILinkService.class)).getLinkRegionService();
        C0QHS c0qhsLIZIZ2 = params.LIZIZ();
        if (c0qhsLIZIZ2 == null || (strLIZIZ2 = c0qhsLIZIZ2.LIZIZ()) == null) {
            strLIZIZ2 = "";
        }
        C0QHS c0qhsLIZIZ3 = params.LIZIZ();
        if (c0qhsLIZIZ3 != null) {
            numLIZJ = c0qhsLIZIZ3.LIZJ();
        } else {
            numLIZJ = null;
        }
        C0QHS c0qhsLIZIZ4 = params.LIZIZ();
        boolean zAreEqual2 = false;
        if (c0qhsLIZIZ4 != null) {
            zAreEqual = Intrinsics.areEqual(c0qhsLIZIZ4.LIZ(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        Boolean boolLIZ = params.LIZ();
        Boolean bool = Boolean.TRUE;
        if (!Intrinsics.areEqual(boolLIZ, bool)) {
            if (zLJ && linkRegionService != null) {
                linkRegionService.M71(strLIZIZ2, false, zAreEqual);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("disable success, linkService = ");
            sb2.append(linkRegionService);
            LJIIIZ(StringBuilderCache.release(sb2));
            return;
        }
        boolean z = true;
        if (zLJ) {
            if (C908410Zdc.LIZLLL() && (giftContextLIZIZ2 = C1644670sn8.LIZIZ()) != null && (interfaceC1702306eoYl1 = giftContextLIZIZ2.yl1()) != null && (value2 = interfaceC1702306eoYl1.getValue()) != null && (copyOnWriteArrayList = value2.get(strLIZIZ2)) != null && copyOnWriteArrayList.size() > 0) {
                C21223317um.LIZ("SetEffectEnableMethod", "remove with delay");
                GiftContext giftContextLIZIZ3 = C1644670sn8.LIZIZ();
                if (giftContextLIZIZ3 != null && (interfaceC1162204ZtPl12 = giftContextLIZIZ3.pl1()) != null) {
                    value4 = interfaceC1162204ZtPl12.getValue();
                }
                if (!Intrinsics.areEqual(strLIZIZ2, "") || value4 == null || !value4.LIZIZ() || value4.LJIIIIZZ()) {
                    GiftContext giftContextLIZIZ4 = C1644670sn8.LIZIZ();
                    if (giftContextLIZIZ4 != null && (interfaceC1702306eoYl12 = giftContextLIZIZ4.yl1()) != null && (value3 = interfaceC1702306eoYl12.getValue()) != null && (copyOnWriteArrayList2 = value3.get(strLIZIZ2)) != null && (strArr = (String[]) copyOnWriteArrayList2.toArray(new String[0])) != null) {
                        if (C908410Zdc.LJI()) {
                            C0QHB c0qhbLIZJ = C908410Zdc.LIZJ();
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("removeAndEnableWithDelay, isLiveCore = true, stickerHandler = ");
                            sb3.append(c0qhbLIZJ);
                            C21223317um.LIZ("SetEffectEnableMethod", StringBuilderCache.release(sb3));
                            if (c0qhbLIZJ != null) {
                                c0qhbLIZJ.LJIIJ(strArr);
                            }
                        } else {
                            C0QHE c0qheLIZ = C908410Zdc.LIZ();
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("removeAndEnableWithDelay, isLiveCore = false, livePlayerClient = ");
                            sb4.append(c0qheLIZ);
                            C21223317um.LIZ("SetEffectEnableMethod", StringBuilderCache.release(sb4));
                            if (c0qheLIZ != null) {
                                ((C906330ZaG) c0qheLIZ).LJII(strArr, this.c);
                            }
                        }
                    }
                    RxUtilKt.LIZIZ(Observable.timer(100L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS140S1100000_15(strLIZIZ2, this, 1), 48)), this.b);
                }
                LJIILIIL(this, "removeAndEnableWithDelay");
            } else {
                C21223317um.LIZ("SetEffectEnableMethod", "remove");
                if (linkRegionService != null) {
                    linkRegionService.M71(strLIZIZ2, true, false);
                }
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("enable success, linkService = ");
                sb5.append(linkRegionService);
                LJIIIZ(StringBuilderCache.release(sb5));
            }
        } else {
            C907580ZcH c907580ZcHSl = ((InterfaceC1480300oW1) C658270Pl8.LIZ(InterfaceC1480300oW1.class)).Sl();
            if (c907580ZcHSl == null) {
                C21223317um.LJ("SetEffectEnableMethod", "resourceFilter is null", null);
                return;
            }
            C906400ZaN c906400ZaN = new C906400ZaN();
            c906400ZaN.LIZLLL = new C0P75() { // from class: X.0QHL
                @Override // X.C0P75
                public void LIZIZ(int i, long j, long j2, String str) {
                    if (i != 40 && i != 57) {
                        return;
                    }
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("onMessageReceived, [");
                    sb6.append(i);
                    sb6.append(", ");
                    sb6.append(j);
                    sb6.append(", ");
                    sb6.append(j2);
                    sb6.append(", ");
                    sb6.append(str);
                    sb6.append(']');
                    C21223317um.LIZ("SetEffectEnableMethod", StringBuilderCache.release(sb6));
                    this.b.LJIIJ(i, j, j2, str);
                }
            };
            c906400ZaN.LJFF = c907580ZcHSl;
            c906400ZaN.LJ = new C0QHZ() { // from class: X.0QHN
                @Override // X.C0QHZ
                public final void LIZ(C906480ZaV error) {
                    Intrinsics.checkNotNullParameter(error, "error");
                    C0QHP c0qhp = linkRegionService;
                    if (c0qhp != null) {
                        c0qhp.M71(strLIZIZ2, true, false);
                    }
                    C0QHJ c0qhj = this;
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("enable success, linkService = ");
                    sb6.append(linkRegionService);
                    c0qhj.LJIIIZ(StringBuilderCache.release(sb6));
                }
            };
            C906390ZaM c906390ZaM = new C906390ZaM(c906400ZaN);
            C0QHP linkRegionService2 = ((ILinkService) C1486800ogV.LIZ(ILinkService.class)).getLinkRegionService();
            if (linkRegionService2 != null) {
                linkRegionService2.LJJJZ();
            }
            if (zLJI) {
                C0QHB c0qhbLIZJ2 = C908410Zdc.LIZJ();
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("initAndEnableRenderFilter, stickerHandler = ");
                sb6.append(c0qhbLIZJ2);
                C21223317um.LIZ("SetEffectEnableMethod", StringBuilderCache.release(sb6));
                if (c0qhbLIZJ2 != null) {
                    c0qhbLIZJ2.LJJJZ();
                    c0qhbLIZJ2.LJIIIIZZ(new InterfaceC671960QHf() { // from class: X.0QHM
                        @Override // X.InterfaceC671960QHf
                        public final void LIZ(int i, int i2, int i3, String str) {
                            if (i == 57) {
                                StringBuilder sb7 = StringBuilderCache.get();
                                sb7.append("onReceiverMsg, [");
                                sb7.append(i);
                                sb7.append(", ");
                                sb7.append(i2);
                                sb7.append(", ");
                                sb7.append(i3);
                                sb7.append(", ");
                                sb7.append(str);
                                sb7.append(']');
                                C21223317um.LIZ("SetEffectEnableMethod", StringBuilderCache.release(sb7));
                                this.LIZ.LJIIJ(i, i2, i3, str);
                            }
                        }
                    });
                }
                C0QHP linkRegionService3 = ((ILinkService) C1486800ogV.LIZ(ILinkService.class)).getLinkRegionService();
                if (linkRegionService3 != null) {
                    linkRegionService3.M71(strLIZIZ2, true, false);
                }
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append("enable success, from = initAndEnableRenderFilter, linkRegionService = ");
                sb7.append(linkRegionService3);
                LJIIIZ(StringBuilderCache.release(sb7));
                LJIILIIL(this, "initAndEnableRenderFilter");
            } else {
                C0QHE c0qheLIZ2 = C908410Zdc.LIZ();
                StringBuilder sb8 = StringBuilderCache.get();
                sb8.append("initAndEnablePlayerEffect, livePlayerClient = ");
                sb8.append(c0qheLIZ2);
                C21223317um.LIZ("SetEffectEnableMethod", StringBuilderCache.release(sb8));
                if (c0qheLIZ2 != null) {
                    ((C906330ZaG) c0qheLIZ2).LJIIJ(c906390ZaM);
                }
                LJIILIIL(this, "initAndEnablePlayerEffect");
            }
        }
        if (numLIZJ != null && numLIZJ.intValue() != 0 && (giftContextLIZIZ = C1644670sn8.LIZIZ()) != null && (interfaceC1162204ZtPl1 = giftContextLIZIZ.pl1()) != null && (value = interfaceC1162204ZtPl1.getValue()) != null) {
            if (numLIZJ.intValue() != 1) {
                z = false;
            }
            C0QHS c0qhsLIZIZ5 = params.LIZIZ();
            if (c0qhsLIZIZ5 != null) {
                zAreEqual2 = Intrinsics.areEqual(c0qhsLIZIZ5.LIZ(), bool);
            }
            value.LJIIIZ(strLIZIZ2, z, zLJI, zAreEqual2);
        }
    }

    public static void LJIILIIL(C0QHJ c0qhj, String str) {
        c0qhj.getClass();
        Observable<Long> observableTimer = Observable.timer(ImSdkSlowDbOpCostLimitSettings.DEFAULT, TimeUnit.MILLISECONDS);
        Intrinsics.checkNotNullExpressionValue(observableTimer, "timer(...)");
        RxUtilKt.LIZIZ(RxUtilKt.LJ(observableTimer).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS140S1100000_15(c0qhj, str, 2), 48)), c0qhj.b);
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        C0QHQ params = (C0QHQ) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            if (C1646440spz.LJIIZILJ()) {
                LJIIL(params);
            } else {
                LJIIJJI(params);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.bro1.j.ef.set28", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            finishWithFailure(th);
        }
    }

    public final void LJIIJ(int i, long j, long j2, String str) {
        Object obj;
        if (((Boolean) C0Q6M.LIZIZ.getValue(null, C0Q6M.LIZ[0])).booleanValue()) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("eventName", "live_gift_effect_message");
                jSONObject.put("msgID", i);
                jSONObject.put("arg1", j);
                jSONObject.put("arg2", j2);
                jSONObject.put("arg3", str);
                Result.m1866constructorimpl(jSONObject);
                obj = jSONObject;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.l.bro1.j.ef.set28", "senmstly", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                obj = objCreateFailure;
            }
            if (!Result.m1872isFailureimpl(obj) && obj != null) {
                this.a.sendEventToAllJsBridges("H5_webcastNotification", obj);
                return;
            }
            return;
        }
        this.a.sendEventToAllJsBridges("H5_webcastNotification", MapsKt__MapsKt.mapOf(TuplesKt.to("eventName", "live_gift_effect_message"), TuplesKt.to("msgID", Integer.valueOf(i)), TuplesKt.to("arg1", Long.valueOf(j)), TuplesKt.to("arg2", Long.valueOf(j2)), TuplesKt.to("arg3", str)));
    }
}
