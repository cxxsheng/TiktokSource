package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aUn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C941380aUn {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Removed duplicated region for block: B:31:0x008a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.HashMap LIZ(com.bytedance.android.livesdkapi.depend.model.live.Room r4) {
        /*
            java.util.HashMap r3 = new java.util.HashMap
            r3.<init>()
            if (r4 == 0) goto L82
            long r0 = r4.getId()
            java.lang.String r1 = java.lang.String.valueOf(r0)
            java.lang.String r0 = "room_id"
            r3.put(r0, r1)
            java.lang.String r1 = "anchor_id"
            java.lang.String r0 = r4.getOwnerUserIdString()
            r3.put(r1, r0)
            int r0 = r4.visibilityRange
            java.lang.String r1 = "visibility_range"
            java.lang.String r0 = java.lang.String.valueOf(r0)
            r3.put(r1, r0)
            r2 = 0
            java.util.Map r0 = X.C930890aDs.LIZJ(r4, r2)
            if (r0 == 0) goto L32
            r3.putAll(r0)
        L32:
            boolean r0 = r4.isPaidRoom()
            if (r0 == 0) goto L82
            java.lang.String r1 = "is_paidlive"
            java.lang.String r0 = "1"
            r3.put(r1, r0)
            com.bytedance.android.livesdkapi.depend.model.live.pay.PaidLiveData r0 = r4.paidLiveData
            if (r0 == 0) goto L51
            com.bytedance.android.livesdkapi.depend.model.live.pay.ITicketData r0 = r0.getTicketSession()
            if (r0 == 0) goto L51
            long r0 = r0.getTicketId()
            java.lang.Long r2 = java.lang.Long.valueOf(r0)
        L51:
            java.lang.String r1 = java.lang.String.valueOf(r2)
            java.lang.String r0 = "ticket_id"
            r3.put(r0, r1)
            com.bytedance.android.livesdkapi.depend.model.live.pay.PaidLiveData r0 = r4.paidLiveData
            if (r0 == 0) goto L6a
            com.bytedance.android.livesdkapi.depend.model.live.pay.ITicketData r0 = r0.getTicketSession()
            if (r0 == 0) goto L6a
            java.lang.String r1 = r0.getTicketCategoryLogStr()
            if (r1 != 0) goto L6c
        L6a:
            java.lang.String r1 = ""
        L6c:
            java.lang.String r0 = "ticket_type"
            r3.put(r0, r1)
            com.bytedance.android.livesdkapi.depend.model.live.pay.PaidLiveData r2 = r4.paidLiveData
            if (r2 == 0) goto L8a
            int r1 = r2.viewRight
            r0 = 9
            if (r1 != r0) goto L83
            java.lang.String r1 = "vmember"
        L7d:
            java.lang.String r0 = "watch_paidlive_status"
            r3.put(r0, r1)
        L82:
            return r3
        L83:
            int r0 = r2.viewRight
            if (r0 != 0) goto L8a
            java.lang.String r1 = "try"
            goto L7d
        L8a:
            java.lang.String r1 = "regular"
            goto L7d
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C941380aUn.LIZ(com.bytedance.android.livesdkapi.depend.model.live.Room):java.util.HashMap");
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00d9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.HashMap LIZIZ(com.ss.android.ugc.aweme.feed.model.live.vs.Episode r6) {
        /*
            Method dump skipped, instructions count: 231
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C941380aUn.LIZIZ(com.ss.android.ugc.aweme.feed.model.live.vs.Episode):java.util.HashMap");
    }

    public static void LIZLLL(long j, String scene, String playType, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(playType, "playType");
        HashMap map = new HashMap();
        map.put(Scene.SCENE_SERVICE, scene);
        map.put("id", String.valueOf(j));
        map.put("play_type", playType);
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map.put("is_vs", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_vs_distribute_start_play", map, "com.ss.android.ugc.aweme.live.distribute.LiveDistributeCardMob", "com.ss.android.ugc.aweme.live.distribute.LiveDistributeCardMob", "mobStartPlay", "(Ljava/lang/String;JLjava/lang/String;Z)V", "0");
    }

    public static void LIZJ(long j, long j2, String scene, String playType, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(playType, "playType");
        HashMap map = new HashMap();
        map.put(Scene.SCENE_SERVICE, scene);
        map.put("id", String.valueOf(j));
        map.put("play_type", playType);
        map.put("duration", String.valueOf(j2));
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map.put("is_vs", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_vs_distribute_first_frame", map, "com.ss.android.ugc.aweme.live.distribute.LiveDistributeCardMob", "com.ss.android.ugc.aweme.live.distribute.LiveDistributeCardMob", "mobFirstFrame", "(Ljava/lang/String;JLjava/lang/String;JZ)V", "0");
    }
}
