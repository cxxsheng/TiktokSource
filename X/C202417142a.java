package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.142a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C202417142a {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(List insertRoomIds, Integer num, boolean z, long j, String str, long j2) {
        String refreshCallbackTag = str;
        Intrinsics.checkNotNullParameter(insertRoomIds, "insertRoomIds");
        Intrinsics.checkNotNullParameter(refreshCallbackTag, "refreshCallbackTag");
        try {
            C1440650nU4 c1440650nU4 = new C1440650nU4("https://webcast.amemv.com/webcast/feed/follow_top/");
            c1440650nU4.LIZLLL("source_key", "homepage_follow_live_cover");
            c1440650nU4.LIZLLL("action_type", "follow_live_skylight");
            c1440650nU4.LIZLLL("need_map", ProfileManager.VERSION);
            c1440650nU4.LIZLLL("follow_session_id", String.valueOf(j));
            boolean z2 = true;
            if (!insertRoomIds.isEmpty()) {
                c1440650nU4.LIZLLL("insert_room_id_str", CollectionsKt___CollectionsKt.joinToString$default(insertRoomIds, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
                c1440650nU4.LIZIZ("insert_room_reason", 1);
            }
            if ((num != null && num.intValue() == 2) || (num != null && num.intValue() == 4 && !z)) {
                c1440650nU4.LIZIZ("refresh_mode", 7);
            }
            c1440650nU4.LIZLLL("need_pinned_info", "true");
            if (refreshCallbackTag.length() <= 0) {
                z2 = false;
            }
            if (!z2) {
                refreshCallbackTag = null;
            }
            if (refreshCallbackTag != null) {
                c1440650nU4.LIZLLL("follow_top_callback", refreshCallbackTag);
            }
            C142P c142p = C142P.LIZ;
            if (C142P.LJII) {
                c1440650nU4.LIZIZ("insert_type", CameraPositionSearchWaitTime.DEFAULT);
            }
            if (j2 > 0) {
                c1440650nU4.LIZJ("follow_refresh_room_id", j2);
            }
            String strLJ = c1440650nU4.LJ();
            Intrinsics.checkNotNull(strLJ);
            return strLJ;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.sky.biz.l.fol76", "greur", "java/lang/Exception", ProfileManager.VERSION);
            e.getMessage();
            return "https://webcast.amemv.com/webcast/feed/follow_top/";
        }
    }
}
