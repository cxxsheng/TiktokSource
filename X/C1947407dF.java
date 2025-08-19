package X;

import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07dF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final /* synthetic */ class C1947407dF {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(LiveCoreSDKData.Quality quality, LiveCoreSDKData.Quality quality2, long j) {
        String str;
        String str2;
        String str3;
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        HashMap map = new HashMap();
        StringBuilder sb = StringBuilderCache.get();
        String str4 = null;
        if (quality != null) {
            str = quality.name;
        } else {
            str = null;
        }
        sb.append(str);
        if (quality != null) {
            str2 = quality.subName;
        } else {
            str2 = null;
        }
        sb.append(str2);
        map.put("origin_resolution", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        if (quality2 != null) {
            str3 = quality2.name;
        } else {
            str3 = null;
        }
        sb2.append(str3);
        if (quality2 != null) {
            str4 = quality2.subName;
        }
        sb2.append(str4);
        map.put("after_resolution", StringBuilderCache.release(sb2));
        map.put("room_id", String.valueOf(j));
        C274780Aj3 c274780Aj3 = new C274780Aj3();
        c274780Aj3.LIZIZ = "live_detail";
        c274780Aj3.LIZ = "live";
        c274780Aj3.LJFF = "other";
        iLiveLoggerLIZLLL.sendLog("livesdk_resolution_change_toast_click", map, Room.class, c274780Aj3);
    }

    public static void LIZIZ(LiveCoreSDKData.Quality quality, String newResolution, int i, int i2, float f, long j) {
        String str;
        Intrinsics.checkNotNullParameter(newResolution, "newResolution");
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        HashMap map = new HashMap();
        StringBuilder sb = StringBuilderCache.get();
        String str2 = null;
        if (quality != null) {
            str = quality.name;
        } else {
            str = null;
        }
        sb.append(str);
        if (quality != null) {
            str2 = quality.subName;
        }
        sb.append(str2);
        map.put("origin_resolution", StringBuilderCache.release(sb));
        map.put("stall_video_ui_rate", String.valueOf(f));
        map.put("stall_video_ui_duration", String.valueOf(i2));
        map.put("stall_video_ui_count", String.valueOf(i));
        map.put("duration", String.valueOf(j));
        map.put("after_resolution", newResolution);
        C274780Aj3 c274780Aj3 = new C274780Aj3();
        c274780Aj3.LIZIZ = "live_detail";
        c274780Aj3.LIZ = "live";
        c274780Aj3.LJFF = "other";
        iLiveLoggerLIZLLL.sendLog("livesdk_resolution_change_toast", map, Room.class, c274780Aj3);
    }
}
