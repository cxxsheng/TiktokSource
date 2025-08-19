package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dtv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1072280dtv {
    public static final void LJ(Integer num, String enterFrom, String enterMethod) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("online_friend_num_show", (Map<String, String>) MapsKt__MapsKt.mapOf(TuplesKt.to("enter_from", enterFrom), TuplesKt.to("enter_method", enterMethod), TuplesKt.to("online_friend_num", "" + num)), "com.ss.android.ugc.aweme.feed.long_press_panel.utils.LongPressPanelTrackerKt", "com.ss.android.ugc.aweme.feed.long_press_panel.utils.LongPressPanelTrackerKt", "trackPanelFriendActiveStatus", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", ProfileManager.VERSION);
    }

    public static final void LIZ(LongPressPanelParams longPressPanelParams, boolean z, long j) {
        String aid;
        String authorUid;
        Intrinsics.checkNotNullParameter(longPressPanelParams, "longPressPanelParams");
        String str = "click_fade";
        Aweme aweme = longPressPanelParams.getAweme();
        if (aweme != null && aweme.isLive()) {
            return;
        }
        String str2 = longPressPanelParams.g;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", longPressPanelParams.b);
        if (!Intrinsics.areEqual(str2, "")) {
            str = str2;
        }
        eventMapBuilderNewBuilder.appendParam("enter_method", str);
        eventMapBuilderNewBuilder.appendParam("has_scrolled", z ? 1 : 0);
        Aweme aweme2 = longPressPanelParams.getAweme();
        String requestId = null;
        if (aweme2 != null) {
            aid = aweme2.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        Aweme aweme3 = longPressPanelParams.getAweme();
        if (aweme3 != null) {
            authorUid = aweme3.getAuthorUid();
        } else {
            authorUid = null;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        C882420Ycn c882420Ycn = C1972707hK.LIZ;
        Aweme aweme4 = longPressPanelParams.getAweme();
        if (aweme4 != null) {
            requestId = aweme4.getRequestId();
        }
        eventMapBuilderNewBuilder.appendParam("log_pb", c882420Ycn.LIZIZ(requestId));
        eventMapBuilderNewBuilder.appendParam("duration", System.currentTimeMillis() - j);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("exit_trans_layer", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.long_press_panel.utils.LongPressPanelTrackerKt", "com.ss.android.ugc.aweme.feed.long_press_panel.utils.LongPressPanelTrackerKt", "trackExitPanelWithoutAction", "(Lcom/ss/android/ugc/aweme/feed/long_press_panel/model/LongPressPanelParams;Ljava/lang/String;ZJ)V", ProfileManager.VERSION);
    }

    public static final void LIZJ(LongPressPanelParams params, String itemName, boolean z, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(itemName, "itemName");
        Aweme aweme = params.getAweme();
        if (aweme == null || itemName.length() == 0) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", params.b);
        eventMapBuilderNewBuilder.appendParam("group_id", aweme.getAid());
        eventMapBuilderNewBuilder.appendParam("author_id", aweme.getAuthorUid());
        eventMapBuilderNewBuilder.appendParam("function_name", itemName);
        eventMapBuilderNewBuilder.appendParam("firstscreen_if_show", ObjectExtKt.toInt(z));
        eventMapBuilderNewBuilder.appendParam("schema_type", params.y.getExtras().getInt("schema_type"));
        Map<String, ? extends Object> map2 = params.f9889J;
        if (map2 != null) {
            for (Map.Entry<String, ? extends Object> entry : map2.entrySet()) {
                eventMapBuilderNewBuilder.appendParam(entry.getKey(), entry.getValue());
            }
        }
        if (map != null) {
            eventMapBuilderNewBuilder.appendParam(map);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("trans_layer_function_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.long_press_panel.utils.LongPressPanelTrackerKt", "com.ss.android.ugc.aweme.feed.long_press_panel.utils.LongPressPanelTrackerKt", "trackLongPressPanelItemShow", "(Lcom/ss/android/ugc/aweme/feed/long_press_panel/model/LongPressPanelParams;Ljava/lang/String;ZLjava/util/Map;)V", ProfileManager.VERSION);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZIZ(LongPressPanelParams params, String itemName, String str, Map map, Boolean bool, int i) {
        String str2;
        if ((i & 4) != 0) {
            str = null;
        }
        if ((i & 8) != 0) {
            map = null;
        }
        if ((i & 16) != 0) {
            bool = null;
        }
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(itemName, "itemName");
        Aweme aweme = params.getAweme();
        if (aweme != null) {
            boolean zContains = ((Set) params.U.getValue()).contains(itemName);
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", params.b);
            eventMapBuilderNewBuilder.appendParam("group_id", aweme.getAid());
            eventMapBuilderNewBuilder.appendParam("author_id", aweme.getAuthorUid());
            eventMapBuilderNewBuilder.appendParam("function_name", itemName);
            eventMapBuilderNewBuilder.appendParam("firstscreen_if_show", ObjectExtKt.toInt(zContains));
            eventMapBuilderNewBuilder.appendParam("schema_type", params.y.getExtras().getInt("schema_type"));
            if (LoaderUtil.INSTANCE.isNotNullOrEmpty(str)) {
                eventMapBuilderNewBuilder.appendParam("click_position", str);
            }
            Map<String, ? extends Object> map2 = params.f9889J;
            if (map2 != null) {
                for (Map.Entry<String, ? extends Object> entry : map2.entrySet()) {
                    eventMapBuilderNewBuilder.appendParam(entry.getKey(), entry.getValue());
                }
            }
            if (map != null) {
                eventMapBuilderNewBuilder.appendParam((Map<? extends String, ? extends String>) map);
            }
            if (bool != null) {
                if (bool.booleanValue()) {
                    str2 = "on";
                } else {
                    str2 = "off";
                }
                eventMapBuilderNewBuilder.appendParam("to_status", str2);
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("trans_layer_function_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.long_press_panel.utils.LongPressPanelTrackerKt", "com.ss.android.ugc.aweme.feed.long_press_panel.utils.LongPressPanelTrackerKt", "trackLongPressPanelItemClick", "(Lcom/ss/android/ugc/aweme/feed/long_press_panel/model/LongPressPanelParams;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/Boolean;)V", ProfileManager.VERSION);
        }
    }

    public static final void LIZLLL(int i, Aweme aweme, String enterFrom, String enterMethod, boolean z, boolean z2) {
        String authorUid;
        String aid;
        Object obj;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Pair[] pairArr = new Pair[7];
        pairArr[0] = TuplesKt.to("enter_from", enterFrom);
        if (aweme == null || (authorUid = aweme.getAuthorUid()) == null) {
            authorUid = "";
        }
        pairArr[1] = TuplesKt.to("author_id", authorUid);
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        pairArr[2] = TuplesKt.to("group_id", aid);
        String str = ProfileManager.VERSION;
        if (!z) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        pairArr[3] = TuplesKt.to("is_diary", obj);
        pairArr[4] = TuplesKt.to("friend_num", "" + i);
        if (!z2) {
            str = "0";
        }
        pairArr[5] = TuplesKt.to("is_more", str);
        pairArr[6] = TuplesKt.to("enter_method", enterMethod);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("long_press_content_show", (Map<String, String>) MapsKt__MapsKt.mapOf(pairArr), "com.ss.android.ugc.aweme.feed.long_press_panel.utils.LongPressPanelTrackerKt", "com.ss.android.ugc.aweme.feed.long_press_panel.utils.LongPressPanelTrackerKt", "trackPanelContentShow", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;ZIZLjava/lang/String;)V", ProfileManager.VERSION);
    }
}
