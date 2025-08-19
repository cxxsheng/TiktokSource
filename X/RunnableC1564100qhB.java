package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.loki.ability.method.net.RequestMethodType;
import com.bytedance.ies.android.loki_base.LokiLogger;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0qhB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class RunnableC1564100qhB implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C1564110qhC a;
    public final /* synthetic */ C1564180qhJ b;
    public final /* synthetic */ RequestMethodType c;
    public final /* synthetic */ InterfaceC1565110qio d;

    public RunnableC1564100qhB(C1564110qhC c1564110qhC, C1564180qhJ c1564180qhJ, RequestMethodType requestMethodType, C1565520qjT c1565520qjT) {
        this.a = c1564110qhC;
        this.b = c1564180qhJ;
        this.c = requestMethodType;
        this.d = c1565520qjT;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [X.0qhE] */
    /* JADX WARN: Type inference failed for: r4v2, types: [X.0qhF] */
    @Override // java.lang.Runnable
    public final void run() throws JSONException, UnsupportedEncodingException {
        String str;
        AbstractC1518490pVc abstractC1518490pVcLIZIZ;
        final C1564110qhC c1564110qhC = this.a;
        C1564180qhJ c1564180qhJ = this.b;
        RequestMethodType requestMethodType = this.c;
        final ?? r12 = new InterfaceC1564210qhM() { // from class: X.0qhE
            @Override // X.InterfaceC1564210qhM
            public final void LIZIZ(String msg, C1564200qhL c1564200qhL) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                if (C1564150qhG.LIZ(c1564200qhL) == null) {
                    this.LIZ.d.onFailed(0, msg);
                } else {
                    RunnableC1564100qhB runnableC1564100qhB = this.LIZ;
                    runnableC1564100qhB.d.onFailed(0, msg, runnableC1564100qhB.b);
                }
            }

            @Override // X.InterfaceC1564210qhM
            public final void LIZ(C1564200qhL result, String msg) throws JSONException {
                Intrinsics.checkNotNullParameter(result, "result");
                Intrinsics.checkNotNullParameter(msg, "msg");
                JSONObject jSONObjectLIZ = C1564150qhG.LIZ(result);
                if (jSONObjectLIZ == null) {
                    this.LIZ.d.onFailed(0, "invalid result");
                } else {
                    this.LIZ.d.onSuccess(jSONObjectLIZ);
                }
            }
        };
        c1564110qhC.getClass();
        String str2 = c1564180qhJ.LJ;
        JSONObject jSONObject = c1564180qhJ.LIZJ;
        boolean z = c1564180qhJ.LIZ;
        C602802Gp c602802Gp = new C602802Gp(str2);
        if (jSONObject != null) {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String key = itKeys.next();
                Object obj = jSONObject.get(key);
                if (obj instanceof Integer) {
                    Intrinsics.checkNotNullExpressionValue(key, "key");
                    c602802Gp.LIZ.put(key, String.valueOf(((Number) obj).intValue()));
                } else if (obj instanceof Number) {
                    Intrinsics.checkNotNullExpressionValue(key, "key");
                    c602802Gp.LIZ.put(key, String.valueOf(((Number) obj).doubleValue()));
                } else if (obj instanceof String) {
                    Intrinsics.checkNotNullExpressionValue(key, "key");
                    c602802Gp.LIZ(key, obj.toString());
                } else if (obj instanceof Boolean) {
                    Intrinsics.checkNotNullExpressionValue(key, "key");
                    c602802Gp.LIZ(key, obj.toString());
                }
            }
        }
        if (z) {
            c602802Gp.LIZ("request_tag_from", "lynx");
        }
        String strLIZIZ = c602802Gp.LIZIZ();
        LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<>();
        JSONObject jSONObject2 = c1564180qhJ.LIZLLL;
        if (jSONObject2 != null) {
            Iterator<String> itKeys2 = jSONObject2.keys();
            str = null;
            while (itKeys2.hasNext()) {
                String key2 = itKeys2.next();
                String v = jSONObject2.optString(key2);
                Intrinsics.checkNotNullExpressionValue(v, "v");
                if (v.length() > 0) {
                    Intrinsics.checkNotNullExpressionValue(key2, "key");
                    linkedHashMap.put(key2, v);
                    if (StringsKt__StringsJVMKt.equals("content-type", key2, true)) {
                        str = v;
                    }
                }
            }
        } else {
            str = null;
        }
        ?? r4 = new C08DU() { // from class: X.0qhF
            @Override // X.C08DU
            public final void LIZIZ(Integer num, Throwable throwable) {
                int iIntValue;
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                InterfaceC1564210qhM interfaceC1564210qhM = r12;
                String message = throwable.getMessage();
                if (message == null) {
                    message = "";
                }
                C1564200qhL c1564200qhL = new C1564200qhL();
                int iIntValue2 = -408;
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = -408;
                }
                c1564200qhL.LIZ = Integer.valueOf(iIntValue);
                JSONObject jSONObject3 = new JSONObject();
                if (num != null) {
                    iIntValue2 = num.intValue();
                }
                jSONObject3.put("errCode", iIntValue2);
                String message2 = throwable.getMessage();
                if (message2 == null) {
                    message2 = "";
                }
                jSONObject3.put("message", message2);
                jSONObject3.put("prompts", "");
                c1564200qhL.LIZJ = jSONObject3;
                interfaceC1564210qhM.LIZIZ(message, c1564200qhL);
            }

            @Override // X.C08DU
            public final void LIZ(JSONObject body, String str3, LinkedHashMap<String, String> responseHeader, Integer num, boolean z2) throws JSONException {
                int iIntValue;
                Intrinsics.checkNotNullParameter(body, "body");
                Intrinsics.checkNotNullParameter(responseHeader, "responseHeader");
                InterfaceC1564210qhM interfaceC1564210qhM = r12;
                C1564200qhL c1564200qhL = new C1564200qhL();
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = -1;
                }
                c1564200qhL.LIZ = Integer.valueOf(iIntValue);
                JSONObject jSONObject3 = new JSONObject();
                for (Map.Entry<String, String> entry : responseHeader.entrySet()) {
                    jSONObject3.put(entry.getKey(), entry.getValue());
                }
                c1564200qhL.LIZIZ = jSONObject3;
                try {
                    String str4 = responseHeader.get("x-tt-logid");
                    JSONObject jSONObject4 = new JSONObject();
                    Iterator<String> itKeys3 = body.keys();
                    Intrinsics.checkNotNullExpressionValue(itKeys3, "body.keys()");
                    while (itKeys3.hasNext()) {
                        String next = itKeys3.next();
                        jSONObject4.put(next, body.get(next));
                    }
                    if (str4 == null) {
                        str4 = "";
                    }
                    jSONObject4.put("_Header_RequestID", str4);
                    c1564200qhL.LIZJ = jSONObject4;
                    if (z2) {
                        c1564200qhL.LIZLLL = str3;
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ie.a.lok.abi.met.ne.NetRequestUtil$handle$responseCallback$1", "osu", "java/lang/Throwable", ProfileManager.VERSION);
                    Lazy lazy = LokiLogger.LIZ;
                    String TAG = c1564110qhC.LIZ;
                    Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
                    LokiLogger.LIZIZ(TAG, "parse response body failed", th);
                }
                interfaceC1564210qhM.LIZ(c1564200qhL, "");
            }
        };
        int i = C1564190qhK.LIZ[requestMethodType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                r4.LIZIZ(-1, new Throwable("Not support"));
                return;
            }
            boolean z2 = c1564180qhJ.LIZ;
            C1561650qdE c1561650qdE = new C1561650qdE(strLIZIZ);
            c1561650qdE.LIZIZ = linkedHashMap;
            c1561650qdE.LIZJ = z2;
            c1564110qhC.LIZIZ(c1561650qdE.LIZ(), r4);
            return;
        }
        JSONObject jSONObject3 = c1564180qhJ.LIZIZ;
        if (str == null) {
            str = "application/x-www-form-urlencoded";
        }
        linkedHashMap.put("Content-Type", str);
        boolean z3 = c1564180qhJ.LIZ;
        try {
            LinkedHashMap<String, String> linkedHashMap2 = new LinkedHashMap<>();
            linkedHashMap2.putAll(linkedHashMap);
            if (Intrinsics.areEqual(str, "application/json")) {
                C1561650qdE c1561650qdE2 = new C1561650qdE(strLIZIZ);
                c1561650qdE2.LIZIZ = linkedHashMap2;
                c1561650qdE2.LJFF = str;
                c1561650qdE2.LIZJ = z3;
                String strValueOf = String.valueOf(jSONObject3);
                Charset charsetForName = Charset.forName("UTF-8");
                Intrinsics.checkNotNullExpressionValue(charsetForName, "Charset.forName(charsetName)");
                byte[] bytes = strValueOf.getBytes(charsetForName);
                Intrinsics.checkNotNullExpressionValue(bytes, "(this as java.lang.String).getBytes(charset)");
                c1561650qdE2.LJ = bytes;
                abstractC1518490pVcLIZIZ = c1561650qdE2.LIZIZ();
            } else {
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                if (jSONObject3 != null) {
                    Iterator<String> itKeys3 = jSONObject3.keys();
                    while (itKeys3.hasNext()) {
                        String key3 = itKeys3.next();
                        String value = jSONObject3.optString(key3, "");
                        Intrinsics.checkNotNullExpressionValue(key3, "key");
                        Intrinsics.checkNotNullExpressionValue(value, "value");
                        linkedHashMap3.put(key3, value);
                    }
                }
                C1561650qdE c1561650qdE3 = new C1561650qdE(strLIZIZ);
                c1561650qdE3.LIZIZ = linkedHashMap2;
                c1561650qdE3.LIZLLL = linkedHashMap3;
                c1561650qdE3.LIZJ = z3;
                abstractC1518490pVcLIZIZ = c1561650qdE3.LIZIZ();
            }
            c1564110qhC.LIZIZ(abstractC1518490pVcLIZIZ, r4);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.a.lok.abi.met.ne.NetRequestUtil", "po", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }
}
