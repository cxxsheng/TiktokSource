package X;

import android.app.Application;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.entity.EventBody;
import com.bytedance.crash.runtime.assembly.ActivityDataManager;
import com.bytedance.crash.upload.EventUploadQueue;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ruler.strategy.store.StrategyStore;
import com.bytedance.squirtle.security.schedule.ThreadUtils;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0iAN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1236240iAN {
    public static boolean LIZ;
    public static final ConcurrentHashMap<String, String> LIZIZ = new ConcurrentHashMap<>();
    public static final AtomicBoolean LIZJ = new AtomicBoolean();

    public static void LJ(Context context) {
        boolean zLIZ = C1239070iEw.LIZ("support_multi_process_with_file", false);
        LIZ = zLIZ;
        if (zLIZ) {
            if (!(context instanceof Application)) {
                context = null;
            }
            if (C710202jB.LIZIZ((Application) context) && LIZJ.compareAndSet(false, true)) {
                ThreadUtils.LJFF.schedule(new Runnable() { // from class: X.0i9w
                    public CallbackRunnable _d_p;

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.List] */
                    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Iterable] */
                    /* JADX WARN: Type inference failed for: r4v3, types: [java.util.ArrayList] */
                    @Override // java.lang.Runnable
                    public final void run() throws NoSuchAlgorithmException {
                        ?? EmptyList;
                        Map<String, ?> all = C1235980i9x.LIZ.getAll();
                        if (all != null && !all.isEmpty()) {
                            EmptyList = new ArrayList();
                            for (Map.Entry<String, ?> entry : all.entrySet()) {
                                C1235980i9x.LIZ.remove(entry.getKey());
                                Gson gson = C1242220iK1.LIZ;
                                Object value = entry.getValue();
                                if (!(value instanceof String)) {
                                    value = null;
                                }
                                Object objLIZ = C1242220iK1.LIZ((String) value, C0ZPP.class);
                                if (objLIZ != null) {
                                    EmptyList.add(objLIZ);
                                }
                            }
                        } else {
                            EmptyList = CollectionsKt__CollectionsKt.emptyList();
                        }
                        for (C0ZPP c0zpp : EmptyList) {
                            boolean z = C1236240iAN.LIZ;
                            C1236240iAN.LJFF(c0zpp.LIZ(), new JSONObject(c0zpp.LIZJ()));
                        }
                    }
                }, 30L, TimeUnit.SECONDS);
            }
        }
    }

    public static void LIZ(JSONObject jSONObject) throws JSONException {
        long updateVersionCode;
        Long l = C1236250iAO.LIZJ;
        if (l != null) {
            updateVersionCode = l.longValue();
        } else {
            updateVersionCode = AppContextManager.INSTANCE.getUpdateVersionCode();
        }
        jSONObject.put("host_version", updateVersionCode);
        String str = C1236250iAO.LIZIZ;
        if (str == null) {
            str = StrategyStore.LIZLLL;
        }
        jSONObject.put("ruler_sig", str);
        for (Map.Entry<String, String> entry : LIZIZ.entrySet()) {
            if (!jSONObject.has(entry.getKey())) {
                jSONObject.put(entry.getKey(), entry.getValue());
            }
        }
    }

    public static void LJFF(String str, JSONObject jSONObject) throws NoSuchAlgorithmException {
        Context contextLIZ = C1236250iAO.LIZ();
        String md5 = null;
        if (!(contextLIZ instanceof Application)) {
            contextLIZ = null;
        }
        if (C710202jB.LIZIZ((Application) contextLIZ)) {
            TrackerAttributionWrapper.appLogNewUtilsOnEventV3(str, jSONObject, "com.bytedance.squirtle.security.collector.SquirtleCollector", "com.bytedance.squirtle.security.collector.SquirtleCollector", "doMultiUpload", "(Ljava/lang/String;Lorg/json/JSONObject;)V", "0");
            return;
        }
        if (!LIZ) {
            return;
        }
        InterfaceC1241000iI3 interfaceC1241000iI3 = C1235980i9x.LIZ;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkExpressionValueIsNotNull(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "params.toString()");
        try {
            if (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString.length() != 0) {
                MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                messageDigest.update(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString.getBytes("UTF-8"));
                md5 = C0HGR.LIZ(messageDigest.digest());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.squirtle.sec.ut.dig", "mdhex", "java/lang/Exception", ProfileManager.VERSION);
        }
        Intrinsics.checkExpressionValueIsNotNull(md5, "md5");
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkExpressionValueIsNotNull(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, "params.toString()");
        C1235980i9x.LIZ.putString(md5, C1242220iK1.LIZJ(new C0ZPP(md5, str, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, System.currentTimeMillis())));
    }

    public static void LIZLLL(int i, String str, JSONObject jSONObject) {
        jSONObject.put("event_type", str);
        LIZIZ(jSONObject, Integer.valueOf(i), "squirtle_sec_event");
    }

    public static void LIZIZ(JSONObject jSONObject, Integer num, String str) {
        if (num != null) {
            if (!C1235270i8o.LIZ(num.intValue())) {
                return;
            } else {
                jSONObject.put("sample_rate", num.intValue());
            }
        }
        LIZ(jSONObject);
        LJFF(str, jSONObject);
    }

    public static void LIZJ(final int i, final String str, final Function0 function0) {
        if (!C1235270i8o.LIZ(i)) {
            return;
        }
        AtomicInteger atomicInteger = ThreadUtils.LIZ;
        ThreadUtils.LIZLLL(new Runnable() { // from class: X.0UcI
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException, NoSuchAlgorithmException {
                Object objCreateFailure;
                try {
                    objCreateFailure = (JSONObject) function0.invoke();
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.squirtle.sec.collector.SquirtleCollector$applogAsync$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    objCreateFailure = null;
                }
                JSONObject jSONObject = (JSONObject) objCreateFailure;
                if (jSONObject != null) {
                    C1236240iAN.LIZ(jSONObject);
                    jSONObject.put("sample_rate", i);
                    C1236240iAN.LJFF(str, jSONObject);
                }
            }
        });
    }

    public static void LJI(int i, String str, Map map, Map map2) {
        if (!C1235270i8o.LIZ(i)) {
            return;
        }
        EventBody eventBodyWrapEnsure = EventBody.wrapEnsure(new StackTraceElement(C1236240iAN.class.getName(), "", "", 0), "none", str, "none", false, "EnsureNotReachHere", "helios_log_type");
        Intrinsics.checkExpressionValueIsNotNull(eventBodyWrapEnsure, "EventBody.wrapEnsure(\n  …       LOG_TYPE\n        )");
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                eventBodyWrapEnsure.addCustom((String) entry.getKey(), String.valueOf(entry.getValue()));
            }
        }
        if (map2 != null) {
            for (Map.Entry entry2 : map2.entrySet()) {
                eventBodyWrapEnsure.addFilter((String) entry2.getKey(), String.valueOf(entry2.getValue()));
            }
        }
        eventBodyWrapEnsure.setActivityTrace(ActivityDataManager.getInstance());
        EventUploadQueue.enqueue(eventBodyWrapEnsure);
    }
}
