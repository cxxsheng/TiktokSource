package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.teen.TeenAlbumInfo;
import com.ss.android.ugc.aweme.teen.TeenHotSpot;
import com.ss.android.ugc.aweme.teen.commonfeed.api.mob.MobParams;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0k3s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1309090k3s {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(EventMapBuilder eventMapBuilder, Aweme aweme) {
        String str = aweme.teenBoostId;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        String str3 = aweme.teenForceInsertId;
        if (str3 != null) {
            str2 = str3;
        }
        eventMapBuilder.appendParam("boost_task_id", str);
        eventMapBuilder.appendParam("insert_task_id", str2);
    }

    public static EventMapBuilder LIZIZ(Aweme aweme, MobParams mobParams) {
        int minorSubscribeStatus;
        String str;
        String str2;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("impr_id", aweme.getRequestId());
        eventMapBuilderNewBuilder.appendParam("log_pb", C1972707hK.LIZ.LJFF(aweme.getRequestId()));
        eventMapBuilderNewBuilder.appendParam("request_id", aweme.getRequestId());
        eventMapBuilderNewBuilder.appendParam("group_id", aweme.getAid());
        eventMapBuilderNewBuilder.appendParam("author_id", aweme.getAuthorUid());
        eventMapBuilderNewBuilder.appendParam("enter_from", mobParams.getEnterFrom());
        eventMapBuilderNewBuilder.appendParam("pedia_id", mobParams.getExtraMob().get("pedia_id"));
        User author = aweme.getAuthor();
        if (author != null) {
            minorSubscribeStatus = author.getMinorSubscribeStatus();
        } else {
            minorSubscribeStatus = 0;
        }
        eventMapBuilderNewBuilder.appendParam("if_follow", String.valueOf(minorSubscribeStatus));
        String str3 = mobParams.getExtraMob().get("search_id");
        if (str3 != null && str3.length() != 0) {
            HashMap<String, String> extraMob = mobParams.getExtraMob();
            String aid = aweme.getAid();
            if (aid == null) {
                aid = "";
            }
            extraMob.put("search_result_id", aid);
        }
        eventMapBuilderNewBuilder.appendParam("aweme_type", aweme.getAwemeType());
        HashMap<String, String> mobParams2 = aweme.getMobParams();
        if (mobParams2 != null && (str2 = mobParams2.get("enter_method")) != null) {
            eventMapBuilderNewBuilder.appendParam("enter_method", str2);
        }
        HashMap<String, String> mobParams3 = aweme.getMobParams();
        if (mobParams3 != null && (str = mobParams3.get("inner_rank")) != null) {
            eventMapBuilderNewBuilder.appendParam("inner_rank", str);
        }
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        return eventMapBuilderNewBuilder;
    }

    public static void LJFF(Aweme aweme, MobParams mobParams, boolean z) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("group_id", aweme.getAid());
        eventMapBuilderNewBuilder.appendParam("author_id", aweme.getAuthorUid());
        eventMapBuilderNewBuilder.appendParam("enter_from", mobParams.getEnterFrom());
        eventMapBuilderNewBuilder.appendParam("pinch_zoom", z ? 1 : 0);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        C1298460jmj c1298460jmj = C1298460jmj.LIZ;
        Intrinsics.checkNotNull(mapBuilder);
        c1298460jmj.onEvent("click_video_play", mapBuilder);
    }

    public static void LJI(Aweme aweme, MobParams mobParams, String isLandscape, String isInAlbum, String isFullscreen) {
        String albumId;
        String title;
        String hotId;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        Intrinsics.checkNotNullParameter(isLandscape, "isLandscape");
        Intrinsics.checkNotNullParameter(isInAlbum, "isInAlbum");
        Intrinsics.checkNotNullParameter(isFullscreen, "isFullscreen");
        EventMapBuilder eventMapBuilderLIZIZ = LIZIZ(aweme, mobParams);
        eventMapBuilderLIZIZ.appendParam((HashMap<? extends String, ? extends String>) mobParams.getExtraMob());
        eventMapBuilderLIZIZ.appendParam("source", C1309370k4K.LJII(aweme));
        eventMapBuilderLIZIZ.appendParam("is_landscape", isLandscape);
        eventMapBuilderLIZIZ.appendParam("is_in_album", isInAlbum);
        TeenAlbumInfo teenAlbumInfo = aweme.teenAlbumInfo;
        String title2 = null;
        if (teenAlbumInfo != null) {
            albumId = teenAlbumInfo.getAlbumId();
        } else {
            albumId = null;
        }
        eventMapBuilderLIZIZ.appendParam("album_id", albumId);
        TeenAlbumInfo teenAlbumInfo2 = aweme.teenAlbumInfo;
        if (teenAlbumInfo2 != null) {
            title = teenAlbumInfo2.getTitle();
        } else {
            title = null;
        }
        eventMapBuilderLIZIZ.appendParam("album_title", title);
        eventMapBuilderLIZIZ.appendParam("is_fullscreen", isFullscreen);
        if (C1309370k4K.LIZIZ(aweme)) {
            TeenHotSpot teenHotSpot = aweme.teenHotSpot;
            if (teenHotSpot != null) {
                hotId = teenHotSpot.getHotId();
            } else {
                hotId = null;
            }
            eventMapBuilderLIZIZ.appendParam("trending_topic_id", hotId);
            TeenHotSpot teenHotSpot2 = aweme.teenHotSpot;
            if (teenHotSpot2 != null) {
                title2 = teenHotSpot2.getTitle();
            }
            eventMapBuilderLIZIZ.appendParam("trending_topic_name", title2);
        }
        if (Intrinsics.areEqual(mobParams.getEnterFrom(), "homepage_hot")) {
            LIZ(eventMapBuilderLIZIZ, aweme);
        }
        Map<String, String> mapBuilder = eventMapBuilderLIZIZ.builder();
        C1298460jmj c1298460jmj = C1298460jmj.LIZ;
        Intrinsics.checkNotNull(mapBuilder);
        c1298460jmj.onEvent("video_play_end", mapBuilder);
    }

    public static void LIZJ(Aweme aweme, MobParams mobParams, String isLandscape, String isInAlbum, String isFullscreen, int i) {
        String hotId;
        String albumId;
        String title;
        if ((i & 4) != 0) {
            isLandscape = "0";
        }
        if ((i & 8) != 0) {
            isInAlbum = "0";
        }
        if ((i & 16) != 0) {
            isFullscreen = ProfileManager.VERSION;
        }
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        Intrinsics.checkNotNullParameter(isLandscape, "isLandscape");
        Intrinsics.checkNotNullParameter(isInAlbum, "isInAlbum");
        Intrinsics.checkNotNullParameter(isFullscreen, "isFullscreen");
        EventMapBuilder eventMapBuilderLIZIZ = LIZIZ(aweme, mobParams);
        eventMapBuilderLIZIZ.appendParam("source", C1309370k4K.LJII(aweme));
        eventMapBuilderLIZIZ.appendParam("is_landscape", isLandscape);
        eventMapBuilderLIZIZ.appendParam("is_in_album", isInAlbum);
        eventMapBuilderLIZIZ.appendParam((HashMap<? extends String, ? extends String>) mobParams.getExtraMob());
        eventMapBuilderLIZIZ.appendParam("is_fullscreen", isFullscreen);
        String title2 = null;
        if (C1309370k4K.LIZLLL(aweme)) {
            TeenAlbumInfo teenAlbumInfo = aweme.teenAlbumInfo;
            if (teenAlbumInfo != null) {
                albumId = teenAlbumInfo.getAlbumId();
            } else {
                albumId = null;
            }
            eventMapBuilderLIZIZ.appendParam("album_id", albumId);
            TeenAlbumInfo teenAlbumInfo2 = aweme.teenAlbumInfo;
            if (teenAlbumInfo2 != null) {
                title = teenAlbumInfo2.getTitle();
            } else {
                title = null;
            }
            eventMapBuilderLIZIZ.appendParam("album_title", title);
        }
        if (C1309370k4K.LIZIZ(aweme)) {
            TeenHotSpot teenHotSpot = aweme.teenHotSpot;
            if (teenHotSpot != null) {
                hotId = teenHotSpot.getHotId();
            } else {
                hotId = null;
            }
            eventMapBuilderLIZIZ.appendParam("trending_topic_id", hotId);
            TeenHotSpot teenHotSpot2 = aweme.teenHotSpot;
            if (teenHotSpot2 != null) {
                title2 = teenHotSpot2.getTitle();
            }
            eventMapBuilderLIZIZ.appendParam("trending_topic_name", title2);
        }
        if (Intrinsics.areEqual(mobParams.getEnterFrom(), "homepage_hot")) {
            Intrinsics.checkNotNull(eventMapBuilderLIZIZ);
            LIZ(eventMapBuilderLIZIZ, aweme);
        }
        Map<String, String> mapBuilder = eventMapBuilderLIZIZ.builder();
        C1298460jmj c1298460jmj = C1298460jmj.LIZ;
        Intrinsics.checkNotNull(mapBuilder);
        c1298460jmj.onEvent("video_play", mapBuilder);
    }

    public static void LIZLLL(Aweme aweme, MobParams mobParams, String isLandscape, String isInAlbum, String isFullscreen, int i) {
        String hotId;
        String albumId;
        String title;
        if ((i & 4) != 0) {
            isLandscape = "0";
        }
        if ((i & 8) != 0) {
            isInAlbum = "0";
        }
        if ((i & 16) != 0) {
            isFullscreen = ProfileManager.VERSION;
        }
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        Intrinsics.checkNotNullParameter(isLandscape, "isLandscape");
        Intrinsics.checkNotNullParameter(isInAlbum, "isInAlbum");
        Intrinsics.checkNotNullParameter(isFullscreen, "isFullscreen");
        EventMapBuilder eventMapBuilderLIZIZ = LIZIZ(aweme, mobParams);
        eventMapBuilderLIZIZ.appendParam("source", C1309370k4K.LJII(aweme));
        eventMapBuilderLIZIZ.appendParam("is_landscape", isLandscape);
        eventMapBuilderLIZIZ.appendParam("is_in_album", isInAlbum);
        eventMapBuilderLIZIZ.appendParam((HashMap<? extends String, ? extends String>) mobParams.getExtraMob());
        eventMapBuilderLIZIZ.appendParam("is_fullscreen", isFullscreen);
        String title2 = null;
        if (C1309370k4K.LIZLLL(aweme)) {
            TeenAlbumInfo teenAlbumInfo = aweme.teenAlbumInfo;
            if (teenAlbumInfo != null) {
                albumId = teenAlbumInfo.getAlbumId();
            } else {
                albumId = null;
            }
            eventMapBuilderLIZIZ.appendParam("album_id", albumId);
            TeenAlbumInfo teenAlbumInfo2 = aweme.teenAlbumInfo;
            if (teenAlbumInfo2 != null) {
                title = teenAlbumInfo2.getTitle();
            } else {
                title = null;
            }
            eventMapBuilderLIZIZ.appendParam("album_title", title);
        }
        if (C1309370k4K.LIZIZ(aweme)) {
            TeenHotSpot teenHotSpot = aweme.teenHotSpot;
            if (teenHotSpot != null) {
                hotId = teenHotSpot.getHotId();
            } else {
                hotId = null;
            }
            eventMapBuilderLIZIZ.appendParam("trending_topic_id", hotId);
            TeenHotSpot teenHotSpot2 = aweme.teenHotSpot;
            if (teenHotSpot2 != null) {
                title2 = teenHotSpot2.getTitle();
            }
            eventMapBuilderLIZIZ.appendParam("trending_topic_name", title2);
        }
        if (Intrinsics.areEqual(mobParams.getEnterFrom(), "homepage_hot")) {
            Intrinsics.checkNotNull(eventMapBuilderLIZIZ);
            LIZ(eventMapBuilderLIZIZ, aweme);
        }
        Map<String, String> mapBuilder = eventMapBuilderLIZIZ.builder();
        C1298460jmj c1298460jmj = C1298460jmj.LIZ;
        Intrinsics.checkNotNull(mapBuilder);
        c1298460jmj.onEvent("video_play_finish", mapBuilder);
    }

    public static void LJ(Aweme aweme, MobParams mobParams, boolean z, String isLandscape, String isInAlbum, String isFullscreen, int i) {
        String hotId;
        String albumId;
        String title;
        if ((i & 8) != 0) {
            isLandscape = "0";
        }
        if ((i & 16) != 0) {
            isInAlbum = "0";
        }
        if ((i & 32) != 0) {
            isFullscreen = ProfileManager.VERSION;
        }
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        Intrinsics.checkNotNullParameter(isLandscape, "isLandscape");
        Intrinsics.checkNotNullParameter(isInAlbum, "isInAlbum");
        Intrinsics.checkNotNullParameter(isFullscreen, "isFullscreen");
        EventMapBuilder eventMapBuilderLIZIZ = LIZIZ(aweme, mobParams);
        eventMapBuilderLIZIZ.appendParam((HashMap<? extends String, ? extends String>) mobParams.getExtraMob());
        eventMapBuilderLIZIZ.appendParam("is_landscape", isLandscape);
        eventMapBuilderLIZIZ.appendParam("is_in_album", isInAlbum);
        eventMapBuilderLIZIZ.appendParam("source", C1309370k4K.LJII(aweme));
        eventMapBuilderLIZIZ.appendParam("is_fullscreen", isFullscreen);
        eventMapBuilderLIZIZ.appendParam("pinch_zoom", z ? 1 : 0);
        String title2 = null;
        if (C1309370k4K.LIZLLL(aweme)) {
            TeenAlbumInfo teenAlbumInfo = aweme.teenAlbumInfo;
            if (teenAlbumInfo != null) {
                albumId = teenAlbumInfo.getAlbumId();
            } else {
                albumId = null;
            }
            eventMapBuilderLIZIZ.appendParam("album_id", albumId);
            TeenAlbumInfo teenAlbumInfo2 = aweme.teenAlbumInfo;
            if (teenAlbumInfo2 != null) {
                title = teenAlbumInfo2.getTitle();
            } else {
                title = null;
            }
            eventMapBuilderLIZIZ.appendParam("album_title", title);
        }
        if (C1309370k4K.LIZIZ(aweme)) {
            TeenHotSpot teenHotSpot = aweme.teenHotSpot;
            if (teenHotSpot != null) {
                hotId = teenHotSpot.getHotId();
            } else {
                hotId = null;
            }
            eventMapBuilderLIZIZ.appendParam("trending_topic_id", hotId);
            TeenHotSpot teenHotSpot2 = aweme.teenHotSpot;
            if (teenHotSpot2 != null) {
                title2 = teenHotSpot2.getTitle();
            }
            eventMapBuilderLIZIZ.appendParam("trending_topic_name", title2);
        }
        if (Intrinsics.areEqual(mobParams.getEnterFrom(), "homepage_hot")) {
            Intrinsics.checkNotNull(eventMapBuilderLIZIZ);
            LIZ(eventMapBuilderLIZIZ, aweme);
        }
        Map<String, String> mapBuilder = eventMapBuilderLIZIZ.builder();
        C1298460jmj c1298460jmj = C1298460jmj.LIZ;
        Intrinsics.checkNotNull(mapBuilder);
        c1298460jmj.onEvent("video_play_pause", mapBuilder);
    }

    public static void LJII(Aweme aweme, MobParams mobParams, long j, String isLandscape, String isInAlbum, String isFullscreen, int i) {
        String hotId;
        String title;
        String albumId;
        String title2;
        if ((i & 8) != 0) {
            isLandscape = "0";
        }
        if ((i & 16) != 0) {
            isInAlbum = "0";
        }
        if ((i & 32) != 0) {
            isFullscreen = ProfileManager.VERSION;
        }
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        Intrinsics.checkNotNullParameter(isLandscape, "isLandscape");
        Intrinsics.checkNotNullParameter(isInAlbum, "isInAlbum");
        Intrinsics.checkNotNullParameter(isFullscreen, "isFullscreen");
        EventMapBuilder eventMapBuilderLIZIZ = LIZIZ(aweme, mobParams);
        eventMapBuilderLIZIZ.appendParam("duration", j);
        eventMapBuilderLIZIZ.appendParam("source", C1309370k4K.LJII(aweme));
        eventMapBuilderLIZIZ.appendParam("is_landscape", isLandscape);
        eventMapBuilderLIZIZ.appendParam("is_in_album", isInAlbum);
        eventMapBuilderLIZIZ.appendParam((HashMap<? extends String, ? extends String>) mobParams.getExtraMob());
        eventMapBuilderLIZIZ.appendParam("is_fullscreen", isFullscreen);
        Float fValueOf = null;
        if (C1309370k4K.LIZLLL(aweme)) {
            TeenAlbumInfo teenAlbumInfo = aweme.teenAlbumInfo;
            if (teenAlbumInfo != null) {
                albumId = teenAlbumInfo.getAlbumId();
            } else {
                albumId = null;
            }
            eventMapBuilderLIZIZ.appendParam("album_id", albumId);
            TeenAlbumInfo teenAlbumInfo2 = aweme.teenAlbumInfo;
            if (teenAlbumInfo2 != null) {
                title2 = teenAlbumInfo2.getTitle();
            } else {
                title2 = null;
            }
            eventMapBuilderLIZIZ.appendParam("album_title", title2);
        }
        if (C1309370k4K.LIZIZ(aweme)) {
            TeenHotSpot teenHotSpot = aweme.teenHotSpot;
            if (teenHotSpot != null) {
                hotId = teenHotSpot.getHotId();
            } else {
                hotId = null;
            }
            eventMapBuilderLIZIZ.appendParam("trending_topic_id", hotId);
            TeenHotSpot teenHotSpot2 = aweme.teenHotSpot;
            if (teenHotSpot2 != null) {
                title = teenHotSpot2.getTitle();
            } else {
                title = null;
            }
            eventMapBuilderLIZIZ.appendParam("trending_topic_name", title);
        }
        if (aweme.getVideo() != null) {
            fValueOf = Float.valueOf(r0.getDuration());
        }
        float fLJFF = C0G0D.LJFF(fValueOf);
        if (fLJFF > 0.0f) {
            eventMapBuilderLIZIZ.appendParam("percentage", Float.valueOf(j / fLJFF));
        }
        if (Intrinsics.areEqual(mobParams.getEnterFrom(), "homepage_hot")) {
            Intrinsics.checkNotNull(eventMapBuilderLIZIZ);
            LIZ(eventMapBuilderLIZIZ, aweme);
        }
        Map<String, String> mapBuilder = eventMapBuilderLIZIZ.builder();
        C1298460jmj c1298460jmj = C1298460jmj.LIZ;
        Intrinsics.checkNotNull(mapBuilder);
        c1298460jmj.onEvent("play_time", mapBuilder);
    }
}
