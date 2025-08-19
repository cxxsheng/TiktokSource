package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0Vaa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C804610Vaa {
    public static volatile C804620Vab LIZ = new C804620Vab(0);

    @JvmStatic
    public static final Map<String, Object> LIZ() {
        Pair pair;
        if (C804630Vac.LIZ(LIZ.LIZ)) {
            pair = TuplesKt.to(new C804630Vac(LIZ.LIZ), "provided");
        } else {
            pair = TuplesKt.to(new C804630Vac(LIZ.LIZIZ), "provider");
        }
        long j = ((C804630Vac) pair.getFirst()).LIZ;
        Map<String, Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("sdk_init_time", Long.valueOf(C804630Vac.LIZIZ(LIZ.LIZJ, LIZ.LIZLLL))), TuplesKt.to("app_start_init_time", Long.valueOf(C804630Vac.LIZIZ(j, LIZ.LIZLLL))), TuplesKt.to("ticket_init_time", Long.valueOf(C804630Vac.LIZIZ(LIZ.LJFF, LIZ.LIZLLL))), TuplesKt.to("app_create_time_source", pair.getSecond()), TuplesKt.to("app_create_to_ticket_init_time", Long.valueOf(C804630Vac.LIZIZ(j, LIZ.LJFF))), TuplesKt.to("app_create_to_token_init_time", Long.valueOf(C804630Vac.LIZIZ(j, LIZ.LIZJ))), TuplesKt.to("app_create_to_token_preinit_time", Long.valueOf(C804630Vac.LIZIZ(j, LIZ.LJ))), TuplesKt.to("token_init_to_ticket_sdk_init_time", Long.valueOf(C804630Vac.LIZIZ(LIZ.LIZJ, LIZ.LJFF))));
        for (Map.Entry<String, Long> entry : LIZ.LJI.entrySet()) {
            String key = entry.getKey();
            long jLongValue = entry.getValue().longValue();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(key);
            sb.append("_init_duration");
            mapMutableMapOf.put(StringBuilderCache.release(sb), Long.valueOf(jLongValue));
        }
        for (Map.Entry<String, String> entry2 : LIZ.LJII.entrySet()) {
            String key2 = entry2.getKey();
            String value = entry2.getValue();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(key2);
            sb2.append("_init_state");
            mapMutableMapOf.put(StringBuilderCache.release(sb2), value);
        }
        return mapMutableMapOf;
    }
}
