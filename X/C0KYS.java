package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.base.IConditionCallKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.PlatformType;
import com.bytedance.sdk.xbridge.cn.XBridge;
import com.bytedance.sdk.xbridge.cn.auth.SecurityContextUtils;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.runtime.depend.IHostNetworkDepend;
import com.bytedance.sdk.xbridge.cn.runtime.network.RequestMethod;
import com.bytedance.sdk.xbridge.cn.runtime.thread.ThreadUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0KYS, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KYS {
    public static final C0KYS LIZ = new C0KYS();

    public static Map LIZJ(Map map) {
        if (map != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map.size()));
            for (Map.Entry entry : map.entrySet()) {
                Object key = entry.getKey();
                C0KYS c0kys = LIZ;
                Object value = entry.getValue();
                c0kys.getClass();
                linkedHashMap.put(key, LJIILL(value));
            }
            return linkedHashMap;
        }
        return MapsKt__MapsKt.emptyMap();
    }

    public static LinkedHashMap LJFF(Map map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                C0KYS c0kys = LIZ;
                Object value = entry.getValue();
                c0kys.getClass();
                String strLJIILL = LJIILL(value);
                if (strLJIILL.length() > 0) {
                    linkedHashMap.put(entry.getKey(), strLJIILL);
                }
            }
        }
        return linkedHashMap;
    }

    public static String LJIILL(Object obj) {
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

    public static void LIZIZ(LinkedHashMap linkedHashMap, IBDXBridgeContext bridgeContext) {
        Intrinsics.checkNotNullParameter(linkedHashMap, "<this>");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        List<String> list = SecurityContextUtils.LIZ;
        LJI(linkedHashMap, SecurityContextUtils.LIZLLL(bridgeContext));
    }

    public static void LJI(LinkedHashMap linkedHashMap, String str) {
        Set setKeySet = linkedHashMap.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "this.keys");
        Iterator it = setKeySet.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (StringsKt__StringsJVMKt.equals((String) next, "x-security-argus", true)) {
                if (next != null) {
                    linkedHashMap.remove(next);
                }
            }
        }
        linkedHashMap.put("x-security-argus", str);
    }

    public static void LJIIIZ(C0KYU c0kyu, InterfaceC395501Yw interfaceC395501Yw) throws JSONException {
        int iIntValue;
        int iIntValue2;
        String strLJ = c0kyu.LJ();
        int iIntValue3 = 0;
        if (strLJ == null || strLJ.length() <= 0) {
            strLJ = null;
        }
        Integer numLIZ = c0kyu.LIZ();
        if (strLJ == null) {
            Integer numLIZLLL = c0kyu.LIZLLL();
            LinkedHashMap<String, String> linkedHashMap = c0kyu.LIZ;
            String strLIZIZ = c0kyu.LIZIZ();
            Throwable thLIZJ = c0kyu.LIZJ();
            if (numLIZ != null) {
                iIntValue2 = numLIZ.intValue();
            } else {
                iIntValue2 = 0;
            }
            if (!LJIIJ(iIntValue2, interfaceC395501Yw, numLIZLLL, strLIZIZ, thLIZJ, linkedHashMap)) {
                LinkedHashMap<String, String> linkedHashMap2 = c0kyu.LIZ;
                Integer numLIZLLL2 = c0kyu.LIZLLL();
                if (numLIZ != null) {
                    iIntValue3 = numLIZ.intValue();
                }
                LJIIJJI(iIntValue3, interfaceC395501Yw, numLIZLLL2, strLJ, linkedHashMap2);
                return;
            }
            return;
        }
        Integer numLIZLLL3 = c0kyu.LIZLLL();
        LinkedHashMap<String, String> linkedHashMap3 = c0kyu.LIZ;
        String strLIZIZ2 = c0kyu.LIZIZ();
        Throwable thLIZJ2 = c0kyu.LIZJ();
        if (numLIZ != null) {
            iIntValue = numLIZ.intValue();
        } else {
            iIntValue = 0;
        }
        if (!LJIIJ(iIntValue, interfaceC395501Yw, numLIZLLL3, strLIZIZ2, thLIZJ2, linkedHashMap3)) {
            LinkedHashMap<String, String> linkedHashMap4 = c0kyu.LIZ;
            Integer numLIZLLL4 = c0kyu.LIZLLL();
            if (numLIZ != null) {
                iIntValue3 = numLIZ.intValue();
            }
            LJIIJJI(iIntValue3, interfaceC395501Yw, numLIZLLL4, strLJ, linkedHashMap4);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String LIZ(String url, Map map, PlatformType type, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(type, "type");
        C5777026y c5777026y = new C5777026y(url);
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                Object name = entry.getKey();
                Object value = entry.getValue();
                LIZ.getClass();
                String value2 = LJIILL(value);
                Intrinsics.checkNotNullParameter(name, "name");
                Intrinsics.checkNotNullParameter(value2, "value");
                c5777026y.LIZ.put(name, value2);
            }
        }
        if (z) {
            if (type == PlatformType.WEB) {
                str = "h5";
            } else if (type == PlatformType.LYNX) {
                str = "lynx";
            } else {
                str = "";
            }
            c5777026y.LIZ.put("request_tag_from", str);
        }
        return c5777026y.LIZ();
    }

    public static void LJ(String targetUrl, LinkedHashMap headers, C0KTW callback, IHostNetworkDepend hostNetworkDepend, boolean z) {
        Intrinsics.checkNotNullParameter(targetUrl, "targetUrl");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(hostNetworkDepend, "hostNetworkDepend");
        C0KYT c0kyt = new C0KYT(targetUrl);
        c0kyt.LIZIZ = headers;
        c0kyt.LIZJ = z;
        C1295480jhv c1295480jhv = C1295480jhv.LIZ;
        RequestMethod requestMethod = RequestMethod.DOWNLOAD;
        c1295480jhv.getClass();
        callback.LIZ(C1295480jhv.LJ(requestMethod, c0kyt, hostNetworkDepend));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v14, types: [T, org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r5v1, types: [T, java.lang.Object, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r6v3, types: [T, java.lang.Object, org.json.JSONObject] */
    public static void LJIIJJI(final int i, final InterfaceC395501Yw interfaceC395501Yw, final Integer num, final String str, final LinkedHashMap linkedHashMap) throws JSONException {
        String str2;
        if (IConditionCallKt.enableJsonOpt()) {
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            final Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
            final Ref.ObjectRef objectRef4 = new Ref.ObjectRef();
            try {
                objectRef.element = new JSONObject(str);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("x.request body:");
                sb.append(str);
                sb.append(" header:");
                sb.append(linkedHashMap);
                sb.append(" respCode:");
                sb.append(num);
                XBridge.LIZ(StringBuilderCache.release(sb));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.sd.xb.cn.ru.ut.xbr4", "handleSuccessAsync", "java/lang/Throwable", ProfileManager.VERSION);
                if (!linkedHashMap.containsKey("x-tt-logid") || (str2 = (String) linkedHashMap.get("x-tt-logid")) == null) {
                    str2 = "";
                }
                ?? Put = new JSONObject().put("_Header_RequestID", str2);
                Intrinsics.checkNotNullExpressionValue(Put, "JSONObject().put(REQUEST_ID_KEY, requestLogId)");
                objectRef.element = Put;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(th.getClass().toString());
                sb2.append(':');
                sb2.append(th.getMessage());
                objectRef2.element = StringBuilderCache.release(sb2);
                objectRef3.element = th;
                objectRef4.element = str;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("x.request requestLogId:");
                sb3.append(str2);
                sb3.append(" header:");
                sb3.append(linkedHashMap);
                sb3.append(" respCode:");
                sb3.append(num);
                XBridge.LIZ(StringBuilderCache.release(sb3));
            }
            ThreadUtils.LIZ().post(new Runnable() { // from class: X.01Yy
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Object objCreateFailure;
                    Ref.ObjectRef<String> objectRef5 = objectRef2;
                    InterfaceC395501Yw interfaceC395501Yw2 = interfaceC395501Yw;
                    Ref.ObjectRef<JSONObject> objectRef6 = objectRef;
                    LinkedHashMap<String, String> linkedHashMap2 = linkedHashMap;
                    Ref.ObjectRef<String> objectRef7 = objectRef4;
                    Ref.ObjectRef<Throwable> objectRef8 = objectRef3;
                    Integer num2 = num;
                    int i2 = i;
                    try {
                        if (objectRef5.element != null) {
                            JSONObject jSONObject = objectRef6.element;
                            String str3 = objectRef7.element;
                            if (str3 == null) {
                                str3 = "";
                            }
                            Throwable th2 = objectRef8.element;
                            if (th2 == null) {
                                th2 = new Throwable(objectRef5.element);
                            }
                            objCreateFailure = interfaceC395501Yw2.LIZIZ(jSONObject, linkedHashMap2, str3, th2, num2, i2);
                        } else {
                            interfaceC395501Yw2.LIZ(objectRef6.element, linkedHashMap2, num2, i2);
                            objCreateFailure = Unit.INSTANCE;
                        }
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th3) {
                        CatcherTrace.reportThrowable(th3, "c.b.sd.xb.cn.ru.ut.XBridgeAPIRequestUtils$handleSuccessAsync$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th3);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    InterfaceC395501Yw interfaceC395501Yw3 = interfaceC395501Yw;
                    LinkedHashMap<String, String> linkedHashMap3 = linkedHashMap;
                    Integer num3 = num;
                    int i3 = i;
                    Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                    if (thM1869exceptionOrNullimpl != null) {
                        interfaceC395501Yw3.LIZIZ(new JSONObject(), linkedHashMap3, "", thM1869exceptionOrNullimpl, num3, i3);
                    }
                }
            });
            return;
        }
        ThreadUtils.LIZ().post(new Runnable() { // from class: X.08DQ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String str3;
                JSONObject jSONObjectPut;
                Object objCreateFailure;
                String str4 = str;
                LinkedHashMap<String, String> linkedHashMap2 = linkedHashMap;
                InterfaceC395501Yw interfaceC395501Yw2 = interfaceC395501Yw;
                Integer num2 = num;
                int i2 = i;
                try {
                    try {
                        jSONObjectPut = new JSONObject(str4);
                    } catch (Throwable th2) {
                        th = th2;
                        CatcherTrace.reportThrowable(th, "c.b.sd.xb.cn.ru.ut.XBridgeAPIRequestUtils$handleSuccess$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        JSONObject jSONObject = new JSONObject();
                        C0KYS.LIZ.getClass();
                        if (!linkedHashMap2.containsKey("x-tt-logid") || (str3 = linkedHashMap2.get("x-tt-logid")) == null) {
                            str3 = "";
                        }
                        jSONObjectPut = jSONObject.put("_Header_RequestID", str3);
                        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "JSONObject().put(REQUEST…RequestLogId(respHeader))");
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append(th.getClass().toString());
                        sb4.append(':');
                        sb4.append(th.getMessage());
                        String strRelease = StringBuilderCache.release(sb4);
                        if ((strRelease == null || strRelease.length() <= 0) && th == null) {
                            if (str4 != null) {
                            }
                        } else if (str4 == null) {
                            str4 = "";
                        }
                        if (th == null) {
                            th = new Throwable(strRelease);
                        }
                        interfaceC395501Yw2.LIZIZ(jSONObjectPut, linkedHashMap2, str4, th, num2, i2);
                    }
                    interfaceC395501Yw2.LIZ(jSONObjectPut, linkedHashMap2, num2, i2);
                    XBridge.LIZ("x.request response:" + jSONObjectPut + " header:" + linkedHashMap2 + " respCode:" + num2);
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th3) {
                    CatcherTrace.reportThrowable(th3, "c.b.sd.xb.cn.ru.ut.XBridgeAPIRequestUtils$handleSuccess$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th3);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                InterfaceC395501Yw interfaceC395501Yw3 = interfaceC395501Yw;
                LinkedHashMap<String, String> linkedHashMap3 = linkedHashMap;
                Integer num3 = num;
                int i3 = i;
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    interfaceC395501Yw3.LIZIZ(new JSONObject(), linkedHashMap3, "", thM1869exceptionOrNullimpl, num3, i3);
                }
            }
        });
    }

    public static boolean LJIIJ(final int i, final InterfaceC395501Yw interfaceC395501Yw, final Integer num, final String str, final Throwable th, final LinkedHashMap linkedHashMap) {
        if (th == null && TextUtils.isEmpty(str)) {
            return false;
        }
        if ((str == null || str.length() <= 0) && (th == null || (str = th.getMessage()) == null)) {
            str = "";
        }
        ThreadUtils.LIZ().post(new Runnable() { // from class: X.01Ys
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC395501Yw interfaceC395501Yw2 = interfaceC395501Yw;
                Integer num2 = num;
                LinkedHashMap<String, String> linkedHashMap2 = linkedHashMap;
                Throwable th2 = th;
                String str2 = str;
                int i2 = i;
                if (th2 == null) {
                    try {
                        th2 = new Throwable(str2);
                    } catch (Throwable th3) {
                        CatcherTrace.reportThrowable(th3, "c.b.sd.xb.cn.ru.ut.XBridgeAPIRequestUtils$handleError$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th3));
                        return;
                    }
                }
                interfaceC395501Yw2.LIZJ(num2, linkedHashMap2, th2, i2);
                Result.m1866constructorimpl(Unit.INSTANCE);
            }
        });
        return true;
    }

    public static void LIZLLL(C0KYS c0kys, String targetUrl, LinkedHashMap headers, C0KTW callback, IHostNetworkDepend hostNetworkDepend, boolean z, boolean z2) {
        c0kys.getClass();
        Intrinsics.checkNotNullParameter(targetUrl, "targetUrl");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(hostNetworkDepend, "hostNetworkDepend");
        C0KYT c0kyt = new C0KYT(targetUrl);
        c0kyt.LIZIZ = headers;
        c0kyt.LIZJ = z;
        c0kyt.LJIIJ = z2;
        c0kyt.LJI = 15000L;
        c0kyt.LJIIIIZZ = 15000L;
        c0kyt.LJII = 15000L;
        C1295480jhv c1295480jhv = C1295480jhv.LIZ;
        RequestMethod requestMethod = RequestMethod.GET;
        c1295480jhv.getClass();
        callback.LIZ(C1295480jhv.LJ(requestMethod, c0kyt, hostNetworkDepend));
    }

    public static void LJII(String targetUrl, Map headers, InterfaceC395501Yw callback, IHostNetworkDepend hostNetworkDepend, boolean z, boolean z2, int i) throws JSONException {
        Intrinsics.checkNotNullParameter(targetUrl, "targetUrl");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(hostNetworkDepend, "hostNetworkDepend");
        C0KYT c0kyt = new C0KYT(targetUrl);
        LinkedHashMap<String, String> headers2 = (LinkedHashMap) headers;
        Intrinsics.checkNotNullParameter(headers2, "headers");
        c0kyt.LIZIZ = headers2;
        c0kyt.LIZJ = z;
        c0kyt.LJIIJ = z2;
        c0kyt.LJIIJJI = i;
        C1295480jhv c1295480jhv = C1295480jhv.LIZ;
        RequestMethod requestMethod = RequestMethod.GET;
        c1295480jhv.getClass();
        LJIIIZ(C1295480jhv.LJFF(requestMethod, c0kyt, hostNetworkDepend), callback);
    }

    public static void LJIILIIL(String targetUrl, Map headers, String contentType, byte[] postData, C521680KRf callback, IHostNetworkDepend hostNetworkDepend, boolean z, boolean z2, int i) {
        Intrinsics.checkNotNullParameter(targetUrl, "targetUrl");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        Intrinsics.checkNotNullParameter(postData, "postData");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(hostNetworkDepend, "hostNetworkDepend");
        try {
            LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<>();
            linkedHashMap.putAll(headers);
            C0KYT c0kyt = new C0KYT(targetUrl);
            c0kyt.LIZIZ = linkedHashMap;
            c0kyt.LJFF = contentType;
            c0kyt.LIZJ = z;
            c0kyt.LJIIJ = z2;
            c0kyt.LJ = postData;
            c0kyt.LJIIJJI = i;
            LJIIIZ(c0kyt.LIZ(hostNetworkDepend), callback);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sd.xb.cn.ru.ut.xbr4", "po", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void LJIILJJIL(C0KYS c0kys, String targetUrl, LinkedHashMap headers, LinkedHashMap postFilePart, Map params, InterfaceC395501Yw callback, IHostNetworkDepend hostNetworkDepend, boolean z, int i) {
        int i2;
        if ((i & 64) != 0) {
            z = true;
        }
        if ((i & 128) != 0) {
            i2 = -1;
        } else {
            i2 = 0;
        }
        c0kys.getClass();
        Intrinsics.checkNotNullParameter(targetUrl, "targetUrl");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(postFilePart, "postFilePart");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(hostNetworkDepend, "hostNetworkDepend");
        C0KYT c0kyt = new C0KYT(targetUrl);
        c0kyt.LIZIZ = headers;
        c0kyt.LJIIIZ = postFilePart;
        c0kyt.LIZLLL = params;
        c0kyt.LIZJ = z;
        c0kyt.LJIIJ = false;
        c0kyt.LJIIJJI = i2;
        LJIIIZ(c0kyt.LIZ(hostNetworkDepend), callback);
    }

    public static void LJIIL(String targetUrl, Map headers, String contentType, JSONObject postData, InterfaceC395501Yw callback, IHostNetworkDepend hostNetworkDepend, boolean z, boolean z2, int i) {
        C0KYU c0kyuLIZ;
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
                C0KYT c0kyt = new C0KYT(targetUrl);
                c0kyt.LIZIZ = linkedHashMap;
                c0kyt.LJFF = contentType;
                c0kyt.LIZJ = z;
                c0kyt.LJIIJ = z2;
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(postData);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "postData.toString()");
                Charset charsetForName = Charset.forName("UTF-8");
                Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(...)");
                byte[] bytes = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString.getBytes(charsetForName);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                c0kyt.LJ = bytes;
                c0kyt.LJIIJJI = i;
                c0kyuLIZ = c0kyt.LIZ(hostNetworkDepend);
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
                C0KYT c0kyt2 = new C0KYT(targetUrl);
                c0kyt2.LIZIZ = linkedHashMap;
                c0kyt2.LIZLLL = linkedHashMap2;
                c0kyt2.LIZJ = z;
                c0kyt2.LJIIJ = z2;
                c0kyt2.LJIIJJI = i;
                c0kyuLIZ = c0kyt2.LIZ(hostNetworkDepend);
            }
            LJIIIZ(c0kyuLIZ, callback);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sd.xb.cn.ru.ut.xbr4", "po", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }
}
