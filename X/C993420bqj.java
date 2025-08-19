package X;

import android.os.SystemClock;
import com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.monitor.SharkMobHelper;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0bqj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C993420bqj {
    public static final ConcurrentHashMap<String, C993430bqk> LIZ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, Map<String, C993430bqk>> LIZIZ = new ConcurrentHashMap<>();

    @JvmStatic
    public static final void LIZ(String eventName, JSONObject traceJson) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(traceJson, "traceJson");
        SharkMobHelper.LJFF(eventName, traceJson);
    }

    @JvmStatic
    public static final void LIZIZ(Long l, String eventName) {
        long jElapsedRealtime;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        ConcurrentHashMap<String, C993430bqk> concurrentHashMap = LIZ;
        if (!concurrentHashMap.containsKey(eventName)) {
            concurrentHashMap.put(eventName, new C993430bqk(0L, 0L, 0L, null, null));
        }
        C993430bqk c993430bqk = concurrentHashMap.get(eventName);
        if (c993430bqk != null) {
            if (l != null) {
                jElapsedRealtime = l.longValue();
            } else {
                jElapsedRealtime = SystemClock.elapsedRealtime();
            }
            c993430bqk.LIZ = jElapsedRealtime;
        }
    }

    public static void LIZLLL(int i, Long l, String eventName) {
        long jElapsedRealtime;
        if ((i & 8) != 0) {
            l = null;
        }
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        C993430bqk c993430bqk = LIZ.get(eventName);
        if (c993430bqk != null) {
            if (l != null) {
                jElapsedRealtime = l.longValue();
            } else {
                jElapsedRealtime = SystemClock.elapsedRealtime();
            }
            c993430bqk.LIZIZ = jElapsedRealtime;
            c993430bqk.LIZIZ(c993430bqk.LIZ() + (c993430bqk.LIZIZ - c993430bqk.LIZ));
        }
    }

    @JvmStatic
    public static final void LIZJ(long j, String eventName, String id, String type, boolean z) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(type, "type");
        C993430bqk c993430bqk = new C993430bqk(0L, 0L, 0L, null, null);
        c993430bqk.LIZIZ(j);
        c993430bqk.LIZJ(id);
        c993430bqk.LIZLLL(type);
        ConcurrentHashMap<String, Map<String, C993430bqk>> concurrentHashMap = LIZIZ;
        Map<String, C993430bqk> linkedHashMap = concurrentHashMap.get(id);
        if (linkedHashMap == null) {
            linkedHashMap = new LinkedHashMap<>();
        }
        linkedHashMap.put(eventName, c993430bqk);
        concurrentHashMap.put(id, linkedHashMap);
        if (z) {
            SharkMobHelper.LJFF("nearby_diamond_dsl_card_performance", FormatExtensionKtKt.toJSONObject(linkedHashMap));
            concurrentHashMap.remove(id);
        }
    }
}
