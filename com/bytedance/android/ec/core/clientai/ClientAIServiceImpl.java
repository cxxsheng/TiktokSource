package com.bytedance.android.ec.core.clientai;

import X.C1H0X;
import X.C337680D5n;
import X.RunnableC20014913Cu;
import android.os.Handler;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.model.clientai.SimpleFeatureQuery;
import com.bytedance.android.ec.model.clientai.SimpleFeatureReturnType;
import com.bytedance.android.ec.opt.asynctask.TaskExecutor;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.helper.ECEventService;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pitaya.api.feature.FeatureCoreFactory;
import com.bytedance.pitaya.api.feature.IFeatureCore;
import com.bytedance.pitaya.api.feature.IKVStore;
import com.bytedance.pitaya.api.feature.store.PTYFeatureStoreInstance;
import com.bytedance.pitaya.api.mutilinstance.HostSetupListener;
import com.bytedance.pitaya.api.mutilinstance.HostSetupWatcher;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.ALambdaS28S2300000_40;
import kotlin.jvm.internal.ALambdaS314S0300000_40;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class ClientAIServiceImpl implements C1H0X {
    public static volatile int LIZJ;
    public static long LIZLLL;
    public static volatile Long LJ;
    public static volatile int LJFF;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy((ClientAIServiceImpl$handler$2) new Function0<Handler>() { // from class: com.bytedance.android.ec.core.clientai.ClientAIServiceImpl$handler$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Handler invoke() {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "ClientAIServiceImpl$handler$2_invoke");
            return transmitHandler;
        }
    });
    public static final C337680D5n LIZIZ = new C337680D5n();
    public static final CopyOnWriteArrayList<Function1<Boolean, Unit>> LJI = new CopyOnWriteArrayList<>();
    public static final ConcurrentHashMap<String, ConcurrentHashMap<String, CopyOnWriteArrayList<Function1<Object, Unit>>>> LJII = new ConcurrentHashMap<>();

    @Override // X.C1H0X
    public final void init() {
        if (LIZJ > 0) {
            return;
        }
        LIZLLL = SystemClock.uptimeMillis();
        LIZJ = 1;
        if (HostSetupWatcher.INSTANCE.isHostSetup()) {
            ((Handler) this.LIZ.getValue()).postDelayed(new RunnableC20014913Cu(new Function0<Unit>() { // from class: com.bytedance.android.ec.core.clientai.ClientAIServiceImpl.init.1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    ClientAIServiceImpl clientAIServiceImpl = ClientAIServiceImpl.this;
                    clientAIServiceImpl.getClass();
                    ClientAIServiceImpl.LIZJ(AFLambdaS338S0000000_40.get$arr$(3));
                    ClientAIServiceImpl.LIZJ(new ALambdaS871S0100000_40(clientAIServiceImpl, 2));
                    return Unit.INSTANCE;
                }
            }), PageSessionHandleDelay.DEFAULT);
        } else {
            LIZJ(new ALambdaS871S0100000_40(this, 0));
        }
    }

    @Override // X.C1H0X
    public final JSONObject batchGetFeatureSync(List<SimpleFeatureQuery> simpleFeatureQueries) {
        Intrinsics.checkNotNullParameter(simpleFeatureQueries, "simpleFeatureQueries");
        return LIZ(simpleFeatureQueries);
    }

    public static void LIZJ(Function0 function0) {
        TaskExecutor.Companion.get().getCommonExecutor().execute(new RunnableC20014913Cu(function0));
    }

    /* JADX WARN: Not initialized variable reg: 14, insn: 0x018d: INVOKE (r0 I:java.lang.String) = 
      (r14 I:java.lang.Iterable)
      (r15 I:java.lang.CharSequence)
      (r16 I:java.lang.CharSequence)
      (r17 I:java.lang.CharSequence)
      (r18 I:int)
      (r19 I:java.lang.CharSequence)
      (r20 I:kotlin.jvm.functions.Function1)
      (r21 I:int)
      (r22 I:java.lang.Object)
     STATIC call: kotlin.collections.CollectionsKt.joinToString$default(java.lang.Iterable, java.lang.CharSequence, java.lang.CharSequence, java.lang.CharSequence, int, java.lang.CharSequence, kotlin.jvm.functions.Function1, int, java.lang.Object):java.lang.String A[MD:(java.lang.Iterable, java.lang.CharSequence, java.lang.CharSequence, java.lang.CharSequence, int, java.lang.CharSequence, kotlin.jvm.functions.Function1, int, java.lang.Object):java.lang.String (m)] (LINE:17236365), block:B:60:0x014f */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00db A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x005d A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r14v0, types: [java.lang.Iterable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static org.json.JSONObject LIZ(java.util.List r29) {
        /*
            Method dump skipped, instructions count: 424
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.core.clientai.ClientAIServiceImpl.LIZ(java.util.List):org.json.JSONObject");
    }

    @Override // X.C1H0X
    public final void batchGetFeatureAsync(List<SimpleFeatureQuery> simpleFeatureQueries, Function1<? super JSONObject, Unit> callback) {
        Intrinsics.checkNotNullParameter(simpleFeatureQueries, "simpleFeatureQueries");
        Intrinsics.checkNotNullParameter(callback, "callback");
        LIZJ(new ALambdaS314S0300000_40(this, (ClientAIServiceImpl) simpleFeatureQueries, (List<SimpleFeatureQuery>) callback, (Function1<? super JSONObject, Unit>) 0));
    }

    @Override // X.C1H0X
    public final boolean queryClientAIReady(String str, final Function1<? super Boolean, Unit> function1) throws JSONException {
        if (function1 != null) {
            HostSetupWatcher.INSTANCE.registerHostSetupListener(new HostSetupListener() { // from class: com.bytedance.android.ec.core.clientai.ClientAIServiceImpl$queryClientAIReady$1$1
                @Override // com.bytedance.pitaya.api.mutilinstance.HostSetupListener
                public void onHostSetup(boolean z) {
                    function1.invoke(Boolean.valueOf(z));
                }
            });
        }
        boolean zIsHostSetup = HostSetupWatcher.INSTANCE.isHostSetup();
        LIZIZ(zIsHostSetup ? 1 : 0, str);
        return zIsHostSetup;
    }

    @Override // X.C1H0X
    public final void mockAppLogEvent(String eventName, JSONObject params) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        if (ECAppInfoService.INSTANCE.isLocalTest()) {
            ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("ecom_feature_infra");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("mockAppLogEvent eventName = ");
            sb.append(eventName);
            sb.append(", params = ");
            sb.append(params);
            eCLoggerTag.d(StringBuilderCache.release(sb));
            ECEventService.INSTANCE.logV3(eventName, params);
        }
    }

    @Override // X.C1H0X
    public final boolean queryEcomClientAIReady(String str, Function1<? super Boolean, Unit> function1) throws JSONException {
        int i = LIZJ;
        if (i != 2) {
            if (i != 3) {
                if (function1 != null) {
                    LJI.addIfAbsent(function1);
                }
                LIZIZ(0, str);
                return false;
            }
            if (function1 != null) {
                function1.invoke(Boolean.FALSE);
            }
            LIZIZ(2, str);
            return false;
        }
        if (function1 != null) {
            function1.invoke(Boolean.TRUE);
        }
        LIZIZ(1, str);
        return true;
    }

    public static void LIZIZ(int i, String str) throws JSONException {
        long jUptimeMillis;
        if (str == null) {
            return;
        }
        try {
            ECEventService eCEventService = ECEventService.INSTANCE;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("business_name", str);
            jSONObject.put("ready", i);
            Long l = LJ;
            if (l != null) {
                jUptimeMillis = l.longValue();
            } else {
                jUptimeMillis = SystemClock.uptimeMillis() - LIZLLL;
            }
            jSONObject.put("duration", RangesKt___RangesKt.coerceAtLeast(jUptimeMillis, 0L));
            eCEventService.logV3("ecom_client_ai_ready", jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.co.cli2.cli15", "rcliairea2sta", "org/json/JSONException", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("reportClientAIReadyStatus failed, error = ");
            sb.append(e.getMessage());
            ECExceptionMonitor.ensureNotReachHere(StringBuilderCache.release(sb));
        }
    }

    @Override // X.C1H0X
    public final boolean updateCustomUserFeature(String featureName, String groupName, float f) {
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        Intrinsics.checkNotNullParameter(groupName, "groupName");
        return PTYFeatureStoreInstance.INSTANCE.getFeatureStore().addFeature(featureName, f, groupName);
    }

    @Override // X.C1H0X
    public final JSONObject getSingleDictFeatureSync(String featureName, String businessName, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        Intrinsics.checkNotNullParameter(businessName, "businessName");
        JSONObject jSONObjectLIZ = LIZ(CollectionsKt__CollectionsJVMKt.listOf(new SimpleFeatureQuery(featureName, businessName, jSONObject, SimpleFeatureReturnType.RETURN_DICT)));
        if (jSONObjectLIZ != null) {
            return jSONObjectLIZ.optJSONObject(featureName);
        }
        return null;
    }

    @Override // X.C1H0X
    public final Number getSingleNumericFeatureSync(String featureName, String businessName, JSONObject jSONObject) {
        Object objOpt;
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        Intrinsics.checkNotNullParameter(businessName, "businessName");
        JSONObject jSONObjectLIZ = LIZ(CollectionsKt__CollectionsJVMKt.listOf(new SimpleFeatureQuery(featureName, businessName, jSONObject, SimpleFeatureReturnType.RETURN_NUMERIC)));
        if (jSONObjectLIZ != null) {
            objOpt = jSONObjectLIZ.opt(featureName);
        } else {
            objOpt = null;
        }
        if (!(objOpt instanceof Number)) {
            return null;
        }
        return (Number) objOpt;
    }

    @Override // X.C1H0X
    public final JSONArray getSingleSeqFeatureSync(String featureName, String businessName, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        Intrinsics.checkNotNullParameter(businessName, "businessName");
        JSONObject jSONObjectLIZ = LIZ(CollectionsKt__CollectionsJVMKt.listOf(new SimpleFeatureQuery(featureName, businessName, jSONObject, SimpleFeatureReturnType.RETURN_SEQ)));
        if (jSONObjectLIZ != null) {
            return jSONObjectLIZ.optJSONArray(featureName);
        }
        return null;
    }

    @Override // X.C1H0X
    public final String getSingleStringFeatureSync(String featureName, String businessName, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        Intrinsics.checkNotNullParameter(businessName, "businessName");
        JSONObject jSONObjectLIZ = LIZ(CollectionsKt__CollectionsJVMKt.listOf(new SimpleFeatureQuery(featureName, businessName, jSONObject, SimpleFeatureReturnType.RETURN_STRING)));
        if (jSONObjectLIZ != null) {
            return jSONObjectLIZ.optString(featureName);
        }
        return null;
    }

    @Override // X.C1H0X
    public final void registerFeatureUpdateCallback(String featureName, String businessName, Function1<Object, Unit> callback) {
        CopyOnWriteArrayList<Function1<Object, Unit>> copyOnWriteArrayListPutIfAbsent;
        ConcurrentHashMap<String, CopyOnWriteArrayList<Function1<Object, Unit>>> concurrentHashMapPutIfAbsent;
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        Intrinsics.checkNotNullParameter(businessName, "businessName");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ConcurrentHashMap<String, ConcurrentHashMap<String, CopyOnWriteArrayList<Function1<Object, Unit>>>> concurrentHashMap = LJII;
        ConcurrentHashMap<String, CopyOnWriteArrayList<Function1<Object, Unit>>> concurrentHashMap2 = concurrentHashMap.get(businessName);
        if (concurrentHashMap2 == null && (concurrentHashMapPutIfAbsent = concurrentHashMap.putIfAbsent(businessName, (concurrentHashMap2 = new ConcurrentHashMap<>()))) != null) {
            concurrentHashMap2 = concurrentHashMapPutIfAbsent;
        }
        ConcurrentHashMap<String, CopyOnWriteArrayList<Function1<Object, Unit>>> concurrentHashMap3 = concurrentHashMap2;
        CopyOnWriteArrayList<Function1<Object, Unit>> copyOnWriteArrayList = concurrentHashMap3.get(featureName);
        if (copyOnWriteArrayList == null && (copyOnWriteArrayListPutIfAbsent = concurrentHashMap3.putIfAbsent(featureName, (copyOnWriteArrayList = new CopyOnWriteArrayList<>()))) != null) {
            copyOnWriteArrayList = copyOnWriteArrayListPutIfAbsent;
        }
        copyOnWriteArrayList.addIfAbsent(callback);
    }

    @Override // X.C1H0X
    public final void unregisterFeatureUpdateCallback(String featureName, String businessName, Function1<Object, Unit> callback) {
        CopyOnWriteArrayList<Function1<Object, Unit>> copyOnWriteArrayList;
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        Intrinsics.checkNotNullParameter(businessName, "businessName");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ConcurrentHashMap<String, CopyOnWriteArrayList<Function1<Object, Unit>>> concurrentHashMap = LJII.get(businessName);
        if (concurrentHashMap != null && (copyOnWriteArrayList = concurrentHashMap.get(featureName)) != null) {
            copyOnWriteArrayList.remove(callback);
        }
    }

    @Override // X.C1H0X
    public final boolean updateCustomUserFeature(String featureName, String groupName, JSONObject value) {
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        Intrinsics.checkNotNullParameter(groupName, "groupName");
        Intrinsics.checkNotNullParameter(value, "value");
        return PTYFeatureStoreInstance.INSTANCE.getFeatureStore().addFeature(featureName, value, groupName);
    }

    @Override // X.C1H0X
    public final boolean updateCustomUserFeature(String featureName, String groupName, String value) {
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        Intrinsics.checkNotNullParameter(groupName, "groupName");
        Intrinsics.checkNotNullParameter(value, "value");
        return PTYFeatureStoreInstance.INSTANCE.getFeatureStore().addFeature(featureName, value, groupName);
    }

    @Override // X.C1H0X
    public final void getSingleDictFeatureAsync(String featureName, String businessName, Function1<? super JSONObject, Unit> callback, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        Intrinsics.checkNotNullParameter(businessName, "businessName");
        Intrinsics.checkNotNullParameter(callback, "callback");
        LIZJ(new ALambdaS28S2300000_40(this, featureName, businessName, jSONObject, callback, 0));
    }

    @Override // X.C1H0X
    public final void getSingleNumericFeatureAsync(String featureName, String businessName, Function1<? super Number, Unit> callback, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        Intrinsics.checkNotNullParameter(businessName, "businessName");
        Intrinsics.checkNotNullParameter(callback, "callback");
        LIZJ(new ALambdaS28S2300000_40(this, featureName, businessName, jSONObject, callback, 1));
    }

    @Override // X.C1H0X
    public final void getSingleSeqFeatureAsync(String featureName, String businessName, Function1<? super JSONArray, Unit> callback, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        Intrinsics.checkNotNullParameter(businessName, "businessName");
        Intrinsics.checkNotNullParameter(callback, "callback");
        LIZJ(new ALambdaS28S2300000_40(this, featureName, businessName, jSONObject, callback, 2));
    }

    @Override // X.C1H0X
    public final void getSingleStringFeatureAsync(String featureName, String businessName, Function1<? super String, Unit> callback, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        Intrinsics.checkNotNullParameter(businessName, "businessName");
        Intrinsics.checkNotNullParameter(callback, "callback");
        LIZJ(new ALambdaS28S2300000_40(this, featureName, businessName, jSONObject, callback, 3));
    }

    @Override // X.C1H0X
    public final boolean updateCustomSimpleFeature(String featureName, JSONArray value, String businessName, boolean z) {
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(businessName, "businessName");
        return LIZLLL(value, featureName, z, businessName);
    }

    public static boolean LIZLLL(Object obj, String str, boolean z, String str2) {
        IKVStore iKVStoreCreateInMemoryKVStore;
        IKVStore iKVStoreCreateKVStore;
        String appId = ECAppInfoService.INSTANCE.getAppId();
        if (appId != null) {
            if (z) {
                IFeatureCore featureCore = FeatureCoreFactory.INSTANCE.getFeatureCore(appId);
                if (featureCore != null && (iKVStoreCreateKVStore = featureCore.createKVStore(str2)) != null) {
                    return iKVStoreCreateKVStore.setValueForKey(str, obj);
                }
                return false;
            }
            IFeatureCore featureCore2 = FeatureCoreFactory.INSTANCE.getFeatureCore(appId);
            if (featureCore2 != null && (iKVStoreCreateInMemoryKVStore = featureCore2.createInMemoryKVStore(str2)) != null) {
                return iKVStoreCreateInMemoryKVStore.setValueForKey(str, obj);
            }
            return false;
        }
        return false;
    }

    @Override // X.C1H0X
    public final boolean updateCustomSimpleFeature(String featureName, String value, String businessName, boolean z) {
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(businessName, "businessName");
        return LIZLLL(value, featureName, z, businessName);
    }

    @Override // X.C1H0X
    public final boolean updateCustomSimpleFeature(String featureName, JSONObject value, String businessName, boolean z) {
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(businessName, "businessName");
        return LIZLLL(value, featureName, z, businessName);
    }

    @Override // X.C1H0X
    public final boolean updateCustomSimpleFeature(String featureName, float f, String businessName, boolean z) {
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        Intrinsics.checkNotNullParameter(businessName, "businessName");
        return LIZLLL(Float.valueOf(f), featureName, z, businessName);
    }
}
