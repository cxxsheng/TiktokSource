package X;

import com.bytedance.android.livesdkapi.depend.model.live.Room;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06cW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1688106cW {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Removed duplicated region for block: B:10:0x001f  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x002a A[PHI: r1
      0x002a: PHI (r1v1 boolean) = (r1v0 boolean), (r1v0 boolean), (r1v3 boolean) binds: [B:14:0x0025, B:15:0x0027, B:8:0x001b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x002f  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String LIZ(com.bytedance.android.livesdkapi.depend.model.live.Room r4, boolean r5) {
        /*
            java.lang.String r0 = "room"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.Class<com.bytedance.android.live.room.IMicRoomService> r0 = com.bytedance.android.live.room.IMicRoomService.class
            com.bytedance.android.live.base.IService r3 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.live.room.IMiddlewareMicRoomService r3 = (com.bytedance.android.live.room.IMiddlewareMicRoomService) r3
            r2 = 1
            if (r3 == 0) goto L24
            boolean r0 = r3.isMicRoom(r4)
            if (r0 == 0) goto L24
            r1 = 1
        L17:
            boolean r0 = r3.isLoyalAudience()
            if (r0 == 0) goto L2a
        L1d:
            if (r5 == 0) goto L2f
            if (r1 == 0) goto L2c
            java.lang.String r0 = "doing_live_anchor"
            return r0
        L24:
            r1 = 0
            if (r3 == 0) goto L2a
            if (r1 == 0) goto L2a
            goto L17
        L2a:
            r2 = 0
            goto L1d
        L2c:
            java.lang.String r0 = "not_live_anchor"
            return r0
        L2f:
            if (r2 == 0) goto L34
            java.lang.String r0 = "loyal_audience"
            return r0
        L34:
            java.lang.String r0 = "carousel_audience"
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1688106cW.LIZ(com.bytedance.android.livesdkapi.depend.model.live.Room, boolean):java.lang.String");
    }

    public static void LIZIZ(String eventType, String eventPage, long j, String str, String str2, String str3, String str4, String str5, long j2, String str6, int i) {
        String uid = str;
        String isCarouselAnchor = str3;
        String userType = str2;
        String channelName = str5;
        String userIdentity = str4;
        String showName = "";
        if ((i & 2) != 0) {
            eventPage = "";
        }
        long j3 = 0;
        if ((i & 4) != 0) {
            j = 0;
        }
        if ((i & 8) != 0) {
            uid = "0";
        }
        if ((i & 16) != 0) {
            userType = "";
        }
        if ((i & 32) != 0) {
            isCarouselAnchor = "";
        }
        if ((i & 64) != 0) {
            userIdentity = "";
        }
        if ((i & 128) != 0) {
            channelName = "";
        }
        if ((i & 256) == 0) {
            j3 = j2;
        }
        if ((i & 512) == 0) {
            showName = str6;
        }
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(eventPage, "eventPage");
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(userType, "userType");
        Intrinsics.checkNotNullParameter(isCarouselAnchor, "isCarouselAnchor");
        Intrinsics.checkNotNullParameter(userIdentity, "userIdentity");
        Intrinsics.checkNotNullParameter(channelName, "channelName");
        Intrinsics.checkNotNullParameter(showName, "showName");
        C2359291HGy.LIZLLL().sendLog("livesdk_carousel_list_entrance_new", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("user_type", userType), TuplesKt.to("event_page", eventPage), TuplesKt.to("event_type", eventType), TuplesKt.to("carousel_room_id", String.valueOf(j)), TuplesKt.to("channel_uid", uid), TuplesKt.to("is_carousel_anchor", isCarouselAnchor), TuplesKt.to("user_identity", userIdentity), TuplesKt.to("channel_name", channelName), TuplesKt.to("showlist", String.valueOf(j3)), TuplesKt.to("showname", showName)), Room.class, C274780Aj3.class);
    }
}
