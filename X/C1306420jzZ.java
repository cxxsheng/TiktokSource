package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.teen.TeenAlbumInfo;
import com.ss.android.ugc.aweme.teen.TeenAlbumStatus;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jzZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1306420jzZ {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Integer num, String str) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("is_landscape", num);
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("teen_compilation_list_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.teen.albumfeed.mob.TeenAlbumMobHelper", "com.ss.android.ugc.aweme.teen.albumfeed.mob.TeenAlbumMobHelper", "mobAlbumEpisodePanelEntranceShow", "(Ljava/lang/Integer;Ljava/lang/String;)V", "0");
    }

    public static void LIZJ(Integer num, Long l) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("is_landscape", num);
        eventMapBuilderNewBuilder.appendParam("duration", l);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("teen_video_list_show_duration", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.teen.albumfeed.mob.TeenAlbumMobHelper", "com.ss.android.ugc.aweme.teen.albumfeed.mob.TeenAlbumMobHelper", "mobAlbumListPanelShowDuration", "(Ljava/lang/Integer;Ljava/lang/Long;)V", "0");
    }

    public static void LIZLLL(Integer num, String str) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("is_landscape", num);
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("teen_side_list_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.teen.albumfeed.mob.TeenAlbumMobHelper", "com.ss.android.ugc.aweme.teen.albumfeed.mob.TeenAlbumMobHelper", "mobAlbumListShow", "(Ljava/lang/Integer;Ljava/lang/String;)V", "0");
    }

    public static void LJI(String action, boolean z) {
        Intrinsics.checkNotNullParameter(action, "action");
        C1298460jmj c1298460jmj = C1298460jmj.LIZ;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_method", action);
        eventMapBuilderNewBuilder.appendParam("is_landscape", z ? 1 : 0);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        c1298460jmj.onEvent("teen_album_last_page_close", mapBuilder);
    }

    public static void LJ(TeenAlbumInfo teenAlbumInfo, int i, HashMap map) {
        if (!TextUtils.isEmpty(teenAlbumInfo.getAlbumId())) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("event_page", "last_page");
            eventMapBuilderNewBuilder.appendParam("enter_from", "last_page");
            eventMapBuilderNewBuilder.appendParam("rank", i);
            eventMapBuilderNewBuilder.appendParam("album_id", teenAlbumInfo.getAlbumId());
            eventMapBuilderNewBuilder.appendParam("album_title", teenAlbumInfo.getTitle());
            eventMapBuilderNewBuilder.appendParam("source", C1309370k4K.LJIIIIZZ(teenAlbumInfo));
            eventMapBuilderNewBuilder.appendParam("album_cover_type", C1306370jzU.LIZ(teenAlbumInfo));
            eventMapBuilderNewBuilder.appendParam("album_label_type", C1306370jzU.LIZIZ(teenAlbumInfo));
            eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) map);
            Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
            C1298460jmj c1298460jmj = C1298460jmj.LIZ;
            Intrinsics.checkNotNull(mapBuilder);
            c1298460jmj.onEvent("teen_album_show", mapBuilder);
        }
    }

    public static void LJII(TeenAlbumInfo teenAlbumInfo, boolean z, boolean z2) {
        String str;
        int i;
        if (teenAlbumInfo == null) {
            return;
        }
        C1298460jmj c1298460jmj = C1298460jmj.LIZ;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("album_id", teenAlbumInfo.getAlbumId());
        eventMapBuilderNewBuilder.appendParam("album_title", teenAlbumInfo.getTitle());
        if (z) {
            str = "drag";
        } else {
            str = "auto";
        }
        eventMapBuilderNewBuilder.appendParam("enter_method", str);
        eventMapBuilderNewBuilder.appendParam("is_landscape", z2 ? 1 : 0);
        if (z2) {
            i = 3;
        } else {
            i = 1;
        }
        eventMapBuilderNewBuilder.appendParam("page_type", i);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        c1298460jmj.onEvent("teen_album_last_page_show", mapBuilder);
    }

    public static void LIZIZ(Aweme aweme, Long l, Integer num, Integer num2) {
        String albumId;
        if (aweme == null) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("group_id", aweme.getAid());
        TeenAlbumInfo teenAlbumInfo = aweme.teenAlbumInfo;
        String title = null;
        if (teenAlbumInfo != null) {
            albumId = teenAlbumInfo.getAlbumId();
        } else {
            albumId = null;
        }
        eventMapBuilderNewBuilder.appendParam("album_id", albumId);
        TeenAlbumInfo teenAlbumInfo2 = aweme.teenAlbumInfo;
        if (teenAlbumInfo2 != null) {
            title = teenAlbumInfo2.getTitle();
        }
        eventMapBuilderNewBuilder.appendParam("album_title", title);
        eventMapBuilderNewBuilder.appendParam("duration", l);
        eventMapBuilderNewBuilder.appendParam("is_landscape", num);
        eventMapBuilderNewBuilder.appendParam("item_rank_diff", num2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("teen_video_side_list_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.teen.albumfeed.mob.TeenAlbumMobHelper", "com.ss.android.ugc.aweme.teen.albumfeed.mob.TeenAlbumMobHelper", "mobAlbumListClick", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;)V", "0");
    }

    public static void LJFF(TeenAlbumInfo albumInfo, String activateType, Aweme aweme, int i) {
        int iIntValue;
        TeenAlbumInfo teenAlbumInfo;
        TeenAlbumStatus status;
        Integer currentEpisode;
        String aid;
        Intrinsics.checkNotNullParameter(albumInfo, "albumInfo");
        Intrinsics.checkNotNullParameter(activateType, "activateType");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        String albumId = albumInfo.getAlbumId();
        String str = "";
        if (albumId == null) {
            albumId = "";
        }
        eventMapBuilderNewBuilder.appendParam("album_id", albumId);
        String title = albumInfo.getTitle();
        if (title == null) {
            title = "";
        }
        eventMapBuilderNewBuilder.appendParam("album_title", title);
        eventMapBuilderNewBuilder.appendParam("activate_type", activateType);
        if (aweme != null && (aid = aweme.getAid()) != null) {
            str = aid;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", str);
        if (aweme != null && (teenAlbumInfo = aweme.teenAlbumInfo) != null && (status = teenAlbumInfo.getStatus()) != null && (currentEpisode = status.getCurrentEpisode()) != null) {
            iIntValue = currentEpisode.intValue();
        } else {
            iIntValue = -1;
        }
        eventMapBuilderNewBuilder.appendParam("episode", iIntValue);
        eventMapBuilderNewBuilder.appendParam("tab_index", i);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        C1298460jmj c1298460jmj = C1298460jmj.LIZ;
        Intrinsics.checkNotNull(mapBuilder);
        c1298460jmj.onEvent("teen_video_choose_tab_click", mapBuilder);
    }
}
