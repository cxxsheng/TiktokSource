package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;

/* renamed from: X.0AZZ, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AZZ {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(long j, long j2) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("time_remaining", Long.valueOf(j));
        linkedHashMap.put("expect_leave_time", Long.valueOf(j2));
        C0CB7.LJLJJL("paid_leave_from_timer", linkedHashMap);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("leaveFromTimer, timeRemaining=");
        sb.append(j);
        sb.append(" expectLeaveTime=");
        sb.append(j2);
        sb.append(' ');
        ALogger.e("ttlive_link_paid", StringBuilderCache.release(sb));
    }

    public static void LIZ(long j, long j2, Long l) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("time_remaining", Long.valueOf(j));
        linkedHashMap.put("expect_leave_time", Long.valueOf(j2));
        linkedHashMap.put("server_time", String.valueOf(l));
        C0CB7.LJLJJL("paid_leave_from_list_change", linkedHashMap);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("leaveFromListChange, timeRemaining=");
        sb.append(j);
        sb.append(" expectLeaveTime=");
        sb.append(j2);
        sb.append(" serverCurrentTime= ");
        sb.append(l);
        ALogger.e("ttlive_link_paid", StringBuilderCache.release(sb));
    }
}
