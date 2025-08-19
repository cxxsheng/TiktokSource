package X;

import android.os.Build;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.closefriends.blur.GaussianBlurManager;
import com.ss.android.ugc.aweme.closefriends.doublecamera.controller.DoubleCameraController;
import com.ss.android.ugc.aweme.closefriends.relation.sk2.CloseFriendsRelationService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.service.IExternalConversationService;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mUO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1402410mUO {
    public static final /* synthetic */ int LIZ = 0;

    public static String LJ() {
        if (Build.VERSION.SDK_INT >= 33) {
            if (C1404840mYJ.LIZLLL("android.permission.READ_MEDIA_IMAGES")) {
                return ProfileManager.VERSION;
            }
            return "0";
        }
        if (C1404840mYJ.LIZLLL("android.permission.READ_EXTERNAL_STORAGE")) {
            return ProfileManager.VERSION;
        }
        return "0";
    }

    public static void LJIILJJIL() {
        TrackerAttributionWrapper.mobClickHelperOnEventV3("close_friends_moment_widget_click", EventMapBuilder.newBuilder().builder(), "com.ss.android.ugc.aweme.closefriends.moment.monitor.MomentBusinessMonitor", "com.ss.android.ugc.aweme.closefriends.moment.monitor.MomentBusinessMonitor", "sendShowWidgetGuideMob", "()V", "0");
    }

    public static int LIZIZ(C1402430mUQ c1402430mUQ) {
        if (c1402430mUQ == null || !c1402430mUQ.LJII()) {
            return 0;
        }
        Map<String, C963800b4x> map = DoubleCameraController.LIZIZ;
        return C1400980mS5.LIZ(DoubleCameraController.LIZJ(c1402430mUQ.LIZJ(), "_moment_feed"));
    }

    public static String LIZ(String str) {
        Integer numValueOf;
        if (str == null) {
            return "";
        }
        if (Intrinsics.areEqual(str, AccountProxyService.userService().getCurUserId())) {
            return "myself";
        }
        C382480EsN c382480EsNLJFF = CloseFriendsRelationService.LIZIZ.LJFF(str);
        if (c382480EsNLJFF != null && (numValueOf = Integer.valueOf(c382480EsNLJFF.LIZJ)) != null) {
            if (numValueOf.intValue() == 1) {
                return "one_way_close_friends";
            }
            if (numValueOf.intValue() == 3) {
                return "both_way_close_friends";
            }
            return "only_friends";
        }
        return "only_friends";
    }

    public static String LIZJ(Aweme aweme) {
        if (aweme == null) {
            return "";
        }
        PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
        if (privacyPermissionService.LJJIJIIJIL(aweme)) {
            return "mate";
        }
        if (privacyPermissionService.LJIIJJI(aweme)) {
            return "friends";
        }
        if (!privacyPermissionService.LJJIJIL(aweme)) {
            return "";
        }
        return "close_friends";
    }

    public static String LIZLLL(Aweme aweme) {
        if (aweme == null) {
            return "";
        }
        PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
        if (privacyPermissionService.LJJIJIIJIL(aweme)) {
            return "mate";
        }
        if (privacyPermissionService.LJIIJJI(aweme)) {
            return "friends";
        }
        if (!privacyPermissionService.LJJIJIL(aweme)) {
            return "";
        }
        return "close_friends";
    }

    public static void LJIILL(long j) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "close_friends_moment");
        eventMapBuilderNewBuilder.appendParam("show_cnt", j);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("video_play_list_entrance_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.closefriends.moment.monitor.MomentBusinessMonitor", "com.ss.android.ugc.aweme.closefriends.moment.monitor.MomentBusinessMonitor", "sendVideoPlayListEntranceShow", "(Ljava/lang/String;J)V", "0");
    }

    public static void LJIIZILJ(Bundle bundle, String event) {
        String string;
        Intrinsics.checkNotNullParameter(event, "event");
        if (C8389039k.LIZ()) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            String string2 = null;
            if (bundle != null) {
                string = bundle.getString("enter_from");
            } else {
                string = null;
            }
            eventMapBuilderNewBuilder.appendParam("enter_from", string);
            if (bundle != null) {
                string2 = bundle.getString("enter_method");
            }
            eventMapBuilderNewBuilder.appendParam("enter_method", string2);
            TrackerAttributionWrapper.mobClickHelperOnEventV3(event, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.closefriends.moment.monitor.MomentBusinessMonitor", "com.ss.android.ugc.aweme.closefriends.moment.monitor.MomentBusinessMonitor", "sendWidgetPopupEventMob", "(Ljava/lang/String;Landroid/os/Bundle;)V", "0");
        }
    }

    public static void LJFF(C1402430mUQ c1402430mUQ, String str) {
        int awemeType;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "close_friends_moment");
        eventMapBuilderNewBuilder.appendParam("status", str);
        eventMapBuilderNewBuilder.appendParam("moment_type", c1402430mUQ.LJ());
        Aweme aweme = c1402430mUQ.LIZ;
        if (aweme != null) {
            awemeType = aweme.getAwemeType();
        } else {
            awemeType = 122;
        }
        eventMapBuilderNewBuilder.appendParam("aweme_type", awemeType);
        eventMapBuilderNewBuilder.appendParam("moment_privacy_status", LIZJ(c1402430mUQ.LIZ));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_video_play_list", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.closefriends.moment.monitor.MomentBusinessMonitor", "com.ss.android.ugc.aweme.closefriends.moment.monitor.MomentBusinessMonitor", "sendBrowseRecodeClickMob", "(Lcom/ss/android/ugc/aweme/closefriends/moment/model/MomentModel;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LJIIIZ(C1402430mUQ c1402430mUQ, String str) {
        String authorUid;
        String string;
        int awemeType;
        User author;
        if (c1402430mUQ == null) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "close_friends_moment");
        eventMapBuilderNewBuilder.appendParam("enter_method", str);
        Aweme aweme = c1402430mUQ.LIZ;
        String authorUid2 = null;
        if (aweme != null) {
            authorUid = aweme.getAuthorUid();
        } else {
            authorUid = null;
        }
        eventMapBuilderNewBuilder.appendParam("to_user_id", authorUid);
        eventMapBuilderNewBuilder.appendParam("chat_type", "private");
        Aweme aweme2 = c1402430mUQ.LIZ;
        if (aweme2 == null || (author = aweme2.getAuthor()) == null || (string = Integer.valueOf(author.getFollowStatus()).toString()) == null) {
            string = "";
        }
        eventMapBuilderNewBuilder.appendParam("relation_tag", string);
        Aweme aweme3 = c1402430mUQ.LIZ;
        if (aweme3 != null) {
            authorUid2 = aweme3.getAuthorUid();
        }
        eventMapBuilderNewBuilder.appendParam("close_friends_relation_tag", LIZ(authorUid2));
        Aweme aweme4 = c1402430mUQ.LIZ;
        if (aweme4 != null) {
            awemeType = aweme4.getAwemeType();
        } else {
            awemeType = 122;
        }
        eventMapBuilderNewBuilder.appendParam("aweme_type", awemeType);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("moment_enter_personal_detail", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.closefriends.moment.monitor.MomentBusinessMonitor", "com.ss.android.ugc.aweme.closefriends.moment.monitor.MomentBusinessMonitor", "sendMomentEnterPersonalDetail", "(Lcom/ss/android/ugc/aweme/closefriends/moment/model/MomentModel;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x007c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJI(X.C1402430mUQ r8, java.lang.String r9) {
        /*
            if (r8 != 0) goto L3
            return
        L3:
            java.lang.String r3 = "confirm_delete_video"
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r2 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            java.lang.String r0 = "close_friends_moment"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r0)
            java.lang.String r1 = "close_friends_moment_feed_page"
            if (r0 == 0) goto L7f
            r9 = r1
        L14:
            r1 = r9
        L15:
            java.lang.String r0 = "enter_from"
            r2.appendParam(r0, r1)
            java.lang.String r1 = "to_mode"
            int r0 = LIZIZ(r8)
            r2.appendParam(r1, r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r8.LIZ
            if (r0 == 0) goto L7c
            int r1 = r0.getAwemeType()
        L2b:
            java.lang.String r0 = "aweme_type"
            r2.appendParam(r0, r1)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r8.LIZ
            if (r0 == 0) goto L7a
            java.lang.String r1 = r0.getAid()
        L38:
            java.lang.String r0 = "group_id"
            r2.appendParam(r0, r1)
            boolean r0 = r8.LJI()
            if (r0 == 0) goto L77
            java.lang.String r1 = "full"
        L45:
            java.lang.String r0 = "pic_frame"
            r2.appendParam(r0, r1)
            java.lang.String r1 = r8.LJ()
            java.lang.String r0 = "moment_type"
            r2.appendParam(r0, r1)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r8.LIZ
            java.lang.String r1 = LIZJ(r0)
            java.lang.String r0 = "moment_privacy_status"
            r2.appendParam(r0, r1)
            java.lang.String r1 = "delete_method"
            java.lang.String r0 = "delete"
            r2.appendParam(r1, r0)
            java.util.Map r4 = r2.builder()
            java.lang.String r5 = "com.ss.android.ugc.aweme.closefriends.moment.monitor.MomentBusinessMonitor"
            java.lang.String r6 = "com.ss.android.ugc.aweme.closefriends.moment.monitor.MomentBusinessMonitor"
            java.lang.String r7 = "sendDeleteMob"
            java.lang.String r8 = "(Lcom/ss/android/ugc/aweme/closefriends/moment/model/MomentModel;Ljava/lang/String;)V"
            java.lang.String r9 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r3, r4, r5, r6, r7, r8, r9)
            return
        L77:
            java.lang.String r1 = "square"
            goto L45
        L7a:
            r1 = 0
            goto L38
        L7c:
            r1 = 122(0x7a, float:1.71E-43)
            goto L2b
        L7f:
            if (r9 != 0) goto L14
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1402410mUO.LJI(X.0mUQ, java.lang.String):void");
    }

    public static void LJIIIIZZ(C1402430mUQ c1402430mUQ, String enterFrom, String clickMethod) {
        String authorUid;
        String groupIdForMob;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(clickMethod, "clickMethod");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("aweme_type", 122);
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        Aweme aweme = c1402430mUQ.LIZ;
        String str = "";
        if (aweme == null || (authorUid = aweme.getAuthorUid()) == null) {
            authorUid = "";
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        Aweme aweme2 = c1402430mUQ.LIZ;
        if (aweme2 != null && (groupIdForMob = aweme2.getGroupIdForMob()) != null) {
            str = groupIdForMob;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", str);
        eventMapBuilderNewBuilder.appendParam("click_method", clickMethod);
        eventMapBuilderNewBuilder.appendParam("moment_type", c1402430mUQ.LJ());
        eventMapBuilderNewBuilder.appendParam("moment_privacy_status", LIZJ(c1402430mUQ.LIZ));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_more_button", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.closefriends.moment.monitor.MomentBusinessMonitor", "com.ss.android.ugc.aweme.closefriends.moment.monitor.MomentBusinessMonitor", "sendMomentClickMoreButton", "(Lcom/ss/android/ugc/aweme/closefriends/moment/model/MomentModel;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00ad  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJII(X.C1402430mUQ r11, java.lang.String r12, long r13, java.lang.String r15) {
        /*
            r3 = r15
            java.lang.String r0 = "downloadType"
            r12 = r12
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            r1 = r11
            if (r1 != 0) goto Lb
            return
        Lb:
            java.lang.String r5 = "download"
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r4 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            java.lang.String r0 = "close_friends_moment"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            java.lang.String r2 = "close_friends_moment_feed_page"
            if (r0 == 0) goto Laf
            r3 = r2
        L1c:
            r2 = r3
        L1d:
            java.lang.String r0 = "enter_from"
            r4.appendParam(r0, r2)
            java.lang.String r2 = "to_mode"
            int r0 = LIZIZ(r1)
            r4.appendParam(r2, r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r1.LIZ
            r3 = 0
            if (r0 == 0) goto Lad
            java.lang.String r2 = r0.getAid()
        L34:
            java.lang.String r0 = "group_id"
            r4.appendParam(r0, r2)
            java.lang.String r2 = r1.LJ()
            java.lang.String r0 = "moment_type"
            r4.appendParam(r0, r2)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r1.LIZ
            if (r0 == 0) goto Lab
            int r0 = r0.getAwemeType()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
        L4e:
            java.lang.String r0 = "aweme_type"
            r4.appendParam(r0, r2)
            boolean r0 = r1.LJI()
            if (r0 == 0) goto La8
            java.lang.String r2 = "full"
        L5b:
            java.lang.String r0 = "pic_frame"
            r4.appendParam(r0, r2)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r1.LIZ
            java.lang.String r2 = LIZJ(r0)
            java.lang.String r0 = "moment_privacy_status"
            r4.appendParam(r0, r2)
            java.util.Map r6 = r4.builder()
            java.lang.String r7 = "com.ss.android.ugc.aweme.closefriends.moment.monitor.MomentBusinessMonitor"
            java.lang.String r8 = "com.ss.android.ugc.aweme.closefriends.moment.monitor.MomentBusinessMonitor"
            java.lang.String r9 = "sendDownloadMob"
            java.lang.String r10 = "(Lcom/ss/android/ugc/aweme/closefriends/moment/model/MomentModel;Ljava/lang/String;JLjava/lang/String;)V"
            java.lang.String r11 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r5, r6, r7, r8, r9, r10, r11)
            com.ss.android.ugc.aweme.services.IExternalService$Companion r2 = com.ss.android.ugc.aweme.services.IExternalService.Companion
            r0 = 1
            com.ss.android.ugc.aweme.services.IExternalService r0 = com.ss.android.ugc.aweme.services.IExternalService.Companion.getOrDefault$default(r2, r3, r0, r3)
            com.ss.android.ugc.aweme.services.closefriends.ICloseFriendsExternalService r0 = r0.closeFriendsExternalService()
            com.bytedance.alligator.tools.now.camera.api.INowCameraComponentService r7 = r0.getNowComponentService()
            com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel r0 = r1.LIZJ
            java.lang.String r11 = ""
            if (r0 == 0) goto L97
            java.lang.String r10 = r0.getContentSource()
            if (r10 != 0) goto L98
        L97:
            r10 = r11
        L98:
            com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel r0 = r1.LIZJ
            if (r0 == 0) goto La3
            java.lang.String r0 = r0.getContentType()
            if (r0 == 0) goto La3
            r11 = r0
        La3:
            r8 = r13
            r7.LJFF(r8, r10, r11, r12)
            return
        La8:
            java.lang.String r2 = "square"
            goto L5b
        Lab:
            r2 = r3
            goto L4e
        Lad:
            r2 = r3
            goto L34
        Laf:
            if (r3 != 0) goto L1c
            goto L1d
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1402410mUO.LJII(X.0mUQ, java.lang.String, long, java.lang.String):void");
    }

    public static void LJIIJ(C1402430mUQ c1402430mUQ, boolean z, String str, String str2, Long l) {
        String str3;
        String uid;
        Integer numValueOf;
        String aid;
        User author;
        if (c1402430mUQ == null) {
            return;
        }
        if (z) {
            str3 = "moment_like";
        } else {
            str3 = "moment_like_cancel";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Aweme aweme = c1402430mUQ.LIZ;
        if (aweme == null || (author = aweme.getAuthor()) == null || (uid = author.getUid()) == null) {
            uid = "";
        }
        eventMapBuilderNewBuilder.appendParam("to_user_id", uid);
        Aweme aweme2 = c1402430mUQ.LIZ;
        String authorUid = null;
        if (aweme2 != null) {
            numValueOf = Integer.valueOf(aweme2.getAwemeType());
        } else {
            numValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("aweme_type", numValueOf);
        Aweme aweme3 = c1402430mUQ.LIZ;
        if (aweme3 != null) {
            aid = aweme3.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        eventMapBuilderNewBuilder.appendParam("moment_type", c1402430mUQ.LJ());
        if (C8284035j.LIZ()) {
            Aweme aweme4 = c1402430mUQ.LIZ;
            if (aweme4 != null) {
                authorUid = aweme4.getAuthorUid();
            }
            eventMapBuilderNewBuilder.appendParam("close_friends_relation_tag", LIZ(authorUid));
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParam("like_method", MiPushMessage.KEY_CONTENT);
        eventMapBuilderNewBuilder.appendParam("moment_enter_from", str2);
        eventMapBuilderNewBuilder.appendParam("moment_publish_days", l);
        eventMapBuilderNewBuilder.appendParam("privacy_status", LIZLLL(c1402430mUQ.LIZ));
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str3, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.closefriends.moment.monitor.MomentBusinessMonitor", "com.ss.android.ugc.aweme.closefriends.moment.monitor.MomentBusinessMonitor", "sendMomentLikeMob", "(Lcom/ss/android/ugc/aweme/closefriends/moment/model/MomentModel;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/Long;)V", "0");
    }

    public static void LJIILLIIL(Aweme aweme, String str, String str2, String str3, int i) {
        String momentEnterFrom;
        int followStatus;
        int followerStatus;
        String str4;
        String str5;
        int iHashCode;
        String string;
        String str6 = "";
        if ((i & 2) != 0) {
            str = "";
        }
        if ((i & 4) != 0) {
            str2 = "";
        }
        String uid = null;
        if ((i & 8) != 0) {
            momentEnterFrom = "close_friends_moment";
        } else {
            momentEnterFrom = null;
        }
        if ((i & 16) != 0) {
            str3 = null;
        }
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(momentEnterFrom, "momentEnterFrom");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", momentEnterFrom);
        eventMapBuilderNewBuilder.appendParam("previous_page", str);
        eventMapBuilderNewBuilder.appendParam("group_id", aweme.getAid());
        eventMapBuilderNewBuilder.appendParam("aweme_type", aweme.getAwemeType());
        User author = aweme.getAuthor();
        if (author != null) {
            uid = author.getUid();
        }
        eventMapBuilderNewBuilder.appendParam("author_id", uid);
        User author2 = aweme.getAuthor();
        if (author2 != null) {
            followStatus = author2.getFollowStatus();
        } else {
            followStatus = 0;
        }
        eventMapBuilderNewBuilder.appendParam("follow_status", followStatus);
        User author3 = aweme.getAuthor();
        if (author3 != null) {
            followerStatus = author3.getFollowerStatus();
        } else {
            followerStatus = 0;
        }
        eventMapBuilderNewBuilder.appendParam("follower_status", followerStatus);
        User author4 = aweme.getAuthor();
        if (author4 != null && (string = Integer.valueOf(author4.getFollowStatus()).toString()) != null) {
            str6 = string;
        }
        eventMapBuilderNewBuilder.appendParam("relation_tag", str6);
        eventMapBuilderNewBuilder.appendParam("moment_type", C21629519e6.LJI(aweme));
        if (C1402420mUP.LJ(aweme)) {
            str4 = "full";
        } else {
            str4 = "square";
        }
        eventMapBuilderNewBuilder.appendParam("pic_frame", str4);
        if (aweme.original == 0) {
            str5 = "upload";
        } else {
            str5 = "shoot";
        }
        eventMapBuilderNewBuilder.appendParam("content_source", str5);
        eventMapBuilderNewBuilder.appendParam("moment_privacy_status", LIZJ(aweme));
        if (str3 == null) {
            str3 = GaussianBlurManager.LIZIZ(aweme);
        }
        eventMapBuilderNewBuilder.appendParam("is_mask", str3);
        if (str2 != null && ((iHashCode = str2.hashCode()) == 540668936 ? str2.equals("message_circle") : iHashCode == 915524117 ? str2.equals("message_cell_circle") : iHashCode == 1654272919 && str2.equals("chat_circle"))) {
            eventMapBuilderNewBuilder.appendParam("circle_position", str2);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("video_play", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.closefriends.moment.monitor.MomentBusinessMonitor", "com.ss.android.ugc.aweme.closefriends.moment.monitor.MomentBusinessMonitor", "sendVideoPlayMob", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LJIILIIL(C1402430mUQ c1402430mUQ, String str, String str2, String str3, Long l, String str4) {
        String authorUid;
        String authorUid2;
        String string;
        int awemeType;
        String str5;
        User author;
        if (c1402430mUQ == null) {
            return;
        }
        IExternalConversationService conversationService = IMProxy.get().getConversationService();
        Aweme aweme = c1402430mUQ.LIZ;
        String authorUid3 = null;
        if (aweme != null) {
            authorUid = aweme.getAuthorUid();
        } else {
            authorUid = null;
        }
        String strLJIJJ = conversationService.LJIJJ(authorUid);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        Aweme aweme2 = c1402430mUQ.LIZ;
        if (aweme2 != null) {
            authorUid2 = aweme2.getAuthorUid();
        } else {
            authorUid2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("to_user_id", authorUid2);
        eventMapBuilderNewBuilder.appendParam("conversation_id", strLJIJJ);
        eventMapBuilderNewBuilder.appendParam("chat_type", "private");
        Aweme aweme3 = c1402430mUQ.LIZ;
        if (aweme3 == null || (author = aweme3.getAuthor()) == null || (string = Integer.valueOf(author.getFollowStatus()).toString()) == null) {
            string = "";
        }
        eventMapBuilderNewBuilder.appendParam("relation_tag", string);
        Aweme aweme4 = c1402430mUQ.LIZ;
        if (aweme4 != null) {
            authorUid3 = aweme4.getAuthorUid();
        }
        eventMapBuilderNewBuilder.appendParam("close_friends_relation_tag", LIZ(authorUid3));
        Aweme aweme5 = c1402430mUQ.LIZ;
        if (aweme5 != null) {
            awemeType = aweme5.getAwemeType();
        } else {
            awemeType = 122;
        }
        eventMapBuilderNewBuilder.appendParam("aweme_type", awemeType);
        eventMapBuilderNewBuilder.appendParam("moment_type", c1402430mUQ.LJ());
        eventMapBuilderNewBuilder.appendParam("click_place", str4);
        if (!Intrinsics.areEqual(str2, "exchange_photo_detail_masked") && !Intrinsics.areEqual(str2, "exchange_photo_detail")) {
            str5 = "close_friends_moment";
        } else {
            str5 = "chat";
        }
        eventMapBuilderNewBuilder.appendParam("previous_enter_from", str5);
        if (str3 != null) {
            eventMapBuilderNewBuilder.appendParam("moment_enter_from", str3);
        }
        eventMapBuilderNewBuilder.appendParam("moment_publish_days", l);
        eventMapBuilderNewBuilder.appendParam("privacy_status", LIZLLL(c1402430mUQ.LIZ));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("moment_send_message", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.closefriends.moment.monitor.MomentBusinessMonitor", "com.ss.android.ugc.aweme.closefriends.moment.monitor.MomentBusinessMonitor", "sendMomentSendMsgMob", "(Lcom/ss/android/ugc/aweme/closefriends/moment/model/MomentModel;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;)V", "0");
    }

    public static void LJIIJJI(C1402430mUQ c1402430mUQ, String str, int i, String str2, boolean z, String str3, Long l, boolean z2) {
        String string;
        int awemeType;
        String aid;
        String string2;
        String uid;
        long diggCount;
        Object objValueOf;
        Object obj;
        boolean z3;
        String str4;
        String str5;
        String str6;
        String str7;
        AwemeStatistics statistics;
        Video video;
        String authorUid;
        AwemeStatistics statistics2;
        User author;
        String uid2;
        User author2;
        User author3;
        User author4;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("moment_type", c1402430mUQ.LJ());
        Aweme aweme = c1402430mUQ.LIZ;
        String str8 = "";
        if (aweme == null || (author4 = aweme.getAuthor()) == null || (string = Integer.valueOf(author4.getFollowStatus()).toString()) == null) {
            string = "";
        }
        eventMapBuilderNewBuilder.appendParam("relation_tag", string);
        Aweme aweme2 = c1402430mUQ.LIZ;
        if (aweme2 != null) {
            awemeType = aweme2.getAwemeType();
        } else {
            awemeType = 122;
        }
        eventMapBuilderNewBuilder.appendParam("aweme_type", awemeType);
        if (str2 == null) {
            str2 = "close_friends_moment";
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str2);
        eventMapBuilderNewBuilder.appendParam("previous_page", str);
        eventMapBuilderNewBuilder.appendParam("is_host", i);
        Aweme aweme3 = c1402430mUQ.LIZ;
        Object objValueOf2 = null;
        if (aweme3 != null) {
            aid = aweme3.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        Aweme aweme4 = c1402430mUQ.LIZ;
        if (aweme4 == null || (author3 = aweme4.getAuthor()) == null || (string2 = Integer.valueOf(author3.getFollowStatus()).toString()) == null) {
            string2 = "";
        }
        eventMapBuilderNewBuilder.appendParam("relation_tag", string2);
        Aweme aweme5 = c1402430mUQ.LIZ;
        if (aweme5 == null || (author2 = aweme5.getAuthor()) == null || (uid = author2.getUid()) == null) {
            uid = "";
        }
        eventMapBuilderNewBuilder.appendParam("to_user_id", uid);
        Aweme aweme6 = c1402430mUQ.LIZ;
        if (aweme6 != null && (author = aweme6.getAuthor()) != null && (uid2 = author.getUid()) != null) {
            str8 = uid2;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", str8);
        Aweme aweme7 = c1402430mUQ.LIZ;
        long diggCount2 = 0;
        if (aweme7 != null && (statistics2 = aweme7.getStatistics()) != null) {
            diggCount = statistics2.getDiggCount();
        } else {
            diggCount = 0;
        }
        eventMapBuilderNewBuilder.appendParam("like_cnt", diggCount);
        Aweme aweme8 = c1402430mUQ.LIZ;
        if (aweme8 != null) {
            objValueOf = Integer.valueOf(aweme8.getAwemeType());
        } else {
            objValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("aweme_type", objValueOf);
        Aweme aweme9 = c1402430mUQ.LIZ;
        if (aweme9 != null) {
            obj = aweme9.categoryDa;
        } else {
            obj = null;
        }
        eventMapBuilderNewBuilder.appendParam("category_da", obj);
        Aweme aweme10 = c1402430mUQ.LIZ;
        if (aweme10 != null && aweme10.isFamiliar()) {
            z3 = true;
        } else {
            z3 = false;
        }
        String str9 = ProfileManager.VERSION;
        if (!z3) {
            str4 = "0";
        } else {
            str4 = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("is_familiar", str4);
        Aweme aweme11 = c1402430mUQ.LIZ;
        if (aweme11 == null || !aweme11.isStory()) {
            str5 = "0";
        } else {
            str5 = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("is_story", str5);
        Aweme aweme12 = c1402430mUQ.LIZ;
        if (aweme12 != null && aweme12.original == 0) {
            str6 = "upload";
        } else {
            str6 = "shoot";
        }
        eventMapBuilderNewBuilder.appendParam("content_source", str6);
        eventMapBuilderNewBuilder.appendParam("update_notice", z ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("moment_privacy_status", LIZJ(c1402430mUQ.LIZ));
        eventMapBuilderNewBuilder.appendParam("is_aggregation", z2 ? 1 : 0);
        if (c1402430mUQ.LJIIJJI() && str3 != null) {
            eventMapBuilderNewBuilder.appendParam("play_method", str3);
        }
        if (C8284035j.LIZ()) {
            Aweme aweme13 = c1402430mUQ.LIZ;
            if (aweme13 != null) {
                authorUid = aweme13.getAuthorUid();
            } else {
                authorUid = null;
            }
            eventMapBuilderNewBuilder.appendParam("close_friends_relation_tag", LIZ(authorUid));
        }
        String str10 = GaussianBlurManager.LIZ;
        eventMapBuilderNewBuilder.appendParam("is_mask", GaussianBlurManager.LIZIZ(c1402430mUQ.LIZ));
        if (c1402430mUQ.LJIIJ()) {
            Aweme aweme14 = c1402430mUQ.LIZ;
            if (aweme14 != null && (video = aweme14.getVideo()) != null) {
                objValueOf2 = Integer.valueOf(video.getDuration());
            }
            eventMapBuilderNewBuilder.appendParam("voice_duration", objValueOf2);
        }
        Aweme aweme15 = c1402430mUQ.LIZ;
        if (aweme15 != null && (statistics = aweme15.getStatistics()) != null) {
            diggCount2 = statistics.getDiggCount();
        }
        eventMapBuilderNewBuilder.appendParam("like_cnt", diggCount2);
        if (!(c1402430mUQ instanceof C1401310mSc)) {
            str9 = "0";
        }
        eventMapBuilderNewBuilder.appendParam("is_guide_video", str9);
        eventMapBuilderNewBuilder.appendParam("moment_publish_days", l);
        if (Intrinsics.areEqual(c1402430mUQ.LJ(), UGCMonitor.TYPE_PHOTO)) {
            if (c1402430mUQ.LJI()) {
                str7 = "full";
            } else {
                str7 = "square";
            }
            eventMapBuilderNewBuilder.appendParam("pic_frame", str7);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("close_friends_moment_play", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.closefriends.moment.monitor.MomentBusinessMonitor", "com.ss.android.ugc.aweme.closefriends.moment.monitor.MomentBusinessMonitor", "sendMomentPlayMob", "(Lcom/ss/android/ugc/aweme/closefriends/moment/model/MomentModel;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;ZLjava/lang/String;Ljava/lang/Long;Z)V", "0");
    }
}
