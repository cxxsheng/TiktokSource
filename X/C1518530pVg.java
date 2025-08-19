package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.base.runtime.thread.ThreadUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0pVg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1518530pVg {
    public static final C1518530pVg LIZIZ = new C1518530pVg();
    public static final String LIZ = C1518530pVg.class.getSimpleName();

    public static void LIZ(AbstractC1518490pVc abstractC1518490pVc, final C08DH c08dh) {
        final String str = null;
        if (abstractC1518490pVc == null) {
            String TAG = LIZ;
            Intrinsics.checkExpressionValueIsNotNull(TAG, "TAG");
            C0KZV.LIZ(TAG);
            LIZIZ(c08dh, -408, "connection failed", null);
            return;
        }
        final String strLJ = abstractC1518490pVc.LJ();
        if (strLJ != null && strLJ.length() > 0) {
            if (!LIZIZ(c08dh, abstractC1518490pVc.LIZJ(), abstractC1518490pVc.LIZ(), abstractC1518490pVc.LIZIZ())) {
                String TAG2 = LIZ;
                Intrinsics.checkExpressionValueIsNotNull(TAG2, "TAG");
                C0KZV.LIZ(TAG2);
                final LinkedHashMap<String, String> linkedHashMapLIZLLL = abstractC1518490pVc.LIZLLL();
                final Integer numLIZJ = abstractC1518490pVc.LIZJ();
                ThreadUtils.LIZ().post(new Runnable() { // from class: X.08DR
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Object objCreateFailure;
                        boolean z;
                        String str2;
                        try {
                            try {
                                objCreateFailure = new JSONObject(strLJ);
                                Result.m1866constructorimpl(objCreateFailure);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.ie.a.rif.ut.RifleApiRequestUtils$handleSuccess$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                objCreateFailure = ResultKt.createFailure(th);
                                Result.m1866constructorimpl(objCreateFailure);
                            }
                            if (Result.m1869exceptionOrNullimpl(objCreateFailure) == null) {
                                z = false;
                            } else {
                                objCreateFailure = new JSONObject();
                                z = true;
                            }
                            JSONObject jSONObject = (JSONObject) objCreateFailure;
                            C1518530pVg c1518530pVg = C1518530pVg.LIZIZ;
                            LinkedHashMap linkedHashMap = linkedHashMapLIZLLL;
                            c1518530pVg.getClass();
                            String str3 = "";
                            if (linkedHashMap.containsKey("x-tt-logid") && (str2 = (String) linkedHashMap.get("x-tt-logid")) != null) {
                                str3 = str2;
                            }
                            JSONObject response = jSONObject.put("_Header_RequestID", str3);
                            C08DH c08dh2 = c08dh;
                            Intrinsics.checkExpressionValueIsNotNull(response, "response");
                            c08dh2.LIZ(response, strLJ, linkedHashMapLIZLLL, numLIZJ, z);
                            Result.m1866constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th2) {
                            CatcherTrace.reportThrowable(th2, "c.b.ie.a.rif.ut.RifleApiRequestUtils$handleSuccess$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th2));
                        }
                    }
                });
                return;
            }
            return;
        }
        String TAG3 = LIZ;
        Intrinsics.checkExpressionValueIsNotNull(TAG3, "TAG");
        C0KZV.LIZ(TAG3);
        if (!LIZIZ(c08dh, abstractC1518490pVc.LIZJ(), abstractC1518490pVc.LIZ(), abstractC1518490pVc.LIZIZ())) {
            final LinkedHashMap<String, String> linkedHashMapLIZLLL2 = abstractC1518490pVc.LIZLLL();
            final Integer numLIZJ2 = abstractC1518490pVc.LIZJ();
            ThreadUtils.LIZ().post(new Runnable() { // from class: X.08DR
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Object objCreateFailure;
                    boolean z;
                    String str2;
                    try {
                        try {
                            objCreateFailure = new JSONObject(str);
                            Result.m1866constructorimpl(objCreateFailure);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.ie.a.rif.ut.RifleApiRequestUtils$handleSuccess$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        if (Result.m1869exceptionOrNullimpl(objCreateFailure) == null) {
                            z = false;
                        } else {
                            objCreateFailure = new JSONObject();
                            z = true;
                        }
                        JSONObject jSONObject = (JSONObject) objCreateFailure;
                        C1518530pVg c1518530pVg = C1518530pVg.LIZIZ;
                        LinkedHashMap linkedHashMap = linkedHashMapLIZLLL2;
                        c1518530pVg.getClass();
                        String str3 = "";
                        if (linkedHashMap.containsKey("x-tt-logid") && (str2 = (String) linkedHashMap.get("x-tt-logid")) != null) {
                            str3 = str2;
                        }
                        JSONObject response = jSONObject.put("_Header_RequestID", str3);
                        C08DH c08dh2 = c08dh;
                        Intrinsics.checkExpressionValueIsNotNull(response, "response");
                        c08dh2.LIZ(response, str, linkedHashMapLIZLLL2, numLIZJ2, z);
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.ie.a.rif.ut.RifleApiRequestUtils$handleSuccess$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th2));
                    }
                }
            });
        }
    }

    public static boolean LIZIZ(final C08DH c08dh, final Integer num, final String str, final Throwable th) {
        if (th == null && TextUtils.isEmpty(str)) {
            return false;
        }
        if ((str == null || str.length() <= 0) && (th == null || (str = th.getMessage()) == null)) {
            str = "";
        }
        ThreadUtils.LIZ().post(new Runnable() { // from class: X.08DG
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    C08DH c08dh2 = c08dh;
                    Integer num2 = num;
                    Throwable th2 = th;
                    if (th2 == null) {
                        th2 = new Throwable(str);
                    }
                    c08dh2.LIZIZ(num2, th2);
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th3) {
                    CatcherTrace.reportThrowable(th3, "c.b.ie.a.rif.ut.RifleApiRequestUtils$handleError$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th3));
                }
            }
        });
        String TAG = LIZ;
        Intrinsics.checkExpressionValueIsNotNull(TAG, "TAG");
        C0KZV.LIZ(TAG);
        return true;
    }

    public static void LIZJ(String str, Map map, String contentType, JSONObject jSONObject, C08DH c08dh, boolean z) {
        AbstractC1518490pVc abstractC1518490pVcLIZIZ;
        try {
            LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<>();
            linkedHashMap.putAll(map);
            if (Intrinsics.areEqual(contentType, "application/json")) {
                C1561650qdE c1561650qdE = new C1561650qdE(str);
                c1561650qdE.LIZIZ = linkedHashMap;
                Intrinsics.checkNotNullParameter(contentType, "contentType");
                c1561650qdE.LJFF = contentType;
                c1561650qdE.LIZJ = z;
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                Intrinsics.checkExpressionValueIsNotNull(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "postData.toString()");
                Charset charsetForName = Charset.forName("UTF-8");
                Intrinsics.checkExpressionValueIsNotNull(charsetForName, "Charset.forName(charsetName)");
                byte[] bytes = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString.getBytes(charsetForName);
                Intrinsics.checkExpressionValueIsNotNull(bytes, "(this as java.lang.String).getBytes(charset)");
                c1561650qdE.LJ = bytes;
                abstractC1518490pVcLIZIZ = c1561650qdE.LIZIZ();
            } else {
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String key = itKeys.next();
                    String value = jSONObject.optString(key, "");
                    Intrinsics.checkExpressionValueIsNotNull(key, "key");
                    Intrinsics.checkExpressionValueIsNotNull(value, "value");
                    linkedHashMap2.put(key, value);
                }
                C1561650qdE c1561650qdE2 = new C1561650qdE(str);
                c1561650qdE2.LIZIZ = linkedHashMap;
                c1561650qdE2.LIZLLL = linkedHashMap2;
                c1561650qdE2.LIZJ = z;
                abstractC1518490pVcLIZIZ = c1561650qdE2.LIZIZ();
            }
            LIZ(abstractC1518490pVcLIZIZ, c08dh);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.a.rif.ut.RifleApiRequestUtils", "po", "java/lang/Throwable", ProfileManager.VERSION);
            String TAG = LIZ;
            Intrinsics.checkExpressionValueIsNotNull(TAG, "TAG");
            C0KZV.LIZIZ(TAG);
        }
    }
}
