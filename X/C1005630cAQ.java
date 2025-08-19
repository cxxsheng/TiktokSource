package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.basicmodule.bytesync.msgupload.MsgUploadManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbySyncData;
import com.ss.android.ugc.aweme.feed.struct.FeedShopPoiMessageStruct;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cAQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1005630cAQ {
    public static void LJ(final C1005610cAO mobData, final Map map) {
        Intrinsics.checkNotNullParameter(mobData, "mobData");
        Schedulers.io().scheduleDirect(new Runnable() { // from class: X.0cAT
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String str = mobData.LIZ;
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("result", mobData.LIZIZ);
                C1005610cAO c1005610cAO = mobData;
                Map<String, String> map2 = map;
                String str2 = c1005610cAO.LIZJ;
                if (str2 != null) {
                    eventMapBuilderNewBuilder.appendParam("err_msg", str2);
                }
                if (map2 != null) {
                    eventMapBuilderNewBuilder.appendParam(new HashMap<>(map2));
                }
                if (1 == c1005610cAO.LIZIZ) {
                    eventMapBuilderNewBuilder.appendParam("timestamp", String.valueOf(System.currentTimeMillis()));
                    MsgUploadManager msgUploadManager = MsgUploadManager.LIZ;
                    eventMapBuilderNewBuilder.appendParam("upload_type", 2);
                    C1005630cAQ.LIZ(eventMapBuilderNewBuilder, c1005610cAO, "shop");
                }
                Boolean bool = c1005610cAO.LJI;
                if (bool != null) {
                    eventMapBuilderNewBuilder.appendParam("is_gecko_ready", C547560LSt.LIZ(Boolean.valueOf(bool.booleanValue())));
                }
                Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                C1002310c54.LIZJ(str, mapBuilder);
            }
        });
    }

    public static void LIZ(EventMapBuilder eventMapBuilder, C1005610cAO c1005610cAO, String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        C1005770cAe c1005770cAeLIZIZ = C1003550c74.LIZIZ(scene, c1005610cAO.LJFF);
        if (c1005770cAeLIZIZ != null) {
            eventMapBuilder.appendParam("cold_start_time_away", System.currentTimeMillis() - C997103oM.LIZ.LJIIIIZZ);
            int i = c1005770cAeLIZIZ.LIZLLL;
            if (i > 0) {
                eventMapBuilder.appendParam("receive_arrive_times", i);
            }
            NearbySyncData nearbySyncData = c1005610cAO.LIZLLL;
            Long lValueOf = null;
            if (nearbySyncData != null && Long.valueOf(nearbySyncData.getClientCallbackTimestamp()) != null) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                NearbySyncData nearbySyncData2 = c1005610cAO.LIZLLL;
                if (nearbySyncData2 != null) {
                    lValueOf = Long.valueOf(nearbySyncData2.getClientCallbackTimestamp());
                }
                eventMapBuilder.appendParam("insert_to_exposure_time", jCurrentTimeMillis - C547560LSt.LIZJ(0L, lValueOf));
            }
            long j = c1005770cAeLIZIZ.LIZ;
            if (j > 0) {
                eventMapBuilder.appendParam("first_arrive_time_away", String.valueOf(j));
            }
            long j2 = c1005770cAeLIZIZ.LIZIZ;
            if (j2 > 0) {
                eventMapBuilder.appendParam("natural_day_time_away", String.valueOf(j2));
            }
            long j3 = c1005770cAeLIZIZ.LIZJ;
            if (j3 > 0) {
                eventMapBuilder.appendParam("time_away_with_expiration", String.valueOf(j3));
            }
        }
    }

    public static HashMap LIZJ(NearbySyncData nearbySyncData, String str, String str2) {
        boolean z;
        Object obj;
        HashMap map = new HashMap();
        if (nearbySyncData != null) {
            map.put("log_id", C547560LSt.LJFF(nearbySyncData.getLogId()));
            map.put("duration", String.valueOf(System.currentTimeMillis() - nearbySyncData.getClientCallbackTimestamp()));
        }
        if (nearbySyncData != null && nearbySyncData.isInRecommendFeedWhenReceived()) {
            z = true;
        } else {
            z = false;
        }
        String str3 = ProfileManager.VERSION;
        if (!z) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        map.put("in_feed_tab", obj);
        if (nearbySyncData == null || !nearbySyncData.isInNearbyTabWhenReceived()) {
            str3 = "0";
        }
        map.put("in_nearby_tab", str3);
        if (str != null) {
            map.put("poi_id", str);
        }
        map.put("position", "2");
        map.put("timestamp", String.valueOf(System.currentTimeMillis()));
        if (str2 != null) {
            map.put("msg_from", str2);
        }
        return map;
    }

    public static HashMap LIZIZ(FeedShopPoiMessageStruct feedShopPoiMessageStruct, NearbySyncData syncData, String str) {
        Object obj;
        String poiId;
        Intrinsics.checkNotNullParameter(syncData, "syncData");
        HashMap map = new HashMap();
        map.put("bytesync_id", String.valueOf(syncData.getSyncId()));
        String logId = syncData.getLogId();
        if (logId == null) {
            logId = "";
        }
        map.put("log_id", logId);
        map.put("duration", String.valueOf(syncData.getClientCallbackTimestamp() - syncData.getPublishTimestamp()));
        boolean zIsInRecommendFeedWhenReceived = syncData.isInRecommendFeedWhenReceived();
        String str2 = ProfileManager.VERSION;
        if (!zIsInRecommendFeedWhenReceived) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        map.put("in_feed_tab", obj);
        if (!syncData.isInNearbyTabWhenReceived()) {
            str2 = "0";
        }
        map.put("in_nearby_tab", str2);
        if (feedShopPoiMessageStruct != null) {
            map.put("expire_time", String.valueOf(feedShopPoiMessageStruct.getExpireTimeMs() - syncData.getClientCallbackTimestamp()));
        }
        map.put("timestamp", String.valueOf(System.currentTimeMillis()));
        map.put("position", "2");
        String poiId2 = null;
        if (feedShopPoiMessageStruct != null && (poiId = feedShopPoiMessageStruct.getPoiId()) != null && poiId.length() != 0) {
            if (feedShopPoiMessageStruct != null) {
                poiId2 = feedShopPoiMessageStruct.getPoiId();
            }
            map.put("poi_id", C547560LSt.LJFF(poiId2));
        }
        if (str != null) {
            map.put("msg_from", str);
        }
        map.put("link_type", syncData.getLinkType());
        return map;
    }

    public static void LIZLLL(final int i, final Integer num, final String str, final Map map) {
        Schedulers.io().scheduleDirect(new Runnable() { // from class: X.01yC
            public CallbackRunnable _d_p;
            public final /* synthetic */ String a = "poi_shop_client_tcvd_result";

            @Override // java.lang.Runnable
            public final void run() {
                String str2 = this.a;
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("result", i);
                Integer num2 = num;
                String str3 = str;
                Map<String, String> map2 = map;
                if (num2 != null) {
                    eventMapBuilderNewBuilder.appendParam("msg_type", num2.intValue());
                }
                if (str3 != null) {
                    eventMapBuilderNewBuilder.appendParam("err_msg", str3);
                }
                if (map2 != null) {
                    eventMapBuilderNewBuilder.appendParam(new HashMap<>(map2));
                }
                Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                C1002310c54.LIZJ(str2, mapBuilder);
            }
        });
    }
}
