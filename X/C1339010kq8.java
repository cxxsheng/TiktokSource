package X;

import X.C1326250kVY;
import X.C135L;
import X.C2252381Cz3;
import android.text.TextUtils;
import com.bytedance.android.btm.api.util.BtmExtKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.param.FollowShotDetailParam;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.initializer.AVServiceProxyImpl;
import com.ss.android.ugc.aweme.metrics.ClickMoreButtonEvent;
import com.ss.android.ugc.aweme.ml.api.ISmartHARService;
import com.ss.android.ugc.aweme.ml.api.SmartHARService;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.mute.api.MuteModeService;
import com.ss.android.ugc.aweme.services.IAVMobService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.IAVMonitorService;
import com.ss.android.ugc.aweme.services.external.IInitTaskService;
import com.ss.android.ugc.aweme.social.camera.service.ISocialCameraFollowShootService;
import com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0kq8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1339010kq8 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ() {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "prop_detail_page");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("aigc_role_entrance_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sticker.prop.utils.StickerMobHelper", "com.ss.android.ugc.aweme.sticker.prop.utils.StickerMobHelper", "mobAIGCRoleEntranceShow", "(Ljava/lang/String;)V", "0");
    }

    public static void LIZLLL(String str, String str2) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("prop_id", str);
        eventMapBuilderNewBuilder.appendParam("enter_from", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_prop_maker_entrance", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sticker.prop.utils.StickerMobHelper", "com.ss.android.ugc.aweme.sticker.prop.utils.StickerMobHelper", "mobClickPropMakerEntranceEvent", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LJIIJ(String str, String str2) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("is_half_screen", 0);
        eventMapBuilderNewBuilder.appendParam("enter_method", str);
        eventMapBuilderNewBuilder.appendParam("enter_from", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("prop_detail_page_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sticker.prop.utils.StickerMobHelper", "com.ss.android.ugc.aweme.sticker.prop.utils.StickerMobHelper", "mobPropDetailPageShow", "(ZLjava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LJIIJJI(long j, String str) {
        IInitTaskService iInitTaskServiceInitService;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("duration", System.currentTimeMillis() - j);
        eventMapBuilderNewBuilder.appendParam("prop_Id", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("tool_performance_prop_detail_show_button", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sticker.prop.utils.StickerMobHelper", "com.ss.android.ugc.aweme.sticker.prop.utils.StickerMobHelper", "mobPropDetailShowButton", "(JLjava/lang/String;)V", "0");
        IExternalService orNull = IExternalService.Companion.getOrNull();
        if (orNull != null && (iInitTaskServiceInitService = orNull.initService()) != null) {
            iInitTaskServiceInitService.avCameraInitManagerInit(0, false, true);
        }
    }

    public static void LJIIL(String str, String str2) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("prop_id", str2);
        eventMapBuilderNewBuilder.appendParam("prop_impr_position", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("prop_switch", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sticker.prop.utils.StickerMobHelper", "com.ss.android.ugc.aweme.sticker.prop.utils.StickerMobHelper", "mobPropSwitch", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LJIIIIZZ(Aweme aweme, int i) {
        String string;
        String stickerIDs;
        String authorUid;
        String groupIdForMob;
        Music music;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "prop_page");
        String requestId = null;
        if (aweme != null && (music = aweme.getMusic()) != null) {
            string = Long.valueOf(music.getId()).toString();
        } else {
            string = null;
        }
        eventMapBuilderNewBuilder.appendParamIfNotNull("music_id", string);
        if (aweme != null) {
            stickerIDs = aweme.getStickerIDs();
        } else {
            stickerIDs = null;
        }
        eventMapBuilderNewBuilder.appendParam("prop_id", stickerIDs);
        if (aweme != null) {
            authorUid = aweme.getAuthorUid();
        } else {
            authorUid = null;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        if (aweme != null) {
            groupIdForMob = aweme.getGroupIdForMob();
        } else {
            groupIdForMob = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", groupIdForMob);
        eventMapBuilderNewBuilder.appendParam("order", i);
        if (aweme != null) {
            requestId = aweme.getRequestId();
        }
        eventMapBuilderNewBuilder.appendParam("request_id", requestId);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("friend_video_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sticker.prop.utils.StickerMobHelper", "com.ss.android.ugc.aweme.sticker.prop.utils.StickerMobHelper", "mobFriendVideoShow", "(Ljava/lang/String;ILcom/ss/android/ugc/aweme/feed/model/Aweme;)V", "0");
    }

    public static void LJIIIZ(NewFaceStickerBean stickerBean, boolean z) {
        Intrinsics.checkNotNullParameter(stickerBean, "stickerBean");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("prop_id", stickerBean.id);
        eventMapBuilderNewBuilder.appendParam("author_id", stickerBean.ownerId);
        eventMapBuilderNewBuilder.appendParam("relation_tag", stickerBean.ownerFollowStatus);
        eventMapBuilderNewBuilder.appendParam("enter_from", "prop_page");
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        if (z) {
            TrackerAttributionWrapper.mobClickHelperOnEventV3("prop_creator_show", mapBuilder, "com.ss.android.ugc.aweme.sticker.prop.utils.StickerMobHelper", "com.ss.android.ugc.aweme.sticker.prop.utils.StickerMobHelper", "mobOwnerCellShowOrClick", "(ZLcom/ss/android/ugc/aweme/sticker/model/NewFaceStickerBean;)V", "0");
        } else {
            TrackerAttributionWrapper.mobClickHelperOnEventV3("click_creator_prop", mapBuilder, "com.ss.android.ugc.aweme.sticker.prop.utils.StickerMobHelper", "com.ss.android.ugc.aweme.sticker.prop.utils.StickerMobHelper", "mobOwnerCellShowOrClick", "(ZLcom/ss/android/ugc/aweme/sticker/model/NewFaceStickerBean;)V", "0");
        }
    }

    public static void LIZIZ(String str, String str2, String str3, String str4) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("prop_id", str);
        eventMapBuilderNewBuilder.appendParam("enter_from", str2);
        eventMapBuilderNewBuilder.appendParam("from_group_id", str3);
        eventMapBuilderNewBuilder.appendParam("landing_page", str4);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_campaign_entrance", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sticker.prop.utils.StickerMobHelper", "com.ss.android.ugc.aweme.sticker.prop.utils.StickerMobHelper", "mobClickCampaignEntranceEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LJFF(String str, Integer num, String str2, FollowShotDetailParam followShotDetailParam) {
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("enter_from", "prop_page");
        eventMapBuilder.appendParam("to_user_id", str);
        eventMapBuilder.appendParam("relation_tag", num);
        eventMapBuilder.appendParamIfNotNull("enter_method", "click_name");
        eventMapBuilder.appendParam("prop_id", str2);
        TrackerAttributionWrapper.LJFF("enter_personal_detail", eventMapBuilder.builder(), C1336170klY.LIZIZ(followShotDetailParam, "enter_personal_detail"), "com.ss.android.ugc.aweme.sticker.prop.utils.StickerMobHelper", "com.ss.android.ugc.aweme.sticker.prop.utils.StickerMobHelper", "mobEnterPersonalDetail", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Lcom/ss/android/ugc/aweme/common/param/FollowShotDetailParam;)V");
    }

    public static void LJII(Integer num, String str, String str2, FollowShotDetailParam followShotDetailParam) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("is_prop_creator", num);
        eventMapBuilderNewBuilder.appendParam("previous_page", str);
        eventMapBuilderNewBuilder.appendParam("enter_from", "prop_detail");
        eventMapBuilderNewBuilder.appendParam("prop_id", str2);
        TrackerAttributionWrapper.LJFF("follow", eventMapBuilderNewBuilder.builder(), C1336170klY.LIZIZ(followShotDetailParam, "follow"), "com.ss.android.ugc.aweme.sticker.prop.utils.StickerMobHelper", "com.ss.android.ugc.aweme.sticker.prop.utils.StickerMobHelper", "mobFollow", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ss/android/ugc/aweme/common/param/FollowShotDetailParam;)V");
    }

    public static void LJIILL(String str, String str2, String str3, String str4, String str5) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("prop_id", str);
        eventMapBuilderNewBuilder.appendParam("enter_from", str2);
        eventMapBuilderNewBuilder.appendParam("duration", str3);
        eventMapBuilderNewBuilder.appendParam("group_id", str4);
        eventMapBuilderNewBuilder.appendParam("log_pb", str5);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("stay_time", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sticker.prop.utils.StickerMobHelper", "com.ss.android.ugc.aweme.sticker.prop.utils.StickerMobHelper", "mobStayTimeEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LJ(String str, String str2, Aweme aweme, Boolean bool, String str3) {
        String aid;
        String requestId;
        String string;
        Music music;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        String authorUid = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        if (aweme != null) {
            requestId = aweme.getRequestId();
        } else {
            requestId = null;
        }
        eventMapBuilderNewBuilder.appendParam("request_id", requestId);
        if (aweme != null && (music = aweme.getMusic()) != null) {
            string = Long.valueOf(music.getId()).toString();
        } else {
            string = null;
        }
        eventMapBuilderNewBuilder.appendParamIfNotNull("music_id", string);
        eventMapBuilderNewBuilder.appendParam("prop_id", str2);
        if (aweme != null) {
            authorUid = aweme.getAuthorUid();
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        eventMapBuilderNewBuilder.appendParam("is_half_screen", C098S.LIZIZ(bool) ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("mv_type", str3);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("detail_page_client_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sticker.prop.utils.StickerMobHelper", "com.ss.android.ugc.aweme.sticker.prop.utils.StickerMobHelper", "mobDetailPageClientShow", "(Ljava/lang/String;Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/Boolean;Ljava/lang/String;)V", "0");
    }

    public static void LJIILIIL(int i, long j, String type, String str, String str2) {
        IAVMonitorService iAVMonitorServiceMonitorService;
        IAVMobService iAVMobServiceProvideMobService;
        Intrinsics.checkNotNullParameter(type, "type");
        IExternalService orNull = IExternalService.Companion.getOrNull();
        if (orNull != null && (iAVMonitorServiceMonitorService = orNull.monitorService()) != null && (iAVMobServiceProvideMobService = iAVMonitorServiceMonitorService.provideMobService()) != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("resource_type", type);
            if (str == null) {
                str = GeckoXAdapter.INVALID_BUCKET_ID;
            }
            eventMapBuilderNewBuilder.appendParam("resource_id", str);
            eventMapBuilderNewBuilder.appendParam("duration", j);
            eventMapBuilderNewBuilder.appendParam("status", i);
            eventMapBuilderNewBuilder.appendParamIfNotNull("error_msg", str2);
            iAVMobServiceProvideMobService.onEventV3("tool_performance_resource_download", eventMapBuilderNewBuilder.builder());
        }
    }

    public static void LIZJ(String enterFrom, String str, String str2, String awemeId, String str3, boolean z, String str4, String str5) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        ClickMoreButtonEvent clickMoreButtonEvent = new ClickMoreButtonEvent();
        clickMoreButtonEvent.LIZJ = enterFrom;
        clickMoreButtonEvent.LJJLIIIJILLIZJL = "prop_page";
        clickMoreButtonEvent.LJJL = str;
        clickMoreButtonEvent.LJJLIIIJ = str2;
        clickMoreButtonEvent.LJJIIJZLJL = awemeId;
        clickMoreButtonEvent.LJJLIIIJL = str3;
        clickMoreButtonEvent.LJJLI = 1009;
        clickMoreButtonEvent.LJJLIIIIJ = Boolean.valueOf(z);
        clickMoreButtonEvent.LJJLIIJ = str4;
        clickMoreButtonEvent.LJJLIL = str5;
        clickMoreButtonEvent.post();
    }

    public static void LJI(String eventName, String str, String str2, String str3, String str4, String str5, String str6, Boolean bool, String str7, FollowShotDetailParam followShotDetailParam) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParam("prop_id", str2);
        eventMapBuilderNewBuilder.appendParam("from_group_id", str3);
        eventMapBuilderNewBuilder.appendParam("group_id", str3);
        eventMapBuilderNewBuilder.appendParam("author_id", str4);
        eventMapBuilderNewBuilder.appendParam("previous_page", str5);
        eventMapBuilderNewBuilder.appendParam("previous_prop_id", str6);
        eventMapBuilderNewBuilder.appendParam("is_half_screen", C098S.LIZIZ(bool) ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("aigc_type", str7);
        TrackerAttributionWrapper.LJFF(eventName, eventMapBuilderNewBuilder.builder(), C1336170klY.LIZIZ(followShotDetailParam, eventName), "com.ss.android.ugc.aweme.sticker.prop.utils.StickerMobHelper", "com.ss.android.ugc.aweme.sticker.prop.utils.StickerMobHelper", "mobFavouriteEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Lcom/ss/android/ugc/aweme/common/param/FollowShotDetailParam;)V");
    }

    public static void LJIILLIIL(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, int i, boolean z) {
        String str11;
        if (!TextUtils.equals(str, "prop_creator_push") && TextUtils.isEmpty(str2)) {
            return;
        }
        String strLJI = C1338580kpR.LJI(str, str4, str9);
        if (z) {
            str11 = "click_photo_template_anchor";
        } else {
            str11 = "click_prop_publish";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", strLJI);
        eventMapBuilderNewBuilder.appendParam("enter_method", str11);
        eventMapBuilderNewBuilder.appendParam("original_prop_id", str6);
        eventMapBuilderNewBuilder.appendParam("prop_id", str5);
        eventMapBuilderNewBuilder.appendParam("is_sticker_aigc", i);
        eventMapBuilderNewBuilder.appendParam("previous_prop_id", (String) null);
        eventMapBuilderNewBuilder.appendParam("log_pb", str7);
        C1326250kVY.LIZIZ(str2, eventMapBuilderNewBuilder);
        C1326250kVY.LIZ("enter_prop_detail", str3, eventMapBuilderNewBuilder);
        if (str10 != null && str10.length() != 0) {
            try {
                for (Map.Entry<String, Object> entry : BtmExtKt.toMap(new JSONObject(str10)).entrySet()) {
                    String key = entry.getKey();
                    Object value = entry.getValue();
                    if (value instanceof String) {
                        eventMapBuilderNewBuilder.appendParam(key, (String) value);
                    } else {
                        eventMapBuilderNewBuilder.appendParam(key, value);
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.pro10.ut.sti19", "apcomp", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        if (str8 == null) {
            str8 = "";
        }
        eventMapBuilderNewBuilder.appendParam("search_params", str8);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_prop_detail", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sticker.prop.utils.StickerMobHelper", "com.ss.android.ugc.aweme.sticker.prop.utils.StickerMobHelper", "mobEnterPropDetailEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;II)V", "0");
    }

    public static void LJIILJJIL(final EventMapBuilder builder, String str, String str2, String str3, String str4, String str5, String str6, String str7, Boolean bool, String str8, String str9, Long l, String str10, String str11, Integer num, String str12, String str13, String str14, String str15, String str16, String str17, String str18, HashMap map, String str19, Integer num2, Integer num3, Integer num4, int i) {
        final Integer num5 = num4;
        final Integer num6 = num3;
        final Integer num7 = num2;
        final String str20 = str19;
        final HashMap map2 = map;
        final String str21 = str15;
        final String str22 = str14;
        final String str23 = str13;
        final String str24 = str12;
        final Integer num8 = num;
        final String str25 = str8;
        final String str26 = str18;
        final String str27 = str7;
        final String str28 = str11;
        final Boolean bool2 = bool;
        final String str29 = str4;
        final String str30 = str3;
        final Long l2 = l;
        final String str31 = str5;
        final String str32 = str10;
        final String str33 = str6;
        final String str34 = str17;
        String str35 = str16;
        final String str36 = str2;
        final String str37 = str9;
        final String str38 = str;
        if ((i & 2) != 0) {
            str38 = null;
        }
        if ((i & 4) != 0) {
            str36 = null;
        }
        if ((i & 8) != 0) {
            str30 = null;
        }
        if ((i & 16) != 0) {
            str29 = null;
        }
        if ((i & 32) != 0) {
            str31 = null;
        }
        if ((i & 64) != 0) {
            str33 = null;
        }
        if ((i & 128) != 0) {
            str27 = null;
        }
        if ((i & 256) != 0) {
            bool2 = null;
        }
        if ((i & 512) != 0) {
            str25 = null;
        }
        if ((i & 1024) != 0) {
            str37 = null;
        }
        if ((i & 2048) != 0) {
            l2 = null;
        }
        if ((i & 4096) != 0) {
            str32 = null;
        }
        if ((i & 8192) != 0) {
            str28 = null;
        }
        if ((i & 16384) != 0) {
            num8 = null;
        }
        if ((32768 & i) != 0) {
            str24 = null;
        }
        if ((65536 & i) != 0) {
            str23 = null;
        }
        if ((131072 & i) != 0) {
            str22 = null;
        }
        if ((262144 & i) != 0) {
            str21 = null;
        }
        if ((524288 & i) != 0) {
            str35 = null;
        }
        if ((1048576 & i) != 0) {
            str34 = null;
        }
        if ((2097152 & i) != 0) {
            str26 = null;
        }
        if ((4194304 & i) != 0) {
            map2 = null;
        }
        if ((8388608 & i) != 0) {
            str20 = null;
        }
        if ((16777216 & i) != 0) {
            num7 = null;
        }
        if ((33554432 & i) != 0) {
            num6 = null;
        }
        if ((i & 67108864) != 0) {
            num5 = null;
        }
        final Map map3 = null;
        Intrinsics.checkNotNullParameter(builder, "builder");
        IExternalService.Companion companion = IExternalService.Companion;
        companion.asyncSpi(null).execute(new Function1<IExternalService, Unit>() { // from class: com.ss.android.ugc.aweme.sticker.prop.utils.StickerMobHelper$mobShootWayEvent$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(IExternalService iExternalService) {
                String string;
                IExternalService execute = iExternalService;
                Intrinsics.checkNotNullParameter(execute, "$this$execute");
                IAVMobService iAVMobServiceProvideMobService = execute.monitorService().provideMobService();
                EventMapBuilder eventMapBuilder = builder;
                eventMapBuilder.appendParam("creation_id", str38);
                C1326250kVY.LIZIZ(str24, eventMapBuilder);
                C1326250kVY.LIZ("shoot", str23, eventMapBuilder);
                eventMapBuilder.appendParam("shoot_way", str36);
                eventMapBuilder.appendParam("prop_id", str30);
                eventMapBuilder.appendParam("original_prop_id", str29);
                eventMapBuilder.appendParam("group_id", str31);
                eventMapBuilder.appendParam("from_group_id", str33);
                eventMapBuilder.appendParam("last_group_id", str31);
                eventMapBuilder.appendParam("log_pb", str27);
                eventMapBuilder.appendParam("is_ui_shoot", bool2);
                eventMapBuilder.appendParam("enter_from", str25);
                eventMapBuilder.appendParam("enter_method", str37);
                eventMapBuilder.appendParam("time_elapsed_since_launch_app", l2);
                eventMapBuilder.appendParam("previous_page", str32);
                eventMapBuilder.appendParam("shoot_previous_page", str28);
                eventMapBuilder.appendParam("publish_cnt", num8);
                eventMapBuilder.appendParam("template_type", str22);
                eventMapBuilder.appendParam("publish_reason", str34);
                eventMapBuilder.appendParam("flash_mob_title", str26);
                eventMapBuilder.appendParam("flash_mob_id", str20);
                eventMapBuilder.appendParam((HashMap<? extends String, ? extends String>) map2);
                Map<String, String> map4 = map3;
                if (map4 != null) {
                    eventMapBuilder.appendParam(map4);
                }
                String str39 = str22;
                String str40 = str36;
                if (Intrinsics.areEqual("prop_card", str39)) {
                    eventMapBuilder.appendParam("is_default_prop", 0);
                    eventMapBuilder.appendParam("prop_selected_from", "prop_card");
                }
                if (TextUtils.equals(str40, "prop_page")) {
                    eventMapBuilder.appendParam("is_silence_mode", String.valueOf(MuteModeService.LIZIZ.LIZIZ() ? 1 : 0));
                }
                eventMapBuilder.appendParam("prop_req_id", str21);
                SmartHARService.Companion.getClass();
                ISmartHARService iSmartHARService = C135L.LIZ;
                if (iSmartHARService.enable()) {
                    iSmartHARService.triggerSmartHarPredict("tools");
                    eventMapBuilder.appendParam("har_record", String.valueOf(iSmartHARService.getLastStatus()));
                    List<Integer> lastRangeStatus = iSmartHARService.getLastRangeStatus(3, true);
                    if (lastRangeStatus == null || (string = lastRangeStatus.toString()) == null) {
                        string = "";
                    }
                    eventMapBuilder.appendParam("har_record_list", string);
                }
                eventMapBuilder.appendParam("login_status", AccountProxyService.userService().isLogin() ? 1 : 0);
                eventMapBuilder.appendParam("is_sticker_aigc", num6);
                eventMapBuilder.appendParam("effect_provider", num7);
                eventMapBuilder.appendParam("is_text_to_photo", num5);
                eventMapBuilder.appendParam(AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).getShootMobService().getShootCommonParams());
                String str41 = str33;
                ISocialCameraFollowShootService iSocialCameraFollowShootServiceLJ = C2252381Cz3.LIZIZ.LJ();
                Intrinsics.checkNotNull(eventMapBuilder);
                iSocialCameraFollowShootServiceLJ.LJII(eventMapBuilder, str41, true);
                iAVMobServiceProvideMobService.onEventV3("shoot", eventMapBuilder.builder());
                return Unit.INSTANCE;
            }
        });
        if (str35 != null) {
            IAVMobService iAVMobServiceProvideMobService = IExternalService.Companion.getOrDefault$default(companion, null, 1, null).monitorService().provideMobService();
            builder.appendParam("search_params", str35);
            iAVMobServiceProvideMobService.onEventV3("prop_shoot", builder.builder());
        }
    }
}
