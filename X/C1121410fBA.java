package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fBA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1121410fBA {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String event, Map map) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(map, "map");
        ALog.i("PendantMobHelper", "report2Tea:".concat(event));
        TrackerAttributionWrapper.mobClickHelperOnEventV3(event, (Map<String, String>) map, "com.ss.android.ugc.pendant.base.PendantMobHelper", "com.ss.android.ugc.pendant.base.PendantMobHelper", "report2Tea", "(Ljava/lang/String;Ljava/util/Map;)V", "0");
    }

    public static void LIZIZ(long j, long j2) {
        HashMap map = new HashMap();
        map.put("atom_init_cost", String.valueOf(j));
        map.put("core_init_cost", String.valueOf(j2));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reportInitCost, atom:");
        sb.append(j);
        sb.append(",core:");
        sb.append(j2);
        C1102220egD.LIZJ("PendantMobHelper", StringBuilderCache.release(sb));
        LIZ("ug_pendant_init_cost", map);
    }
}
