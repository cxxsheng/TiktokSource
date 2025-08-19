package X;

import com.bytedance.applog.priority.PriorityCallback;
import com.bytedance.applog.priority.original.Model$EventType;
import com.bytedance.applog.priority.original.Model$PriorityName;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONObject;

/* renamed from: X.19mP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21681019mP {
    public static final int LIZIZ(String input) {
        Intrinsics.checkNotNullParameter(input, "input");
        int i = 0;
        if (input.length() == 0) {
            return 0;
        }
        int i2 = 0;
        while (i < input.length()) {
            char cCharAt = input.charAt(i);
            if (cCharAt <= 127) {
                i2++;
            } else if (cCharAt <= 2047) {
                i2 += 2;
            } else if (Character.isHighSurrogate(cCharAt)) {
                i2 += 4;
                i++;
            } else {
                i2 += 3;
            }
            i++;
        }
        return i2;
    }

    public static final long LIZJ(List<Long> intervals) {
        Intrinsics.checkNotNullParameter(intervals, "intervals");
        int size = intervals.size();
        if (size != 0) {
            if (size != 1) {
                long jLongValue = intervals.get(0).longValue();
                long jLIZJ = LIZJ(intervals.subList(1, intervals.size()));
                long jCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(1L, jLongValue);
                long jCoerceAtLeast2 = RangesKt___RangesKt.coerceAtLeast(1L, jLIZJ);
                while (jCoerceAtLeast2 != 0) {
                    long j = jCoerceAtLeast % jCoerceAtLeast2;
                    jCoerceAtLeast = jCoerceAtLeast2;
                    jCoerceAtLeast2 = j;
                }
                return jCoerceAtLeast;
            }
            return RangesKt___RangesKt.coerceAtLeast(1L, intervals.get(0).longValue());
        }
        return Long.MAX_VALUE;
    }

    public static final String LIZ(int i, String reportHost, String reportPath) {
        Intrinsics.checkNotNullParameter(reportHost, "reportHost");
        Intrinsics.checkNotNullParameter(reportPath, "reportPath");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(reportHost);
        sb.append(reportPath);
        sb.append("?app_log_priority=");
        sb.append(i);
        return StringBuilderCache.release(sb);
    }

    public static final void LIZLLL(PriorityCallback callback, int i, Map<C21681819mX, ? extends JSONObject> events) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(events, "events");
        for (C21681819mX c21681819mX : events.keySet()) {
            callback.monitorLatency(i, c21681819mX.LIZLLL.getType(), (int) ((System.currentTimeMillis() / 1000) - c21681819mX.LIZJ));
        }
    }

    public static final void LJFF(PriorityCallback callback, String stage, Map<C21681819mX, ? extends JSONObject> events, Model$PriorityName priorityName, int i) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(stage, "stage");
        Intrinsics.checkNotNullParameter(events, "events");
        Intrinsics.checkNotNullParameter(priorityName, "priorityName");
        if (!callback.isStageEnabled()) {
            return;
        }
        for (Map.Entry<C21681819mX, ? extends JSONObject> entry : events.entrySet()) {
            C21681819mX key = entry.getKey();
            i = i;
            LJ(callback, stage, key.LIZLLL.getType(), entry.getValue(), priorityName, i);
        }
    }

    public static final void LJ(PriorityCallback callback, String stage, int i, JSONObject json, Model$PriorityName priorityName, int i2) {
        String strOptString;
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(stage, "stage");
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(priorityName, "priorityName");
        if (!callback.isStageEnabled() || json.optInt("event_stained") <= 0) {
            return;
        }
        String strName = priorityName.name();
        Model$EventType.Companion.getClass();
        int i3 = C21682319mc.LIZ[C21682819mh.LIZ(i).ordinal()];
        if (i3 != 1) {
            if (i3 != 2) {
                if (i3 != 3) {
                    strOptString = "";
                } else {
                    strOptString = json.optString("log_type");
                    Intrinsics.checkNotNullExpressionValue(strOptString, "{\n            json.optString(\"log_type\")\n        }");
                }
            } else {
                strOptString = json.optString("tag");
                Intrinsics.checkNotNullExpressionValue(strOptString, "{\n            json.optString(\"tag\")\n        }");
            }
        } else {
            strOptString = json.optString("event");
            Intrinsics.checkNotNullExpressionValue(strOptString, "{\n            json.optString(\"event\")\n        }");
        }
        callback.monitorStage(stage, strName, i2, i, strOptString, json.optString("monitor_id"), json.optLong("local_time_ms", System.currentTimeMillis()));
    }
}
