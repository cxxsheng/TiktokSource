package com.bytedance.android.live.impl.logfilter;

import X.C08EE;
import X.C274780Aj3;
import android.text.TextUtils;
import com.bytedance.android.live.commonui.LIVE_SKIP_SEQUENCE_REPORT_CONFIG;
import com.bytedance.android.live.feature.config.LiveSkipSequenceReportConfig;
import com.bytedance.android.live.impl.utils.LimitSizeQueue;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS102S1000000_1;
import kotlin.jvm.internal.ALambdaS117S1000000_22;
import kotlin.jvm.internal.ALambdaS55S0010000_4;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class SkipSequenceHelper {
    public static final LiveSkipSequenceReportConfig LIZ;
    public static final LimitSizeQueue<JSONObject> LIZIZ;
    public static final Map<String, Long> LIZJ;
    public static final long LIZLLL;
    public static final Set<Pair<Long, Long>> LJ;
    public static int LJFF;
    public static final Map<String, String> LJI;

    static {
        LiveSkipSequenceReportConfig value = LIVE_SKIP_SEQUENCE_REPORT_CONFIG.INSTANCE.getValue();
        LIZ = value;
        LIZIZ = new LimitSizeQueue<>(value.getSize());
        LIZJ = new LinkedHashMap();
        LIZLLL = value.getSkipTimeThreshold();
        LJ = new LinkedHashSet();
        LJI = MapsKt__MapsKt.mapOf(TuplesKt.to("gid", "room_id"), TuplesKt.to("aid", "anchor_id"), TuplesKt.to("live_time_gap", "live_time_gap"), TuplesKt.to("live_duration", "watch_dur"), TuplesKt.to("live_window_stay_duration", "preview_watch_dur"), TuplesKt.to("live_show_time", "show_ts"));
    }

    public static String LIZIZ() {
        final JSONArray jSONArray = new JSONArray();
        Iterator<JSONObject> it = LIZIZ.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            jSONArray.put(it.next());
        }
        if (LIZ.getLogEnable()) {
            int length = jSONArray.length();
            LJFF++;
            MiddlewareLiveLogger.inst().sendLog("livesdk_skip_sequence_report", MapsKt__MapsKt.mapOf(TuplesKt.to("sequence_count", String.valueOf(length)), TuplesKt.to("request_count", String.valueOf(LJFF))), C274780Aj3.class);
            for (int i = 0; i < length; i++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                Pair<Long, Long> pair = TuplesKt.to(Long.valueOf(jSONObjectOptJSONObject.optLong("gid", 0L)), Long.valueOf(jSONObjectOptJSONObject.optLong("show_ts", 0L)));
                if (!LJ.contains(pair)) {
                    HashMap map = new HashMap();
                    for (String str : LJI.keySet()) {
                        Object objOpt = jSONObjectOptJSONObject.opt(str);
                        if (objOpt != null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("skip_");
                            sb.append(str);
                            map.put(StringBuilderCache.release(sb), objOpt.toString());
                        }
                    }
                    Set<Pair<Long, Long>> set = LJ;
                    map.put("room_order", String.valueOf(set.size()));
                    map.put("sequence_count", String.valueOf(length));
                    map.put("request_count", String.valueOf(LJFF));
                    set.add(pair);
                    MiddlewareLiveLogger.inst().sendLog("livesdk_skip_sequence_report", map, C274780Aj3.class);
                }
            }
        }
        String string = jSONArray.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        boolean z = C08EE.LIZ;
        C08EE.LIZLLL("LFM-SkipSequence", new ALambdaS102S1000000_1(string, 2));
        C08EE.LIZLLL("LFM-SkipSequence", new Function0<String>() { // from class: com.bytedance.android.live.impl.logfilter.SkipSequenceHelper$getSequenceJsonString$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ String invoke() {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("jsonArray.length: ");
                sb2.append(jSONArray.length());
                return StringBuilderCache.release(sb2);
            }
        });
        C08EE.LIZIZ("LFM-SkipSequence", new ALambdaS117S1000000_22(string, 4));
        return string;
    }

    public static String LIZ(String str) {
        RealtimeSequenceFilter realtimeSequenceFilter = RealtimeSequenceFilter.a;
        String str2 = LJI.get(str);
        if (str2 == null) {
            str2 = "";
        }
        return RealtimeSequenceFilter.LIZIZ(str2);
    }

    public static boolean LIZJ(JSONObject jSONObject) {
        String strOptString = jSONObject.optString("entrance_room_id");
        RealtimeSequenceFilter realtimeSequenceFilter = RealtimeSequenceFilter.a;
        boolean zEquals = TextUtils.equals(strOptString, jSONObject.optString(RealtimeSequenceFilter.LIZIZ("room_id")));
        boolean z = C08EE.LIZ;
        C08EE.LIZ("LFM-SkipSequence", new ALambdaS55S0010000_4(zEquals, 4));
        return zEquals;
    }
}
