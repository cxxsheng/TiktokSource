package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.net.URLEncoder;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt___SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.02Ps, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C626502Ps {
    public static final String LJIIIIZZ(String link) {
        Intrinsics.checkNotNullParameter(link, "link");
        if (!StringsKt__StringsJVMKt.startsWith$default(link, "http", false, 2, null)) {
            return link;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("aweme://webview?url=");
        sb.append(URLEncoder.encode(link, "utf-8"));
        return StringBuilderCache.release(sb);
    }

    public static final Map<String, String> LJI(Uri uri) {
        Object obj;
        boolean z;
        String strPrevious;
        boolean z2;
        Intrinsics.checkNotNullParameter(uri, "uri");
        Object obj2 = null;
        try {
            HashMap map = new HashMap();
            Set<String> queryParameterNames = uri.getQueryParameterNames();
            Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
            for (String str : queryParameterNames) {
                if (str != null && !StringsKt__StringsKt.isBlank(str)) {
                    z = false;
                } else {
                    z = true;
                }
                if (!z) {
                    List<String> queryParameters = uri.getQueryParameters(str);
                    Intrinsics.checkNotNullExpressionValue(queryParameters, "getQueryParameters(...)");
                    ListIterator<String> listIterator = queryParameters.listIterator(queryParameters.size());
                    while (true) {
                        if (listIterator.hasPrevious()) {
                            strPrevious = listIterator.previous();
                            String str2 = strPrevious;
                            if (str2 != null && !StringsKt__StringsKt.isBlank(str2)) {
                                z2 = false;
                            } else {
                                z2 = true;
                            }
                            if (!z2) {
                                break;
                            }
                        } else {
                            strPrevious = null;
                            break;
                        }
                    }
                    String str3 = strPrevious;
                    if (str3 != null) {
                        map.put(str, str3);
                    }
                }
            }
            Result.m1866constructorimpl(map);
            obj = map;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.ma.ho.t.sch3", "gqma", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            obj = objCreateFailure;
        }
        if (!Result.m1872isFailureimpl(obj)) {
            obj2 = obj;
        }
        HashMap map2 = (HashMap) obj2;
        if (map2 == null) {
            return new HashMap();
        }
        return map2;
    }

    public static final String LJII(Uri uri, String key) {
        Intrinsics.checkNotNullParameter(uri, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        if (!uri.isHierarchical()) {
            return null;
        }
        return uri.getQueryParameter(key);
    }

    public static final String LJ(String link, Map<String, String> params) {
        Intrinsics.checkNotNullParameter(link, "link");
        Intrinsics.checkNotNullParameter(params, "params");
        if (StringsKt__StringsJVMKt.startsWith$default(link, "http", false, 2, null)) {
            if (StringsKt__StringsJVMKt.startsWith$default(link, "http", false, 2, null)) {
                return LIZLLL(link, params);
            }
            return link;
        }
        Uri uri = Uri.parse(link);
        Intrinsics.checkNotNull(uri);
        String strLJII = LJII(uri, "url");
        if (strLJII == null) {
            strLJII = "";
        }
        if (!StringsKt__StringsKt.isBlank(strLJII)) {
            if (StringsKt__StringsJVMKt.startsWith$default(strLJII, "http", false, 2, null)) {
                strLJII = LIZLLL(strLJII, params);
            }
            return LIZLLL(link, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("url", strLJII)));
        }
        return link;
    }

    public static final String LIZLLL(String uri, Map<String, String> params) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(params, "params");
        Uri uri2 = Uri.parse(uri);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Intrinsics.checkNotNull(uri2);
        linkedHashMap.putAll(LJI(uri2));
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry<String, String> entry : params.entrySet()) {
            if (entry.getKey().length() > 0 && entry.getValue().length() > 0) {
                linkedHashMap2.put(entry.getKey(), entry.getValue());
            }
        }
        linkedHashMap.putAll(linkedHashMap2);
        SetsKt___SetsKt.plus((Set) params.entrySet(), (Iterable) LJI(uri2).entrySet());
        Uri.Builder builderClearQuery = uri2.buildUpon().clearQuery();
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            builderClearQuery.appendQueryParameter((String) entry2.getKey(), (String) entry2.getValue());
        }
        String string = builderClearQuery.build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZIZ(java.util.Map r3, java.lang.String r4, java.lang.String r5) {
        /*
            java.lang.String r0 = "schema"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "pageName"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            r2 = 0
            if (r3 == 0) goto L35
            java.lang.String r0 = "history_path"
            java.lang.Object r0 = r3.get(r0)
            if (r0 == 0) goto L35
            java.lang.String r1 = r0.toString()
        L1b:
            java.lang.String r0 = "enter_from"
            java.lang.Object r0 = r3.get(r0)
            if (r0 == 0) goto L27
            java.lang.String r2 = r0.toString()
        L27:
            java.lang.String r0 = ""
            if (r2 != 0) goto L2c
            r2 = r0
        L2c:
            if (r1 != 0) goto L2f
            r1 = r0
        L2f:
            r0 = 3
            java.lang.String r0 = LIZ(r0, r4, r2, r5, r1)
            return r0
        L35:
            r1 = r2
            if (r3 == 0) goto L27
            goto L1b
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C626502Ps.LIZIZ(java.util.Map, java.lang.String, java.lang.String):java.lang.String");
    }

    public static final String LJFF(int i, String historyPath, String enterFrom) {
        Intrinsics.checkNotNullParameter(historyPath, "historyPath");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) StringsKt__StringsKt.split$default((CharSequence) historyPath, new String[]{"__"}, false, 0, 6, (Object) null));
        if (mutableList.size() >= i) {
            mutableList.remove(0);
        }
        mutableList.add(enterFrom);
        return CollectionsKt___CollectionsKt.joinToString$default(mutableList, "__", null, null, 0, null, null, 62, null);
    }

    public static final String LIZJ(Map map, String link, boolean z, boolean z2) {
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        Intrinsics.checkNotNullParameter(link, "link");
        boolean z8 = true;
        if (link.length() == 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!z3) {
            if (map != null && !map.isEmpty()) {
                z4 = false;
            } else {
                z4 = true;
            }
            if (!z4) {
                try {
                    if (StringsKt__StringsJVMKt.startsWith$default(link, "http", false, 2, null)) {
                        return LIZLLL(link, map);
                    }
                    Uri uri = Uri.parse(link);
                    Intrinsics.checkNotNull(uri);
                    String strLJII = LJII(uri, "url");
                    if (strLJII != null && strLJII.length() != 0) {
                        z5 = false;
                    } else {
                        z5 = true;
                    }
                    if (!z5) {
                        Map mutableMap = MapsKt__MapsKt.toMutableMap(map);
                        String strDecode = Uri.decode(strLJII);
                        Intrinsics.checkNotNullExpressionValue(strDecode, "decode(...)");
                        mutableMap.put("url", LIZLLL(strDecode, map));
                        return LIZLLL(link, mutableMap);
                    }
                    if (z) {
                        return LIZLLL(link, map);
                    }
                    String strLJII2 = LJII(uri, "anchor_url");
                    if (strLJII2 != null && strLJII2.length() != 0) {
                        z6 = false;
                    } else {
                        z6 = true;
                    }
                    if (!z6) {
                        return LIZLLL(link, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("anchor_url", LIZLLL(strLJII2, map))));
                    }
                    String strLJII3 = LJII(uri, "api_url");
                    if (strLJII3 != null && strLJII3.length() != 0) {
                        z7 = false;
                    } else {
                        z7 = true;
                    }
                    if (!z7) {
                        return LIZLLL(link, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("api_url", LIZLLL(strLJII3, map))));
                    }
                    String strLJII4 = LJII(uri, "surl");
                    if (StringsKt__StringsJVMKt.startsWith$default(link, "sslocal://polaris/lynx", false, 2, null)) {
                        if (strLJII4 != null && strLJII4.length() != 0) {
                            z8 = false;
                        }
                        if (!z8) {
                            return LIZLLL(link, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("surl", LIZLLL(strLJII4, map))));
                        }
                    }
                    if (z2) {
                        return LIZLLL(link, map);
                    }
                    return link;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.ho.t.sch3", "apfolin", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
        return link;
    }

    public static final String LIZ(int i, String schema, String enterFrom, String pageName, String historyPath) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(historyPath, "historyPath");
        try {
            boolean z5 = true;
            if (historyPath.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                enterFrom = historyPath;
            }
            if (enterFrom.length() > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                if (pageName.length() > 0) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (z4) {
                    pageName = LJFF(i, enterFrom, pageName);
                }
            }
            Uri uri = Uri.parse(schema);
            Intrinsics.checkNotNull(uri);
            Map<String, String> mapLJI = LJI(uri);
            Intrinsics.checkNotNull(mapLJI, "null cannot be cast to non-null type java.util.HashMap<kotlin.String, kotlin.String>");
            HashMap map = (HashMap) mapLJI;
            map.put("history_path", pageName);
            CharSequence charSequence = (CharSequence) map.get("url");
            if (charSequence != null && !StringsKt__StringsKt.isBlank(charSequence)) {
                z3 = false;
            } else {
                z3 = true;
            }
            String str = "";
            if (!z3) {
                String str2 = (String) map.get("url");
                if (str2 == null) {
                    str2 = "";
                }
                map.put("url", LJ(str2, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("history_path", pageName))));
            }
            CharSequence charSequence2 = (CharSequence) map.get("surl");
            if (charSequence2 != null && !StringsKt__StringsKt.isBlank(charSequence2)) {
                z5 = false;
            }
            if (!z5) {
                String str3 = (String) map.get("surl");
                if (str3 != null) {
                    str = str3;
                }
                map.put("surl", LJ(str, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("history_path", pageName))));
            }
            Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
            for (Map.Entry entry : map.entrySet()) {
                builderClearQuery.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
            }
            String string = builderClearQuery.build().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.ho.t.sch3", "ahispat", "java/lang/Exception", ProfileManager.VERSION);
            C589700Mxp.LJIIL(e, "com.bytedance.android.shopping.mall.homepage.tools addHistoryPath");
            return schema;
        }
    }
}
