package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* renamed from: X.02A4, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02A4 {
    public static Map LIZIZ(JSONObject jSONObject) {
        Object objCreateFailure;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            Iterator<String> itKeys = jSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Intrinsics.checkNotNull(next);
                if (StringsKt__StringsJVMKt.endsWith$default(next, "_start", false, 2, null)) {
                    String strReplace$default = StringsKt__StringsJVMKt.replace$default(next, "_start", "", false, 4, (Object) null);
                    long j = JSONObjectProtectorUtils.getLong(jSONObject, next);
                    if (j > 0) {
                        Map linkedHashMap2 = (Map) linkedHashMap.get(strReplace$default);
                        if (linkedHashMap2 == null) {
                            linkedHashMap2 = new LinkedHashMap();
                        }
                        linkedHashMap2.put("start", Long.valueOf(j));
                        linkedHashMap.put(strReplace$default, linkedHashMap2);
                    }
                } else if (StringsKt__StringsJVMKt.endsWith$default(next, "_end", false, 2, null)) {
                    String strReplace$default2 = StringsKt__StringsJVMKt.replace$default(next, "_end", "", false, 4, (Object) null);
                    long j2 = JSONObjectProtectorUtils.getLong(jSONObject, next);
                    if (j2 > 0) {
                        Map linkedHashMap3 = (Map) linkedHashMap.get(strReplace$default2);
                        if (linkedHashMap3 == null) {
                            linkedHashMap3 = new LinkedHashMap();
                        }
                        linkedHashMap3.put("end", Long.valueOf(j2));
                        linkedHashMap.put(strReplace$default2, linkedHashMap3);
                    }
                } else {
                    Map linkedHashMap4 = (Map) linkedHashMap.get(next);
                    if (linkedHashMap4 == null) {
                        linkedHashMap4 = new LinkedHashMap();
                    }
                    linkedHashMap4.put(next, Long.valueOf(JSONObjectProtectorUtils.getLong(jSONObject, next)));
                    linkedHashMap.put(next, linkedHashMap4);
                }
            }
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.new1.mob.poi99", "extset3tim", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            ALog.e("Cube", "extractSetupTiming error", thM1869exceptionOrNullimpl);
        }
        return linkedHashMap;
    }

    public static void LIZ(Map timingInfo, JSONObject metrics) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(metrics, "metrics");
        Intrinsics.checkNotNullParameter(timingInfo, "timingInfo");
        try {
            JSONObject jSONObjectAnyToJSONObject = FastJSONObject.anyToJSONObject(GsonUtil.getGson(), timingInfo);
            JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(jSONObjectAnyToJSONObject, "extra_timing");
            JSONObject jSONObject2 = JSONObjectProtectorUtils.getJSONObject(jSONObjectAnyToJSONObject, "setup_timing");
            long j = JSONObjectProtectorUtils.getLong(jSONObject, "open_time");
            long j2 = JSONObjectProtectorUtils.getLong(jSONObject2, "draw_end");
            if (j2 > 0 && j > 0) {
                metrics.put("total_fmp", j2 - j);
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Intrinsics.checkNotNull(jSONObject);
            linkedHashMap.putAll(LIZIZ(jSONObject));
            Intrinsics.checkNotNull(jSONObject2);
            linkedHashMap.putAll(LIZIZ(jSONObject2));
            JSONObject jSONObject3 = JSONObjectProtectorUtils.getJSONObject(jSONObjectAnyToJSONObject, "metrics");
            Intrinsics.checkNotNullExpressionValue(jSONObject3, "getJSONObject(...)");
            linkedHashMap.putAll(LIZIZ(jSONObject3));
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
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.new1.mob.poi99", "cal3timi", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            ALog.e("Cube", "calTimingInfo error", thM1869exceptionOrNullimpl);
        }
    }
}
