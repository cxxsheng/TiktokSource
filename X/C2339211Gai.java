package X;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.host.api.alog.IECHostALogService;
import com.bytedance.android.ec.hybrid.ECHybrid;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostService;
import com.bytedance.android.marketing.sdk.impl.MarketingServiceImplV2;
import com.bytedance.android.marketing.sdk.impl.actions.ActionHide;
import com.bytedance.android.marketing.sdk.impl.actions.ActionRegister;
import com.bytedance.android.marketing.sdk.impl.actions.ActionReveal;
import com.bytedance.android.marketing.sdk.impl.data.ECMarketingDataCenter;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1Gai, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2339211Gai {
    public static final Map<String, AbstractC2339191Gag> LIZ = new LinkedHashMap();

    static {
        LIZIZ(new AbstractC2339191Gag() { // from class: X.1Gad
            @Override // X.AbstractC2339191Gag
            public final String LIZ() {
                return "ecom.marketing.open";
            }

            @Override // X.AbstractC2339191Gag
            public final void LIZJ(Map<String, ? extends Object> map, InterfaceC618620O8b callback) {
                String string;
                String strLIZIZ;
                Intrinsics.checkNotNullParameter(callback, "callback");
                super.LIZJ(map, callback);
                if (map != null) {
                    IECHostALogService iECHostALogService = C2339241Gal.LIZ;
                    String str = this.LIZ;
                    String str2 = this.LIZIZ;
                    String str3 = this.LIZJ;
                    long j = this.LJFF;
                    C2339241Gal.LIZLLL("[OPEN]");
                    C2339241Gal.LIZJ(j, str, str2, str3);
                    Object obj = map.get("customData");
                    Object obj2 = map.get("btm_token");
                    String strLIZIZ2 = null;
                    if (obj2 != null) {
                        string = obj2.toString();
                    } else {
                        string = null;
                    }
                    Map<String, C2339091GaW> map2 = ECMarketingDataCenter.LIZ;
                    C2339091GaW c2339091GaWLIZ = ECMarketingDataCenter.LIZ(this.LIZJ);
                    String str4 = this.LIZ;
                    String str5 = "";
                    if (str4 == null) {
                        str4 = "";
                    }
                    String str6 = this.LIZIZ;
                    if (str6 != null) {
                        str5 = str6;
                    }
                    C2339101GaX c2339101GaXLIZIZ = c2339091GaWLIZ.LIZIZ(str4, str5);
                    if (c2339101GaXLIZIZ != null) {
                        C21238817xH c21238817xH = c2339101GaXLIZIZ.LJ;
                        if (c21238817xH != null) {
                            strLIZIZ = c21238817xH.LIZIZ();
                        } else {
                            strLIZIZ = null;
                        }
                        if (C2339251Gam.LIZ(strLIZIZ)) {
                            if (C2339251Gam.LIZ(string)) {
                                if (strLIZIZ != null) {
                                    strLIZIZ2 = C5803027y.LIZIZ(strLIZIZ, "source_btm_token", string);
                                }
                                strLIZIZ = strLIZIZ2;
                            }
                            C2339101GaX.LJIIL(c2339101GaXLIZIZ, strLIZIZ, obj, callback, null, 8);
                            return;
                        }
                        callback.onFailed("comp数据解析异常, schema is null");
                        return;
                    }
                    callback.onFailed("没有匹配到对应的组件");
                }
            }
        });
        LIZIZ(new AbstractC2339191Gag() { // from class: X.1Gae
            @Override // X.AbstractC2339191Gag
            public final String LIZ() {
                return "ecom.marketing.updateData";
            }

            @Override // X.AbstractC2339191Gag
            public final void LIZJ(Map<String, ? extends Object> map, InterfaceC618620O8b callback) {
                Intrinsics.checkNotNullParameter(callback, "callback");
                super.LIZJ(map, callback);
                if (map != null) {
                    IECHostALogService iECHostALogService = C2339241Gal.LIZ;
                    String str = this.LIZ;
                    String str2 = this.LIZIZ;
                    String str3 = this.LIZJ;
                    long j = this.LJFF;
                    C2339241Gal.LIZLLL("[UPDATEDATA]");
                    C2339241Gal.LIZJ(j, str, str2, str3);
                    String str4 = this.LIZ;
                    boolean z = true;
                    if (str4 != null && str4.length() > 0) {
                        String str5 = this.LIZIZ;
                        if (str5 == null || str5.length() <= 0) {
                            z = false;
                        }
                        String str6 = "";
                        if (z) {
                            JSONObject jSONObjectLIZIZ = C2339251Gam.LIZIZ(this.LJ);
                            Map<String, C2339091GaW> map2 = ECMarketingDataCenter.LIZ;
                            C2339091GaW c2339091GaWLIZ = ECMarketingDataCenter.LIZ(this.LIZJ);
                            String str7 = this.LIZ;
                            if (str7 == null) {
                                str7 = "";
                            }
                            String str8 = this.LIZIZ;
                            if (str8 != null) {
                                str6 = str8;
                            }
                            c2339091GaWLIZ.LIZJ(str7).LIZJ(str7, str6, jSONObjectLIZIZ);
                        } else {
                            JSONObject jSONObjectLIZIZ2 = C2339251Gam.LIZIZ(this.LJ);
                            Map<String, C2339091GaW> map3 = ECMarketingDataCenter.LIZ;
                            C2339091GaW c2339091GaWLIZ2 = ECMarketingDataCenter.LIZ(this.LIZJ);
                            String str9 = this.LIZ;
                            if (str9 != null) {
                                str6 = str9;
                            }
                            c2339091GaWLIZ2.LJIIJ(str6, null, jSONObjectLIZIZ2);
                        }
                    } else {
                        Map<String, C2339091GaW> map4 = ECMarketingDataCenter.LIZ;
                        C2339091GaW c2339091GaWLIZ3 = ECMarketingDataCenter.LIZ(this.LIZJ);
                        Gson gson = C496101pk.LIZ;
                        c2339091GaWLIZ3.LJIIIIZZ(C496101pk.LIZLLL(this.LJ));
                    }
                    C1509190pGc.LIZ("ecom.marketing.updateData", map);
                    callback.onSuccess();
                }
            }
        });
        LIZIZ(new AbstractC2339191Gag() { // from class: X.1Gak
            @Override // X.AbstractC2339191Gag
            public final String LIZ() {
                return "ecom.marketing.close";
            }

            @Override // X.AbstractC2339191Gag
            public final void LIZJ(Map<String, ? extends Object> map, InterfaceC618620O8b callback) {
                Intrinsics.checkNotNullParameter(callback, "callback");
                super.LIZJ(map, callback);
                if (map != null) {
                    IECHostALogService iECHostALogService = C2339241Gal.LIZ;
                    String str = this.LIZ;
                    String str2 = this.LIZIZ;
                    String str3 = this.LIZJ;
                    long j = this.LJFF;
                    C2339241Gal.LIZLLL("[CLOSE]");
                    C2339241Gal.LIZJ(j, str, str2, str3);
                    Map<String, C2339091GaW> map2 = ECMarketingDataCenter.LIZ;
                    C2339091GaW c2339091GaWLIZ = ECMarketingDataCenter.LIZ(this.LIZJ);
                    String str4 = this.LIZ;
                    String str5 = "";
                    if (str4 == null) {
                        str4 = "";
                    }
                    String str6 = this.LIZIZ;
                    if (str6 != null) {
                        str5 = str6;
                    }
                    C2339101GaX c2339101GaXLIZIZ = c2339091GaWLIZ.LIZIZ(str4, str5);
                    if (c2339101GaXLIZIZ != null) {
                        c2339101GaXLIZIZ.LIZJ();
                        callback.onSuccess();
                    } else {
                        callback.onFailed("没有匹配到对应的组件");
                    }
                }
            }
        });
        LIZIZ(new AbstractC2339191Gag() { // from class: X.1Gaf
            public static final /* synthetic */ int LJI = 0;

            @Override // X.AbstractC2339191Gag
            public final String LIZ() {
                return "ecom.marketing.publishEvent";
            }

            @Override // X.AbstractC2339191Gag
            public final void LIZJ(Map<String, ? extends Object> map, InterfaceC618620O8b callback) {
                String string;
                Boolean bool;
                Object obj;
                Intrinsics.checkNotNullParameter(callback, "callback");
                super.LIZJ(map, callback);
                String str = "";
                if (map == null || (obj = map.get("eventName")) == null || (string = obj.toString()) == null) {
                    string = "";
                }
                Object obj2 = null;
                if (map != null) {
                    obj2 = map.get("nonGlobalEvent");
                }
                if ((obj2 instanceof Boolean) && (bool = (Boolean) obj2) != null && bool.booleanValue() && C2339251Gam.LIZ(this.LIZJ)) {
                    MarketingServiceImplV2 marketingServiceImplV2 = new MarketingServiceImplV2();
                    String str2 = this.LIZJ;
                    if (str2 != null) {
                        str = str2;
                    }
                    marketingServiceImplV2.LIZLLL(null, string, map, null, null, str);
                    return;
                }
                if (map == null) {
                    return;
                }
                IECHostALogService iECHostALogService = C2339241Gal.LIZ;
                String str3 = this.LIZ;
                String str4 = this.LIZIZ;
                String str5 = this.LIZJ;
                long j = this.LJFF;
                C2339241Gal.LIZLLL("[PUBLISHEVENT]");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("eventName ==> ");
                sb.append(string);
                C2339241Gal.LIZIZ(StringBuilderCache.release(sb));
                C2339241Gal.LIZJ(j, str3, str4, str5);
                C1509190pGc.LIZ(string, this.LJ);
                callback.onSuccess();
            }
        });
        LIZIZ(new AbstractC2339191Gag() { // from class: X.1Gah
            @Override // X.AbstractC2339191Gag
            public final String LIZ() {
                return "ecom.marketing.getData";
            }

            @Override // X.AbstractC2339191Gag
            public final void LIZJ(Map<String, ? extends Object> map, InterfaceC618620O8b callback) {
                String str;
                JSONObject jSONObjectLIZLLL;
                Intrinsics.checkNotNullParameter(callback, "callback");
                super.LIZJ(map, callback);
                if (map != null) {
                    IECHostALogService iECHostALogService = C2339241Gal.LIZ;
                    String str2 = this.LIZ;
                    String str3 = this.LIZIZ;
                    String str4 = this.LIZJ;
                    long j = this.LJFF;
                    C2339241Gal.LIZLLL("[GETDATA]");
                    C2339241Gal.LIZJ(j, str2, str3, str4);
                    String str5 = this.LIZ;
                    if (str5 != null && str5.length() > 0 && (str = this.LIZIZ) != null && str.length() > 0) {
                        Map<String, C2339091GaW> map2 = ECMarketingDataCenter.LIZ;
                        C2339091GaW c2339091GaWLIZ = ECMarketingDataCenter.LIZ(this.LIZJ);
                        String str6 = this.LIZ;
                        String str7 = "";
                        if (str6 == null) {
                            str6 = "";
                        }
                        String str8 = this.LIZIZ;
                        if (str8 != null) {
                            str7 = str8;
                        }
                        C2339101GaX c2339101GaXLIZIZ = c2339091GaWLIZ.LIZIZ(str6, str7);
                        if (c2339101GaXLIZIZ != null) {
                            jSONObjectLIZLLL = c2339101GaXLIZIZ.LIZLLL();
                        } else {
                            jSONObjectLIZLLL = null;
                        }
                        callback.LIZ(jSONObjectLIZLLL);
                        return;
                    }
                }
                callback.onFailed("rit or compName is null");
            }
        });
        LIZIZ(new AbstractC2339191Gag() { // from class: X.0O9N
            @Override // X.AbstractC2339191Gag
            public final String LIZ() {
                return "ecom.marketing.fetch";
            }

            @Override // X.AbstractC2339191Gag
            public final void LIZJ(Map<String, ? extends Object> map, InterfaceC618620O8b callback) {
                Intrinsics.checkNotNullParameter(callback, "callback");
                super.LIZJ(map, callback);
                if (map != null) {
                    callback.onFailed("暂无实现");
                }
            }
        });
        LIZIZ(new AbstractC2339191Gag() { // from class: X.1Gaa
            @Override // X.AbstractC2339191Gag
            public final String LIZ() {
                return "ecom.marketing.load";
            }

            /* JADX WARN: Removed duplicated region for block: B:40:0x00dd A[PHI: r8
              0x00dd: PHI (r8v4 java.lang.String) = (r8v2 java.lang.String), (r8v5 java.lang.String) binds: [B:19:0x0058, B:17:0x0055] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // X.AbstractC2339191Gag
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZJ(java.util.Map<java.lang.String, ? extends java.lang.Object> r18, X.InterfaceC618620O8b r19) throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 274
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C2339131Gaa.LIZJ(java.util.Map, X.0O8b):void");
            }
        });
        LIZIZ(new AbstractC2339191Gag() { // from class: X.1Gab
            @Override // X.AbstractC2339191Gag
            public final String LIZ() {
                return "ecom.marketing.submit_task";
            }

            @Override // X.AbstractC2339191Gag
            public final void LIZJ(Map<String, ? extends Object> map, InterfaceC618620O8b callback) {
                Object objCreateFailure;
                Intrinsics.checkNotNullParameter(callback, "callback");
                super.LIZJ(map, callback);
                if (map != null) {
                    IECHostALogService iECHostALogService = C2339241Gal.LIZ;
                    String str = this.LIZ;
                    String str2 = this.LIZIZ;
                    String str3 = this.LIZJ;
                    long j = this.LJFF;
                    C2339241Gal.LIZLLL("[SUBMITTASK]");
                    C2339241Gal.LIZJ(j, str, str2, str3);
                    Object obj = map.get("task_config");
                    try {
                        Object obj2 = map.get("extra_data");
                        if (obj2 instanceof Map) {
                            objCreateFailure = (Map) obj2;
                        } else {
                            objCreateFailure = null;
                        }
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.mar.sd.im.act6.act61", "per1act", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    if (Result.m1872isFailureimpl(objCreateFailure)) {
                        objCreateFailure = null;
                    }
                    Map<? extends String, ? extends Object> map2 = (Map) objCreateFailure;
                    Map<String, C2339091GaW> map3 = ECMarketingDataCenter.LIZ;
                    C2339091GaW c2339091GaWLIZ = ECMarketingDataCenter.LIZ(this.LIZJ);
                    Gson gson = C496101pk.LIZ;
                    String strLIZLLL = C496101pk.LIZLLL(this.LJ);
                    c2339091GaWLIZ.LJ = obj;
                    if (map2 != null) {
                        Map linkedHashMap = c2339091GaWLIZ.LJFF;
                        if (linkedHashMap == null) {
                            linkedHashMap = new LinkedHashMap();
                        }
                        Map<String, ? extends Object> mutableMap = MapsKt__MapsKt.toMutableMap(linkedHashMap);
                        mutableMap.putAll(map2);
                        c2339091GaWLIZ.LJFF = mutableMap;
                    }
                    c2339091GaWLIZ.LJI(strLIZLLL);
                    c2339091GaWLIZ.LJIIIIZZ(strLIZLLL);
                    C2339091GaW.LJ(c2339091GaWLIZ, strLIZLLL, null, 2);
                    callback.onSuccess();
                }
            }
        });
        LIZIZ(new AbstractC2339191Gag() { // from class: X.1GaZ
            @Override // X.AbstractC2339191Gag
            public final String LIZ() {
                return "ecom.marketing.openSchema";
            }

            @Override // X.AbstractC2339191Gag
            public final void LIZJ(Map<String, ? extends Object> map, InterfaceC618620O8b callback) {
                String string;
                Activity activityLIZJ;
                C0N31 c0n31IHybridHostRouterService;
                Activity activityLIZJ2;
                C0N31 c0n31IHybridHostRouterService2;
                String string2;
                Intrinsics.checkNotNullParameter(callback, "callback");
                super.LIZJ(map, callback);
                if (map != null) {
                    Object obj = map.get("customData");
                    Object obj2 = map.get("schema");
                    if (obj2 != null && (string = obj2.toString()) != null) {
                        IECHostALogService iECHostALogService = C2339241Gal.LIZ;
                        String str = this.LIZ;
                        String str2 = this.LIZIZ;
                        String str3 = this.LIZJ;
                        long j = this.LJFF;
                        C2339241Gal.LIZLLL("[OPENSCHEMA]");
                        C2339241Gal.LIZJ(j, str, str2, str3);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("schema ==> ");
                        sb.append(string);
                        C2339241Gal.LIZIZ(StringBuilderCache.release(sb));
                        Object obj3 = map.get("btm_token");
                        if (obj3 != null && (string2 = obj3.toString()) != null) {
                            string = C5803027y.LIZIZ(string, "source_btm_token", string2);
                        }
                        Map<String, C2339091GaW> map2 = ECMarketingDataCenter.LIZ;
                        C2339091GaW c2339091GaWLIZ = ECMarketingDataCenter.LIZ(this.LIZJ);
                        String str4 = this.LIZ;
                        String str5 = "";
                        if (str4 == null) {
                            str4 = "";
                        }
                        String str6 = this.LIZIZ;
                        if (str6 != null) {
                            str5 = str6;
                        }
                        C2339101GaX c2339101GaXLIZIZ = c2339091GaWLIZ.LIZIZ(str4, str5);
                        Object objCreateFailure = null;
                        if (c2339101GaXLIZIZ != null) {
                            if (string != null && string.length() != 0) {
                                if (c2339101GaXLIZIZ.LJ == null) {
                                    try {
                                        activityLIZJ2 = C616710O0s.LIZJ();
                                    } catch (Throwable th) {
                                        CatcherTrace.reportThrowable(th, "c.b.a.mar.sd.im.dat.com48", "opscfoact", "java/lang/Throwable", ProfileManager.VERSION);
                                        objCreateFailure = ResultKt.createFailure(th);
                                        Result.m1866constructorimpl(objCreateFailure);
                                    }
                                    if (activityLIZJ2 != null) {
                                        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
                                        if (iHybridHostServiceObtainECHostService != null && (c0n31IHybridHostRouterService2 = iHybridHostServiceObtainECHostService.IHybridHostRouterService()) != null) {
                                            c0n31IHybridHostRouterService2.LIZIZ(activityLIZJ2, string, null);
                                            objCreateFailure = Unit.INSTANCE;
                                        }
                                        Result.m1866constructorimpl(objCreateFailure);
                                        Result.m1865boximpl(objCreateFailure);
                                        return;
                                    }
                                    return;
                                }
                                C2339101GaX.LJIIL(c2339101GaXLIZIZ, string, obj, callback, null, 8);
                                return;
                            }
                            callback.onFailed("schema is empty");
                            return;
                        }
                        try {
                            activityLIZJ = C616710O0s.LIZJ();
                        } catch (Throwable th2) {
                            CatcherTrace.reportThrowable(th2, "c.b.a.mar.sd.im.act6.act49", "per1act", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th2);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        if (activityLIZJ == null) {
                            return;
                        }
                        IHybridHostService iHybridHostServiceObtainECHostService2 = ECHybrid.INSTANCE.obtainECHostService();
                        if (iHybridHostServiceObtainECHostService2 != null && (c0n31IHybridHostRouterService = iHybridHostServiceObtainECHostService2.IHybridHostRouterService()) != null) {
                            c0n31IHybridHostRouterService.LIZIZ(activityLIZJ, string, null);
                            objCreateFailure = Unit.INSTANCE;
                        }
                        Result.m1866constructorimpl(objCreateFailure);
                        Result.m1865boximpl(objCreateFailure);
                    }
                }
            }
        });
        LIZIZ(new ActionRegister());
        LIZIZ(new AbstractC2339191Gag() { // from class: X.1Gac
            @Override // X.AbstractC2339191Gag
            public final String LIZ() {
                return "ecom.marketing.show";
            }

            @Override // X.AbstractC2339191Gag
            public final void LIZJ(Map<String, ? extends Object> map, InterfaceC618620O8b callback) {
                Map<String, ? extends Object> mapEmptyMap;
                Map<String, Object> mapLIZ;
                Intrinsics.checkNotNullParameter(callback, "callback");
                super.LIZJ(map, callback);
                String str = this.LIZJ;
                if (str != null && str.length() != 0) {
                    IECHostALogService iECHostALogService = C2339241Gal.LIZ;
                    String str2 = this.LIZ;
                    String str3 = this.LIZIZ;
                    String str4 = this.LIZJ;
                    long j = this.LJFF;
                    C2339241Gal.LIZLLL("[SHOW]");
                    C2339241Gal.LIZJ(j, str2, str3, str4);
                    Gson gson = C496101pk.LIZ;
                    if (map == null) {
                        map = MapsKt__MapsKt.emptyMap();
                    }
                    C0CWE c0cwe = (C0CWE) C496101pk.LIZ(C496101pk.LIZLLL(map), C0CWE.class);
                    Object obj = null;
                    if (c0cwe != null && (mapLIZ = c0cwe.LIZ()) != null) {
                        obj = mapLIZ.get("rit_layout_info");
                    }
                    if (!(obj instanceof Map) || (mapEmptyMap = (Map) obj) == null) {
                        mapEmptyMap = MapsKt__MapsKt.emptyMap();
                    }
                    String str5 = this.LIZ;
                    if ((str5 == null || str5.length() == 0) && C2339251Gam.LIZ(this.LIZIZ)) {
                        callback.onFailed("参数违法，rit必传");
                        return;
                    }
                    MarketingServiceImplV2 marketingServiceImplV2 = new MarketingServiceImplV2();
                    String str6 = this.LIZJ;
                    if (str6 == null) {
                        str6 = "";
                    }
                    marketingServiceImplV2.LJFF(str6, null, null, this.LIZ, this.LIZIZ, mapEmptyMap);
                    Map<String, C2339091GaW> map2 = ECMarketingDataCenter.LIZ;
                    C2339091GaW c2339091GaWLIZ = ECMarketingDataCenter.LIZ(this.LIZJ);
                    c2339091GaWLIZ.LJIIIIZZ.setTOpenTime(this.LJFF);
                    c2339091GaWLIZ.LJIIIIZZ.setTShowAction(System.currentTimeMillis());
                    callback.onSuccess();
                    return;
                }
                callback.onFailed("没有pageId");
            }
        });
        LIZIZ(new AbstractC2339191Gag() { // from class: X.1Gaj
            @Override // X.AbstractC2339191Gag
            public final String LIZ() {
                return "ecom.marketing.setMemoryData";
            }

            @Override // X.AbstractC2339191Gag
            public final void LIZJ(Map<String, ? extends Object> map, InterfaceC618620O8b callback) {
                String str;
                Intrinsics.checkNotNullParameter(callback, "callback");
                super.LIZJ(map, callback);
                String str2 = this.LIZJ;
                if (str2 != null && C2339251Gam.LIZ(str2)) {
                    if (ECMarketingDataCenter.LIZJ(str2)) {
                        String str3 = this.LIZLLL;
                        if (str3 != null) {
                            Object obj = this.LJ;
                            if ((obj instanceof String) && (str = (String) obj) != null) {
                                ECMarketingDataCenter.LJFF.put(str3, C842603Av.LIZ(str));
                                Map<String, Set<String>> map2 = ECMarketingDataCenter.LJI;
                                Set<String> linkedHashSet = (Set) ((LinkedHashMap) map2).get(str3);
                                if (linkedHashSet == null) {
                                    linkedHashSet = new LinkedHashSet<>();
                                }
                                linkedHashSet.add(str2);
                                map2.put(str3, linkedHashSet);
                                callback.onSuccess();
                                return;
                            }
                            callback.onFailed("data 为空或解析错误");
                            return;
                        }
                        callback.onFailed("没有bizId");
                        return;
                    }
                    callback.onFailed("pageId对应实例已销毁");
                    return;
                }
                callback.onFailed("没有pageId");
            }
        });
        LIZIZ(new AbstractC2339191Gag() { // from class: X.0O8Z
            @Override // X.AbstractC2339191Gag
            public final String LIZ() {
                return "ecom.marketing.updateLayout";
            }

            @Override // X.AbstractC2339191Gag
            public final void LIZJ(Map<String, ? extends Object> map, InterfaceC618620O8b callback) {
                boolean z;
                View viewLJII;
                String str;
                Pair pair;
                String str2;
                Intrinsics.checkNotNullParameter(callback, "callback");
                super.LIZJ(map, callback);
                String str3 = this.LIZJ;
                if (str3 != null && str3.length() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    callback.onFailed("pageId is invalid");
                }
                String str4 = this.LIZ;
                if (str4 != null && str4.length() == 0) {
                    callback.onFailed("rit is invalid");
                }
                String str5 = this.LIZIZ;
                if (str5 != null && str5.length() == 0) {
                    callback.onFailed("compName is invalid");
                }
                Object obj = this.LJ;
                FrameLayout.LayoutParams layoutParams = null;
                if ((obj instanceof String) && (str2 = (String) obj) != null && str2.length() == 0) {
                    callback.onFailed("layoutInfo is empty");
                }
                Map<String, C2339091GaW> map2 = ECMarketingDataCenter.LIZ;
                C2339091GaW c2339091GaWLIZ = ECMarketingDataCenter.LIZ(this.LIZJ);
                String str6 = this.LIZ;
                String str7 = "";
                if (str6 == null) {
                    str6 = "";
                }
                String str8 = this.LIZIZ;
                if (str8 != null) {
                    str7 = str8;
                }
                C2339101GaX c2339101GaXLIZIZ = c2339091GaWLIZ.LIZIZ(str6, str7);
                if (c2339101GaXLIZIZ != null && (viewLJII = c2339101GaXLIZIZ.LJII()) != null) {
                    Object obj2 = this.LJ;
                    if (obj2 instanceof String) {
                        str = (String) obj2;
                    } else {
                        str = null;
                    }
                    ViewGroup.LayoutParams layoutParams2 = viewLJII.getLayoutParams();
                    if (layoutParams2 instanceof FrameLayout.LayoutParams) {
                        layoutParams = (FrameLayout.LayoutParams) layoutParams2;
                    }
                    float fIntValue = 0.0f;
                    Float fValueOf = Float.valueOf(0.0f);
                    if (layoutParams == null) {
                        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -2);
                        layoutParams3.gravity = 80;
                        pair = TuplesKt.to(layoutParams3, fValueOf);
                    } else if (str != null && str.length() != 0) {
                        try {
                            C0O8T c0o8t = (C0O8T) new Gson().fromJson(str, C0O8T.class);
                            int iLJFF = c0o8t.LJFF();
                            if (iLJFF > 0 || iLJFF == -1 || iLJFF == -2) {
                                layoutParams.width = C0O8S.LIZIZ(c0o8t.LJFF());
                            }
                            int iLIZIZ = c0o8t.LIZIZ();
                            if (iLIZIZ > 0 || iLIZIZ == -1 || iLIZIZ == -2) {
                                layoutParams.height = C0O8S.LIZIZ(c0o8t.LIZIZ());
                            }
                            if (c0o8t.LIZJ() != null) {
                                layoutParams.leftMargin = C901203Xj.LIZ(c0o8t.LIZJ());
                            }
                            if (c0o8t.LJ() != null) {
                                layoutParams.topMargin = C901203Xj.LIZ(c0o8t.LJ());
                            }
                            if (c0o8t.LIZLLL() != null) {
                                layoutParams.rightMargin = C901203Xj.LIZ(c0o8t.LIZLLL());
                            }
                            if (c0o8t.LIZ() != null) {
                                layoutParams.bottomMargin = C901203Xj.LIZ(c0o8t.LIZ());
                            }
                            Integer numLJI = c0o8t.LJI();
                            if (numLJI != null) {
                                fIntValue = numLJI.intValue();
                            }
                            pair = TuplesKt.to(layoutParams, Float.valueOf(fIntValue));
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.a.mar.sd.im.ut.lay10", "ulayp", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                            pair = TuplesKt.to(layoutParams, fValueOf);
                        }
                    } else {
                        pair = TuplesKt.to(layoutParams, fValueOf);
                    }
                    ViewGroup.LayoutParams layoutParams4 = (ViewGroup.LayoutParams) pair.getFirst();
                    viewLJII.setZ(((Number) pair.getSecond()).floatValue());
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLJII, layoutParams4);
                    callback.onSuccess();
                    return;
                }
                callback.onFailed("hybridView is null");
            }
        });
        LIZIZ(new AbstractC2339191Gag() { // from class: X.0O8a
            @Override // X.AbstractC2339191Gag
            public final String LIZ() {
                return "ecom.marketing.getPosition";
            }

            public static JSONObject LIZLLL(Map map) throws JSONException {
                String string;
                JSONObject jSONObject = new JSONObject();
                try {
                    for (Map.Entry entry : map.entrySet()) {
                        String str = (String) entry.getKey();
                        Object value = entry.getValue();
                        if (value instanceof String) {
                            jSONObject.put(str, value);
                        } else if (value instanceof Integer) {
                            jSONObject.put(str, ((Number) value).intValue());
                        } else if (value instanceof Double) {
                            jSONObject.put(str, ((Number) value).doubleValue());
                        } else if (value instanceof Boolean) {
                            jSONObject.put(str, ((Boolean) value).booleanValue());
                        } else if (value instanceof List) {
                            jSONObject.put(str, value);
                        } else {
                            if (value == null) {
                                string = null;
                            } else {
                                string = value.toString();
                            }
                            jSONObject.put(str, string);
                        }
                    }
                } catch (IllegalStateException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.mar.sd.im.act6.ActionGetPosition", "mapToJsonObject", "java/lang/IllegalStateException", ProfileManager.VERSION);
                }
                return jSONObject;
            }

            /* JADX WARN: Removed duplicated region for block: B:99:0x019f  */
            @Override // X.AbstractC2339191Gag
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZJ(java.util.Map<java.lang.String, ? extends java.lang.Object> r20, X.InterfaceC618620O8b r21) {
                /*
                    Method dump skipped, instructions count: 771
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C618610O8a.LIZJ(java.util.Map, X.0O8b):void");
            }
        });
        LIZIZ(new ActionHide());
        LIZIZ(new ActionReveal());
    }

    public static void LIZIZ(AbstractC2339191Gag abstractC2339191Gag) {
        String strLIZ = abstractC2339191Gag.LIZ();
        if (strLIZ.length() > 0) {
            LIZ.put(strLIZ, abstractC2339191Gag);
        }
    }

    public static void LIZ(String actionName, Map map, InterfaceC618620O8b callback) {
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Map<String, AbstractC2339191Gag> map2 = LIZ;
        if (!map2.containsKey(actionName)) {
            callback.onFailed("aciton 暂未注册");
            return;
        }
        AbstractC2339191Gag abstractC2339191Gag = (AbstractC2339191Gag) ((LinkedHashMap) map2).get(actionName);
        if (abstractC2339191Gag != null) {
            abstractC2339191Gag.LIZJ(map, callback);
        }
    }
}
