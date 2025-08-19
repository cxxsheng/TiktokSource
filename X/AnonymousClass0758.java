package X;

import com.bytedance.android.livesdk.log.model.ReplayEpisodeLog;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeVideo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.ReplayPaidInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.main.IMainEpisode;
import com.bytedance.android.livesdkapi.depend.model.live.matchroom.EpisodeBasicInfo;
import com.bytedance.android.livesdkapi.depend.model.live.pay.TicketData;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0758, reason: invalid class name */
/* loaded from: classes34.dex */
public final class AnonymousClass0758 {
    public static ReplayEpisodeLog LIZ(Episode episode) {
        int replayType;
        boolean z;
        String str;
        String strValueOf;
        boolean z2;
        boolean z3;
        Long lValueOf;
        Long lValueOf2;
        Long lValueOf3;
        String str2;
        String str3;
        String str4;
        String str5;
        long j;
        ReplayPaidInfo replayPaidInfo;
        ReplayPaidInfo replayPaidInfo2;
        TicketData ticketData;
        ReplayPaidInfo replayPaidInfo3;
        TicketData ticketData2;
        String ticketCategoryLogStr;
        Map<Integer, C2556109tE> privilegeInfo;
        ReplayPaidInfo replayPaidInfo4;
        ReplayPaidInfo replayPaidInfo5;
        ReplayPaidInfo replayPaidInfo6;
        Long lValueOf4;
        ReplayPaidInfo replayPaidInfo7;
        TicketData ticketData3;
        String str6;
        IMainEpisode iMainEpisode;
        Intrinsics.checkNotNullParameter(episode, "episode");
        ReplayEpisodeLog replayEpisodeLog = new ReplayEpisodeLog();
        String strValueOf2 = String.valueOf(episode.roomId);
        Intrinsics.checkNotNullParameter(strValueOf2, "<set-?>");
        replayEpisodeLog.LIZ = strValueOf2;
        String strValueOf3 = String.valueOf(episode.getIdExt());
        Intrinsics.checkNotNullParameter(strValueOf3, "<set-?>");
        replayEpisodeLog.LIZIZ = strValueOf3;
        String strLIZ = C1708206fl.LIZ(episode);
        Intrinsics.checkNotNullParameter(strLIZ, "<set-?>");
        replayEpisodeLog.LIZLLL = strLIZ;
        String str7 = episode.seasonId;
        String str8 = "";
        if (str7 == null) {
            str7 = "";
        }
        replayEpisodeLog.LJ = str7;
        EpisodeBasicInfo episodeBasicInfo = episode.episodeBasicInfo;
        boolean z4 = false;
        if (episodeBasicInfo != null) {
            replayType = episodeBasicInfo.getReplayType();
        } else {
            replayType = 0;
        }
        replayEpisodeLog.LJIILIIL = replayType;
        IMainEpisode iMainEpisode2 = (IMainEpisode) episode.castToOrNull(IMainEpisode.class);
        if (iMainEpisode2 != null && iMainEpisode2.isPaidReplay()) {
            z = true;
        } else {
            z = false;
        }
        String str9 = ProfileManager.VERSION;
        Long lValueOf5 = null;
        if (!z || ((iMainEpisode = (IMainEpisode) episode.castToOrNull(IMainEpisode.class)) != null && iMainEpisode.subscribeReplayInfo() != null)) {
            str = "";
        } else {
            str = ProfileManager.VERSION;
        }
        replayEpisodeLog.LJIJJ = str;
        IMainEpisode iMainEpisode3 = (IMainEpisode) episode.castToOrNull(IMainEpisode.class);
        if (iMainEpisode3 == null || !iMainEpisode3.isPaidCameraReplay()) {
            str9 = "";
        }
        replayEpisodeLog.LJIJJLI = str9;
        IMainEpisode iMainEpisode4 = (IMainEpisode) episode.castToOrNull(IMainEpisode.class);
        if (iMainEpisode4 == null || !iMainEpisode4.isPaidCameraReplay()) {
            strValueOf = "";
        } else {
            IMainEpisode iMainEpisode5 = (IMainEpisode) episode.castToOrNull(IMainEpisode.class);
            if (iMainEpisode5 != null && (replayPaidInfo7 = iMainEpisode5.getReplayPaidInfo()) != null && (ticketData3 = replayPaidInfo7.getTicketData()) != null && (str6 = ticketData3.price) != null) {
                lValueOf4 = Long.valueOf((long) (Float.parseFloat(str6) * 100));
            } else {
                lValueOf4 = null;
            }
            strValueOf = String.valueOf(lValueOf4);
        }
        Intrinsics.checkNotNullParameter(strValueOf, "<set-?>");
        replayEpisodeLog.LJIL = strValueOf;
        IMainEpisode iMainEpisode6 = (IMainEpisode) episode.castToOrNull(IMainEpisode.class);
        if (iMainEpisode6 != null && (replayPaidInfo6 = iMainEpisode6.getReplayPaidInfo()) != null && !replayPaidInfo6.hasViewRight()) {
            z2 = true;
        } else {
            z2 = false;
        }
        replayEpisodeLog.LJJ = !z2;
        IMainEpisode iMainEpisode7 = (IMainEpisode) episode.castToOrNull(IMainEpisode.class);
        if (iMainEpisode7 != null && (replayPaidInfo5 = iMainEpisode7.getReplayPaidInfo()) != null && !replayPaidInfo5.isDelivery()) {
            z3 = true;
        } else {
            z3 = false;
        }
        replayEpisodeLog.LJJI = !z3;
        EpisodeBasicInfo episodeBasicInfo2 = episode.episodeBasicInfo;
        if (episodeBasicInfo2 != null) {
            lValueOf = Long.valueOf(episodeBasicInfo2.getReplayCameraId());
        } else {
            lValueOf = null;
        }
        String strValueOf4 = String.valueOf(lValueOf);
        Intrinsics.checkNotNullParameter(strValueOf4, "<set-?>");
        replayEpisodeLog.LJIILLIIL = strValueOf4;
        EpisodeBasicInfo episodeBasicInfo3 = episode.episodeBasicInfo;
        if (episodeBasicInfo3 != null) {
            lValueOf2 = Long.valueOf(episodeBasicInfo3.getReplayCameraId());
        } else {
            lValueOf2 = null;
        }
        EpisodeBasicInfo episodeBasicInfo4 = episode.episodeBasicInfo;
        if (episodeBasicInfo4 != null) {
            lValueOf3 = Long.valueOf(episodeBasicInfo4.getOriginEpisodeId());
        } else {
            lValueOf3 = null;
        }
        if (Intrinsics.areEqual(lValueOf2, lValueOf3)) {
            str2 = "major";
        } else {
            str2 = "others";
        }
        replayEpisodeLog.LJIIZILJ = str2;
        String str10 = episode.title;
        if (str10 == null) {
            str10 = "";
        }
        replayEpisodeLog.LJIJ = str10;
        EpisodeVideo episodeVideo = episode.video;
        if (episodeVideo == null || (str3 = episodeVideo.vid) == null) {
            str3 = "";
        }
        replayEpisodeLog.LJIILL = str3;
        if (replayEpisodeLog.LJJI && replayEpisodeLog.LJJ) {
            IMainEpisode iMainEpisode8 = (IMainEpisode) episode.castToOrNull(IMainEpisode.class);
            if (iMainEpisode8 != null && (replayPaidInfo4 = iMainEpisode8.getReplayPaidInfo()) != null && replayPaidInfo4.getViewRight() == 9) {
                str4 = "vmember";
            } else {
                str4 = "regular";
            }
        } else {
            str4 = "try";
        }
        replayEpisodeLog.LJJIFFI = str4;
        IMainEpisode iMainEpisode9 = (IMainEpisode) episode.castToOrNull(IMainEpisode.class);
        if (iMainEpisode9 != null && (privilegeInfo = iMainEpisode9.getPrivilegeInfo()) != null) {
            Iterator<C2556109tE> it = privilegeInfo.values().iterator();
            str5 = "paid";
            while (it.hasNext()) {
                C2513809mP c2513809mP = it.next().d;
                if (c2513809mP != null && c2513809mP.b == 0) {
                    str5 = "not_paid";
                }
            }
        } else {
            str5 = "none";
        }
        replayEpisodeLog.LJJII = str5;
        IMainEpisode iMainEpisode10 = (IMainEpisode) episode.castToOrNull(IMainEpisode.class);
        if (iMainEpisode10 != null && (replayPaidInfo3 = iMainEpisode10.getReplayPaidInfo()) != null && (ticketData2 = replayPaidInfo3.getTicketData()) != null && (ticketCategoryLogStr = ticketData2.getTicketCategoryLogStr()) != null) {
            str8 = ticketCategoryLogStr;
        }
        replayEpisodeLog.LJJIIJZLJL = str8;
        IMainEpisode iMainEpisode11 = (IMainEpisode) episode.castToOrNull(IMainEpisode.class);
        long freeDuration = 0;
        if (iMainEpisode11 != null && (replayPaidInfo2 = iMainEpisode11.getReplayPaidInfo()) != null && (ticketData = replayPaidInfo2.getTicketData()) != null) {
            j = ticketData.ticketId;
        } else {
            j = 0;
        }
        replayEpisodeLog.LJJIII = j;
        EpisodeBasicInfo episodeBasicInfo5 = episode.episodeBasicInfo;
        if (episodeBasicInfo5 != null) {
            lValueOf5 = Long.valueOf(episodeBasicInfo5.getContentId());
        }
        replayEpisodeLog.LJJIJIIJIL = lValueOf5;
        IMainEpisode iMainEpisode12 = (IMainEpisode) episode.castToOrNull(IMainEpisode.class);
        if (iMainEpisode12 != null && iMainEpisode12.subscribeReplayInfo() != null) {
            z4 = true;
        }
        replayEpisodeLog.LJJIJIL = z4;
        IMainEpisode iMainEpisode13 = (IMainEpisode) episode.castToOrNull(IMainEpisode.class);
        if (iMainEpisode13 != null && (replayPaidInfo = iMainEpisode13.getReplayPaidInfo()) != null) {
            freeDuration = replayPaidInfo.getFreeDuration();
        }
        replayEpisodeLog.LJJIIJ = freeDuration;
        return replayEpisodeLog;
    }
}
