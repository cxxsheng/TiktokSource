package X;

import Y.AConsumerS123S1100000_42;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.apt.IECAPTService;
import com.bytedance.android.ec.core.monitor.CommerceMonitorManager;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.monitor.MetricNames;
import com.bytedance.android.ec.core.utils.OptCardUtil;
import com.bytedance.android.ec.local.api.IECLocalService;
import com.bytedance.android.ec.model.ECApiData;
import com.bytedance.android.ec.model.api.LogPbData;
import com.bytedance.android.ec.model.response.ECCurrentPromotion;
import com.bytedance.android.ec.model.response.ECPopProductInfo;
import com.bytedance.android.ec.model.response.ECPromotion;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECLocalService;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.android.livesdk.livecommerce.model.FilterNullArrayList;
import com.bytedance.android.livesdk.livecommerce.opt.ECLivePerformanceMonitor;
import com.bytedance.android.livesdk.livecommerce.room.controller.business.PromotionListController;
import com.bytedance.android.livesdk.livecommerce.utils.EComABUtils;
import com.bytedance.android.livesdk.livecommerce.utils.LiveSettingKeys;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException;
import com.bytedance.frameworks.baselib.network.http.exception.CdnCacheVerifyException;
import com.bytedance.frameworks.baselib.network.http.exception.HttpResponseException;
import com.bytedance.frameworks.baselib.network.http.exception.NetworkNotAvailabeException;
import com.bytedance.frameworks.baselib.network.http.exception.NotAllowUseNetworkException;
import com.bytedance.frameworks.baselib.network.http.util.DownloadFileTooLargeException;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0OY9, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OY9 {
    public static final String LIZ;

    static {
        String[] strArr = {"a3c2bdf4", "4c3e517d", "f0917b74", "df886f96"};
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strArr[3]);
        sb.append(strArr[1]);
        sb.append(strArr[2]);
        sb.append(strArr[0]);
        LIZ = StringBuilderCache.release(sb);
    }

    public static String LIZ(String str) {
        if (ECSettingKeys.getANCHOR_API_MIGRATE_ENABLE() == 1) {
            if (str.endsWith("/")) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append("v1/");
                return StringBuilderCache.release(sb);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str);
            sb2.append("/v1/");
            return StringBuilderCache.release(sb2);
        }
        return str;
    }

    @Deprecated(message = "使用executeGetHttpWithMonitor")
    public static String LIZLLL(String str, FilterNullArrayList filterNullArrayList) {
        C0OYE.LIZ(str, filterNullArrayList);
        String url = C0OY7.LIZ(str, filterNullArrayList);
        C2214511Bf4.LIZIZ(url, FetchV3Method.METHOD_GET, filterNullArrayList);
        Intrinsics.checkNotNullParameter(url, "url");
        return C19884012kF.LIZ(url, filterNullArrayList, false, null);
    }

    public static SsResponse<String> LJ(String str, List<C19884812kN> list) {
        C0OYE.LIZ(str, list);
        String url = C0OY7.LIZ(str, list);
        C2214511Bf4.LIZIZ(url, FetchV3Method.METHOD_GET, list);
        Intrinsics.checkNotNullParameter(url, "url");
        return C19884012kF.LIZIZ(url, list, false, null);
    }

    @Deprecated(message = "使用executePostHttpWithMonitor")
    public static String LJFF(String str, FilterNullArrayList filterNullArrayList) {
        C0OYE.LIZ(str, filterNullArrayList);
        String url = C0OY7.LIZ(str, filterNullArrayList);
        C2214511Bf4.LIZIZ(url, "post", filterNullArrayList);
        Intrinsics.checkNotNullParameter(url, "url");
        return C19884012kF.LIZ(url, filterNullArrayList, true, null);
    }

    public static SsResponse LJI(String str, FilterNullArrayList filterNullArrayList) {
        C0OYE.LIZ(str, filterNullArrayList);
        String url = C0OY7.LIZ(str, filterNullArrayList);
        C2214511Bf4.LIZIZ(url, "post", filterNullArrayList);
        Intrinsics.checkNotNullParameter(url, "url");
        return C19884012kF.LIZIZ(url, filterNullArrayList, true, null);
    }

    public static <T> Observable<T> LIZIZ(final String str, final InterfaceC19884712kM<T> interfaceC19884712kM) {
        final C21386718g2[] c21386718g2Arr = new C21386718g2[1];
        return Observable.create(new ObservableOnSubscribe<T>() { // from class: X.18oU
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<T> observableEmitter) {
                int statusCode;
                String strLIZ;
                int cronetInternalErrorCode;
                String str2;
                String name = null;
                try {
                    String path = str;
                    List<String> list = C21439218oV.LIZ;
                    Intrinsics.checkNotNullParameter(path, "path");
                    List<String> eCNetworkAPICheckList = EComABUtils.getECNetworkAPICheckList();
                    if (eCNetworkAPICheckList == null || !(!eCNetworkAPICheckList.isEmpty())) {
                        eCNetworkAPICheckList = C21439218oV.LIZ;
                    }
                    if (eCNetworkAPICheckList.contains(path) && C0OV6.LJJIJIL().LJJI() && !C0OV6.LJJIJIL().LJJJZ()) {
                        C21386718g2 c21386718g2 = new C21386718g2();
                        c21386718g2.LIZLLL = 4;
                        c21386718g2Arr[0] = c21386718g2;
                        observableEmitter.tryOnError(new Throwable("request when not logged in"));
                        return;
                    }
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    C21386718g2<T> c21386718g2Execute = interfaceC19884712kM.execute();
                    c21386718g2Execute.LJFF = SystemClock.elapsedRealtime() - jElapsedRealtime;
                    c21386718g2Arr[0] = c21386718g2Execute;
                    T t2 = c21386718g2Execute.LIZ;
                    if (t2 != null) {
                        observableEmitter.onNext(t2);
                        return;
                    }
                    if (c21386718g2Execute.LIZLLL == 0) {
                        c21386718g2Execute.LIZLLL = 2;
                    }
                    observableEmitter.tryOnError(new Throwable("empty response or json syntax error"));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.liv.n.ECNetworkAPI$44", "sub1", "java/lang/Exception", ProfileManager.VERSION);
                    C21386718g2 c21386718g22 = new C21386718g2();
                    if (!(e instanceof JsonSyntaxException) && !(e instanceof IllegalArgumentException)) {
                        c21386718g22.LIZLLL = 3;
                    } else {
                        c21386718g22.LIZLLL = 2;
                    }
                    try {
                        if (e instanceof CronetIOException) {
                            name = "CronetIOException";
                            statusCode = ((CronetIOException) e).getStatusCode();
                            cronetInternalErrorCode = ((CronetIOException) e).getCronetInternalErrorCode();
                            strLIZ = C21386718g2.LIZ(((CronetIOException) e).getRequestInfo());
                        } else {
                            if (e instanceof HttpResponseException) {
                                str2 = "HttpResponseException";
                                statusCode = ((HttpResponseException) e).getStatusCode();
                            } else {
                                statusCode = -1;
                                if (e instanceof NetworkNotAvailabeException) {
                                    str2 = "NetworkNotAvailabeException";
                                    cronetInternalErrorCode = ((NetworkNotAvailabeException) e).getCronetInternalErrorCode();
                                    strLIZ = null;
                                    name = str2;
                                } else if (e instanceof NotAllowUseNetworkException) {
                                    str2 = "NotAllowUseNetworkException";
                                } else if (e instanceof DownloadFileTooLargeException) {
                                    str2 = "DownloadFileTooLargeException";
                                } else if (e instanceof CdnCacheVerifyException) {
                                    str2 = "CdnCacheVerifyException";
                                } else {
                                    statusCode = -1;
                                    strLIZ = null;
                                    cronetInternalErrorCode = 0;
                                }
                            }
                            cronetInternalErrorCode = 0;
                            strLIZ = null;
                            name = str2;
                        }
                        if (name == null) {
                            name = e.getClass().getName();
                        }
                        c21386718g22.LJIIJ = new C1293220jeH(name, e.getMessage());
                        C967930bBc c967930bBc = c21386718g22.LJIIIZ;
                        if (c967930bBc == null) {
                            c967930bBc = new C967930bBc(GeckoXAdapter.INVALID_BUCKET_ID, "0", null, null);
                        }
                        c21386718g22.LJIIIZ = C967930bBc.LIZ(c967930bBc, String.valueOf(statusCode), String.valueOf(cronetInternalErrorCode));
                        c21386718g22.LJIIJJI = new C967910bBa(strLIZ);
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.a.li.liv.n.mon.ecm22", "paexc", "java/lang/Exception", ProfileManager.VERSION);
                        ECExceptionMonitor.ensureNotReachHere(e2);
                    }
                    c21386718g2Arr[0] = c21386718g22;
                    observableEmitter.tryOnError(e);
                }
            }
        }).subscribeOn(Schedulers.io()).doOnError(new AConsumerS123S1100000_42(c21386718g2Arr, str, 2)).doAfterNext(new AConsumerS123S1100000_42(c21386718g2Arr, str, 1));
    }

    public static <T> T LJII(SsResponse<String> ssResponse, Class<T> cls) {
        String strBody = ssResponse.body();
        if (strBody != null && !TextUtils.isEmpty(strBody)) {
            if (EComABUtils.getApiDataCatchException()) {
                try {
                    return (T) C19871112iA.LIZ.fromJson(strBody, (Class) cls);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.liv.n.ecn", "gapid", "java/lang/Exception", ProfileManager.VERSION);
                    return null;
                }
            }
            return (T) GsonProtectorUtils.fromJson(C19871112iA.LIZ, strBody, (Class) cls);
        }
        return null;
    }

    public static <T extends ECApiData> C21386718g2<T> LIZJ(T t2, Map<String, String> map, SsResponse<String> ssResponse) {
        int i;
        String str;
        boolean z;
        if (t2 != null) {
            i = t2.statusCode;
        } else {
            i = -1;
        }
        String imprId = "";
        if (t2 == null) {
            str = "";
        } else {
            str = t2.statusMessage;
            LogPbData logPbData = t2.logPb;
            if (logPbData != null) {
                imprId = logPbData.getImprId();
            }
        }
        if (t2 == null) {
            z = true;
        } else {
            z = false;
        }
        C21386718g2<T> c21386718g2 = new C21386718g2<>(i, str, imprId, map, ssResponse, z);
        if (t2 != null) {
            c21386718g2.LIZ = t2;
        }
        return c21386718g2;
    }

    public static <T> void LJIIJJI(C21386718g2<T>[] c21386718g2Arr, String str, Throwable th) {
        if (!EComABUtils.enableMonitorNetworkReport()) {
            return;
        }
        try {
            C21386718g2<T> c21386718g2 = c21386718g2Arr[0];
            if (c21386718g2 != null) {
                if (th != null) {
                    th.toString();
                }
                C21439318oW.LIZ(c21386718g2, str);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.n.ecn", "moapire", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e, "livecommerce new api monitor error");
        }
    }

    public static C1880850yw4 LJIIL(String str, String str2, String str3) {
        FilterNullArrayList filterNullArrayList = new FilterNullArrayList();
        filterNullArrayList.add(C19884912kO.LIZ("category_id", str));
        filterNullArrayList.add(C19884912kO.LIZ("shop_id", str2));
        filterNullArrayList.add(C19884912kO.LIZ("prefix", str3));
        return (C1880850yw4) GsonProtectorUtils.fromJson(C19871112iA.LIZ, LIZLLL(LIZ(C0OYD.LJJIJIL), filterNullArrayList), C1880850yw4.class);
    }

    public static Observable LJIIJ(final String str, final String str2, final String str3, final String str4, final String str5, final String str6, final String str7, final boolean z) {
        final String str8 = C0OYD.LJIIZILJ;
        OptCardUtil.debug(null, "getPopPromotion");
        return LIZIZ(str8, new InterfaceC19884712kM() { // from class: X.0OXM
            /* JADX WARN: Removed duplicated region for block: B:65:0x018a  */
            @Override // X.InterfaceC19884712kM
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final X.C21386718g2 execute() {
                /*
                    Method dump skipped, instructions count: 440
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0OXM.execute():X.18g2");
            }
        });
    }

    public static Observable LJIIIIZZ(final int i, final int i2, final String str, final String str2, final String str3, final String str4, final String str5, final String str6, final String str7, String str8, final List list, final Map map, final boolean z) {
        final String strRelease;
        if (str8 != null && !TextUtils.isEmpty(str8)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C0OYD.LIZ);
            sb.append(str8);
            strRelease = StringBuilderCache.release(sb);
        } else {
            strRelease = C0OYD.LJIIJ;
        }
        if (map != null && String.valueOf(42).equals(map.get("request_scene"))) {
            strRelease = "https://ecom5-normal-lq.ecombdapi.com/live/promotions/page/get/bottom/";
        }
        return LIZIZ(strRelease, new InterfaceC19884712kM<C0OQA>() { // from class: X.0OXQ
            @Override // X.InterfaceC19884712kM
            public final C21386718g2<C0OQA> execute() {
                Object obj;
                FilterNullArrayList filterNullArrayList = new FilterNullArrayList();
                Map map2 = map;
                if (map2 != null) {
                    for (Map.Entry entry : map2.entrySet()) {
                        filterNullArrayList.add(C19884912kO.LIZ((String) entry.getKey(), (String) entry.getValue()));
                    }
                }
                if (C624970OWm.LJII()) {
                    filterNullArrayList.add(C19884912kO.LIZ("author_open_id", str));
                } else {
                    filterNullArrayList.add(C19884912kO.LIZ("author_id", str));
                }
                filterNullArrayList.add(C19884912kO.LIZ("sec_author_id", str2));
                filterNullArrayList.add(C19884912kO.LIZ("room_id", str3));
                filterNullArrayList.add(C19884912kO.LIZ("room_unique_key", str4));
                filterNullArrayList.add(C19884912kO.LIZ("container_room_id", str5));
                filterNullArrayList.add(C19884912kO.LIZ("entrance_info", str6));
                filterNullArrayList.add(C19884912kO.LIZ("request_additions", str7));
                filterNullArrayList.add(C19884912kO.LIZ("use_promotion_v2", String.valueOf(z)));
                int i3 = i;
                if (i3 > 0) {
                    filterNullArrayList.add(C19884912kO.LIZ("request_scene", String.valueOf(i3)));
                }
                filterNullArrayList.add(C19884912kO.LIZ("height_percent", String.valueOf(i2)));
                List list2 = list;
                if (list2 != null && !list2.isEmpty()) {
                    JSONArray jSONArray = new JSONArray();
                    for (C1490130ols c1490130ols : list) {
                        c1490130ols.getClass();
                        try {
                            JSONObject jSONObject = new JSONObject();
                            String str9 = c1490130ols.LIZ;
                            if (str9 != null) {
                                jSONObject.put("product_id", str9);
                            }
                            String str10 = c1490130ols.LIZIZ;
                            if (str10 != null) {
                                jSONObject.put("promotion_id", str10);
                            }
                            String str11 = c1490130ols.LIZJ;
                            if (str11 != null) {
                                jSONObject.put("sku_id", str11);
                            }
                            Result.m1866constructorimpl(jSONObject);
                            obj = jSONObject;
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.a.li.liv.pro23.rep.res4.PageGetRequestProductInfo", "gjsonob", "java/lang/Throwable", ProfileManager.VERSION);
                            Object objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                            obj = objCreateFailure;
                        }
                        JSONObject jSONObject2 = new JSONObject();
                        if (Result.m1872isFailureimpl(obj)) {
                            obj = jSONObject2;
                        }
                        jSONArray.put(obj);
                    }
                    filterNullArrayList.add(C19884912kO.LIZ("product_infos", jSONArray.toString()));
                }
                filterNullArrayList.add(C19884912kO.LIZ("enable_ab_opt", String.valueOf(EComABUtils.enableListAbOpt())));
                filterNullArrayList.add(C19884912kO.LIZ("routine_optimize", String.valueOf(EComABUtils.enableServerRoutineOpt())));
                filterNullArrayList.add(C19884912kO.LIZ("routine_optimize_reverse_step", String.valueOf(EComABUtils.serverRoutineReverseStep())));
                String strLJJJJI = PromotionListController.LJZL(str3, str4).LJJJJI();
                if (!TextUtils.isEmpty(strLJJJJI)) {
                    filterNullArrayList.add(C19884912kO.LIZ("header_callback", strLJJJJI));
                }
                Map<String, String> mapLIZ = C19884412kJ.LIZ(filterNullArrayList);
                SsResponse<String> ssResponseLJ = C0OY9.LJ(strRelease, filterNullArrayList);
                C0OQA c0oqa = (C0OQA) C0OY9.LJII(ssResponseLJ, C0OQA.class);
                if (c0oqa != null) {
                    try {
                        if (c0oqa.LIZLLL() != null) {
                            for (ECPromotion eCPromotion : c0oqa.LIZLLL().values()) {
                                IECAPTService iECAPTService = (IECAPTService) ECSdk.INSTANCE.getService(IECAPTService.class);
                                if (iECAPTService != null) {
                                    String str12 = strRelease;
                                    String str13 = eCPromotion.promotionId;
                                    String strLIZ = c0oqa.LIZ();
                                    String str14 = eCPromotion.detailUrl;
                                    Gson gson = C19871112iA.LIZ;
                                    iECAPTService.record(new C347620DdF(str12, str13, strLIZ, str14, null, gson.toJson(eCPromotion.jumpDestination), gson.toJson(eCPromotion.eventParams)));
                                }
                            }
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.liv.n.ECNetworkAPI$7", "exe", "java/lang/Exception", ProfileManager.VERSION);
                        ECExceptionMonitor.ensureNotReachHere(e);
                    }
                }
                return C0OY9.LIZJ(c0oqa, mapLIZ, ssResponseLJ);
            }
        });
    }

    public static Observable<ECCurrentPromotion> LJIIIZ(final String str, final String str2, final String str3, final String str4, final String str5, final String str6, final boolean z, final boolean z2, final boolean z3, final boolean z4, final ECPopProductInfo eCPopProductInfo, String str7, final boolean z5, final Map<String, String> map) {
        final String strRelease;
        if (z) {
            if (str7 != null && !TextUtils.isEmpty(str7)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(C0OYD.LIZ);
                sb.append(str7);
                strRelease = StringBuilderCache.release(sb);
            } else {
                strRelease = C0OYD.LJIILLIIL;
            }
        } else if (C624970OWm.LJII()) {
            strRelease = C0OYD.LJIILL;
        } else {
            strRelease = C0OYD.LJIILJJIL;
        }
        OptCardUtil.debug(null, "getPopPromotion");
        return LIZIZ(strRelease, new InterfaceC19884712kM<ECCurrentPromotion>() { // from class: X.0OXN
            @Override // X.InterfaceC19884712kM
            public final C21386718g2<ECCurrentPromotion> execute() {
                int i;
                ECPromotion eCPromotion;
                IECAPTService iECAPTService;
                boolean z6;
                String str8;
                ECLivePerformanceMonitor eCLivePerformanceMonitorLIZ;
                ECLivePerformanceMonitor eCLivePerformanceMonitorLIZ2;
                IECLocalService eCLocalService;
                SsResponse<String> ssResponseLJI;
                boolean z7;
                FilterNullArrayList filterNullArrayList = new FilterNullArrayList();
                if (z5) {
                    i = 61;
                } else {
                    i = 62;
                }
                filterNullArrayList.add(C19884912kO.LIZ("request_scene", String.valueOf(i)));
                Map map2 = map;
                if (map2 != null) {
                    for (Map.Entry entry : map2.entrySet()) {
                        filterNullArrayList.add(C19884912kO.LIZ((String) entry.getKey(), (String) entry.getValue()));
                    }
                }
                filterNullArrayList.add(C19884912kO.LIZ("room_unique_key", str4));
                String str9 = "0";
                if (C624970OWm.LJII()) {
                    filterNullArrayList.add(C19884912kO.LIZ("author_open_id", str));
                    filterNullArrayList.add(C19884912kO.LIZ("sec_author_id", str2));
                    filterNullArrayList.add(C19884912kO.LIZ("room_id", str3));
                    filterNullArrayList.add(C19884912kO.LIZ("entrance_info", str5));
                    filterNullArrayList.add(C19884912kO.LIZ("op_type", str6));
                    filterNullArrayList.add(C19884912kO.LIZ("use_new_price", String.valueOf(LiveSettingKeys.getEC_LIVE_CARD_USE_NEW_PRICE())));
                    filterNullArrayList.add(C19884912kO.LIZ("opt_entrance_info", ProfileManager.VERSION));
                    filterNullArrayList.add(C19884912kO.LIZ("is_retry", String.valueOf(z4)));
                    if (z5) {
                        str9 = ProfileManager.VERSION;
                    }
                    filterNullArrayList.add(C19884912kO.LIZ("first_enter", str9));
                    ECPopProductInfo eCPopProductInfo2 = eCPopProductInfo;
                    if (eCPopProductInfo2 != null) {
                        filterNullArrayList.add(C19884912kO.LIZ("pop_product_info", eCPopProductInfo2.toJsonString()));
                    }
                    Map<String, String> mapLIZ = C19884412kJ.LIZ(filterNullArrayList);
                    if (z) {
                        ssResponseLJI = C0OY9.LJ(strRelease, filterNullArrayList);
                    } else {
                        ssResponseLJI = C0OY9.LJI(C0OYD.LJIILL, filterNullArrayList);
                    }
                    ECCurrentPromotion eCCurrentPromotion = (ECCurrentPromotion) C0OY9.LJII(ssResponseLJI, ECCurrentPromotion.class);
                    if (eCCurrentPromotion != null && eCCurrentPromotion.statusCode == 0) {
                        if (eCCurrentPromotion.getPromotions() != null && eCCurrentPromotion.getPromotions().size() > 0) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        C0OM5.LJ(strRelease.replaceFirst(C0OYD.LIZ, ""), str3, str4, z7);
                    }
                    C0OXC.LIZ(str3, str4, z3, eCCurrentPromotion);
                    return C0OY9.LIZJ(eCCurrentPromotion, mapLIZ, ssResponseLJI);
                }
                OptCardUtil.debug(null, "getPopPromotion request start");
                if (OptCardUtil.LIZ && (eCLocalService = ECLocalService.INSTANCE.getInstance()) != null) {
                    eCLocalService.LJ();
                }
                filterNullArrayList.add(C19884912kO.LIZ("author_id", str));
                filterNullArrayList.add(C19884912kO.LIZ("sec_author_id", str2));
                filterNullArrayList.add(C19884912kO.LIZ("room_id", str3));
                filterNullArrayList.add(C19884912kO.LIZ("entrance_info", str5));
                filterNullArrayList.add(C19884912kO.LIZ("op_type", str6));
                filterNullArrayList.add(C19884912kO.LIZ("use_new_price", String.valueOf(LiveSettingKeys.getEC_LIVE_CARD_USE_NEW_PRICE())));
                filterNullArrayList.add(C19884912kO.LIZ("opt_entrance_info", ProfileManager.VERSION));
                filterNullArrayList.add(C19884912kO.LIZ("is_retry", String.valueOf(z4)));
                if (z5) {
                    str9 = ProfileManager.VERSION;
                }
                filterNullArrayList.add(C19884912kO.LIZ("first_enter", str9));
                ECPopProductInfo eCPopProductInfo3 = eCPopProductInfo;
                if (eCPopProductInfo3 != null) {
                    filterNullArrayList.add(C19884912kO.LIZ("pop_product_info", eCPopProductInfo3.toJsonString()));
                }
                Map<String, String> mapLIZ2 = C19884412kJ.LIZ(filterNullArrayList);
                if (z2 && (eCLivePerformanceMonitorLIZ2 = C0OWI.LIZ()) != null) {
                    eCLivePerformanceMonitorLIZ2.LJIJ(Long.valueOf(SystemClock.elapsedRealtime()), "ec_perf_duration_shopping_card", "pop_api_pure_start");
                    String str10 = eCLivePerformanceMonitorLIZ2.LJIILIIL;
                    if (str10 != null) {
                        CommerceMonitorManager.INSTANCE.startMetricDurationMonitor(str10, MetricNames.POP_API_PURE_DURATION, null);
                    }
                }
                SsResponse<String> ssResponseLJ = C0OY9.LJ(strRelease, filterNullArrayList);
                OptCardUtil.debug(null, "getPopPromotion request end");
                if (z2 && (eCLivePerformanceMonitorLIZ = C0OWI.LIZ()) != null) {
                    eCLivePerformanceMonitorLIZ.LJIJ(Long.valueOf(SystemClock.elapsedRealtime()), "ec_perf_duration_shopping_card", "pop_api_pure_end");
                    String str11 = eCLivePerformanceMonitorLIZ.LJIILIIL;
                    if (str11 != null) {
                        CommerceMonitorManager.INSTANCE.stopMetricDurationMonitor(str11, MetricNames.POP_API_PURE_DURATION);
                    }
                }
                ECCurrentPromotion eCCurrentPromotion2 = (ECCurrentPromotion) C0OY9.LJII(ssResponseLJ, ECCurrentPromotion.class);
                if (eCCurrentPromotion2 != null && eCCurrentPromotion2.statusCode == 0) {
                    if (eCCurrentPromotion2.getPromotions() != null && eCCurrentPromotion2.getPromotions().size() > 0) {
                        ECPromotion eCPromotion2 = eCCurrentPromotion2.getPromotions().get(0);
                        if (eCPromotion2.eventParams == null) {
                            eCPromotion2.eventParams = new HashMap();
                        }
                        Map<String, String> map3 = eCPromotion2.eventParams;
                        if (z5) {
                            str8 = "enter_room";
                        } else {
                            str8 = "message";
                        }
                        map3.put("popup_scene", str8);
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    C0OM5.LJ(strRelease.replaceFirst(C0OYD.LIZ, ""), str3, str4, z6);
                }
                C624720OVn.LIZ.LIZ(str3, str4, eCCurrentPromotion2);
                C0OXC.LIZ(str3, str4, z3, eCCurrentPromotion2);
                if (eCCurrentPromotion2 != null) {
                    try {
                        String logId = eCCurrentPromotion2.getLogId();
                        if (eCCurrentPromotion2.getPromotions().size() == 1 && (eCPromotion = eCCurrentPromotion2.getPromotions().get(0)) != null && (iECAPTService = (IECAPTService) ECSdk.INSTANCE.getService(IECAPTService.class)) != null) {
                            String str12 = strRelease;
                            String str13 = eCPromotion.promotionId;
                            if (logId == null) {
                                logId = "";
                            }
                            String str14 = eCPromotion.detailUrl;
                            Gson gson = C19871112iA.LIZ;
                            iECAPTService.record(new C347620DdF(str12, str13, logId, str14, null, gson.toJson(eCPromotion.jumpDestination), gson.toJson(eCPromotion.eventParams)));
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.liv.n.ECNetworkAPI$10", "exe", "java/lang/Exception", ProfileManager.VERSION);
                        ECExceptionMonitor.ensureNotReachHere(e);
                    }
                }
                return C0OY9.LIZJ(eCCurrentPromotion2, mapLIZ2, ssResponseLJ);
            }
        });
    }
}
