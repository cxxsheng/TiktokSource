package X;

import Y.AConsumerS101S0100000_14;
import android.net.Uri;
import com.bytedance.android.ec.sdk.helper.ECNetworkService;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.commerce.sdk.mall.prefetch.MallPreFetchApi;
import com.ss.android.ugc.aweme.commerce.sdk.proxy.CommerceMainServiceUtil;
import com.ss.android.ugc.aweme.commerce.sdk.setting.prefetch.ECPrefetchSetting;
import com.ss.android.ugc.aweme.kiwi.util.QExecutor;
import com.ss.android.ugc.aweme.live.ILive;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.camera.sdk.BuildConfig;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS65S1000000_14;
import kotlin.jvm.internal.ALambdaS96S1200000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0NHH, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NHH {
    public static final C0NHH LIZ = new C0NHH();
    public static Uri LIZIZ = Uri.EMPTY;
    public static final Map<String, C0NHI> LIZJ = new LinkedHashMap();
    public static final Map<String, C0NH9> LIZLLL = new LinkedHashMap();
    public static final Map<String, C0NHK> LJ = new LinkedHashMap();
    public static final Map<String, JSONObject> LJFF;
    public static JSONObject LJI;
    public static long LJII;

    static {
        new LinkedHashMap();
        LJFF = new LinkedHashMap();
        LJII = 30000L;
    }

    public static Map LIZJ() {
        String str;
        String str2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        ECPrefetchSetting.LIZ.getClass();
        boolean zLIZ = ECPrefetchSetting.LIZ().LIZ();
        String str3 = ProfileManager.VERSION;
        if (!zLIZ) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        if (!ECPrefetchSetting.LIZ().LIZJ()) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        sb2.append(str2);
        String strRelease2 = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(strRelease2);
        List<String> listLJFF = ECPrefetchSetting.LIZ().LJFF();
        if (listLJFF == null || listLJFF.isEmpty()) {
            str3 = "0";
        }
        sb3.append(str3);
        return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("ec_mall_preload_image_opt", StringBuilderCache.release(sb3)));
    }

    public final void LIZLLL(String str, Throwable th) {
        C0NHK c0nhk = (C0NHK) ((LinkedHashMap) LJ).get(str);
        if (c0nhk != null) {
            c0nhk.LJ(Long.valueOf(System.currentTimeMillis()));
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("net fail reason is : ");
        sb.append(th);
        LJI(new C0NHI("", 2, StringBuilderCache.release(sb)), str);
    }

    public final void LJ(String str, String str2) {
        C0NHK c0nhk = (C0NHK) ((LinkedHashMap) LJ).get(str);
        if (c0nhk != null) {
            c0nhk.LJ(Long.valueOf(System.currentTimeMillis()));
        }
        LJI(new C0NHI(str2, 1, null), str);
    }

    public final void LJI(C0NHI c0nhi, String str) {
        C0NH9 c0nh9Remove = LIZLLL.remove(str);
        if (c0nh9Remove == null) {
            LIZJ.put(str, c0nhi);
            return;
        }
        int i = c0nhi.LIZIZ;
        if (i != 1) {
            if (i != 2) {
                return;
            }
            LIZIZ(str, i, c0nh9Remove, "");
            return;
        }
        LJII(str, c0nhi, c0nh9Remove);
    }

    public static String LJFF(long j, String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        LJII = j;
        if (!StringsKt__StringsKt.contains$default((CharSequence) url, (CharSequence) "ecom_prefetch", false, 2, (Object) null)) {
            return "";
        }
        try {
            LIZIZ = Uri.parse(url);
            final String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            System.currentTimeMillis();
            QExecutor.INSTANCE.main().postDelayed(new Runnable() { // from class: X.0NHG
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String str = string;
                    C0NHH.LIZJ.remove(str);
                    C0NHH.LJ.remove(str);
                    C0NHH.LIZLLL.remove(str);
                }
            }, LJII);
            LIZJ.put(string, null);
            LJ.put(string, new C0NHK(null, null, Long.valueOf(System.currentTimeMillis()), null, null, null));
            ThreadPoolHelper.getIOExecutor().submit(new Runnable() { // from class: X.0NHJ
                public CallbackRunnable _d_p;

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r11v2, types: [java.util.List] */
                /* JADX WARN: Type inference failed for: r11v3, types: [java.lang.Iterable] */
                /* JADX WARN: Type inference failed for: r11v5, types: [java.util.ArrayList] */
                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    Pair pair;
                    String queryParameter;
                    JSONObject geckoFile;
                    ?? EmptyList;
                    JSONObject jSONObjectOptJSONObject;
                    JSONObject jSONObjectOptJSONObject2;
                    JSONObject jSONObjectOptJSONObject3;
                    JSONObject jSONObjectOptJSONObject4;
                    String strOptString;
                    JSONObject jSONObjectOptJSONObject5;
                    JSONObject jSONObjectOptJSONObject6;
                    JSONArray jSONArrayOptJSONArray;
                    List listSplit$default;
                    C0NHH c0nhh = C0NHH.LIZ;
                    Uri uri = C0NHH.LIZIZ;
                    Intrinsics.checkNotNullExpressionValue(uri, "access$getSchema$p(...)");
                    String queryParameter2 = uri.getQueryParameter("ecom_prefetch");
                    if (queryParameter2 != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) queryParameter2, new String[]{Constants.COLON_SEPARATOR}, false, 0, 6, (Object) null)) != null && listSplit$default.size() >= 2) {
                        pair = new Pair(listSplit$default.get(0), listSplit$default.get(1));
                    } else {
                        pair = null;
                    }
                    if (pair == null) {
                        c0nhh.LJI(new C0NHI("", 3, "parse get channel error"), string);
                        return;
                    }
                    String str = (String) pair.getFirst();
                    String str2 = (String) pair.getSecond();
                    String string2 = C0NHH.LIZIZ.toString();
                    Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                    if (StringsKt__StringsJVMKt.startsWith$default(string2, "http", false, 2, null)) {
                        queryParameter = C0NHH.LIZIZ.toString();
                    } else {
                        queryParameter = C0NHH.LIZIZ.getQueryParameter("url");
                    }
                    ILive iLiveLIZIZ = CommerceMainServiceUtil.LIZ().LIZIZ();
                    if (iLiveLIZIZ != null && (geckoFile = iLiveLIZIZ.readGeckoFile(queryParameter, str, "ecom_prefetch.json")) != null) {
                        C0NHK c0nhk = (C0NHK) ((LinkedHashMap) C0NHH.LJ).get(string);
                        if (c0nhk != null) {
                            c0nhk.LIZIZ(Long.valueOf(System.currentTimeMillis()));
                            c0nhk.LJFF(Long.valueOf(System.currentTimeMillis()));
                        }
                        Uri uri2 = C0NHH.LIZIZ;
                        Intrinsics.checkNotNullExpressionValue(uri2, "access$getSchema$p(...)");
                        String str3 = string;
                        String strOptString2 = geckoFile.optString("version");
                        String strOptString3 = geckoFile.optString("project");
                        JSONObject jSONObjectOptJSONObject7 = geckoFile.optJSONObject("rules");
                        C0NHM c0nhm = new C0NHM(strOptString2, strOptString3, jSONObjectOptJSONObject7, geckoFile.optJSONObject("prefetch_apis"), geckoFile.optJSONObject("prefetch_images"));
                        if (jSONObjectOptJSONObject7 != null && (jSONObjectOptJSONObject6 = jSONObjectOptJSONObject7.optJSONObject(str2)) != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject6.optJSONArray("prefetch_apis")) != null) {
                            EmptyList = new ArrayList();
                            int length = jSONArrayOptJSONArray.length();
                            for (int i = 0; i < length; i++) {
                                if (jSONArrayOptJSONArray.get(i) instanceof String) {
                                    Object obj = jSONArrayOptJSONArray.get(i);
                                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
                                    EmptyList.add(obj);
                                }
                            }
                        } else {
                            EmptyList = CollectionsKt__CollectionsKt.emptyList();
                        }
                        JSONObject jSONObject = c0nhm.LIZJ;
                        if (jSONObject != null && (jSONObjectOptJSONObject2 = jSONObject.optJSONObject(str2)) != null && (jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject("prefetch_images")) != null) {
                            Iterator<String> itKeys = jSONObjectOptJSONObject3.keys();
                            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                            while (itKeys.hasNext()) {
                                String next = itKeys.next();
                                String strOptString4 = jSONObjectOptJSONObject3.optString(next);
                                JSONObject jSONObject2 = c0nhm.LJ;
                                C0NHH.LJI = jSONObject2;
                                if (jSONObject2 != null) {
                                    jSONObjectOptJSONObject4 = jSONObject2.optJSONObject(strOptString4);
                                } else {
                                    jSONObjectOptJSONObject4 = null;
                                }
                                JSONObject jSONObject3 = c0nhm.LIZLLL;
                                if (jSONObject3 != null && (jSONObjectOptJSONObject5 = jSONObject3.optJSONObject(next)) != null) {
                                    strOptString = jSONObjectOptJSONObject5.optString("url");
                                } else {
                                    strOptString = null;
                                }
                                if (jSONObjectOptJSONObject4 != null && strOptString != null && strOptString.length() != 0) {
                                    C0NHH.LJFF.put(strOptString, jSONObjectOptJSONObject4);
                                }
                            }
                        }
                        for (String str4 : EmptyList) {
                            JSONObject jSONObject4 = c0nhm.LIZLLL;
                            if (jSONObject4 != null && (jSONObjectOptJSONObject = jSONObject4.optJSONObject(str4)) != null) {
                                String strOptString5 = jSONObjectOptJSONObject.optString("url", "");
                                Intrinsics.checkNotNullExpressionValue(strOptString5, "optString(...)");
                                String strOptString6 = jSONObjectOptJSONObject.optString("method", "GET");
                                Intrinsics.checkNotNullExpressionValue(strOptString6, "optString(...)");
                                Locale ROOT = Locale.ROOT;
                                Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
                                String lowerCase = strOptString6.toLowerCase(ROOT);
                                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                                C0NHL c0nhl = new C0NHL(strOptString5, C0NHH.LIZ(uri2, jSONObjectOptJSONObject.optJSONObject("headers")), C0NHH.LIZ(uri2, jSONObjectOptJSONObject.optJSONObject("params")), C0NHH.LIZ(uri2, jSONObjectOptJSONObject.optJSONObject("data")), lowerCase);
                                if (c0nhl.LIZ.length() > 0) {
                                    String str5 = c0nhl.LIZIZ;
                                    if (Intrinsics.areEqual(str5, FetchV3Method.METHOD_GET)) {
                                        MallPreFetchApi mallPreFetchApi = (MallPreFetchApi) ECNetworkService.INSTANCE.create(c0nhl.LIZ, MallPreFetchApi.class);
                                        if (mallPreFetchApi != null) {
                                            String str6 = c0nhl.LIZ;
                                            Map<String, String> mapEmptyMap = c0nhl.LIZLLL;
                                            if (mapEmptyMap == null) {
                                                mapEmptyMap = MapsKt__MapsKt.emptyMap();
                                            }
                                            Map<String, String> mapEmptyMap2 = c0nhl.LIZJ;
                                            if (mapEmptyMap2 == null) {
                                                mapEmptyMap2 = MapsKt__MapsKt.emptyMap();
                                            }
                                            mallPreFetchApi.prefetchForGet(str6, mapEmptyMap, mapEmptyMap2).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS96S1200000_14(c0nhl, uri2, str3, 13), BuildConfig.VERSION_CODE), new AConsumerS101S0100000_14((Function1) new ALambdaS65S1000000_14(str3, 9), BuildConfig.VERSION_CODE));
                                            return;
                                        }
                                        c0nhh.LJI(new C0NHI("", 3, "net start error"), str3);
                                        return;
                                    }
                                    if (Intrinsics.areEqual(str5, "post")) {
                                        MallPreFetchApi mallPreFetchApi2 = (MallPreFetchApi) ECNetworkService.INSTANCE.create(c0nhl.LIZ, MallPreFetchApi.class);
                                        if (mallPreFetchApi2 != null) {
                                            String str7 = c0nhl.LIZ;
                                            Map<String, String> mapEmptyMap3 = c0nhl.LJ;
                                            if (mapEmptyMap3 == null) {
                                                mapEmptyMap3 = MapsKt__MapsKt.emptyMap();
                                            }
                                            Map<String, String> mapEmptyMap4 = c0nhl.LIZJ;
                                            if (mapEmptyMap4 == null) {
                                                mapEmptyMap4 = MapsKt__MapsKt.emptyMap();
                                            }
                                            mallPreFetchApi2.prefetchForPost(str7, mapEmptyMap3, mapEmptyMap4).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS65S1000000_14(str3, 10), BuildConfig.VERSION_CODE), new AConsumerS101S0100000_14((Function1) new ALambdaS65S1000000_14(str3, 11), BuildConfig.VERSION_CODE));
                                            return;
                                        }
                                        c0nhh.LJI(new C0NHI("", 3, "net start error"), str3);
                                        return;
                                    }
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("net request not allow ");
                                    sb.append(c0nhl.LIZIZ);
                                    c0nhh.LJI(new C0NHI("", 2, StringBuilderCache.release(sb)), str3);
                                    return;
                                }
                            }
                        }
                        c0nhh.LJI(new C0NHI("", 3, "parse fetch config error"), str3);
                        return;
                    }
                    c0nhh.LJI(new C0NHI("", 3, "read fetch config error"), string);
                }
            });
            return string;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.pre3.mal10", "pre3", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.Map LIZ(android.net.Uri r8, org.json.JSONObject r9) {
        /*
            if (r9 != 0) goto L7
            java.util.Map r0 = kotlin.collections.MapsKt.emptyMap()
            return r0
        L7:
            java.lang.String r0 = "url"
            java.lang.String r0 = r8.getQueryParameter(r0)     // Catch: java.lang.Exception -> L16
            if (r0 == 0) goto L22
            android.net.Uri r6 = android.net.Uri.parse(r0)     // Catch: java.lang.Exception -> L16
            if (r6 == 0) goto L22
            goto L23
        L16:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.com2.sd.ma.pre3.mal10"
            java.lang.String r2 = "con6p"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        L22:
            r6 = 0
        L23:
            java.util.LinkedHashMap r3 = new java.util.LinkedHashMap
            r3.<init>()
            java.util.Iterator r5 = r9.keys()
            java.lang.String r0 = "keys(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r0)
        L31:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L80
            java.lang.Object r4 = r5.next()
            java.lang.String r4 = (java.lang.String) r4
            org.json.JSONObject r7 = r9.optJSONObject(r4)
            if (r7 == 0) goto L31
            java.lang.String r0 = "type"
            java.lang.String r2 = r7.optString(r0)
            java.lang.String r0 = "static"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            java.lang.String r1 = "value"
            if (r0 == 0) goto L5b
            java.lang.String r0 = r7.optString(r1)
            r3.put(r4, r0)
            goto L31
        L5b:
            java.lang.String r0 = "query"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 == 0) goto L31
            java.lang.String r1 = r7.optString(r1)
            if (r1 != 0) goto L6a
            r1 = r4
        L6a:
            java.lang.String r0 = r8.getQueryParameter(r1)
            if (r0 == 0) goto L74
            r3.put(r4, r0)
            goto L31
        L74:
            if (r6 == 0) goto L31
            java.lang.String r0 = r6.getQueryParameter(r1)
            if (r0 == 0) goto L31
            r3.put(r4, r0)
            goto L31
        L80:
            int r0 = X.C1294110jfi.LIZIZ()
            java.lang.String r1 = java.lang.String.valueOf(r0)
            java.lang.String r0 = "webcast_gps_access"
            r3.put(r0, r1)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0NHH.LIZ(android.net.Uri, org.json.JSONObject):java.util.Map");
    }

    public final void LJII(String str, C0NHI c0nhi, C0NH9 c0nh9) {
        try {
            Map<String, C0NHK> map = LJ;
            C0NHK c0nhk = (C0NHK) ((LinkedHashMap) map).get(str);
            if (c0nhk != null) {
                c0nhk.LIZJ(Long.valueOf(System.currentTimeMillis()));
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("raw", new JSONObject(c0nhi.LIZ));
            C0NHK c0nhkRemove = map.remove(str);
            if (c0nhkRemove != null) {
                jSONObject.putOpt("perf_timing", c0nhkRemove.LIZ());
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.putOpt("code", 1);
            jSONObject2.putOpt("data", jSONObject);
            jSONObject2.putOpt("status", Integer.valueOf(c0nhi.LIZIZ));
            c0nh9.LIZ(jSONObject2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.pre3.mal10", "su", "java/lang/Exception", ProfileManager.VERSION);
            LIZIZ(str, 2, c0nh9, "");
        }
    }

    public static void LIZIZ(String str, int i, C0NH9 c0nh9, String str2) {
        Map<String, C0NHK> map = LJ;
        C0NHK c0nhk = (C0NHK) ((LinkedHashMap) map).get(str);
        if (c0nhk != null) {
            c0nhk.LIZJ(Long.valueOf(System.currentTimeMillis()));
        }
        JSONObject jSONObject = new JSONObject();
        C0NHK c0nhkRemove = map.remove(str);
        if (c0nhkRemove != null) {
            jSONObject.putOpt("perf_timing", c0nhkRemove.LIZ());
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("code", 0);
        jSONObject2.put("status", i);
        jSONObject2.put("errorMessage", str2);
        jSONObject2.putOpt("data", jSONObject);
        c0nh9.LIZ(jSONObject2);
    }
}
