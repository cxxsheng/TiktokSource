package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.IRelatedVideoService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.SelectEpisodeButtonType;
import com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService;
import com.ss.android.ugc.aweme.longvideoplus.feed.utils.mob.LvClickEvent;
import com.ss.android.ugc.aweme.longvideoplus.feed.utils.mob.LvShowInfoEvent;
import com.ss.android.ugc.aweme.playlet.mob.MobTracker;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.LVideoBriefStruct;
import com.ss.ugc.aweme.SelectEpisodeButtonStruct;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tzp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1690980tzp {
    public static final C1690980tzp LIZ = new C1690980tzp();

    public final void onHighLightPlayEvent(Aweme aweme, String str) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParam("highlight_item_id", C1695730u7U.LJIIIZ(aweme));
        eventMapBuilderNewBuilder.appendParam("album_item_id", C1695730u7U.LJIILLIIL(aweme));
        eventMapBuilderNewBuilder.appendParam("episode_item_id", C1695730u7U.LJIJJ(aweme));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("highlight_play", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.longvideoplus.feed.utils.LongVideoFeedEventTracker", "com.ss.android.ugc.aweme.longvideoplus.feed.utils.LongVideoFeedEventTracker", "onHighLightPlayEvent", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;)V", "0");
    }

    public static Map LIZ(FragmentActivity fragmentActivity, Aweme aweme, String str) {
        String str2;
        Map mutableMap;
        String str3;
        String str4;
        int i;
        SelectEpisodeButtonStruct selectEpisodeButtonStruct;
        String authorUid;
        if (!C1695730u7U.LJJIIZ(aweme)) {
            return MapsKt__MapsKt.emptyMap();
        }
        if (Intrinsics.areEqual(str, "related_video_page")) {
            str2 = "related";
        } else {
            ILongVideoPlusService.LIZ.getClass();
            if (ILongVideoPlusService.Companion.LIZ().LJIILIIL(aweme)) {
                str2 = "preview";
            } else {
                str2 = "short";
            }
        }
        Pair[] pairArr = new Pair[12];
        boolean z = false;
        pairArr[0] = TuplesKt.to("album_id", C1695730u7U.LJIIZILJ(aweme));
        pairArr[1] = TuplesKt.to("episode_id", C1695730u7U.LJIJJLI(aweme));
        String groupIdForMob = null;
        if (aweme != null) {
            groupIdForMob = aweme.getGroupIdForMob();
        }
        String str5 = "";
        if (groupIdForMob == null) {
            groupIdForMob = "";
        }
        pairArr[2] = TuplesKt.to("group_id", groupIdForMob);
        if (aweme != null && (authorUid = aweme.getAuthorUid()) != null) {
            str5 = authorUid;
        }
        pairArr[3] = TuplesKt.to("author_id", str5);
        pairArr[4] = TuplesKt.to("group_source", String.valueOf(C1695730u7U.LJJIFFI(aweme)));
        pairArr[5] = TuplesKt.to("long_video_container", str2);
        pairArr[6] = TuplesKt.to("highlight_id", C1695730u7U.LJIIIIZZ(aweme));
        pairArr[7] = TuplesKt.to("highlight_item_id", C1695730u7U.LJIIIZ(aweme));
        pairArr[8] = TuplesKt.to("episode_type", String.valueOf(C1695730u7U.LJJ(aweme)));
        pairArr[9] = TuplesKt.to("album_type", C1695730u7U.LJIJI(aweme));
        pairArr[10] = TuplesKt.to("aweme_episode_id", C1695730u7U.LJIJJ(aweme));
        pairArr[11] = TuplesKt.to("aweme_album_id", C1695730u7U.LJIILLIIL(aweme));
        HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(pairArr);
        if (aweme != null && aweme.isCopyRightLongVideo()) {
            mapHashMapOf.put("spu_type", "album");
            mapHashMapOf.put("spu_id", C1695730u7U.LJIIZILJ(aweme));
        }
        String strLIZ = C1301740js1.LIZ(MobTracker.INSTANCE, str, aweme);
        if (strLIZ != null) {
            mapHashMapOf.put("from_group_id", strLIZ);
        }
        if (fragmentActivity != null) {
            mapHashMapOf.putAll(IRelatedVideoService.Companion.get().LJJ(fragmentActivity));
        }
        ILongVideoPlusService.LIZ.getClass();
        if (ILongVideoPlusService.Companion.LIZ().LJJ(aweme)) {
            if (ILongVideoPlusService.Companion.LIZ().LJ().LIZ()) {
                str3 = "button";
            } else {
                str3 = "bar";
            }
            if (ILongVideoPlusService.Companion.LIZ().LJ().LIZ()) {
                if (aweme != null && (selectEpisodeButtonStruct = aweme.selectEpisodeButton) != null) {
                    i = selectEpisodeButtonStruct.buttonType;
                } else {
                    i = 0;
                }
                if (i != SelectEpisodeButtonType.UNKNOWN.getType()) {
                    z = true;
                }
            }
            mapHashMapOf.put("selection_mode", str3);
            if (z) {
                str4 = ProfileManager.VERSION;
            } else {
                str4 = "0";
            }
            mapHashMapOf.put("is_from_selection", str4);
        }
        Map<String, String> mapLJII = C1697090u9g.LJII(str, "LongVideoCommonParams", null, aweme, null, Boolean.FALSE);
        if (mapLJII != null && (mutableMap = MapsKt__MapsKt.toMutableMap(mapLJII)) != null) {
            if (mutableMap.containsKey("previous_page")) {
                mutableMap.remove("previous_page");
            }
            mapHashMapOf.putAll(mutableMap);
        }
        return mapHashMapOf;
    }

    public static void LIZJ(Aweme aweme, String str, String str2, boolean z, boolean z2) {
        String str3;
        String str4;
        String str5;
        String str6;
        LVideoBriefStruct lVideoBriefStruct;
        AlbumInfoStruct albumInfoStruct;
        LVideoBriefStruct lVideoBriefStruct2;
        AlbumInfoStruct albumInfoStruct2;
        LVideoBriefStruct lVideoBriefStruct3;
        AlbumInfoStruct albumInfoStruct3;
        LvShowInfoEvent lvShowInfoEvent = new LvShowInfoEvent();
        lvShowInfoEvent.LJJJLL = z2 ? 1 : 0;
        lvShowInfoEvent.LJJJLIIL = z ? 1 : 0;
        lvShowInfoEvent.LJJJLZIJ = "ip_title";
        if (aweme != null && (lVideoBriefStruct3 = aweme.lvideoBrief) != null && (albumInfoStruct3 = lVideoBriefStruct3.albumInfo) != null) {
            str3 = albumInfoStruct3.compassId;
        } else {
            str3 = null;
        }
        String yszCid = String.valueOf(str3);
        Intrinsics.checkNotNullParameter(yszCid, "yszCid");
        lvShowInfoEvent.LJJJZ = yszCid;
        if (aweme != null && (lVideoBriefStruct2 = aweme.lvideoBrief) != null && (albumInfoStruct2 = lVideoBriefStruct2.albumInfo) != null) {
            str4 = albumInfoStruct2.title;
        } else {
            str4 = null;
        }
        String yszName = String.valueOf(str4);
        Intrinsics.checkNotNullParameter(yszName, "yszName");
        lvShowInfoEvent.LJJL = yszName;
        if (aweme != null && (lVideoBriefStruct = aweme.lvideoBrief) != null && (albumInfoStruct = lVideoBriefStruct.albumInfo) != null) {
            str5 = albumInfoStruct.albumType;
        } else {
            str5 = null;
        }
        String yszType = String.valueOf(str5);
        Intrinsics.checkNotNullParameter(yszType, "yszType");
        lvShowInfoEvent.LJJLI = yszType;
        if (str == null) {
            str6 = "";
        } else {
            str6 = str;
        }
        lvShowInfoEvent.LJJJJZ = str6;
        lvShowInfoEvent.LJJJJZI = str2;
        ILongVideoPlusService.LIZ.getClass();
        lvShowInfoEvent.appendExtraParams(ILongVideoPlusService.Companion.LIZ().LJIJJ(null, aweme, str));
        lvShowInfoEvent.post();
    }

    public static void LIZIZ(Aweme aweme, String str, String str2, boolean z, boolean z2, FragmentActivity fragmentActivity) {
        String str3;
        String str4;
        String str5;
        LVideoBriefStruct lVideoBriefStruct;
        AlbumInfoStruct albumInfoStruct;
        LVideoBriefStruct lVideoBriefStruct2;
        AlbumInfoStruct albumInfoStruct2;
        LVideoBriefStruct lVideoBriefStruct3;
        AlbumInfoStruct albumInfoStruct3;
        LvClickEvent lvClickEvent = new LvClickEvent();
        lvClickEvent.LJJJLL = z2 ? 1 : 0;
        lvClickEvent.LJJJLIIL = z ? 1 : 0;
        lvClickEvent.LJJJLZIJ = "ip_title";
        String str6 = null;
        if (aweme != null && (lVideoBriefStruct3 = aweme.lvideoBrief) != null && (albumInfoStruct3 = lVideoBriefStruct3.albumInfo) != null) {
            str3 = albumInfoStruct3.compassId;
        } else {
            str3 = null;
        }
        String yszCid = String.valueOf(str3);
        Intrinsics.checkNotNullParameter(yszCid, "yszCid");
        lvClickEvent.LJJJZ = yszCid;
        if (aweme != null && (lVideoBriefStruct2 = aweme.lvideoBrief) != null && (albumInfoStruct2 = lVideoBriefStruct2.albumInfo) != null) {
            str4 = albumInfoStruct2.title;
        } else {
            str4 = null;
        }
        String yszName = String.valueOf(str4);
        Intrinsics.checkNotNullParameter(yszName, "yszName");
        lvClickEvent.LJJL = yszName;
        if (aweme != null && (lVideoBriefStruct = aweme.lvideoBrief) != null && (albumInfoStruct = lVideoBriefStruct.albumInfo) != null) {
            str6 = albumInfoStruct.albumType;
        }
        String yszType = String.valueOf(str6);
        Intrinsics.checkNotNullParameter(yszType, "yszType");
        lvClickEvent.LJJLI = yszType;
        if (str == null) {
            str5 = "";
        } else {
            str5 = str;
        }
        lvClickEvent.LJJJJZ = str5;
        lvClickEvent.LJJJJZI = str2;
        ILongVideoPlusService.LIZ.getClass();
        lvClickEvent.appendExtraParams(ILongVideoPlusService.Companion.LIZ().LJIJJ(fragmentActivity, aweme, str));
        lvClickEvent.post();
    }
}
