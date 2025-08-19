package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbySyncData;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cAH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1005540cAH {
    public static HashMap LIZ(NearbySyncData nearbySyncData, String duration, String str) {
        Intrinsics.checkNotNullParameter(duration, "duration");
        HashMap map = new HashMap();
        if (nearbySyncData != null) {
            map.put("bytesync_id", String.valueOf(nearbySyncData.getSyncId()));
            String logId = nearbySyncData.getLogId();
            if (logId == null) {
                logId = "";
            }
            map.put("log_id", logId);
            map.put("duration", duration);
            map.put("timestamp", String.valueOf(System.currentTimeMillis()));
        }
        if (str != null) {
            map.put("msg_from", str);
        }
        return map;
    }

    public static void LIZIZ(final int i, final Integer num, final String eventName, final String str, final Map map) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Schedulers.io().scheduleDirect(new Runnable() { // from class: X.01yA
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("result", i);
                Integer num2 = num;
                String str2 = str;
                Map<String, String> map2 = map;
                if (num2 != null) {
                    eventMapBuilderNewBuilder.appendParam("msg_type", num2.intValue());
                }
                if (str2 != null) {
                    eventMapBuilderNewBuilder.appendParam("err_msg", str2);
                }
                if (map2 != null) {
                    eventMapBuilderNewBuilder.appendParam(new HashMap<>(map2));
                }
                Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                String str3 = eventName;
                Intrinsics.checkNotNull(mapBuilder);
                C1002310c54.LIZJ(str3, mapBuilder);
                CrashlyticsWrapper.log(eventName, mapBuilder.toString());
            }
        });
    }
}
