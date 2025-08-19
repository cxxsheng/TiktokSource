package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.metrics.FollowUserEvent;
import com.ss.android.ugc.aweme.metrics.MobClickHelperV3$TrickEvent;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialnotice.bean.CommentNotice;
import com.ss.android.ugc.aweme.socialnotice.listener.INoticeMobParams;
import java.util.List;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Cil, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2242281Cil {
    public static String LIZ = "";
    public static String LIZIZ = "";

    @JvmStatic
    public static final void LJII(String str) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "message");
        eventMapBuilderNewBuilder.appendParam("label_type", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("show_label", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.socialnotice.utils.NotificationStatisticsKt", "com.ss.android.ugc.aweme.socialnotice.utils.NotificationStatisticsKt", "sendLabelTextEvent", "(Ljava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
    }

    public static void LIZ(EventMapBuilder eventMapBuilder, BaseNotice baseNotice) {
        Aweme aweme;
        C14GB c14gbLIZ = C2240821CgP.LIZ(baseNotice);
        if (c14gbLIZ != null && (aweme = c14gbLIZ.getAweme()) != null) {
            eventMapBuilder.appendParam("aweme_type", String.valueOf(aweme.getAwemeType()));
            eventMapBuilder.appendParam("media_type", String.valueOf(aweme.mediaType));
        }
    }

    public static void LIZIZ(EventMapBuilder eventMapBuilder, BaseNotice baseNotice) {
        CommentNotice commentNotice;
        if (baseNotice != null && (commentNotice = baseNotice.getCommentNotice()) != null) {
            eventMapBuilder.appendParam("account_type", C2241731Chs.LJ(baseNotice));
            List<User> users = commentNotice.getUsers();
            if (users != null && !users.isEmpty()) {
                eventMapBuilder.appendParam("gather_type", C2242311Cio.LJ(baseNotice));
            }
        }
    }

    public static void LIZLLL(String str, String str2) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("action_type", str);
        eventMapBuilderNewBuilder.appendParam("enter_method", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("personal_homepage_notification_page_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.socialnotice.utils.NotificationStatisticsKt", "com.ss.android.ugc.aweme.socialnotice.utils.NotificationStatisticsKt", "mobNotificationPageShow", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    @JvmStatic
    public static final void LJ(BaseNotice baseNotice, INoticeMobParams iNoticeMobParams) {
        String strLJ;
        Map<String, String> map;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        LIZIZ(eventMapBuilderNewBuilder, baseNotice);
        LIZ(eventMapBuilderNewBuilder, baseNotice);
        C1069970dqC.LIZ(eventMapBuilderNewBuilder, baseNotice, "message_restore_notice");
        Integer numValueOf = null;
        if (baseNotice != null) {
            strLJ = C2241731Chs.LJ(baseNotice);
        } else {
            strLJ = null;
        }
        eventMapBuilderNewBuilder.appendParam("account_type", strLJ);
        eventMapBuilderNewBuilder.appendParamIfNotNull("pic_from_source", C2241731Chs.LJII(baseNotice));
        if (iNoticeMobParams != null) {
            map = iNoticeMobParams.toMap();
        } else {
            map = null;
        }
        eventMapBuilderNewBuilder.appendParam(map);
        if (TextUtils.equals(LIZ, "personal_homepage_notification_page")) {
            eventMapBuilderNewBuilder.appendParam("enter_from", LIZ);
            eventMapBuilderNewBuilder.appendParam("previous_page", LIZIZ);
            if (baseNotice != null) {
                numValueOf = Integer.valueOf(baseNotice.getType());
            }
            eventMapBuilderNewBuilder.appendParam("notice_type", numValueOf);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("personal_message_restore_notice", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.socialnotice.utils.NotificationStatisticsKt", "com.ss.android.ugc.aweme.socialnotice.utils.NotificationStatisticsKt", "sendAcceptNotice", "(Lcom/ss/android/ugc/aweme/socialnotice/bean/BaseNotice;Lcom/ss/android/ugc/aweme/socialnotice/listener/INoticeMobParams;)V", ProfileManager.VERSION);
            return;
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("message_restore_notice", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.socialnotice.utils.NotificationStatisticsKt", "com.ss.android.ugc.aweme.socialnotice.utils.NotificationStatisticsKt", "sendAcceptNotice", "(Lcom/ss/android/ugc/aweme/socialnotice/bean/BaseNotice;Lcom/ss/android/ugc/aweme/socialnotice/listener/INoticeMobParams;)V", ProfileManager.VERSION);
    }

    @JvmStatic
    public static final void LIZJ(int i, User user, String str) {
        String str2;
        if (i != 0) {
            FollowUserEvent followUserEvent = new FollowUserEvent("follow");
            followUserEvent.LIZJ = "message";
            followUserEvent.LJJLI = "message_label";
            String uid = user.getUid();
            followUserEvent.LJJJLL = uid;
            followUserEvent.LLFII = uid;
            if (user.getFollowerStatus() == 1) {
                str2 = "mutual";
            } else {
                str2 = "single";
            }
            followUserEvent.LJJZ = str2;
            followUserEvent.LJLZ = str;
            followUserEvent.post();
            return;
        }
        FollowUserEvent followUserEvent2 = new FollowUserEvent("follow_cancel");
        followUserEvent2.LIZJ = "message";
        followUserEvent2.LJJLI = "message_label";
        String uid2 = user.getUid();
        followUserEvent2.LJJJLL = uid2;
        followUserEvent2.LLFII = uid2;
        followUserEvent2.post();
    }

    @JvmStatic
    public static final void LJIIIIZZ(BaseNotice baseNotice, String str, String str2, INoticeMobParams iNoticeMobParams) {
        String strLJ;
        Map<String, String> map;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        LIZ(eventMapBuilderNewBuilder, baseNotice);
        if (Intrinsics.areEqual(str, "confirm")) {
            eventMapBuilderNewBuilder.appendParam("type", str2);
        }
        LIZIZ(eventMapBuilderNewBuilder, baseNotice);
        C1069970dqC.LIZ(eventMapBuilderNewBuilder, baseNotice, "message_stop_notice");
        eventMapBuilderNewBuilder.appendParam("enter_from", "message");
        eventMapBuilderNewBuilder.appendParam("event_type", str);
        Integer numValueOf = null;
        if (baseNotice != null) {
            strLJ = C2241731Chs.LJ(baseNotice);
        } else {
            strLJ = null;
        }
        eventMapBuilderNewBuilder.appendParam("account_type", strLJ);
        eventMapBuilderNewBuilder.appendParamIfNotNull("pic_from_source", C2241731Chs.LJII(baseNotice));
        if (iNoticeMobParams != null) {
            map = iNoticeMobParams.toMap();
        } else {
            map = null;
        }
        eventMapBuilderNewBuilder.appendParam(map);
        if (TextUtils.equals(LIZ, "personal_homepage_notification_page")) {
            eventMapBuilderNewBuilder.appendParam("enter_from", LIZ);
            eventMapBuilderNewBuilder.appendParam("previous_page", LIZIZ);
            if (baseNotice != null) {
                numValueOf = Integer.valueOf(baseNotice.getType());
            }
            eventMapBuilderNewBuilder.appendParam("notice_type", numValueOf);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("personal_message_stop_notice", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.socialnotice.utils.NotificationStatisticsKt", "com.ss.android.ugc.aweme.socialnotice.utils.NotificationStatisticsKt", "sendStopNotice", "(Lcom/ss/android/ugc/aweme/socialnotice/bean/BaseNotice;Ljava/lang/String;Ljava/lang/String;Lcom/ss/android/ugc/aweme/socialnotice/listener/INoticeMobParams;)V", ProfileManager.VERSION);
            return;
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("message_stop_notice", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.socialnotice.utils.NotificationStatisticsKt", "com.ss.android.ugc.aweme.socialnotice.utils.NotificationStatisticsKt", "sendStopNotice", "(Lcom/ss/android/ugc/aweme/socialnotice/bean/BaseNotice;Ljava/lang/String;Ljava/lang/String;Lcom/ss/android/ugc/aweme/socialnotice/listener/INoticeMobParams;)V", ProfileManager.VERSION);
    }

    @JvmStatic
    public static final void LJI(String str, String str2, User user, String str3, Integer num) {
        String str4;
        FollowUserEvent followUserEvent = new FollowUserEvent(str);
        String str5 = "";
        if (str2 == null) {
            str2 = "";
        }
        followUserEvent.LIZJ = str2;
        followUserEvent.LJJLI = "homepage_cell";
        String uid = user.getUid();
        followUserEvent.LJJJLL = uid;
        followUserEvent.LLFII = uid;
        followUserEvent.LJJJJZI = str3;
        followUserEvent.LJJLJ = "card";
        followUserEvent.LJJLL = RelationService.INSTANCE.recommendService().LJIIIIZZ(user);
        followUserEvent.LJLILLLLZI = C1972707hK.LIZ.LIZIZ("");
        if (Intrinsics.areEqual(str, "follow_cancel")) {
            if (user.getFollowStatus() == 2) {
                str4 = "be_followed";
            } else {
                str4 = "unfollow";
            }
            followUserEvent.LJJZ = str4;
        } else if (Intrinsics.areEqual(str, "follow")) {
            if (num != null) {
                int iIntValue = num.intValue();
                if (iIntValue != 1) {
                    if (iIntValue == 2) {
                        str5 = "mutual";
                    }
                } else {
                    str5 = "single";
                }
            }
            followUserEvent.LJJZ = str5;
            if (TextUtils.equals(null, "follow_card")) {
                followUserEvent.LLF = 1;
            }
        }
        if (!TextUtils.isEmpty(null)) {
            followUserEvent.LJLZ = null;
        }
        followUserEvent.post();
    }

    public static void LJFF(int i, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i2) {
        String str9;
        String str10 = "";
        if ((i2 & 16) != 0) {
            str4 = "";
        }
        if ((i2 & 32) != 0) {
            str5 = "";
        }
        if ((i2 & 64) != 0) {
            str6 = "";
        }
        if ((i2 & 128) != 0) {
            str7 = "";
        }
        if ((i2 & 256) != 0) {
            str8 = null;
        }
        if (i != 1) {
            if (i != 2) {
                str9 = "";
            } else {
                str9 = "follow_approve";
            }
        } else {
            str9 = "follow_refuse";
        }
        MobClickHelperV3$TrickEvent mobClickHelperV3$TrickEvent = new MobClickHelperV3$TrickEvent(str9);
        C8398039t c8398039t = InterfaceC1992507kW.LIZ;
        mobClickHelperV3$TrickEvent.LJ("enter_from", str, c8398039t);
        mobClickHelperV3$TrickEvent.LJ("message_fans_from", str6, c8398039t);
        mobClickHelperV3$TrickEvent.LJ("message_fans_from_pre", str7, c8398039t);
        mobClickHelperV3$TrickEvent.LJ("to_user_id", str2, c8398039t);
        mobClickHelperV3$TrickEvent.LJ("previous_page", str3, c8398039t);
        if (str8 != null) {
            str10 = str8;
        }
        mobClickHelperV3$TrickEvent.LJ("enter_method", str10, c8398039t);
        if (!TextUtils.isEmpty(str4)) {
            mobClickHelperV3$TrickEvent.LIZLLL("gd_label", str4);
        }
        if (!TextUtils.isEmpty(str5)) {
            mobClickHelperV3$TrickEvent.LIZLLL("push_id", str5);
        }
        mobClickHelperV3$TrickEvent.post();
    }
}
