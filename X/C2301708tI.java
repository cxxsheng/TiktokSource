package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import com.ss.ugc.aweme.LVideoBriefStruct;

/* renamed from: X.08tI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2301708tI {
    public static final /* synthetic */ int LIZ = 0;

    public static EventMapBuilder LIZ(Aweme aweme, Integer num, String str, String str2, String str3) {
        String requestId;
        String aid;
        int followStatus;
        String aid2;
        String authorUid;
        LVideoBriefStruct lVideoBriefStruct;
        long j;
        String str4;
        String str5;
        User author;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        C882420Ycn c882420Ycn = C1972707hK.LIZ;
        Integer numValueOf = null;
        if (aweme != null) {
            requestId = aweme.getRequestId();
        } else {
            requestId = null;
        }
        eventMapBuilderNewBuilder.appendParam("log_pb", c882420Ycn.LIZIZ(requestId));
        String str6 = "";
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        eventMapBuilderNewBuilder.appendParam("aweme_id", aid);
        if (str == null) {
            str = "";
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParam("source", str2);
        int i = -1;
        if (aweme != null && (author = aweme.getAuthor()) != null) {
            followStatus = author.getFollowStatus();
        } else {
            followStatus = -1;
        }
        eventMapBuilderNewBuilder.appendParam("relation_tag", followStatus);
        Object obj = num;
        if (num == null) {
            obj = "";
        }
        eventMapBuilderNewBuilder.appendParam("is_fullscreen", obj);
        eventMapBuilderNewBuilder.appendParam("fullscreen_type", str3);
        if (aweme == null || (aid2 = aweme.getAid()) == null) {
            aid2 = "";
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid2);
        if (aweme == null || (authorUid = aweme.getAuthorUid()) == null) {
            authorUid = "";
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        if (aweme != null) {
            numValueOf = Integer.valueOf(aweme.getAwemeType());
        }
        eventMapBuilderNewBuilder.appendParam("aweme_type", numValueOf);
        eventMapBuilderNewBuilder.appendParam("g_duration", C16EO.LJ(aweme));
        if (aweme != null && aweme.isCopyRightLongVideo() && (lVideoBriefStruct = aweme.lvideoBrief) != null) {
            AlbumInfoStruct albumInfoStruct = lVideoBriefStruct.albumInfo;
            if (albumInfoStruct != null) {
                i = albumInfoStruct.groupSource;
            }
            eventMapBuilderNewBuilder.appendParam("group_source", i);
            EpisodeInfoStructNew episodeInfoStructNew = lVideoBriefStruct.episodeInfo;
            if (episodeInfoStructNew != null) {
                j = episodeInfoStructNew.episodeType;
            } else {
                j = -1;
            }
            eventMapBuilderNewBuilder.appendParam("episode_type", j);
            AlbumInfoStruct albumInfoStruct2 = lVideoBriefStruct.albumInfo;
            if (albumInfoStruct2 == null || (str4 = albumInfoStruct2.albumId) == null) {
                str4 = "";
            }
            eventMapBuilderNewBuilder.appendParam("album_id", str4);
            EpisodeInfoStructNew episodeInfoStructNew2 = lVideoBriefStruct.episodeInfo;
            if (episodeInfoStructNew2 != null && (str5 = episodeInfoStructNew2.episodeId) != null) {
                str6 = str5;
            }
            eventMapBuilderNewBuilder.appendParam("episode_id", str6);
        }
        return eventMapBuilderNewBuilder;
    }
}
