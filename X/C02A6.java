package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* renamed from: X.02A6, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02A6 {
    public static Map LIZIZ(JSONObject jSONObject) {
        Object objCreateFailure;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            Iterator<String> itKeys = jSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "timingInfo.keys()");
            while (itKeys.hasNext()) {
                String it = itKeys.next();
                Intrinsics.checkNotNullExpressionValue(it, "it");
                if (StringsKt__StringsJVMKt.endsWith$default(it, "_start", false, 2, null)) {
                    String strReplace$default = StringsKt__StringsJVMKt.replace$default(it, "_start", "", false, 4, (Object) null);
                    long j = JSONObjectProtectorUtils.getLong(jSONObject, it);
                    if (j > 0) {
                        Map linkedHashMap2 = (Map) linkedHashMap.get(strReplace$default);
                        if (linkedHashMap2 == null) {
                            linkedHashMap2 = new LinkedHashMap();
                        }
                        linkedHashMap2.put("start", Long.valueOf(j));
                        linkedHashMap.put(strReplace$default, linkedHashMap2);
                    }
                } else if (StringsKt__StringsJVMKt.endsWith$default(it, "_end", false, 2, null)) {
                    String strReplace$default2 = StringsKt__StringsJVMKt.replace$default(it, "_end", "", false, 4, (Object) null);
                    long j2 = JSONObjectProtectorUtils.getLong(jSONObject, it);
                    if (j2 > 0) {
                        Map linkedHashMap3 = (Map) linkedHashMap.get(strReplace$default2);
                        if (linkedHashMap3 == null) {
                            linkedHashMap3 = new LinkedHashMap();
                        }
                        linkedHashMap3.put("end", Long.valueOf(j2));
                        linkedHashMap.put(strReplace$default2, linkedHashMap3);
                    }
                } else {
                    Map linkedHashMap4 = (Map) linkedHashMap.get(it);
                    if (linkedHashMap4 == null) {
                        linkedHashMap4 = new LinkedHashMap();
                    }
                    linkedHashMap4.put(it, Long.valueOf(JSONObjectProtectorUtils.getLong(jSONObject, it)));
                    linkedHashMap.put(it, linkedHashMap4);
                }
            }
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.p.new1.mob.poi99", "extset3tim", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            HostServiceUtilsKt.LJIIIIZZ().e("Cube", "extractSetupTiming error", thM1869exceptionOrNullimpl);
        }
        return linkedHashMap;
    }

    public static void LIZ(Map timingInfo, JSONObject metrics) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(metrics, "metrics");
        Intrinsics.checkNotNullParameter(timingInfo, "timingInfo");
        try {
            JSONObject jSONObjectAnyToJSONObject = FastJSONObject.anyToJSONObject(C02A8.LIZIZ(), timingInfo);
            JSONObject extraTiming = JSONObjectProtectorUtils.getJSONObject(jSONObjectAnyToJSONObject, "extra_timing");
            JSONObject setupTiming = JSONObjectProtectorUtils.getJSONObject(jSONObjectAnyToJSONObject, "setup_timing");
            long j = JSONObjectProtectorUtils.getLong(extraTiming, "open_time");
            long j2 = JSONObjectProtectorUtils.getLong(setupTiming, "draw_end");
            if (j2 > 0 && j > 0) {
                metrics.put("total_fmp", j2 - j);
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Intrinsics.checkNotNullExpressionValue(extraTiming, "extraTiming");
            linkedHashMap.putAll(LIZIZ(extraTiming));
            Intrinsics.checkNotNullExpressionValue(setupTiming, "setupTiming");
            linkedHashMap.putAll(LIZIZ(setupTiming));
            JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(jSONObjectAnyToJSONObject, "metrics");
            Intrinsics.checkNotNullExpressionValue(jSONObject, "timingJson.getJSONObject(\"metrics\")");
            linkedHashMap.putAll(LIZIZ(jSONObject));
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                if (((Map) entry.getValue()).containsKey("start") && ((Map) entry.getValue()).containsKey("end")) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append((String) entry.getKey());
                    sb.append("_cost");
                    String strRelease = StringBuilderCache.release(sb);
                    Object obj = ((Map) entry.getValue()).get("end");
                    if (obj == null) {
                        obj = 0L;
                    }
                    long jLongValue = ((Number) obj).longValue();
                    Object obj2 = ((Map) entry.getValue()).get("start");
                    if (obj2 == null) {
                        obj2 = 0L;
                    }
                    metrics.put(strRelease, jLongValue - ((Number) obj2).longValue());
                } else {
                    for (Map.Entry entry2 : ((Map) entry.getValue()).entrySet()) {
                        if (!Intrinsics.areEqual(entry2.getKey(), "start") && !Intrinsics.areEqual(entry2.getKey(), "end")) {
                            metrics.put((String) entry2.getKey(), ((Number) entry2.getValue()).longValue());
                        } else {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append((String) entry.getKey());
                            sb2.append('_');
                            sb2.append((String) entry2.getKey());
                            metrics.put(StringBuilderCache.release(sb2), ((Number) entry2.getValue()).longValue());
                        }
                    }
                }
            }
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.p.new1.mob.poi99", "cal3timi", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            HostServiceUtilsKt.LJIIIIZZ().e("Cube", "calTimingInfo error", thM1869exceptionOrNullimpl);
        }
    }
}
