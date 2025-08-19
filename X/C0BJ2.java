package X;

import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BJ2, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BJ2 {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZJ(String collectionId) {
        Intrinsics.checkNotNullParameter(collectionId, "collectionId");
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("highlights_group_id", collectionId));
        C274780Aj3 c274780Aj3 = new C274780Aj3();
        c274780Aj3.LIZ = "live";
        c274780Aj3.LJFF = "show";
        c274780Aj3.LIZIZ = "live_detail";
        iLiveLoggerLIZLLL.sendLogNoPrefix("sjb_highlights_video_play_finish", mapMutableMapOf, c274780Aj3, Room.class);
    }

    @JvmStatic
    public static final void LIZ(String collectionId, String enterFrom) {
        Intrinsics.checkNotNullParameter(collectionId, "collectionId");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("highlights_group_id", collectionId), TuplesKt.to("enter_from", enterFrom));
        C274780Aj3 c274780Aj3 = new C274780Aj3();
        c274780Aj3.LIZ = "live";
        c274780Aj3.LJFF = "show";
        c274780Aj3.LIZIZ = "live_detail";
        iLiveLoggerLIZLLL.sendLogNoPrefix("sjb_highlights_video_play", mapMutableMapOf, c274780Aj3, Room.class);
    }

    @JvmStatic
    public static final void LIZIZ(long j, String collectionId) {
        Intrinsics.checkNotNullParameter(collectionId, "collectionId");
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("highlights_group_id", collectionId), TuplesKt.to("duration", String.valueOf(j)));
        C274780Aj3 c274780Aj3 = new C274780Aj3();
        c274780Aj3.LIZ = "live";
        c274780Aj3.LJFF = "show";
        c274780Aj3.LIZIZ = "live_detail";
        iLiveLoggerLIZLLL.sendLogNoPrefix("sjb_highlights_play_time", mapMutableMapOf, c274780Aj3, Room.class);
    }
}
