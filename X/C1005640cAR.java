package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbySyncData;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0cAR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1005640cAR {
    public static HashMap LIZIZ(NearbySyncData syncData, String str) {
        Intrinsics.checkNotNullParameter(syncData, "syncData");
        HashMap map = new HashMap();
        map.put("bytesync_id", String.valueOf(syncData.getSyncId()));
        String logId = syncData.getLogId();
        if (logId == null) {
            logId = "";
        }
        map.put("log_id", logId);
        map.put("duration", String.valueOf(syncData.getClientCallbackTimestamp() - syncData.getPublishTimestamp()));
        if (str != null) {
            map.put("msg_from", str);
        }
        LIZ(map, syncData);
        return map;
    }

    public static void LIZ(HashMap param, NearbySyncData syncData) {
        Object obj;
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(syncData, "syncData");
        long j = C997103oM.LIZ.LJIIIIZZ;
        long lastTimeEnterBackground = AppMonitor.INSTANCE.getLastTimeEnterBackground();
        String str = ProfileManager.VERSION;
        if (lastTimeEnterBackground <= 0) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        param.put("start_type", obj);
        param.put("last_enter_app_ts", String.valueOf(C1005710cAY.LIZ));
        long serviceTimeStamp = syncData.getServiceTimeStamp();
        long syncInitTime = syncData.getSyncInitTime();
        if (Intrinsics.areEqual("pull", syncData.getLinkType())) {
            str = "4";
        } else if (serviceTimeStamp >= j) {
            if (serviceTimeStamp >= syncInitTime) {
                str = "0";
            } else {
                str = "2";
            }
        }
        param.put("rcvd_type", str);
        param.put("app_start_ts", String.valueOf(j));
        param.put("sync_reg_ts", String.valueOf(syncData.getSyncInitTime()));
        param.put("server_send_ts", String.valueOf(syncData.getServiceTimeStamp()));
        param.put("sync_server_send_ts", String.valueOf(syncData.getPublishTimestamp()));
        param.put("rcvd_msg_ts", String.valueOf(syncData.getClientCallbackTimestamp()));
        param.put("dur_sync_server", String.valueOf(syncData.getPublishTimestamp() - syncData.getServiceTimeStamp()));
        param.put("dur_start_reg", String.valueOf(RangesKt___RangesKt.coerceAtLeast(syncData.getSyncInitTime() - j, 0L)));
        param.put("dur_start_rcvd", String.valueOf(RangesKt___RangesKt.coerceAtLeast(syncData.getClientCallbackTimestamp() - j, 0L)));
        param.put("dur_reg_rcvd", String.valueOf(RangesKt___RangesKt.coerceAtLeast(syncData.getClientCallbackTimestamp() - syncData.getSyncInitTime(), 0L)));
        param.put("dur_enterapp_rcvd", String.valueOf(RangesKt___RangesKt.coerceAtLeast(syncData.getClientCallbackTimestamp() - C1005710cAY.LIZ, 0L)));
        param.put("link_type", syncData.getLinkType());
    }

    public static void LIZJ(final int i, final Integer num, final String str, final HashMap map) {
        Schedulers.io().scheduleDirect(new Runnable() { // from class: X.029c
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("result", i);
                Integer num2 = num;
                String str2 = str;
                HashMap<String, String> map2 = map;
                if (num2 != null) {
                    eventMapBuilderNewBuilder.appendParam("notice_category", num2.intValue());
                }
                if (str2 != null) {
                    eventMapBuilderNewBuilder.appendParam("err_msg", str2);
                }
                if (map2 != null) {
                    eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) map2);
                }
                Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                C2401111IsM.LIZIZ.LJJJJIZL("offline_byte_sync_received_result", null, mapBuilder);
                Intrinsics.checkNotNull(mapBuilder);
                C1002310c54.LIZJ("nearby_bytesync_client_rcvd_result", mapBuilder);
            }
        });
    }
}
