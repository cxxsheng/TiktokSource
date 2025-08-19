package X;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.basicmodule.bytesync.msgupload.MsgUploadManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbySyncData;
import com.ss.android.ugc.aweme.feed.struct.LifeMallMessageStruct;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cAP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1005620cAP {
    public static boolean LIZJ() {
        FragmentActivity fragmentActivity;
        if (ActivityStack.isAppBackGround()) {
            return false;
        }
        Activity topActivity = ActivityStack.getTopActivity();
        if (!(topActivity instanceof IMainActivity) || !(topActivity instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) topActivity) == null) {
            return false;
        }
        C788130Up6.LIZ.getClass();
        InterfaceC1005800cAh interfaceC1005800cAh = (InterfaceC1005800cAh) C788130Up6.LJFF(InterfaceC1005800cAh.class, fragmentActivity);
        if (interfaceC1005800cAh == null || !interfaceC1005800cAh.isUnderRecommendFeed()) {
            return false;
        }
        AbstractC21647719h2.w.getClass();
        return Intrinsics.areEqual(C565630M0g.LIZ(fragmentActivity).getCurrentPagerName(), "page_feed");
    }

    public static void LJ(final C1005610cAO mobData, final Map map) {
        Intrinsics.checkNotNullParameter(mobData, "mobData");
        Schedulers.io().scheduleDirect(new Runnable() { // from class: X.0cAU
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
                if (c1005610cAO.LIZIZ == 1) {
                    MsgUploadManager msgUploadManager = MsgUploadManager.LIZ;
                    eventMapBuilderNewBuilder.appendParam("upload_type", 2);
                    C1005630cAQ.LIZ(eventMapBuilderNewBuilder, c1005610cAO, "mall");
                }
                if (map2 != null) {
                    eventMapBuilderNewBuilder.appendParam(new HashMap<>(map2));
                }
                Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                C1002310c54.LIZJ(str, mapBuilder);
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x007b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.HashMap LIZIZ(com.ss.android.ugc.aweme.feed.model.nearby.NearbySyncData r6, java.lang.String r7, java.lang.String r8) {
        /*
            java.util.HashMap r4 = new java.util.HashMap
            r4.<init>()
            if (r6 == 0) goto L33
            long r0 = r6.getSyncId()
            java.lang.String r1 = java.lang.String.valueOf(r0)
            java.lang.String r0 = "bytesync_id"
            r4.put(r0, r1)
            java.lang.String r1 = r6.getLogId()
            if (r1 != 0) goto L1c
            java.lang.String r1 = ""
        L1c:
            java.lang.String r0 = "log_id"
            r4.put(r0, r1)
            long r2 = java.lang.System.currentTimeMillis()
            long r0 = r6.getClientCallbackTimestamp()
            long r2 = r2 - r0
            java.lang.String r1 = java.lang.String.valueOf(r2)
            java.lang.String r0 = "duration"
            r4.put(r0, r1)
        L33:
            r5 = 1
            if (r6 == 0) goto L8c
            boolean r0 = r6.isInRecommendFeedWhenReceived()
            if (r0 != r5) goto L8c
            r0 = 1
        L3d:
            java.lang.String r3 = "0"
            java.lang.String r2 = "1"
            if (r0 == 0) goto L8a
            r1 = r2
        L44:
            java.lang.String r0 = "in_feed_tab"
            r4.put(r0, r1)
            if (r6 == 0) goto L52
            boolean r0 = r6.isInNearbyTabWhenReceived()
            if (r0 != r5) goto L52
            r3 = r2
        L52:
            java.lang.String r0 = "in_nearby_tab"
            r4.put(r0, r3)
            boolean r0 = LIZJ()
            if (r0 == 0) goto L81
            java.lang.String r2 = "2"
        L5f:
            java.lang.String r0 = "position"
            r4.put(r0, r2)
        L64:
            long r2 = java.lang.System.currentTimeMillis()
            long r0 = X.C1005710cAY.LIZ
            long r2 = r2 - r0
            java.lang.String r1 = java.lang.String.valueOf(r2)
            java.lang.String r0 = "launch_duration"
            r4.put(r0, r1)
            java.lang.String r0 = "msg_from"
            r4.put(r0, r7)
            if (r8 == 0) goto L80
            java.lang.String r0 = "poi_id"
            r4.put(r0, r8)
        L80:
            return r4
        L81:
            X.1IsM r0 = X.C2401111IsM.LIZIZ
            boolean r0 = r0.LLJJJJ()
            if (r0 == 0) goto L64
            goto L5f
        L8a:
            r1 = r3
            goto L44
        L8c:
            r0 = 0
            goto L3d
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1005620cAP.LIZIZ(com.ss.android.ugc.aweme.feed.model.nearby.NearbySyncData, java.lang.String, java.lang.String):java.util.HashMap");
    }

    public static void LIZLLL(final int i, final Integer num, final String str, final Map map) {
        Schedulers.io().scheduleDirect(new Runnable() { // from class: X.01yB
            public CallbackRunnable _d_p;
            public final /* synthetic */ String a = "poi_mall_client_rcvd_result";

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

    public static HashMap LIZ(LifeMallMessageStruct lifeMallMessageStruct, NearbySyncData syncData, String str, Integer num) {
        Object obj;
        String poiId;
        Intrinsics.checkNotNullParameter(syncData, "syncData");
        HashMap map = new HashMap();
        map.put("bytesync_id", String.valueOf(syncData.getSyncId()));
        String logId = syncData.getLogId();
        String str2 = "";
        if (logId == null) {
            logId = "";
        }
        map.put("log_id", logId);
        map.put("duration", String.valueOf(syncData.getClientCallbackTimestamp() - syncData.getPublishTimestamp()));
        boolean zIsInRecommendFeedWhenReceived = syncData.isInRecommendFeedWhenReceived();
        String str3 = ProfileManager.VERSION;
        if (!zIsInRecommendFeedWhenReceived) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        map.put("in_feed_tab", obj);
        if (!syncData.isInNearbyTabWhenReceived()) {
            str3 = "0";
        }
        map.put("in_nearby_tab", str3);
        String receivedCurrentRecommendAid = syncData.getReceivedCurrentRecommendAid();
        if (receivedCurrentRecommendAid != null) {
            str2 = receivedCurrentRecommendAid;
        }
        map.put("aweme_id", str2);
        if (lifeMallMessageStruct != null) {
            map.put("expire_time", String.valueOf(lifeMallMessageStruct.getExpireTimeMs() - syncData.getClientCallbackTimestamp()));
        }
        if (str != null) {
            map.put("msg_from", str);
        }
        if (lifeMallMessageStruct != null && (poiId = lifeMallMessageStruct.getPoiId()) != null) {
            map.put("poi_id", poiId);
        }
        if (num != null) {
            map.put("notice_type", String.valueOf(num.intValue()));
        }
        C1005640cAR.LIZ(map, syncData);
        return map;
    }
}
