package X;

import android.text.TextUtils;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IPaidLiveData;
import com.bytedance.android.livesdkapi.depend.model.live.pay.ITicketData;
import com.bytedance.android.livesdkapi.util.AwemeUtilsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.live.vs.Episode;
import com.ss.android.ugc.aweme.feed.model.live.vs.EpisodeBasicInfo;
import com.ss.android.ugc.aweme.feed.model.live.vs.ReplayPaidInfo;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelNewArchExp;
import com.ss.ugc.aweme.ChanFeedLiveStruct;
import com.ss.ugc.aweme.ChanFeedVideoStruct;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aWM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C942350aWM {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZLLL(Aweme aweme) {
        ChanFeedLiveStruct chanFeedLiveStruct;
        if (aweme == null || aweme.getAwemeType() != 154 || (chanFeedLiveStruct = aweme.chanFeedLive) == null || chanFeedLiveStruct.liveStatus != 1) {
            return false;
        }
        return true;
    }

    public static boolean LJ(Aweme aweme) {
        if (!LJFF(aweme) && !LJI(aweme) && !LIZLLL(aweme)) {
            return false;
        }
        return true;
    }

    public static boolean LJI(Aweme aweme) {
        ChanFeedLiveStruct chanFeedLiveStruct;
        if (aweme == null || aweme.getAwemeType() != 153 || (chanFeedLiveStruct = aweme.chanFeedLive) == null || chanFeedLiveStruct.liveStatus != 3) {
            return false;
        }
        return true;
    }

    public static boolean LJFF(Aweme aweme) {
        ChanFeedLiveStruct chanFeedLiveStruct;
        if (aweme == null) {
            return false;
        }
        if (MLChannelNewArchExp.LIZ()) {
            return aweme.isLive();
        }
        if (!aweme.isLive() || (chanFeedLiveStruct = aweme.chanFeedLive) == null || chanFeedLiveStruct.liveStatus != 2) {
            return false;
        }
        return true;
    }

    public static String LIZJ(long j) {
        if (j <= 0) {
            return "试看结束";
        }
        long j2 = 60;
        long j3 = j / j2;
        String strLIZIZ = C0BI2.LIZIZ((j3 / j2) % j2);
        String strLIZIZ2 = C0BI2.LIZIZ(j3 % j2);
        String strLIZIZ3 = C0BI2.LIZIZ(j % j2);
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

    public static HashMap LIZIZ(Aweme aweme) {
        Long lValueOf;
        String anchorId;
        Room room;
        String ticketCategoryLogStr;
        String str;
        IPaidLiveData paidLiveData;
        IPaidLiveData paidLiveData2;
        IPaidLiveData paidLiveData3;
        ITicketData ticketSession;
        IPaidLiveData paidLiveData4;
        ITicketData ticketSession2;
        Long lValueOf2 = null;
        if (aweme == null || !LJ(aweme)) {
            return null;
        }
        HashMap map = new HashMap();
        IRoom liveRoom = aweme.getLiveRoom();
        if (liveRoom != null) {
            lValueOf = Long.valueOf(liveRoom.getRoomId());
        } else {
            lValueOf = null;
        }
        map.put("room_id", String.valueOf(lValueOf));
        IRoom liveRoom2 = aweme.getLiveRoom();
        if (liveRoom2 != null) {
            anchorId = liveRoom2.getAnchorId();
        } else {
            anchorId = null;
        }
        map.put("anchor_id", String.valueOf(anchorId));
        IRoom liveRoom3 = aweme.getLiveRoom();
        if (liveRoom3 != null) {
            room = AwemeUtilsKt.toRoom(liveRoom3);
        } else {
            room = null;
        }
        Map<String, String> mapLIZJ = C930890aDs.LIZJ(room, aweme);
        if (mapLIZJ != null) {
            map.putAll(mapLIZJ);
        }
        IRoom liveRoom4 = aweme.getLiveRoom();
        if (liveRoom4 != null && liveRoom4.isPaidRoom()) {
            map.put("is_paidlive", ProfileManager.VERSION);
            IRoom liveRoom5 = aweme.getLiveRoom();
            if (liveRoom5 != null && (paidLiveData4 = liveRoom5.getPaidLiveData()) != null && (ticketSession2 = paidLiveData4.getTicketSession()) != null) {
                lValueOf2 = Long.valueOf(ticketSession2.getTicketId());
            }
            map.put("ticket_id", String.valueOf(lValueOf2));
            IRoom liveRoom6 = aweme.getLiveRoom();
            if (liveRoom6 == null || (paidLiveData3 = liveRoom6.getPaidLiveData()) == null || (ticketSession = paidLiveData3.getTicketSession()) == null || (ticketCategoryLogStr = ticketSession.getTicketCategoryLogStr()) == null) {
                ticketCategoryLogStr = "";
            }
            map.put("ticket_type", ticketCategoryLogStr);
            IRoom liveRoom7 = aweme.getLiveRoom();
            if (liveRoom7 != null && (paidLiveData2 = liveRoom7.getPaidLiveData()) != null && paidLiveData2.getViewRight() == 9) {
                str = "vmember";
            } else {
                IRoom liveRoom8 = aweme.getLiveRoom();
                if (liveRoom8 != null && (paidLiveData = liveRoom8.getPaidLiveData()) != null && paidLiveData.getViewRight() == 0) {
                    str = "try";
                } else {
                    str = "regular";
                }
            }
            map.put("watch_paidlive_status", str);
        }
        return map;
    }

    public static HashMap LIZ(Aweme aweme) {
        Object obj;
        Long lValueOf;
        String strValueOf;
        Long lValueOf2;
        String string;
        Object obj2;
        Long lValueOf3;
        Episode episode;
        Episode episode2;
        String string2;
        Episode episode3;
        Episode episode4;
        ReplayPaidInfo replayPaidInfo;
        Episode episode5;
        EpisodeBasicInfo episodeBasicInfo;
        String str;
        Object obj3;
        Long lValueOf4;
        String anchorId;
        String str2 = null;
        if (aweme == null || !LJ(aweme)) {
            return null;
        }
        HashMap map = new HashMap();
        String str3 = "";
        String str4 = "0";
        if (LJFF(aweme)) {
            IRoom liveRoom = aweme.getLiveRoom();
            if (liveRoom == null || !liveRoom.isMergeVSRoom()) {
                obj3 = "0";
            } else {
                obj3 = ProfileManager.VERSION;
            }
            map.put("is_vs", obj3);
            IRoom liveRoom2 = aweme.getLiveRoom();
            if (liveRoom2 != null && liveRoom2.isPaidRoom()) {
                str4 = ProfileManager.VERSION;
            }
            map.put("is_paidlive", str4);
            map.put("room_status", "living");
            IRoom liveRoom3 = aweme.getLiveRoom();
            if (liveRoom3 != null && (anchorId = liveRoom3.getAnchorId()) != null) {
                str3 = anchorId;
            }
            map.put("author_id", str3);
            IRoom liveRoom4 = aweme.getLiveRoom();
            if (liveRoom4 != null) {
                lValueOf4 = Long.valueOf(liveRoom4.getId());
            } else {
                lValueOf4 = null;
            }
            map.put("id", String.valueOf(lValueOf4));
        } else if (LJI(aweme)) {
            ChanFeedLiveStruct chanFeedLiveStruct = aweme.chanFeedLive;
            if (chanFeedLiveStruct != null && (episode5 = chanFeedLiveStruct.replay) != null && (episodeBasicInfo = episode5.episodeBasicInfo) != null && episodeBasicInfo.isUgc()) {
                obj2 = "0";
            } else {
                obj2 = ProfileManager.VERSION;
            }
            map.put("is_vs", obj2);
            ChanFeedLiveStruct chanFeedLiveStruct2 = aweme.chanFeedLive;
            if (chanFeedLiveStruct2 != null && (episode3 = chanFeedLiveStruct2.replay) != null && episode3.replayPaidInfo != null && chanFeedLiveStruct2 != null && (episode4 = chanFeedLiveStruct2.replay) != null && (replayPaidInfo = episode4.replayPaidInfo) != null && replayPaidInfo.isPaidEpisode()) {
                str4 = ProfileManager.VERSION;
            }
            map.put("is_paidlive", str4);
            map.put("room_status", "end_with_replay");
            ChanFeedLiveStruct chanFeedLiveStruct3 = aweme.chanFeedLive;
            if (chanFeedLiveStruct3 != null && (episode2 = chanFeedLiveStruct3.replay) != null && (string2 = Long.valueOf(episode2.ownerUserId).toString()) != null) {
                str3 = string2;
            }
            map.put("author_id", str3);
            ChanFeedLiveStruct chanFeedLiveStruct4 = aweme.chanFeedLive;
            if (chanFeedLiveStruct4 != null && (episode = chanFeedLiveStruct4.replay) != null) {
                lValueOf3 = Long.valueOf(episode.id);
            } else {
                lValueOf3 = null;
            }
            map.put("id", String.valueOf(lValueOf3));
        } else if (LIZLLL(aweme)) {
            ChanFeedLiveStruct chanFeedLiveStruct5 = aweme.chanFeedLive;
            if (chanFeedLiveStruct5 == null || !C0BI2.LIZ(chanFeedLiveStruct5)) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            map.put("is_paidlive", obj);
            ChanFeedLiveStruct chanFeedLiveStruct6 = aweme.chanFeedLive;
            if (chanFeedLiveStruct6 != null && chanFeedLiveStruct6.isVs) {
                str4 = ProfileManager.VERSION;
            }
            map.put("is_vs", str4);
            map.put("room_status", "before");
            ChanFeedLiveStruct chanFeedLiveStruct7 = aweme.chanFeedLive;
            if (chanFeedLiveStruct7 != null && (string = Long.valueOf(chanFeedLiveStruct7.userId).toString()) != null) {
                str3 = string;
            }
            map.put("author_id", str3);
            ChanFeedLiveStruct chanFeedLiveStruct8 = aweme.chanFeedLive;
            if (chanFeedLiveStruct8 != null && C0BI2.LIZ(chanFeedLiveStruct8)) {
                ChanFeedLiveStruct chanFeedLiveStruct9 = aweme.chanFeedLive;
                if (chanFeedLiveStruct9 != null) {
                    lValueOf2 = Long.valueOf(chanFeedLiveStruct9.ticketId);
                } else {
                    lValueOf2 = null;
                }
                strValueOf = String.valueOf(lValueOf2);
            } else {
                ChanFeedLiveStruct chanFeedLiveStruct10 = aweme.chanFeedLive;
                if (chanFeedLiveStruct10 != null) {
                    lValueOf = Long.valueOf(chanFeedLiveStruct10.appointmentId);
                } else {
                    lValueOf = null;
                }
                strValueOf = String.valueOf(lValueOf);
            }
            map.put("id", strValueOf);
        }
        if (C2384211IEu.LIZIZ.LJIJI()) {
            Object otherParam = aweme.getOtherParam("pad_card_type");
            if (otherParam == null) {
                otherParam = "unknow";
            }
            map.put("card_type", otherParam);
        } else {
            ChanFeedVideoStruct chanFeedVideoStruct = aweme.chanFeedVideo;
            if (chanFeedVideoStruct != null) {
                str2 = chanFeedVideoStruct.type;
            }
            if (Intrinsics.areEqual(str2, ProfileManager.VERSION)) {
                str = "large";
            } else {
                str = "small";
            }
            map.put("card_type", str);
        }
        map.put("data_type", "live");
        return map;
    }
}
