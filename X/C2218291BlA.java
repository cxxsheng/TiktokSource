package X;

import Y.ACallableS16S1100000_26;
import Y.ACallableS1S2100100_26;
import Y.ACallableS1S3100000_26;
import Y.ACallableS433S0100000_47;
import Y.ACallableS6S2100000_26;
import android.net.Uri;
import android.util.Log;
import android.webkit.WebView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.model.Response;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.bullet.service.sdk.param.StringParam;
import com.bytedance.lynx.webview.TTWebSdk;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.bullet.transcode.GeckoFetcher;
import com.ss.android.ugc.aweme.bullet.utils.DefaultPathUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1BlA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2218291BlA {
    public static long LIZIZ;
    public static final C2218291BlA LIZ = new C2218291BlA();
    public static final Map<String, String> LIZJ = new ConcurrentHashMap();
    public static final Map<Integer, ConcurrentHashMap<String, C2218331BlE>> LIZLLL = MapsKt__MapsKt.mutableMapOf(TuplesKt.to(0, new ConcurrentHashMap()), TuplesKt.to(1, new ConcurrentHashMap()), TuplesKt.to(2, new ConcurrentHashMap()));

    public static String LJFF(String str) {
        List listSplit$default;
        String str2;
        if (str == null || (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"?"}, false, 0, 6, (Object) null)) == null || (str2 = (String) CollectionsKt___CollectionsKt.getOrNull(listSplit$default, 0)) == null) {
            return "";
        }
        return str2;
    }

    public static ConcurrentHashMap LJ(int i) {
        ConcurrentHashMap<String, C2218331BlE> concurrentHashMap = LIZLLL.get(Integer.valueOf(i));
        if (concurrentHashMap == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getUrlToTranscodeMobParamsMap: transcodeTypeCode ");
            sb.append(i);
            sb.append(" not found！Stacktrace: ");
            sb.append(Log.getStackTraceString(new Throwable()));
            C1181120gjT.LIZLLL("SSMobHelper", StringBuilderCache.release(sb));
            return new ConcurrentHashMap();
        }
        return concurrentHashMap;
    }

    public static EventMapBuilder LIZ(BulletContext bulletContext) throws JSONException {
        ISchemaData schemaData;
        String value;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (bulletContext != null && (schemaData = bulletContext.getSchemaData()) != null && (value = new StringParam(schemaData, "track_duration_custom_params", "").getValue()) != null) {
            try {
                JSONObject jSONObject = new JSONObject(value);
                if (!jSONObject.has("search_type")) {
                    jSONObject.put("search_type", "total_website");
                }
                if (!jSONObject.has("enter_from")) {
                    jSONObject.put("enter_from", "general");
                }
                Iterator<String> itKeys = jSONObject.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    eventMapBuilderNewBuilder.appendParam(next, jSONObject.opt(next));
                }
                eventMapBuilderNewBuilder.appendParam("search_keyword", JSONObjectProtectorUtils.getString(jSONObject, "query"));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.ut.sea29", "bucomp", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        return eventMapBuilderNewBuilder;
    }

    public static void LJJII(String urlWithQueries) {
        Intrinsics.checkNotNullParameter(urlWithQueries, "urlWithQueries");
        String strLJFF = LJFF(urlWithQueries);
        C2218331BlE c2218331BlE = (C2218331BlE) LJ(0).get(strLJFF);
        if (c2218331BlE != null) {
            c2218331BlE.LJIIIIZZ = 1;
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setIsPreTranscodeData: url ");
        sb.append(strLJFF);
        sb.append(" not found! Stacktrace: ");
        sb.append(Log.getStackTraceString(new Throwable()));
        C1181120gjT.LIZLLL("SSMobHelper", StringBuilderCache.release(sb));
    }

    public static void LJIIL(ISchemaData iSchemaData, final String buttonType) {
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        final EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        LIZJ(iSchemaData, eventMapBuilderNewBuilder);
        Task.call(new Callable() { // from class: X.02J3
            @Override // java.util.concurrent.Callable
            public final Object call() {
                eventMapBuilderNewBuilder.appendParam("button_type", buttonType);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("search_page_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.bullet.utils.SearchSynthesisMobHelper", "com.ss.android.ugc.aweme.bullet.utils.SearchSynthesisMobHelper$mobSearchPageClick$1", "call", "()V", "0");
                return Unit.INSTANCE;
            }
        }, ThreadPoolHelper.getBackgroundExecutor());
    }

    public static void LJIILIIL(ISchemaData iSchemaData, final String buttonType) throws JSONException {
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        final EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        LIZJ(iSchemaData, eventMapBuilderNewBuilder);
        Task.call(new Callable() { // from class: X.02J5
            @Override // java.util.concurrent.Callable
            public final Object call() {
                eventMapBuilderNewBuilder.appendParam("button_type", buttonType);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("search_page_panel_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.bullet.utils.SearchSynthesisMobHelper", "com.ss.android.ugc.aweme.bullet.utils.SearchSynthesisMobHelper$mobSearchPagePanelClick$1", "call", "()V", "0");
                return Unit.INSTANCE;
            }
        }, ThreadPoolHelper.getBackgroundExecutor());
    }

    public static void LJIL(ISchemaData iSchemaData, String moduleName) {
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        Task.call(new ACallableS16S1100000_26(iSchemaData, moduleName, 6), ThreadPoolHelper.getBackgroundExecutor());
    }

    public static void LJJI(int i, String urlWithQueries) {
        Intrinsics.checkNotNullParameter(urlWithQueries, "urlWithQueries");
        LJ(i).remove(LJFF(urlWithQueries));
    }

    public static void LJIIZILJ(int i, String urlWithQueries) {
        Intrinsics.checkNotNullParameter(urlWithQueries, "urlWithQueries");
        C2218331BlE c2218331BlE = (C2218331BlE) LJ(i).get(LJFF(urlWithQueries));
        if (c2218331BlE == null) {
            return;
        }
        Task.call(new ACallableS433S0100000_47(c2218331BlE, 12), ThreadPoolHelper.getBackgroundExecutor());
    }

    public static void LJIJ(int i, String urlWithQueries) {
        Intrinsics.checkNotNullParameter(urlWithQueries, "urlWithQueries");
        C2218331BlE c2218331BlE = (C2218331BlE) LJ(i).get(LJFF(urlWithQueries));
        if (c2218331BlE == null) {
            return;
        }
        Task.call(new ACallableS433S0100000_47(c2218331BlE, 13), ThreadPoolHelper.getBackgroundExecutor());
    }

    public static void LIZJ(ISchemaData iSchemaData, EventMapBuilder eventMapBuilder) throws JSONException {
        if (iSchemaData != null) {
            eventMapBuilder.appendParam("url", iSchemaData.getUrl().getQueryParameter("url"));
            String value = new StringParam(iSchemaData, "track_duration_custom_params", "").getValue();
            if (value != null) {
                try {
                    JSONObject jSONObject = new JSONObject(value);
                    eventMapBuilder.appendParam("enter_from", jSONObject.optString("enter_from"));
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("search_id", jSONObject.optString("search_id"));
                    jSONObject2.put("search_keyword", jSONObject.optString("search_keyword"));
                    jSONObject2.put("search_result_id", jSONObject.optString("search_result_id"));
                    jSONObject2.put("token_type", jSONObject.optString("token_type"));
                    eventMapBuilder.appendParam("search_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.ut.sea29", "buseapagcomp", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
    }

    public static void LIZLLL(ISchemaData iSchemaData, EventMapBuilder eventMapBuilder) {
        if (iSchemaData != null) {
            String queryParameter = iSchemaData.getUrl().getQueryParameter("url");
            eventMapBuilder.appendParam("url", queryParameter);
            eventMapBuilder.appendParam("scheme", iSchemaData.getOriginUrl().toString());
            if (queryParameter != null) {
                eventMapBuilder.appendParam("host", Uri.parse(queryParameter).getHost());
            }
            String value = new StringParam(iSchemaData, "track_duration_custom_params", "").getValue();
            if (value != null) {
                try {
                    JSONObject jSONObject = new JSONObject(value);
                    eventMapBuilder.appendParam("enter_from", jSONObject.optString("enter_from"));
                    eventMapBuilder.appendParam("query", jSONObject.optString("search_keyword"));
                    eventMapBuilder.appendParam("search_keyword", jSONObject.optString("search_keyword"));
                    eventMapBuilder.appendParam("search_id", jSONObject.optString("search_id"));
                    eventMapBuilder.appendParam("search_result_id", jSONObject.optString("search_result_id"));
                    eventMapBuilder.appendParam("doc_id", jSONObject.optString("search_result_id"));
                    eventMapBuilder.appendParam("token_type", jSONObject.optString("token_type"));
                    eventMapBuilder.appendParam("log_pb", jSONObject.optString("log_pb"));
                    eventMapBuilder.appendParam("rank", jSONObject.optString("rank"));
                    if (jSONObject.has("search_type")) {
                        eventMapBuilder.appendParam("search_type", jSONObject.optString("search_type"));
                    } else {
                        eventMapBuilder.appendParam("search_type", jSONObject.optString("search_subtab_name"));
                    }
                    eventMapBuilder.appendParam("search_source", jSONObject.optString("search_source"));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.ut.sea29", "buwemocomp", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
    }

    public static void LJI(C2218281Bl9 c2218281Bl9, String url) {
        Map<String, String> queryItems;
        String str;
        ISchemaData schemaData;
        Intrinsics.checkNotNullParameter(url, "url");
        if (c2218281Bl9 == null) {
            return;
        }
        BulletContext bulletContext = c2218281Bl9.LIZ;
        if (bulletContext != null && (schemaData = bulletContext.getSchemaData()) != null) {
            queryItems = schemaData.getQueryItems();
        } else {
            queryItems = null;
        }
        String str2 = c2218281Bl9.LIZIZ.LIZ().getStr();
        String strLJFF = LJFF(url);
        ConcurrentHashMap concurrentHashMapLJ = LJ(2);
        if (queryItems == null || (str = queryItems.get("track_duration_custom_params")) == null) {
            str = "";
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            C2218331BlE c2218331BlE = new C2218331BlE(null);
            Intrinsics.checkNotNullParameter(str2, "<set-?>");
            c2218331BlE.LIZ = str2;
            Intrinsics.checkNotNullParameter(strLJFF, "<set-?>");
            c2218331BlE.LIZJ = strLJFF;
            c2218331BlE.LIZLLL = "content_preload";
            Map<String, ? extends Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("search_id", jSONObject.optString("search_id")), TuplesKt.to("search_result_id", jSONObject.optString("search_result_id")), TuplesKt.to("search_keyword", jSONObject.optString("search_keyword")));
            Intrinsics.checkNotNullParameter(mapMutableMapOf, "<set-?>");
            c2218331BlE.LJI = mapMutableMapOf;
            c2218331BlE.LJII = "preload_transcode";
            concurrentHashMapLJ.put(strLJFF, c2218331BlE);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.ut.sea29", "initNovelPreloadTranscodeMobInner", "java/lang/Exception", ProfileManager.VERSION);
        }
        LJJ(2, url, "transcode_process_total", true);
    }

    public static void LJIJJLI(ISchemaData iSchemaData, String moduleName, String buttonType) {
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        Task.call(new ACallableS6S2100000_26(iSchemaData, moduleName, buttonType, 3), ThreadPoolHelper.getBackgroundExecutor());
    }

    public static void LJJIFFI(int i, int i2, String urlWithQueries) {
        Intrinsics.checkNotNullParameter(urlWithQueries, "urlWithQueries");
        String strLJFF = LJFF(urlWithQueries);
        C2218331BlE c2218331BlE = (C2218331BlE) LJ(i).get(strLJFF);
        if (c2218331BlE != null) {
            c2218331BlE.LJIIIZ = i2;
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setDataFromServer: url ");
        sb.append(strLJFF);
        sb.append(" not found! Stacktrace: ");
        sb.append(Log.getStackTraceString(new Throwable()));
        C1181120gjT.LIZLLL("SSMobHelper", StringBuilderCache.release(sb));
    }

    public static void LJII(String urlWithQueries, String pageType, String mobParams) {
        Intrinsics.checkNotNullParameter(urlWithQueries, "urlWithQueries");
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        String strLJFF = LJFF(urlWithQueries);
        ConcurrentHashMap concurrentHashMapLJ = LJ(1);
        try {
            JSONObject jSONObject = new JSONObject(mobParams);
            C2218331BlE c2218331BlE = new C2218331BlE(null);
            c2218331BlE.LIZ = pageType;
            Intrinsics.checkNotNullParameter(strLJFF, "<set-?>");
            c2218331BlE.LIZJ = strLJFF;
            c2218331BlE.LIZLLL = "general_card_show";
            Map<String, ? extends Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("search_id", jSONObject.optString("search_id")), TuplesKt.to("search_result_id", jSONObject.optString("search_result_id")), TuplesKt.to("search_keyword", jSONObject.optString("search_keyword")));
            Intrinsics.checkNotNullParameter(mapMutableMapOf, "<set-?>");
            c2218331BlE.LJI = mapMutableMapOf;
            c2218331BlE.LJII = "pre_transcode";
            c2218331BlE.LJIIIIZZ = 1;
            concurrentHashMapLJ.put(strLJFF, c2218331BlE);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.ut.sea29", "initPreTranscodeMob", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LJJIII(int i, String urlWithQueries, String subPageType) {
        Intrinsics.checkNotNullParameter(urlWithQueries, "urlWithQueries");
        Intrinsics.checkNotNullParameter(subPageType, "subPageType");
        String strLJFF = LJFF(urlWithQueries);
        C2218331BlE c2218331BlE = (C2218331BlE) LJ(i).get(strLJFF);
        if (c2218331BlE != null) {
            c2218331BlE.LIZIZ = subPageType;
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setSubPageType: url ");
        sb.append(strLJFF);
        sb.append(" not found! Stacktrace: ");
        sb.append(Log.getStackTraceString(new Throwable()));
        C1181120gjT.LIZLLL("SSMobHelper", StringBuilderCache.release(sb));
    }

    public static void LJJIIJ(int i, String originalUrl, String redirectedUrl) {
        Intrinsics.checkNotNullParameter(originalUrl, "originalUrl");
        Intrinsics.checkNotNullParameter(redirectedUrl, "redirectedUrl");
        String strLJFF = LJFF(originalUrl);
        String strLJFF2 = LJFF(redirectedUrl);
        C2218331BlE c2218331BlE = (C2218331BlE) LJ(i).get(strLJFF);
        if (c2218331BlE != null) {
            Intrinsics.checkNotNullParameter(strLJFF2, "<set-?>");
            c2218331BlE.LIZJ = strLJFF2;
            LIZ.getClass();
            LJ(i).put(strLJFF2, c2218331BlE);
            LJ(i).remove(strLJFF);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateRedirectedUrl: url ");
        sb.append(strLJFF);
        sb.append(" not found! Stacktrace: ");
        sb.append(Log.getStackTraceString(new Throwable()));
        C1181120gjT.LIZLLL("SSMobHelper", StringBuilderCache.release(sb));
    }

    public static EventMapBuilder LIZIZ(WebView webView, String url, ContextProviderFactory providerFactory) {
        String queryParameter;
        String url2;
        ISchemaData schemaData;
        Uri url3;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        BulletContext bulletContext = (BulletContext) providerFactory.provideInstance(BulletContext.class);
        String title = null;
        if (bulletContext == null || (schemaData = bulletContext.getSchemaData()) == null || (url3 = schemaData.getUrl()) == null || (queryParameter = url3.getQueryParameter("track_duration_custom_params")) == null) {
            queryParameter = "";
        }
        try {
            JSONObject jSONObject = new JSONObject(queryParameter);
            eventMapBuilderNewBuilder.appendParam("doc_id", JSONObjectProtectorUtils.getString(jSONObject, "search_result_id"));
            eventMapBuilderNewBuilder.appendParam("search_id", JSONObjectProtectorUtils.getString(jSONObject, "search_id"));
            eventMapBuilderNewBuilder.appendParam("search_result_id", JSONObjectProtectorUtils.getString(jSONObject, "search_result_id"));
            eventMapBuilderNewBuilder.appendParam("query", JSONObjectProtectorUtils.getString(jSONObject, "query"));
            if (jSONObject.has("search_type")) {
                eventMapBuilderNewBuilder.appendParam("search_subtab_name", JSONObjectProtectorUtils.getString(jSONObject, "search_type"));
            } else {
                eventMapBuilderNewBuilder.appendParam("search_subtab_name", JSONObjectProtectorUtils.getString(jSONObject, "search_subtab_name"));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.ut.sea29", "buscccomp", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (webView != null) {
            url2 = webView.getUrl();
        } else {
            url2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("url", url2);
        if (webView != null) {
            title = webView.getTitle();
        }
        eventMapBuilderNewBuilder.appendParam("url_site_name", title);
        eventMapBuilderNewBuilder.appendParam("outbound_site", url);
        eventMapBuilderNewBuilder.appendParam("is_ttweb", TTWebSdk.isTTWebView() ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("is_new_form", 0);
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        return eventMapBuilderNewBuilder;
    }

    public static void LJIIIIZZ(C2218281Bl9 c2218281Bl9, String url, String enterMethod) {
        Map<String, String> queryItems;
        String str;
        ISchemaData schemaData;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        if (c2218281Bl9 == null) {
            return;
        }
        BulletContext bulletContext = c2218281Bl9.LIZ;
        String str2 = null;
        if (bulletContext != null && (schemaData = bulletContext.getSchemaData()) != null) {
            queryItems = schemaData.getQueryItems();
        } else {
            queryItems = null;
        }
        String str3 = c2218281Bl9.LIZIZ.LIZ().getStr();
        String strLJFF = LJFF(url);
        ConcurrentHashMap concurrentHashMapLJ = LJ(0);
        if (queryItems == null || (str = queryItems.get("track_duration_custom_params")) == null) {
            str = "";
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            C2218331BlE c2218331BlE = new C2218331BlE(null);
            Intrinsics.checkNotNullParameter(str3, "<set-?>");
            c2218331BlE.LIZ = str3;
            Intrinsics.checkNotNullParameter(strLJFF, "<set-?>");
            c2218331BlE.LIZJ = strLJFF;
            c2218331BlE.LIZLLL = enterMethod;
            Map<String, ? extends Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("search_id", jSONObject.optString("search_id")), TuplesKt.to("search_result_id", jSONObject.optString("search_result_id")), TuplesKt.to("search_keyword", jSONObject.optString("search_keyword")));
            Intrinsics.checkNotNullParameter(mapMutableMapOf, "<set-?>");
            c2218331BlE.LJI = mapMutableMapOf;
            c2218331BlE.LJII = "real_time";
            concurrentHashMapLJ.put(strLJFF, c2218331BlE);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.ut.sea29", "initRealTimeTranscodeMobInner", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (queryItems != null) {
            str2 = queryItems.get("is_hit_blacklist");
        }
        if (Intrinsics.areEqual(str2, ProfileManager.VERSION)) {
            LJIJJ(0, 5, strLJFF, "命中黑名单，转码失败");
        }
        LJJ(0, url, "transcode_process_total", true);
    }

    public static void LJIJI(int i, int i2, String urlWithQueries) {
        Intrinsics.checkNotNullParameter(urlWithQueries, "urlWithQueries");
        String strLJFF = LJFF(urlWithQueries);
        ConcurrentHashMap concurrentHashMapLJ = LJ(i2);
        C2218331BlE c2218331BlE = (C2218331BlE) concurrentHashMapLJ.get(strLJFF);
        if (c2218331BlE != null) {
            if (i != 0) {
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                if (i != 5) {
                                    if (i == 7) {
                                        c2218331BlE.LJ = 100011;
                                        c2218331BlE.LJFF = "影视转码前端返回页面类型是详情页且获取到了视频链接";
                                    }
                                } else {
                                    c2218331BlE.LJ = 8;
                                    c2218331BlE.LJFF = "提取视频地址失败";
                                }
                            } else {
                                c2218331BlE.LJ = 100010;
                                c2218331BlE.LJFF = "影视转码前端转码脚本执行超时";
                            }
                        } else {
                            c2218331BlE.LJ = 100009;
                            c2218331BlE.LJFF = "影视转码前端返回的页面类型既不是详情页也不是播放页";
                        }
                    } else {
                        c2218331BlE.LJ = 7;
                        c2218331BlE.LJFF = "脚本提取数据失败，转码失败";
                    }
                } else {
                    c2218331BlE.LJ = 8;
                    c2218331BlE.LJFF = "提取视频地址失败";
                }
            } else {
                c2218331BlE.LJ = 0;
                if (i2 == 1) {
                    LIZ.getClass();
                    LJIIZILJ(i2, strLJFF);
                } else if (i2 == 1) {
                }
            }
            LIZ.getClass();
            LJIJ(i2, strLJFF);
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("mobSearchWebTranscodeResultByErrorCode: url ");
            sb.append(strLJFF);
            sb.append(" not found !Stacktrace: ");
            sb.append(Log.getStackTraceString(new Throwable()));
            C1181120gjT.LIZLLL("SSMobHelper", StringBuilderCache.release(sb));
        }
        if (i2 == 1) {
            concurrentHashMapLJ.remove(strLJFF);
        }
    }

    public static void LJIILJJIL(ISchemaData iSchemaData, String duration, String scene, String code) {
        Intrinsics.checkNotNullParameter(duration, "duration");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(code, "code");
        Task.call(new ACallableS1S3100000_26(iSchemaData, scene, duration, code, 2), ThreadPoolHelper.getBackgroundExecutor());
    }

    public static void LJIIJJI(WebView webView, String url, String clickButton, ContextProviderFactory providerFactory) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(clickButton, "clickButton");
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        EventMapBuilder eventMapBuilderLIZIZ = LIZIZ(webView, url, providerFactory);
        try {
            eventMapBuilderLIZIZ.appendParam("click_button", clickButton);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.ut.sea29", "msccjurejcl", "java/lang/Exception", ProfileManager.VERSION);
        }
        Map<String, String> mapBuilder = eventMapBuilderLIZIZ.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        TrackerAttributionWrapper.appLogNewUtilsOnEventV3("scc_jump_reject_click", FormatExtensionKtKt.toJSONObject(mapBuilder), "com.ss.android.ugc.aweme.bullet.utils.SearchSynthesisMobHelper", "com.ss.android.ugc.aweme.bullet.utils.SearchSynthesisMobHelper", "mobSCCJumpRejectClick", "(Landroid/webkit/WebView;Ljava/lang/String;Ljava/lang/String;Lcom/bytedance/ies/bullet/core/model/context/ContextProviderFactory;)V", "0");
    }

    public static void LJIJJ(int i, int i2, String urlWithQueries, String transcodeResultReason) {
        Intrinsics.checkNotNullParameter(urlWithQueries, "urlWithQueries");
        Intrinsics.checkNotNullParameter(transcodeResultReason, "transcodeResultReason");
        String strLJFF = LJFF(urlWithQueries);
        C2218331BlE c2218331BlE = (C2218331BlE) LJ(i).get(strLJFF);
        if (c2218331BlE != null) {
            c2218331BlE.LJ = i2;
            c2218331BlE.LJFF = transcodeResultReason;
            LIZ.getClass();
            LJIJ(i, strLJFF);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mobTranscodeProcessExitEvent: url ");
        sb.append(strLJFF);
        sb.append(" not found! Stacktrace: ");
        sb.append(Log.getStackTraceString(new Throwable()));
        C1181120gjT.LIZLLL("SSMobHelper", StringBuilderCache.release(sb));
    }

    public static void LJIIIZ(Response response, String str, long j, int i) throws JSONException {
        int i2;
        if (response != null && response.isSucceed()) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("result", i2);
        if (i != 1) {
            if (i == 2) {
                jSONObject.put("channel", "search_web_optimization_common");
                jSONObject.put("bundle", "common_script/dist/index.js");
                jSONObject.put("url", GeckoFetcher.Normal.LIZIZ());
            }
        } else {
            jSONObject.put("channel", "search_web_optimization_novel");
            jSONObject.put("bundle", "index.js");
            jSONObject.put("url", GeckoFetcher.Novel.LIZIZ());
        }
        if (i2 != 0 && response != null) {
            jSONObject.put("source_version", response.getVersion());
            jSONObject.put("source_from", response.getFrom());
            jSONObject.put("origin_from", response.getOriginFrom());
            jSONObject.put("is_cache", response.isCache() ? 1 : 0);
            jSONObject.put("is_online", !C1532150pre.LJII() ? 1 : 0);
            if (str != null) {
                try {
                    jSONObject.put("js", str.subSequence(0, 50));
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bul.ut.sea29", "mobGeckoFetchResult", "java/lang/Throwable", ProfileManager.VERSION);
                }
                jSONObject.put("inject_time", System.currentTimeMillis() - j);
            } else {
                jSONObject.put("js", "null");
            }
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("search_novel_transcode_js_fetch_result", jSONObject, "com.ss.android.ugc.aweme.bullet.utils.SearchSynthesisMobHelper", "com.ss.android.ugc.aweme.bullet.utils.SearchSynthesisMobHelper", "mobGeckoFetchResult", "(Lcom/bytedance/forest/model/Response;Ljava/lang/String;JI)V", "0");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static void LJJ(int i, String urlWithQueries, String eventName, boolean z) {
        Intrinsics.checkNotNullParameter(urlWithQueries, "urlWithQueries");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        String strLJFF = LJFF(urlWithQueries);
        C2218331BlE c2218331BlE = (C2218331BlE) LJ(i).get(strLJFF);
        if (c2218331BlE != null) {
            switch (eventName.hashCode()) {
                case -1648959332:
                    if (eventName.equals("transcode_page_render")) {
                        if (Intrinsics.areEqual(c2218331BlE.LIZ, "novel") || Intrinsics.areEqual(c2218331BlE.LIZ, UGCMonitor.TYPE_VIDEO)) {
                            if (z) {
                                c2218331BlE.LJIJ = System.currentTimeMillis();
                                break;
                            } else {
                                c2218331BlE.LJIJI = System.currentTimeMillis();
                                break;
                            }
                        }
                    }
                    break;
                case -1631329864:
                    if (eventName.equals("original_website_load")) {
                        if (z) {
                            c2218331BlE.LJIIJ = System.currentTimeMillis();
                            break;
                        } else {
                            c2218331BlE.LJIIJJI = System.currentTimeMillis();
                            break;
                        }
                    }
                    break;
                case -1498144351:
                    if (eventName.equals("fe_script_transcode")) {
                        if (z) {
                            c2218331BlE.LJIILLIIL = System.currentTimeMillis();
                            break;
                        } else {
                            c2218331BlE.LJIIZILJ = System.currentTimeMillis();
                            break;
                        }
                    }
                    break;
                case -96451766:
                    if (eventName.equals("transcode_process_total")) {
                        if (z) {
                            c2218331BlE.LJIJJ = System.currentTimeMillis();
                            break;
                        } else {
                            c2218331BlE.LJIJJLI = System.currentTimeMillis();
                            break;
                        }
                    }
                    break;
                case 2047712886:
                    if (eventName.equals("server_data_request")) {
                        if (z) {
                            c2218331BlE.LJIILJJIL = System.currentTimeMillis();
                            break;
                        } else {
                            c2218331BlE.LJIILL = System.currentTimeMillis();
                            break;
                        }
                    }
                    break;
                case 2115102078:
                    if (eventName.equals("network_request")) {
                        if (z) {
                            c2218331BlE.LJIIL = System.currentTimeMillis();
                            break;
                        } else {
                            c2218331BlE.LJIILIIL = System.currentTimeMillis();
                            break;
                        }
                    }
                    break;
            }
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("recordEventStartOrFinish: url ");
        sb.append(strLJFF);
        sb.append(" not found! Stacktrace: ");
        sb.append(Log.getStackTraceString(new Throwable()));
        C1181120gjT.LIZLLL("SSMobHelper", StringBuilderCache.release(sb));
    }

    public static void LJIIJ(int i, String url, long j, long j2, long j3) throws JSONException {
        Intrinsics.checkNotNullParameter(url, "url");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("origin_url", url);
        jSONObject.put("decrypt_cost", j3 - j2);
        jSONObject.put("request_cost", j2 - j);
        jSONObject.put("cost", j3 - j);
        jSONObject.put("result", i);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("search_novel_transcode_get_server_data_cost", jSONObject, "com.ss.android.ugc.aweme.bullet.utils.SearchSynthesisMobHelper", "com.ss.android.ugc.aweme.bullet.utils.SearchSynthesisMobHelper", "mobNovelGetServerDataCost", "(Ljava/lang/String;JJJI)V", "0");
    }

    public static void LJIILLIIL(C2218291BlA c2218291BlA, long j, ISchemaData iSchemaData, String str, String str2, int i) {
        String str3 = str;
        String str4 = null;
        if ((i & 4) != 0) {
            str3 = null;
        }
        if ((i & 8) == 0) {
            str4 = str2;
        }
        c2218291BlA.getClass();
        Task.call(new ACallableS1S2100100_26(j, iSchemaData, str4, str3, 2), ThreadPoolHelper.getBackgroundExecutor());
    }

    public static void LJIILL(C2218291BlA c2218291BlA, final long j, final int i, final String blankReason, final ISchemaData iSchemaData, final String scene, String str, final int i2, final Integer num, final String str2, Integer num2, Integer num3, Integer num4, Integer num5, String str3, int i3) {
        final Integer num6 = num5;
        final Integer num7 = num4;
        final Integer num8 = num2;
        final Integer num9 = num3;
        final String str4 = str;
        final String str5 = null;
        if ((i3 & 32) != 0) {
            str4 = null;
        }
        if ((i3 & 512) != 0) {
            num8 = null;
        }
        if ((i3 & 1024) != 0) {
            num9 = null;
        }
        if ((i3 & 2048) != 0) {
            num7 = null;
        }
        if ((i3 & 4096) != 0) {
            num6 = null;
        }
        if ((i3 & 8192) == 0) {
            str5 = str3;
        }
        c2218291BlA.getClass();
        Intrinsics.checkNotNullParameter(blankReason, "blankReason");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Task.call(new Callable() { // from class: X.0gqZ
            @Override // java.util.concurrent.Callable
            public final Object call() {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                C2218291BlA c2218291BlA2 = C2218291BlA.LIZ;
                ISchemaData iSchemaData2 = iSchemaData;
                Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
                c2218291BlA2.getClass();
                C2218291BlA.LIZLLL(iSchemaData2, eventMapBuilderNewBuilder);
                eventMapBuilderNewBuilder.appendParam("duration", j);
                eventMapBuilderNewBuilder.appendParam("is_blank", i);
                eventMapBuilderNewBuilder.appendParam("blank_reason", blankReason);
                eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, scene);
                eventMapBuilderNewBuilder.appendParam("load_status", i2);
                eventMapBuilderNewBuilder.appendParam("page_type", str5);
                Integer num10 = num;
                if (num10 != null) {
                    eventMapBuilderNewBuilder.appendParam("err_no", num10.intValue());
                }
                String str6 = str2;
                if (str6 != null) {
                    eventMapBuilderNewBuilder.appendParam("err_msg", str6);
                }
                if (DefaultPathUtils.INSTANCE.isNotNullOrEmpty(str4)) {
                    eventMapBuilderNewBuilder.appendParam("url", str4);
                }
                Integer num11 = num8;
                if (num11 != null) {
                    eventMapBuilderNewBuilder.appendParam("should_show_transcoding_dialog", num11.intValue());
                }
                Integer num12 = num9;
                if (num12 != null) {
                    eventMapBuilderNewBuilder.appendParam("is_transcoded", num12.intValue());
                }
                Integer num13 = num7;
                if (num13 != null) {
                    eventMapBuilderNewBuilder.appendParam("can_be_transcoded", num13.intValue());
                }
                Integer num14 = num6;
                if (num14 != null) {
                    eventMapBuilderNewBuilder.appendParam("enable_transcoded", num14.intValue());
                }
                TrackerAttributionWrapper.mobClickHelperOnEventV3("search_web_exit_blank_check", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.bullet.utils.SearchSynthesisMobHelper", "com.ss.android.ugc.aweme.bullet.utils.SearchSynthesisMobHelper$mobSearchWebExitBlankCheckInner$1", "call", "()V", "0");
                return Unit.INSTANCE;
            }
        }, ThreadPoolHelper.getBackgroundExecutor());
    }
}
