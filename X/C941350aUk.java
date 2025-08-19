package X;

import android.text.TextUtils;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.live.vs.Episode;
import com.ss.android.ugc.aweme.feed.model.live.vs.ReplayPaidInfo;
import com.ss.android.ugc.aweme.lvideo.EntItemStruct;
import com.ss.android.ugc.aweme.lvideo.EntWebcastInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aUk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C941350aUk {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZIZ(long j) {
        if (j <= 0) {
            return "试看结束";
        }
        long j2 = 60;
        long j3 = j / j2;
        String strLIZIZ = C934303eE.LIZIZ((j3 / j2) % j2);
        String strLIZIZ2 = C934303eE.LIZIZ(j3 % j2);
        String strLIZIZ3 = C934303eE.LIZIZ(j % j2);
        if (!TextUtils.isEmpty(strLIZIZ) && !TextUtils.equals(strLIZIZ, "00")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("试看");
            sb.append(strLIZIZ);
            sb.append(':');
            sb.append(strLIZIZ2);
            sb.append(':');
            sb.append(strLIZIZ3);
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("试看");
        sb2.append(strLIZIZ2);
        sb2.append(':');
        sb2.append(strLIZIZ3);
        return StringBuilderCache.release(sb2);
    }

    public static int LIZ(EntItemStruct data) {
        Episode replayEpisode;
        ReplayPaidInfo replayPaidInfo;
        Episode replayEpisode2;
        ReplayPaidInfo replayPaidInfo2;
        Room liveRoom;
        Room liveRoom2;
        Room liveRoom3;
        Intrinsics.checkNotNullParameter(data, "data");
        EntWebcastInfo webcastSpInfo = data.getWebcastSpInfo();
        if (webcastSpInfo != null && webcastSpInfo.checkLivePlayingStatus()) {
            EntWebcastInfo webcastSpInfo2 = data.getWebcastSpInfo();
            if (webcastSpInfo2 != null && (liveRoom2 = webcastSpInfo2.getLiveRoom()) != null && liveRoom2.isPaidRoom()) {
                EntWebcastInfo webcastSpInfo3 = data.getWebcastSpInfo();
                if (webcastSpInfo3 != null && (liveRoom3 = webcastSpInfo3.getLiveRoom()) != null && liveRoom3.isMergeFirstShow()) {
                    return 12;
                }
                return 11;
            }
            EntWebcastInfo webcastSpInfo4 = data.getWebcastSpInfo();
            if (webcastSpInfo4 != null && (liveRoom = webcastSpInfo4.getLiveRoom()) != null && liveRoom.isMergeFirstShow()) {
                return 14;
            }
            return 13;
        }
        EntWebcastInfo webcastSpInfo5 = data.getWebcastSpInfo();
        if (webcastSpInfo5 != null && webcastSpInfo5.checkLiveReplayStatus()) {
            EntWebcastInfo webcastSpInfo6 = data.getWebcastSpInfo();
            if (webcastSpInfo6 != null && (replayEpisode = webcastSpInfo6.getReplayEpisode()) != null && (replayPaidInfo = replayEpisode.replayPaidInfo) != null && replayPaidInfo.isPaidEpisode()) {
                EntWebcastInfo webcastSpInfo7 = data.getWebcastSpInfo();
                if (webcastSpInfo7 != null && (replayEpisode2 = webcastSpInfo7.getReplayEpisode()) != null && (replayPaidInfo2 = replayEpisode2.replayPaidInfo) != null && replayPaidInfo2.hasViewRight()) {
                    return 21;
                }
                return 22;
            }
            return 23;
        }
        EntWebcastInfo webcastSpInfo8 = data.getWebcastSpInfo();
        if (webcastSpInfo8 == null || !webcastSpInfo8.checkLiveNotStartStatus()) {
            return 1;
        }
        EntWebcastInfo webcastSpInfo9 = data.getWebcastSpInfo();
        if (webcastSpInfo9 != null && webcastSpInfo9.isPaidLive()) {
            EntWebcastInfo webcastSpInfo10 = data.getWebcastSpInfo();
            if (webcastSpInfo10 != null && webcastSpInfo10.hasRight()) {
                return 41;
            }
            return 31;
        }
        EntWebcastInfo webcastSpInfo11 = data.getWebcastSpInfo();
        if (webcastSpInfo11 != null && webcastSpInfo11.isAppointment()) {
            return 53;
        }
        return 52;
    }
}
