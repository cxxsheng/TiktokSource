package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.teen.TeenAlbumInfo;
import com.ss.android.ugc.aweme.teen.commonfeed.api.mob.MobParams;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09EX, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C09EX {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(Aweme aweme, MobParams mobParams, String str) {
        String enterFrom;
        String str2;
        String aid;
        String authorUid;
        String albumId;
        TeenAlbumInfo teenAlbumInfo;
        TeenAlbumInfo teenAlbumInfo2;
        HashMap<String, String> extraMob;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        String title = null;
        if (mobParams != null) {
            enterFrom = mobParams.getEnterFrom();
        } else {
            enterFrom = null;
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        if (mobParams != null && (extraMob = mobParams.getExtraMob()) != null) {
            str2 = extraMob.get("enter_position");
        } else {
            str2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("enter_position", str2);
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        if (aweme != null) {
            authorUid = aweme.getAuthorUid();
        } else {
            authorUid = null;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        if (aweme != null && (teenAlbumInfo2 = aweme.teenAlbumInfo) != null) {
            albumId = teenAlbumInfo2.getAlbumId();
        } else {
            albumId = null;
        }
        eventMapBuilderNewBuilder.appendParam("album_id", albumId);
        if (aweme != null && (teenAlbumInfo = aweme.teenAlbumInfo) != null) {
            title = teenAlbumInfo.getTitle();
        }
        eventMapBuilderNewBuilder.appendParam("album_title", title);
        eventMapBuilderNewBuilder.appendParam("is_in_album", str);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        C1298460jmj c1298460jmj = C1298460jmj.LIZ;
        Intrinsics.checkNotNull(mapBuilder);
        c1298460jmj.onEvent("teen_landscape_entrance_show", mapBuilder);
    }

    public static void LIZ(String event, Aweme aweme, MobParams mobParams, String str, String enterMethod, Long l, Long l2) {
        String enterFrom;
        String str2;
        String aid;
        String authorUid;
        String albumId;
        String str3;
        TeenAlbumInfo teenAlbumInfo;
        TeenAlbumInfo teenAlbumInfo2;
        HashMap<String, String> extraMob;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        String title = null;
        if (mobParams != null) {
            enterFrom = mobParams.getEnterFrom();
        } else {
            enterFrom = null;
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        if (mobParams != null && (extraMob = mobParams.getExtraMob()) != null) {
            str2 = extraMob.get("enter_position");
        } else {
            str2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("enter_position", str2);
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        if (aweme != null) {
            authorUid = aweme.getAuthorUid();
        } else {
            authorUid = null;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        if (aweme != null && (teenAlbumInfo2 = aweme.teenAlbumInfo) != null) {
            albumId = teenAlbumInfo2.getAlbumId();
        } else {
            albumId = null;
        }
        eventMapBuilderNewBuilder.appendParam("album_id", albumId);
        if (aweme != null && (teenAlbumInfo = aweme.teenAlbumInfo) != null) {
            title = teenAlbumInfo.getTitle();
        }
        eventMapBuilderNewBuilder.appendParam("album_title", title);
        if (str == null) {
            str = "0";
        }
        eventMapBuilderNewBuilder.appendParam("is_in_album", str);
        if (Intrinsics.areEqual(event, "teen_landscape_click")) {
            str3 = "enter_method";
        } else {
            str3 = "quit_method";
        }
        eventMapBuilderNewBuilder.appendParam(str3, enterMethod);
        eventMapBuilderNewBuilder.appendParam("play_time", l);
        eventMapBuilderNewBuilder.appendParam("item_duration", l2);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        C1298460jmj c1298460jmj = C1298460jmj.LIZ;
        Intrinsics.checkNotNull(mapBuilder);
        c1298460jmj.onEvent(event, mapBuilder);
    }
}
