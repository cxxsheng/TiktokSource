package X;

import android.os.Bundle;
import androidx.collection.RenamedLruCache;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.livesdkapi.depend.log.LiveFeedMainMonitor;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.live.ILive;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.log.LiveLogParam;
import com.ss.android.ugc.aweme.live.log.LiveLogParamUtilKt;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Zyy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C921650Zyy {
    public static final C921650Zyy LIZ = new C921650Zyy();
    public static final RenamedLruCache<Long, C920720ZxT> LIZIZ = new RenamedLruCache<>(10);
    public static String LIZJ = "others";
    public static final List<String> LIZLLL = CollectionsKt__CollectionsKt.mutableListOf("homepage_hot-video_head", "homepage_follow-video_head", "homepage_follow-live_cover", "others_homepage-others_photo");

    public final String LIZ() {
        Bundle routeParams;
        InterfaceC1146810fq8 homeRouteAbility = EzHomePage.INSTANCE.getHomeRouteAbility();
        if (homeRouteAbility != null && (routeParams = homeRouteAbility.getRouteParams()) != null && Intrinsics.areEqual(routeParams.getString("tabid"), "homepage_tablive")) {
            String string = routeParams.getString("enter_from");
            if (string == null) {
                string = "others";
            }
            LIZJ = string;
        }
        return LIZJ;
    }

    public final void LIZLLL(C920720ZxT recordParam) {
        Intrinsics.checkNotNullParameter(recordParam, "recordParam");
        LIZIZ.put(Long.valueOf(recordParam.LIZ), recordParam);
    }

    public final void LIZJ(LiveLogParam liveLogParam) {
        ArrayList arrayList;
        ArrayList arrayList2;
        String string;
        Intrinsics.checkNotNullParameter(liveLogParam, "liveLogParam");
        C921660Zyz.LIZ(liveLogParam);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(liveLogParam.LIZ);
        sb.append('-');
        sb.append(liveLogParam.LIZIZ);
        String strRelease = StringBuilderCache.release(sb);
        if (!C1257150ii6.LIZ || !LIZLLL.contains(strRelease)) {
            C2399621Ipx c2399621Ipx = C2399611Ipw.LIZ;
            if (c2399621Ipx.LJIIIIZZ()) {
                arrayList = (ArrayList) LiveOuterService.LLLLLLIL().getLiveSettingValue("live_title_show_log", new ArrayList());
            } else {
                arrayList = (ArrayList) LiveOuterService.LLLLLLIL().LLJJJJ().LIZ("live_title_show_log", new ArrayList());
            }
            if (c2399621Ipx.LJIIIIZZ()) {
                arrayList2 = (ArrayList) LiveOuterService.LLLLLLIL().getLiveSettingValue("live_cover_show_log", new ArrayList());
            } else {
                arrayList2 = (ArrayList) LiveOuterService.LLLLLLIL().LLJJJJ().LIZ("live_cover_show_log", new ArrayList());
            }
            if (arrayList2.contains(strRelease)) {
                liveLogParam.getExtra().put("is_with_cover", ProfileManager.VERSION);
            }
            if (arrayList.contains(strRelease)) {
                liveLogParam.getExtra().put("is_with_title", ProfileManager.VERSION);
            }
        }
        LIZIZ("livesdk_live_show", liveLogParam);
        Long l = liveLogParam.LIZJ;
        if (l != null) {
            string = l.toString();
        } else {
            string = null;
        }
        String str = liveLogParam.LIZLLL;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("enter_from=");
        sb2.append(liveLogParam.LIZ);
        sb2.append(", enter_method=");
        sb2.append(liveLogParam.LIZIZ);
        sb2.append(", action_type=");
        sb2.append(liveLogParam.LJ);
        sb2.append(", request_id=");
        sb2.append(liveLogParam.LJFF);
        LiveFeedMainMonitor.printFeedLog("feed", "live_show", string, str, "", StringBuilderCache.release(sb2));
    }

    public final void LIZIZ(String eventName, LiveLogParam liveLogParam) {
        Room room;
        ILive iLiveLLLFF;
        Map<String, String> mapFilterLiveEvent;
        Map<String, String> map;
        String strLLIIJLIL;
        ILiveOuterService iLiveOuterServiceLLLLLLIL;
        String strLJJLIIJ;
        String strLJJLIIJ2;
        String contentCategory;
        IRoom room2;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(liveLogParam, "liveLogParam");
        Object obj = liveLogParam.LJIIIIZZ;
        if (obj instanceof Aweme) {
            Aweme aweme = (Aweme) obj;
            Room roomLIZ = AwemeUtilsKt.LIZ(aweme);
            if (roomLIZ == null) {
                User author = aweme.getAuthor();
                if (author != null && (room2 = author.getRoom()) != null) {
                    roomLIZ = com.bytedance.android.livesdkapi.util.AwemeUtilsKt.toRoom(room2);
                } else {
                    roomLIZ = null;
                }
            }
            if (Intrinsics.areEqual(liveLogParam.LIZ, "homepage_tablive")) {
                if (roomLIZ != null) {
                    contentCategory = roomLIZ.getContentCategory();
                } else {
                    contentCategory = null;
                }
                liveLogParam.LIZJ("is_similar", contentCategory);
            }
            LiveLogParamUtilKt.LIZ(roomLIZ, liveLogParam);
        } else if (obj instanceof Room) {
            LiveLogParamUtilKt.LIZ((Room) obj, liveLogParam);
        } else if (obj instanceof User) {
            IRoom room3 = ((User) obj).getRoom();
            if (room3 != null) {
                room = com.bytedance.android.livesdkapi.util.AwemeUtilsKt.toRoom(room3);
            } else {
                room = null;
            }
            LiveLogParamUtilKt.LIZ(room, liveLogParam);
        }
        if (Intrinsics.areEqual(liveLogParam.LIZ, "homepage_tablive")) {
            liveLogParam.LIZLLL(LiveOuterService.LLLLLLIL().LLLFFI());
        }
        if (Intrinsics.areEqual(liveLogParam.LIZ, "homepage_tablive") && (iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL()) != null && (strLJJLIIJ = iLiveOuterServiceLLLLLLIL.LJJLIIJ()) != null && strLJJLIIJ.length() != 0) {
            ILiveOuterService iLiveOuterServiceLLLLLLIL2 = LiveOuterService.LLLLLLIL();
            if (iLiveOuterServiceLLLLLLIL2 != null) {
                strLJJLIIJ2 = iLiveOuterServiceLLLLLLIL2.LJJLIIJ();
            } else {
                strLJJLIIJ2 = null;
            }
            liveLogParam.LIZJ("tablive_feed_guide_scene", strLJJLIIJ2);
        }
        if (Intrinsics.areEqual(liveLogParam.LIZ, "homepage_follow")) {
            ILiveOuterService iLiveOuterServiceLLLLLLIL3 = LiveOuterService.LLLLLLIL();
            if (iLiveOuterServiceLLLLLLIL3 != null) {
                strLLIIJLIL = iLiveOuterServiceLLLLLLIL3.LLIIJLIL();
            } else {
                strLLIIJLIL = null;
            }
            liveLogParam.LIZJ("is_follow_dot_live_scene", strLLIIJLIL);
        }
        liveLogParam.LJIIIIZZ = null;
        C921660Zyz.LIZ(liveLogParam);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from_merge", liveLogParam.LIZ);
        eventMapBuilderNewBuilder.appendParam("enter_method", liveLogParam.LIZIZ);
        eventMapBuilderNewBuilder.appendParam("enter_component", liveLogParam.LJI);
        eventMapBuilderNewBuilder.appendParam("action_type", liveLogParam.LJ);
        eventMapBuilderNewBuilder.appendParam("request_id", liveLogParam.LJFF);
        eventMapBuilderNewBuilder.appendParam("room_id", liveLogParam.LIZJ);
        eventMapBuilderNewBuilder.appendParam("anchor_id", liveLogParam.LIZLLL);
        eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) liveLogParam.getExtra());
        eventMapBuilderNewBuilder.appendParam("launch_method", LIZ());
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        PageFinder pageFinderVia = PageFinder.via(ActivityStack.getTopActivity());
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        Map<String, Object> mapCreateReportParams = btmSDK.createReportParams("c0.d0", pageFinderVia);
        if (!(true ^ mapCreateReportParams.isEmpty())) {
            PageFinder pageFinderVia2 = PageFinder.via(ActivityStack.getTopActivity());
            Intrinsics.checkNotNullExpressionValue(pageFinderVia2, "via(...)");
            mapCreateReportParams = btmSDK.createReportParams("a1128.b3295.c0.d0", pageFinderVia2);
        }
        for (Map.Entry<String, Object> entry : mapCreateReportParams.entrySet()) {
            if (entry.getValue() != null) {
                eventMapBuilderNewBuilder.appendParam(entry.getKey(), entry.getValue());
            }
        }
        if (Intrinsics.areEqual(liveLogParam.LIZ, "homepage_follow") && (map = C142S.LIZIZ) != null) {
            for (Map.Entry<String, String> entry2 : map.entrySet()) {
                eventMapBuilderNewBuilder.appendParam(entry2.getKey(), entry2.getValue());
            }
        }
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        ILiveOuterService iLiveOuterServiceLLLLLLIL4 = LiveOuterService.LLLLLLIL();
        if (iLiveOuterServiceLLLLLLIL4 != null && (((iLiveLLLFF = iLiveOuterServiceLLLLLLIL4.LLLFF()) != null && (mapFilterLiveEvent = iLiveLLLFF.filterLiveEvent(eventName, mapBuilder)) != null) || (mapFilterLiveEvent = mapBuilder) != null)) {
            mapBuilder = mapFilterLiveEvent;
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3(eventName, mapBuilder, "com.ss.android.ugc.aweme.live.log.LiveLogUtils", "com.ss.android.ugc.aweme.live.log.LiveLogUtils", "logLiveEvent", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/live/log/LiveLogParam;)V", "0");
    }
}
