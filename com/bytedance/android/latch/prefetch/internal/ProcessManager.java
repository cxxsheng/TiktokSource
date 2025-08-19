package com.bytedance.android.latch.prefetch.internal;

import X.AbstractC617902Mk;
import X.C02LG;
import X.C02LP;
import X.C02LQ;
import X.C617302Me;
import X.C618102Mm;
import X.C618202Mn;
import X.C618302Mo;
import X.C618402Mp;
import X.C618502Mq;
import X.C618602Mr;
import X.C618702Ms;
import X.C618802Mt;
import X.InterfaceC617402Mf;
import X.InterfaceC617502Mg;
import X.InterfaceC618002Ml;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;
import java.util.concurrent.Executor;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt___SequencesKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class ProcessManager implements C02LQ {
    public final Executor LIZ;

    @Override // X.C02LQ
    public final void LIZ() {
    }

    public ProcessManager(Executor workerExecutor) {
        Intrinsics.checkNotNullParameter(workerExecutor, "workerExecutor");
        this.LIZ = workerExecutor;
    }

    @Override // X.C02LQ
    public final void LIZIZ(final C02LP initCallback) {
        Intrinsics.checkNotNullParameter(initCallback, "initCallback");
        this.LIZ.execute(new Runnable() { // from class: X.02MQ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                initCallback.invoke();
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Object LJ(AbstractC617902Mk abstractC617902Mk, String str) {
        if (str == null) {
            return null;
        }
        String dataType = ((InterfaceC617502Mg) abstractC617902Mk).getDataType();
        if (Intrinsics.areEqual(dataType, "number")) {
            return LJFF(str, (ProcessManager$toSpecifiedType$1) new Function1<String, Object>() { // from class: com.bytedance.android.latch.prefetch.internal.ProcessManager$toSpecifiedType$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(String str2) throws NumberFormatException {
                    String tryConvertWithLog = str2;
                    Intrinsics.checkNotNullParameter(tryConvertWithLog, "$this$tryConvertWithLog");
                    double d = Double.parseDouble(tryConvertWithLog);
                    if (d - Math.floor(d) < 1.0E-10d) {
                        return Long.valueOf((long) d);
                    }
                    return Double.valueOf(d);
                }
            });
        }
        if (!Intrinsics.areEqual(dataType, "bool")) {
            return str;
        }
        return LJFF(str, (ProcessManager$toSpecifiedType$2) new Function1<String, Object>() { // from class: com.bytedance.android.latch.prefetch.internal.ProcessManager$toSpecifiedType$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(String str2) {
                String tryConvertWithLog = str2;
                Intrinsics.checkNotNullParameter(tryConvertWithLog, "$this$tryConvertWithLog");
                return Boolean.valueOf(Boolean.parseBoolean(tryConvertWithLog));
            }
        });
    }

    public static final Object LJFF(String str, Function1<? super String, ? extends Object> function1) {
        Object objCreateFailure;
        try {
            objCreateFailure = function1.invoke(str);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.lat.pre3.in.pro247", "tspe2typ7con1wl", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Failed to parse param value [");
            sb.append(str);
            sb.append("], keeping as String.");
            String message = StringBuilderCache.release(sb);
            Intrinsics.checkNotNullParameter(message, "message");
            C02LG.LIZ.onLog(message);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            return objCreateFailure;
        }
        return str;
    }

    public final JSONObject LIZLLL(final SortedMap<String, String> sortedMap, final SortedMap<String, String> sortedMap2, final SortedMap<String, ? extends Object> sortedMap3, SortedMap<String, AbstractC617902Mk<?>> sortedMap4, final InterfaceC618002Ml interfaceC618002Ml) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        Set<Map.Entry<String, AbstractC617902Mk<?>>> setEntrySet = sortedMap4.entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "dataMap.entries");
        for (Pair pair : SequencesKt___SequencesKt.mapNotNull(CollectionsKt___CollectionsKt.asSequence(setEntrySet), new Function1<Map.Entry<String, AbstractC617902Mk<?>>, Pair<? extends String, ? extends Object>>() { // from class: com.bytedance.android.latch.prefetch.internal.ProcessManager$parsePostBodyToValues$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Pair<? extends String, ? extends Object> invoke(Map.Entry<String, AbstractC617902Mk<?>> entry) throws JSONException {
                Object objLIZ;
                Map.Entry<String, AbstractC617902Mk<?>> entry2 = entry;
                Intrinsics.checkNotNullParameter(entry2, "<name for destructuring parameter 0>");
                String key = entry2.getKey();
                AbstractC617902Mk<?> param = entry2.getValue();
                if (param instanceof C618402Mp) {
                    objLIZ = param.LIZ;
                } else if (param instanceof C618802Mt) {
                    SortedMap<String, ? extends Object> sortedMap5 = sortedMap3;
                    if (sortedMap5 == null) {
                        return null;
                    }
                    objLIZ = sortedMap5.get(param.LIZ);
                } else if (param instanceof C618602Mr) {
                    SortedMap<String, String> sortedMap6 = sortedMap;
                    if (sortedMap6 == null) {
                        return null;
                    }
                    ProcessManager processManager = this;
                    Intrinsics.checkNotNullExpressionValue(param, "param");
                    String str = sortedMap6.get(param.LIZ);
                    processManager.getClass();
                    objLIZ = ProcessManager.LJ(param, str);
                } else if (param instanceof C618102Mm) {
                    SortedMap<String, String> sortedMap7 = sortedMap2;
                    if (sortedMap7 == null) {
                        return null;
                    }
                    ProcessManager processManager2 = this;
                    Intrinsics.checkNotNullExpressionValue(param, "param");
                    String str2 = sortedMap7.get(param.LIZ);
                    processManager2.getClass();
                    objLIZ = ProcessManager.LJ(param, str2);
                } else if (param instanceof C618702Ms) {
                    objLIZ = this.LIZLLL(sortedMap, sortedMap2, sortedMap3, (SortedMap) param.LIZ, interfaceC618002Ml);
                } else if (param instanceof C618302Mo) {
                    objLIZ = interfaceC618002Ml.getGlobalProps().get(param.LIZ);
                } else if (param instanceof C618502Mq) {
                    objLIZ = interfaceC618002Ml.LIZ((String) param.LIZ);
                } else {
                    throw new NoWhenBranchMatchedException();
                }
                if (objLIZ == null) {
                    return null;
                }
                return new Pair<>(key, objLIZ);
            }
        })) {
            String str = (String) pair.getFirst();
            Object second = pair.getSecond();
            jSONObject.put(str, second);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Append param: ");
            sb.append(str);
            sb.append(" = ");
            sb.append(second);
            C02LG.LIZ(StringBuilderCache.release(sb));
        }
        return jSONObject;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C02LQ
    public final void LIZJ(String str, final SortedMap sortedMap, final InterfaceC618002Ml dataHolder, InterfaceC617402Mf bridge, C617302Me config, String callbackId) throws JSONException {
        TreeMap treeMap;
        String str2;
        Intrinsics.checkNotNullParameter(dataHolder, "dataHolder");
        Intrinsics.checkNotNullParameter(bridge, "bridge");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(callbackId, "callbackId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Start request: ");
        sb.append(config);
        C02LG.LIZ(StringBuilderCache.release(sb));
        SortedMap<String, AbstractC617902Mk<?>> sortedMap2 = config.LIZLLL;
        JSONObject jSONObjectLIZLLL = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        if (sortedMap2 != null) {
            treeMap = new TreeMap();
            Set<Map.Entry<String, AbstractC617902Mk<?>>> setEntrySet = sortedMap2.entrySet();
            Intrinsics.checkNotNullExpressionValue(setEntrySet, "paramMap.entries");
            Sequence sequenceAsSequence = CollectionsKt___CollectionsKt.asSequence(setEntrySet);
            final Object[] objArr3 = objArr2 == true ? 1 : 0;
            final Object[] objArr4 = objArr == true ? 1 : 0;
            for (Pair pair : SequencesKt___SequencesKt.mapNotNull(sequenceAsSequence, new Function1<Map.Entry<String, AbstractC617902Mk<?>>, Pair<? extends String, ? extends Object>>() { // from class: com.bytedance.android.latch.prefetch.internal.ProcessManager$parseQueryToValues$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Pair<? extends String, ? extends Object> invoke(Map.Entry<String, AbstractC617902Mk<?>> entry) {
                    Object objLIZ;
                    Map.Entry<String, AbstractC617902Mk<?>> entry2 = entry;
                    Intrinsics.checkNotNullParameter(entry2, "<name for destructuring parameter 0>");
                    String key = entry2.getKey();
                    AbstractC617902Mk<?> value = entry2.getValue();
                    if (value instanceof C618402Mp) {
                        objLIZ = value.LIZ;
                    } else if (value instanceof C618802Mt) {
                        SortedMap<String, ? extends Object> sortedMap3 = objArr3;
                        if (sortedMap3 == null) {
                            return null;
                        }
                        objLIZ = sortedMap3.get(value.LIZ);
                    } else if (value instanceof C618602Mr) {
                        SortedMap<String, String> sortedMap4 = objArr4;
                        if (sortedMap4 == null) {
                            return null;
                        }
                        objLIZ = sortedMap4.get(value.LIZ);
                    } else if (value instanceof C618102Mm) {
                        SortedMap<String, String> sortedMap5 = sortedMap;
                        if (sortedMap5 == null) {
                            return null;
                        }
                        objLIZ = sortedMap5.get(value.LIZ);
                    } else if (value instanceof C618302Mo) {
                        objLIZ = dataHolder.getGlobalProps().get(value.LIZ);
                    } else {
                        if (!(value instanceof C618502Mq)) {
                            return null;
                        }
                        objLIZ = dataHolder.LIZ((String) value.LIZ);
                    }
                    if (objLIZ == null) {
                        return null;
                    }
                    return new Pair<>(key, objLIZ);
                }
            })) {
                String key = (String) pair.getFirst();
                Object second = pair.getSecond();
                Intrinsics.checkNotNullExpressionValue(key, "key");
                treeMap.put(key, second);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Append param: ");
                sb2.append(key);
                sb2.append(" = ");
                sb2.append(second);
                C02LG.LIZ(StringBuilderCache.release(sb2));
            }
        } else {
            treeMap = null;
        }
        SortedMap<String, AbstractC617902Mk<?>> sortedMap3 = config.LJ;
        if (sortedMap3 != null) {
            jSONObjectLIZLLL = LIZLLL(null, sortedMap, null, sortedMap3, dataHolder);
        }
        PrefetchRequest prefetchRequest = new PrefetchRequest(config.LIZ, config.LIZIZ, config.LIZJ, treeMap, jSONObjectLIZLLL, config.LJFF, callbackId);
        String strLIZ = C618202Mn.LIZ(prefetchRequest.LIZ, prefetchRequest.LIZLLL);
        String str3 = prefetchRequest.LIZIZ;
        Locale ROOT = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
        String lowerCase = str3.toLowerCase(ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (Intrinsics.areEqual(lowerCase, FetchV3Method.METHOD_GET)) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("[request_key:");
            sb3.append(str);
            sb3.append("] get");
            String message = StringBuilderCache.release(sb3);
            Intrinsics.checkNotNullParameter(message, "message");
            C02LG.LIZ.onLog(message);
            Map mapEmptyMap = prefetchRequest.LIZJ;
            if (mapEmptyMap == null) {
                mapEmptyMap = MapsKt__MapsKt.emptyMap();
            }
            bridge.get(strLIZ, prefetchRequest.LJI, mapEmptyMap, prefetchRequest.LJFF);
            return;
        }
        if (Intrinsics.areEqual(lowerCase, "post")) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("[request_key:");
            sb4.append(str);
            sb4.append("] post");
            String message2 = StringBuilderCache.release(sb4);
            Intrinsics.checkNotNullParameter(message2, "message");
            C02LG.LIZ.onLog(message2);
            Map<String, String> mapEmptyMap2 = prefetchRequest.LIZJ;
            if (mapEmptyMap2 == null) {
                mapEmptyMap2 = MapsKt__MapsKt.emptyMap();
            }
            SortedMap<String, String> sortedMap4 = prefetchRequest.LIZJ;
            if (sortedMap4 == null || (str2 = sortedMap4.get("Content-Type")) == null) {
                str2 = "application/x-www-form-urlencoded";
            }
            JSONObject jSONObject = prefetchRequest.LJ;
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            bridge.LIZ(strLIZ, mapEmptyMap2, str2, jSONObject, prefetchRequest.LJFF, prefetchRequest.LJI);
            return;
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("No network impl for method '");
        sb5.append(prefetchRequest.LIZIZ);
        sb5.append('\'');
        String message3 = StringBuilderCache.release(sb5);
        Intrinsics.checkNotNullParameter(message3, "message");
        C02LG.LIZ.onLog(message3);
    }
}
