package X;

import com.ss.android.ugc.aweme.miniluna.idl.base.StatusInfo;
import com.ss.android.ugc.aweme.miniluna.idl.media.GetVideoResponse;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetPlayerInfo;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetVideo;
import com.ss.android.ugc.aweme.miniluna.idl.media.PlayerInfo;
import com.ss.android.ugc.aweme.miniluna.idl.media.Video;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Aod, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2194961Aod {
    public final List<AbstractC2194821AoP> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC2194821AoP[]{new AbstractC2194821AoP() { // from class: X.1AoO
        @Override // X.AbstractC2194821AoP
        public final void LIZ(Video video, GetVideoResponse serverData) {
            Intrinsics.checkNotNullParameter(video, "video");
            Intrinsics.checkNotNullParameter(serverData, "serverData");
            NetVideo netVideoLJJLIIJ = serverData.LJJLIIJ();
            if (netVideoLJJLIIJ != null) {
                C2194601Ao3.LIZ(netVideoLJJLIIJ, video);
            }
            this.LIZ.put(video.getVideoId(), Long.valueOf(System.currentTimeMillis()));
        }
    }, new AbstractC2194821AoP() { // from class: X.1Aoc
        @Override // X.AbstractC2194821AoP
        public final void LIZ(Video video, GetVideoResponse serverData) {
            PlayerInfo playerInfoLIZ;
            Intrinsics.checkNotNullParameter(video, "video");
            Intrinsics.checkNotNullParameter(serverData, "serverData");
            NetPlayerInfo netPlayerInfoLJJLJ = serverData.LJJLJ();
            if (netPlayerInfoLJJLJ != null) {
                playerInfoLIZ = C2199761AwN.LIZ(netPlayerInfoLJJLJ);
            } else {
                playerInfoLIZ = null;
            }
            video.setPlayerInfo(playerInfoLIZ);
        }
    }, new AbstractC2194821AoP() { // from class: X.1AoQ
        @Override // X.AbstractC2194821AoP
        public final void LIZ(Video video, GetVideoResponse serverData) {
            int iIntValue;
            String logId;
            Intrinsics.checkNotNullParameter(video, "video");
            Intrinsics.checkNotNullParameter(serverData, "serverData");
            Integer numLJJLIIIJLLLLLLLZ = serverData.LJJLIIIJLLLLLLLZ();
            if (numLJJLIIIJLLLLLLLZ != null) {
                iIntValue = numLJJLIIIJLLLLLLLZ.intValue();
            } else {
                iIntValue = -1;
            }
            video.setPreRiskResult(iIntValue);
            StatusInfo statusInfo = serverData.getStatusInfo();
            if (statusInfo != null) {
                logId = statusInfo.getLogId();
            } else {
                logId = null;
            }
            video.setPreMcheckLogId(logId);
        }
    }, new AbstractC2194821AoP() { // from class: X.1Aoh
        @Override // X.AbstractC2194821AoP
        public final void LIZ(Video video, GetVideoResponse serverData) {
            Intrinsics.checkNotNullParameter(video, "video");
            Intrinsics.checkNotNullParameter(serverData, "serverData");
            video.setExpireAt(serverData.LJJLIIIJLJLI());
        }
    }});
}
