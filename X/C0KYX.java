package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XDynamic;
import com.bytedance.ies.xbridge.XKeyIterator;
import com.bytedance.ies.xbridge.XReadableArray;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.base.runtime.depend.IHostNetworkDepend;
import com.bytedance.ies.xbridge.base.runtime.network.RequestMethod;
import com.bytedance.ies.xbridge.base.runtime.thread.ThreadUtils;
import com.bytedance.ies.xbridge.utils.XReadableJSONUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0KYX, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KYX {
    public static final C0KYX LIZ = new C0KYX();

    public static Map LIZLLL(Map map) {
        if (map != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map.size()));
            for (Map.Entry entry : map.entrySet()) {
                Object key = entry.getKey();
                C0KYX c0kyx = LIZ;
                Object value = entry.getValue();
                c0kyx.getClass();
                linkedHashMap.put(key, LJIILLIIL(value));
            }
            return linkedHashMap;
        }
        return MapsKt__MapsKt.emptyMap();
    }

    public static LinkedHashMap LJI(XReadableMap xReadableMap) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (xReadableMap != null) {
            XKeyIterator xKeyIteratorKeyIterator = xReadableMap.keyIterator();
            while (xKeyIteratorKeyIterator.hasNextKey()) {
                String strNextKey = xKeyIteratorKeyIterator.nextKey();
                String strOptString = XCollectionsKt.optString(xReadableMap, strNextKey, "");
                if (strOptString.length() > 0) {
                    linkedHashMap.put(strNextKey, strOptString);
                }
            }
        }
        return linkedHashMap;
    }

    public static LinkedHashMap LJII(Map map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                C0KYX c0kyx = LIZ;
                Object value = entry.getValue();
                c0kyx.getClass();
                String strLJIILLIIL = LJIILLIIL(value);
                if (strLJIILLIIL.length() > 0) {
                    linkedHashMap.put(entry.getKey(), strLJIILLIIL);
                }
            }
        }
        return linkedHashMap;
    }

    public static String LJIILLIIL(Object obj) {
        if (obj == null) {
            return "";
        }
        if (obj instanceof Map) {
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject((Map) obj));
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "JSONObject(data).toString()");
            return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        }
        if (obj instanceof List) {
            String string = new JSONArray((Collection) obj).toString();
            Intrinsics.checkNotNullExpressionValue(string, "JSONArray(data).toString()");
            return string;
        }
        return obj.toString();
    }

    public static Map LIZJ(XReadableMap xReadableMap) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (xReadableMap != null) {
            XKeyIterator xKeyIteratorKeyIterator = xReadableMap.keyIterator();
            while (xKeyIteratorKeyIterator.hasNextKey()) {
                String strNextKey = xKeyIteratorKeyIterator.nextKey();
                XDynamic xDynamic = xReadableMap.get(strNextKey);
                int i = C523450KYa.LIZ[xDynamic.getType().ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i == 4) {
                                linkedHashMap.put(strNextKey, xDynamic.asString());
                            }
                        } else {
                            linkedHashMap.put(strNextKey, String.valueOf(xDynamic.asDouble()));
                        }
                    } else {
                        linkedHashMap.put(strNextKey, String.valueOf(xDynamic.asBoolean()));
                    }
                } else {
                    linkedHashMap.put(strNextKey, String.valueOf(xDynamic.asInt()));
                }
            }
        }
        return linkedHashMap;
    }

    public static void LJIIIZ(C0KYZ c0kyz, final C08DJ c08dj) {
        int iIntValue;
        int iIntValue2;
        final String strLJ = c0kyz.LJ();
        final int iIntValue3 = 0;
        if (strLJ == null || strLJ.length() <= 0) {
            strLJ = null;
        }
        Integer numLIZ = c0kyz.LIZ();
        if (strLJ == null) {
            Integer numLIZLLL = c0kyz.LIZLLL();
            String strLIZIZ = c0kyz.LIZIZ();
            Throwable thLIZJ = c0kyz.LIZJ();
            if (numLIZ != null) {
                iIntValue2 = numLIZ.intValue();
            } else {
                iIntValue2 = 0;
            }
            if (!LJIIJ(iIntValue2, c08dj, numLIZLLL, strLIZIZ, thLIZJ)) {
                final LinkedHashMap<String, String> linkedHashMap = c0kyz.LIZ;
                final Integer numLIZLLL2 = c0kyz.LIZLLL();
                if (numLIZ != null) {
                    iIntValue3 = numLIZ.intValue();
                }
                ThreadUtils.LIZ().post(new Runnable() { // from class: X.08DP
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        String str;
                        JSONObject jSONObjectPut;
                        Object objCreateFailure;
                        String str2 = strLJ;
                        LinkedHashMap<String, String> linkedHashMap2 = linkedHashMap;
                        C08DJ c08dj2 = c08dj;
                        Integer num = numLIZLLL2;
                        int i = iIntValue3;
                        try {
                            try {
                                jSONObjectPut = new JSONObject(str2);
                            } catch (Throwable th) {
                                th = th;
                                CatcherTrace.reportThrowable(th, "c.b.ie.xb.ba.ru.ut.XBridgeAPIRequestUtils$handleSuccess$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                JSONObject jSONObject = new JSONObject();
                                C0KYX.LIZ.getClass();
                                if (!linkedHashMap2.containsKey("x-tt-logid") || (str = linkedHashMap2.get("x-tt-logid")) == null) {
                                    str = "";
                                }
                                jSONObjectPut = jSONObject.put("_Header_RequestID", str);
                                Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "JSONObject().put(REQUEST…RequestLogId(respHeader))");
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(th.getClass().toString());
                                sb.append(':');
                                sb.append(th.getMessage());
                                String strRelease = StringBuilderCache.release(sb);
                                if ((strRelease == null || strRelease.length() <= 0) && th == null) {
                                    if (str2 != null) {
                                    }
                                } else if (str2 == null) {
                                    str2 = "";
                                }
                                if (th == null) {
                                    th = new Throwable(strRelease);
                                }
                                c08dj2.LIZIZ(jSONObjectPut, linkedHashMap2, str2, th, num, i);
                            }
                            c08dj2.LIZ(jSONObjectPut, linkedHashMap2, num, i);
                            C1499270p0c.LIZIZ("x.request response:" + jSONObjectPut + " header:" + linkedHashMap2 + " respCode:" + num);
                            objCreateFailure = Unit.INSTANCE;
                            Result.m1866constructorimpl(objCreateFailure);
                        } catch (Throwable th2) {
                            CatcherTrace.reportThrowable(th2, "c.b.ie.xb.ba.ru.ut.XBridgeAPIRequestUtils$handleSuccess$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th2);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        C08DJ c08dj3 = c08dj;
                        LinkedHashMap<String, String> linkedHashMap3 = linkedHashMap;
                        Integer num2 = numLIZLLL2;
                        int i2 = iIntValue3;
                        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                        if (thM1869exceptionOrNullimpl != null) {
                            c08dj3.LIZIZ(new JSONObject(), linkedHashMap3, "", thM1869exceptionOrNullimpl, num2, i2);
                        }
                    }
                });
                return;
            }
            return;
        }
        Integer numLIZLLL3 = c0kyz.LIZLLL();
        String strLIZIZ2 = c0kyz.LIZIZ();
        Throwable thLIZJ2 = c0kyz.LIZJ();
        if (numLIZ != null) {
            iIntValue = numLIZ.intValue();
        } else {
            iIntValue = 0;
        }
        if (!LJIIJ(iIntValue, c08dj, numLIZLLL3, strLIZIZ2, thLIZJ2)) {
            final LinkedHashMap<String, String> linkedHashMap2 = c0kyz.LIZ;
            final Integer numLIZLLL4 = c0kyz.LIZLLL();
            if (numLIZ != null) {
                iIntValue3 = numLIZ.intValue();
            }
            ThreadUtils.LIZ().post(new Runnable() { // from class: X.08DP
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String str;
                    JSONObject jSONObjectPut;
                    Object objCreateFailure;
                    String str2 = strLJ;
                    LinkedHashMap<String, String> linkedHashMap22 = linkedHashMap2;
                    C08DJ c08dj2 = c08dj;
                    Integer num = numLIZLLL4;
                    int i = iIntValue3;
                    try {
                        try {
                            jSONObjectPut = new JSONObject(str2);
                        } catch (Throwable th) {
                            th = th;
                            CatcherTrace.reportThrowable(th, "c.b.ie.xb.ba.ru.ut.XBridgeAPIRequestUtils$handleSuccess$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                            JSONObject jSONObject = new JSONObject();
                            C0KYX.LIZ.getClass();
                            if (!linkedHashMap22.containsKey("x-tt-logid") || (str = linkedHashMap22.get("x-tt-logid")) == null) {
                                str = "";
                            }
                            jSONObjectPut = jSONObject.put("_Header_RequestID", str);
                            Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "JSONObject().put(REQUEST…RequestLogId(respHeader))");
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(th.getClass().toString());
                            sb.append(':');
                            sb.append(th.getMessage());
                            String strRelease = StringBuilderCache.release(sb);
                            if ((strRelease == null || strRelease.length() <= 0) && th == null) {
                                if (str2 != null) {
                                }
                            } else if (str2 == null) {
                                str2 = "";
                            }
                            if (th == null) {
                                th = new Throwable(strRelease);
                            }
                            c08dj2.LIZIZ(jSONObjectPut, linkedHashMap22, str2, th, num, i);
                        }
                        c08dj2.LIZ(jSONObjectPut, linkedHashMap22, num, i);
                        C1499270p0c.LIZIZ("x.request response:" + jSONObjectPut + " header:" + linkedHashMap22 + " respCode:" + num);
                        objCreateFailure = Unit.INSTANCE;
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.ie.xb.ba.ru.ut.XBridgeAPIRequestUtils$handleSuccess$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th2);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    C08DJ c08dj3 = c08dj;
                    LinkedHashMap<String, String> linkedHashMap3 = linkedHashMap2;
                    Integer num2 = numLIZLLL4;
                    int i2 = iIntValue3;
                    Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                    if (thM1869exceptionOrNullimpl != null) {
                        c08dj3.LIZIZ(new JSONObject(), linkedHashMap3, "", thM1869exceptionOrNullimpl, num2, i2);
                    }
                }
            });
        }
    }

    public static String LIZIZ(String url, Map map, XBridgePlatformType type, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(type, "type");
        C5775026w c5775026w = new C5775026w(url);
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                String str2 = (String) entry.getKey();
                Object value = entry.getValue();
                LIZ.getClass();
                c5775026w.LIZ(str2, LJIILLIIL(value));
            }
        }
        if (z) {
            if (type == XBridgePlatformType.WEB) {
                str = "h5";
            } else if (type == XBridgePlatformType.LYNX) {
                str = "lynx";
            } else {
                str = "";
            }
            c5775026w.LIZ("request_tag_from", str);
        }
        return c5775026w.LIZIZ();
    }

    public static String LIZ(String url, XReadableMap xReadableMap, XBridgePlatformType type, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(type, "type");
        C5775026w c5775026w = new C5775026w(url);
        if (xReadableMap != null) {
            XKeyIterator xKeyIteratorKeyIterator = xReadableMap.keyIterator();
            while (xKeyIteratorKeyIterator.hasNextKey()) {
                String strNextKey = xKeyIteratorKeyIterator.nextKey();
                XDynamic xDynamic = xReadableMap.get(strNextKey);
                switch (C523450KYa.LIZ[xDynamic.getType().ordinal()]) {
                    case 1:
                        c5775026w.LIZ(strNextKey, String.valueOf(xDynamic.asInt()));
                        break;
                    case 2:
                        c5775026w.LIZ(strNextKey, String.valueOf(xDynamic.asBoolean()));
                        break;
                    case 3:
                        c5775026w.LIZ(strNextKey, String.valueOf(xDynamic.asDouble()));
                        break;
                    case 4:
                        c5775026w.LIZ(strNextKey, xDynamic.asString());
                        break;
                    case 5:
                        XReadableJSONUtils xReadableJSONUtils = XReadableJSONUtils.INSTANCE;
                        XReadableMap xReadableMapAsMap = xDynamic.asMap();
                        Intrinsics.checkNotNull(xReadableMapAsMap);
                        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(xReadableJSONUtils.xReadableMapToJSONObject(xReadableMapAsMap));
                        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "XReadableJSONUtils.xRead…lue.asMap()!!).toString()");
                        c5775026w.LIZ(strNextKey, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                        break;
                    case 6:
                        XReadableJSONUtils xReadableJSONUtils2 = XReadableJSONUtils.INSTANCE;
                        XReadableArray xReadableArrayAsArray = xDynamic.asArray();
                        Intrinsics.checkNotNull(xReadableArrayAsArray);
                        String string = xReadableJSONUtils2.xReadableArrayToJSONArray(xReadableArrayAsArray).toString();
                        Intrinsics.checkNotNullExpressionValue(string, "XReadableJSONUtils.xRead…e.asArray()!!).toString()");
                        c5775026w.LIZ(strNextKey, string);
                        break;
                }
            }
        }
        if (z) {
            if (type == XBridgePlatformType.WEB) {
                str = "h5";
            } else if (type == XBridgePlatformType.LYNX) {
                str = "lynx";
            } else {
                str = "";
            }
            c5775026w.LIZ("request_tag_from", str);
        }
        return c5775026w.LIZIZ();
    }

    public static void LJ(String targetUrl, Map headers, C08DJ callback, IHostNetworkDepend hostNetworkDepend, boolean z) {
        Intrinsics.checkNotNullParameter(targetUrl, "targetUrl");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(hostNetworkDepend, "hostNetworkDepend");
        C0KYY c0kyy = new C0KYY(targetUrl);
        LinkedHashMap<String, String> headers2 = (LinkedHashMap) headers;
        Intrinsics.checkNotNullParameter(headers2, "headers");
        c0kyy.LIZIZ = headers2;
        c0kyy.LIZJ = z;
        C1295490jhw c1295490jhw = C1295490jhw.LIZ;
        RequestMethod requestMethod = RequestMethod.DELETE;
        c1295490jhw.getClass();
        LJIIIZ(C1295490jhw.LJFF(requestMethod, c0kyy, hostNetworkDepend), callback);
    }

    public static void LJFF(String targetUrl, LinkedHashMap headers, C0KR0 callback, IHostNetworkDepend hostNetworkDepend, boolean z) {
        Intrinsics.checkNotNullParameter(targetUrl, "targetUrl");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(hostNetworkDepend, "hostNetworkDepend");
        C0KYY c0kyy = new C0KYY(targetUrl);
        c0kyy.LIZIZ = headers;
        c0kyy.LIZJ = z;
        C1295490jhw c1295490jhw = C1295490jhw.LIZ;
        RequestMethod requestMethod = RequestMethod.DOWNLOAD;
        c1295490jhw.getClass();
        callback.LIZ(C1295490jhw.LJ(requestMethod, c0kyy, hostNetworkDepend));
    }

    public static void LJIIIIZZ(String targetUrl, Map headers, C08DJ callback, IHostNetworkDepend hostNetworkDepend, boolean z) {
        Intrinsics.checkNotNullParameter(targetUrl, "targetUrl");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(hostNetworkDepend, "hostNetworkDepend");
        C0KYY c0kyy = new C0KYY(targetUrl);
        LinkedHashMap<String, String> headers2 = (LinkedHashMap) headers;
        Intrinsics.checkNotNullParameter(headers2, "headers");
        c0kyy.LIZIZ = headers2;
        c0kyy.LIZJ = z;
        C1295490jhw c1295490jhw = C1295490jhw.LIZ;
        RequestMethod requestMethod = RequestMethod.GET;
        c1295490jhw.getClass();
        LJIIIZ(C1295490jhw.LJFF(requestMethod, c0kyy, hostNetworkDepend), callback);
    }

    public static boolean LJIIJ(final int i, final C08DJ c08dj, final Integer num, final String str, final Throwable th) {
        if (th == null && TextUtils.isEmpty(str)) {
            return false;
        }
        if ((str == null || str.length() <= 0) && (th == null || (str = th.getMessage()) == null)) {
            str = "";
        }
        ThreadUtils.LIZ().post(new Runnable() { // from class: X.08DF
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C08DJ c08dj2 = c08dj;
                Integer num2 = num;
                Throwable th2 = th;
                String str2 = str;
                int i2 = i;
                if (th2 == null) {
                    try {
                        th2 = new Throwable(str2);
                    } catch (Throwable th3) {
                        CatcherTrace.reportThrowable(th3, "c.b.ie.xb.ba.ru.ut.XBridgeAPIRequestUtils$handleError$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th3));
                        return;
                    }
                }
                c08dj2.LIZJ(i2, num2, th2);
                Result.m1866constructorimpl(Unit.INSTANCE);
            }
        });
        return true;
    }

    public static void LJIILJJIL(C0KYX c0kyx, String targetUrl, LinkedHashMap headers, LinkedHashMap postFilePart, Map params, C08DJ callback, IHostNetworkDepend hostNetworkDepend) {
        c0kyx.getClass();
        Intrinsics.checkNotNullParameter(targetUrl, "targetUrl");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(postFilePart, "postFilePart");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(hostNetworkDepend, "hostNetworkDepend");
        C0KYY c0kyy = new C0KYY(targetUrl);
        c0kyy.LIZIZ = headers;
        c0kyy.LJI = postFilePart;
        c0kyy.LIZLLL = params;
        c0kyy.LIZJ = true;
        LJIIIZ(c0kyy.LIZ(hostNetworkDepend), callback);
    }

    public static void LJIIL(String targetUrl, Map headers, String contentType, byte[] postData, C08DJ callback, IHostNetworkDepend hostNetworkDepend, boolean z) {
        Intrinsics.checkNotNullParameter(targetUrl, "targetUrl");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        Intrinsics.checkNotNullParameter(postData, "postData");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(hostNetworkDepend, "hostNetworkDepend");
        try {
            LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<>();
            linkedHashMap.putAll(headers);
            C0KYY c0kyy = new C0KYY(targetUrl);
            c0kyy.LIZIZ = linkedHashMap;
            c0kyy.LJFF = contentType;
            c0kyy.LIZJ = z;
            c0kyy.LJ = postData;
            LJIIIZ(c0kyy.LIZ(hostNetworkDepend), callback);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.xb.ba.ru.ut.xbr4", "po", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void LJIILIIL(String targetUrl, Map headers, String contentType, byte[] postData, C0KR0 callback, IHostNetworkDepend hostNetworkDepend, boolean z) {
        Intrinsics.checkNotNullParameter(targetUrl, "targetUrl");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        Intrinsics.checkNotNullParameter(postData, "postData");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(hostNetworkDepend, "hostNetworkDepend");
        try {
            LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<>();
            linkedHashMap.putAll(headers);
            C0KYY c0kyy = new C0KYY(targetUrl);
            c0kyy.LIZIZ = linkedHashMap;
            c0kyy.LJFF = contentType;
            c0kyy.LIZJ = z;
            c0kyy.LJ = postData;
            C1295490jhw c1295490jhw = C1295490jhw.LIZ;
            RequestMethod requestMethod = RequestMethod.POST;
            c1295490jhw.getClass();
            callback.LIZ(C1295490jhw.LJ(requestMethod, c0kyy, hostNetworkDepend));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.xb.ba.ru.ut.xbr4", "po", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void LJIILL(String targetUrl, Map headers, String contentType, JSONObject postData, C08DJ callback, IHostNetworkDepend hostNetworkDepend, boolean z) {
        Intrinsics.checkNotNullParameter(targetUrl, "targetUrl");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        Intrinsics.checkNotNullParameter(postData, "postData");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(hostNetworkDepend, "hostNetworkDepend");
        C0KYY c0kyy = new C0KYY(targetUrl);
        LinkedHashMap<String, String> headers2 = (LinkedHashMap) headers;
        Intrinsics.checkNotNullParameter(headers2, "headers");
        c0kyy.LIZIZ = headers2;
        c0kyy.LJFF = contentType;
        c0kyy.LIZJ = z;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(postData);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "postData.toString()");
        Charset charsetForName = Charset.forName("UTF-8");
        Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(...)");
        byte[] bytes = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString.getBytes(charsetForName);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        c0kyy.LJ = bytes;
        C1295490jhw c1295490jhw = C1295490jhw.LIZ;
        RequestMethod requestMethod = RequestMethod.PUT;
        c1295490jhw.getClass();
        LJIIIZ(C1295490jhw.LJFF(requestMethod, c0kyy, hostNetworkDepend), callback);
    }

    public static void LJIIJJI(String targetUrl, Map headers, String contentType, JSONObject postData, C08DJ callback, IHostNetworkDepend hostNetworkDepend, boolean z) {
        C0KYZ c0kyzLIZ;
        Intrinsics.checkNotNullParameter(targetUrl, "targetUrl");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        Intrinsics.checkNotNullParameter(postData, "postData");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(hostNetworkDepend, "hostNetworkDepend");
        try {
            LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<>();
            linkedHashMap.putAll(headers);
            if (Intrinsics.areEqual(contentType, "application/json")) {
                C0KYY c0kyy = new C0KYY(targetUrl);
                c0kyy.LIZIZ = linkedHashMap;
                c0kyy.LJFF = contentType;
                c0kyy.LIZJ = z;
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(postData);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "postData.toString()");
                Charset charsetForName = Charset.forName("UTF-8");
                Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(...)");
                byte[] bytes = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString.getBytes(charsetForName);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                c0kyy.LJ = bytes;
                c0kyzLIZ = c0kyy.LIZ(hostNetworkDepend);
            } else {
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                Iterator<String> itKeys = postData.keys();
                while (itKeys.hasNext()) {
                    String key = itKeys.next();
                    String value = postData.optString(key, "");
                    Intrinsics.checkNotNullExpressionValue(key, "key");
                    Intrinsics.checkNotNullExpressionValue(value, "value");
                    linkedHashMap2.put(key, value);
                }
                C0KYY c0kyy2 = new C0KYY(targetUrl);
                c0kyy2.LIZIZ = linkedHashMap;
                c0kyy2.LIZLLL = linkedHashMap2;
                c0kyy2.LIZJ = z;
                c0kyzLIZ = c0kyy2.LIZ(hostNetworkDepend);
            }
            LJIIIZ(c0kyzLIZ, callback);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.xb.ba.ru.ut.xbr4", "po", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }
}
