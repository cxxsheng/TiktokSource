package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.scene.Scene;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.statistics.SupportedCmtTrackChainEvents;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.CameraSupportsCommentAndReply;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dR9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1054440dR9 {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LJI(String clickMethod) {
        Intrinsics.checkNotNullParameter(clickMethod, "clickMethod");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("click_place", clickMethod);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("cmt_alert_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.statistics.CommentViewStatistics", "com.ss.android.ugc.aweme.comment.statistics.CommentViewStatistics", "mobRiskDialogClick", "(Ljava/lang/String;)V", ProfileManager.VERSION);
    }

    public static EventMapBuilder LIZ(C1054450dRA c1054450dRA) {
        String cid;
        int i;
        User user;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_method", c1054450dRA.LIZIZ);
        eventMapBuilderNewBuilder.appendParam("enter_from", c1054450dRA.LIZ);
        eventMapBuilderNewBuilder.appendParam("group_id", c1054450dRA.LIZJ);
        Comment comment = c1054450dRA.LJIIJ;
        String uid = null;
        if (comment != null) {
            cid = comment.getCid();
        } else {
            cid = null;
        }
        eventMapBuilderNewBuilder.appendParam("comment_id", cid);
        Comment comment2 = c1054450dRA.LJIIJ;
        if (comment2 != null && (user = comment2.getUser()) != null) {
            uid = user.getUid();
        }
        eventMapBuilderNewBuilder.appendParam("comment_user_id", uid);
        eventMapBuilderNewBuilder.appendParam("author_id", AccountProxyService.userService().getCurUserId());
        eventMapBuilderNewBuilder.appendParam("parent_id", c1054450dRA.LIZLLL);
        eventMapBuilderNewBuilder.appendParam("parent_position", c1054450dRA.LJ);
        eventMapBuilderNewBuilder.appendParam("comment_category", c1054450dRA.LJI);
        eventMapBuilderNewBuilder.appendParam("reply_type", c1054450dRA.LJIIJJI);
        if (Intrinsics.areEqual("reply", c1054450dRA.LJI) && (i = c1054450dRA.LJFF) > 0) {
            eventMapBuilderNewBuilder.appendParam("secondary_position", i);
        }
        return eventMapBuilderNewBuilder;
    }

    @JvmStatic
    public static final void LJ(C1054460dRB cmtPicAddMobParams) {
        Intrinsics.checkNotNullParameter(cmtPicAddMobParams, "cmtPicAddMobParams");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("author_id", cmtPicAddMobParams.LIZIZ);
        eventMapBuilderNewBuilder.appendParam("group_id", cmtPicAddMobParams.LIZ);
        eventMapBuilderNewBuilder.appendParam("is_author", cmtPicAddMobParams.LIZJ);
        eventMapBuilderNewBuilder.appendParam("add_type", cmtPicAddMobParams.LIZLLL);
        String str = cmtPicAddMobParams.LJII;
        if (str == null) {
            str = "";
        }
        eventMapBuilderNewBuilder.appendParam("functions", str);
        eventMapBuilderNewBuilder.appendParamIfNotNull("shoot_pic_cmt", cmtPicAddMobParams.LJIIIIZZ);
        eventMapBuilderNewBuilder.appendParam("is_pic_live", C427220GiL.LIZ(cmtPicAddMobParams.LJIIIZ));
        Integer num = cmtPicAddMobParams.LJ;
        if (num != null && num.intValue() == 1) {
            eventMapBuilderNewBuilder.appendParam("inner_pic_inflow", 1);
        }
        Integer num2 = cmtPicAddMobParams.LJFF;
        if (num2 != null && num2.intValue() == 1) {
            eventMapBuilderNewBuilder.appendParam("from_floating_bar", 1);
            eventMapBuilderNewBuilder.appendParam("comment_id", cmtPicAddMobParams.LJI);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("cmt_picture_add", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.statistics.CommentViewStatistics", "com.ss.android.ugc.aweme.comment.statistics.CommentViewStatistics", "mobImagePreviewAdd", "(Lcom/ss/android/ugc/aweme/comment/statistics/CmtPicAddMobParams;)V", ProfileManager.VERSION);
    }

    @JvmStatic
    public static final void LJIIJJI(C1054450dRA params) {
        Integer numValueOf;
        String str;
        Integer numValueOf2;
        String str2;
        User userLIZIZ;
        String cid;
        Aweme awemeLIZIZ;
        Intrinsics.checkNotNullParameter(params, "params");
        CommentRoot<?> commentRoot = params.LJIIIIZZ;
        User user = null;
        if (commentRoot != null && (awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot)) != null) {
            numValueOf = Integer.valueOf(awemeLIZIZ.getAwemeType());
        } else {
            numValueOf = null;
        }
        int i = 1;
        if (CameraSupportsCommentAndReply.LIZ() && ((numValueOf == null || (numValueOf.intValue() != 134 && numValueOf.intValue() != 133)) && params.LJIIJ == null)) {
            str = "comment_via_video";
        } else {
            str = "reply_via_video";
        }
        Comment comment = params.LJIIJ;
        if (comment == null || (cid = comment.getCid()) == null || !cid.equals(params.LJII)) {
            i = 0;
        }
        params.LJIIJJI = i;
        EventMapBuilder eventMapBuilderLIZ = LIZ(params);
        CommentRoot<?> commentRoot2 = params.LJIIIIZZ;
        if (commentRoot2 != null && (userLIZIZ = commentRoot2.LIZIZ()) != null) {
            numValueOf2 = Integer.valueOf(userLIZIZ.getFollowStatus());
        } else {
            numValueOf2 = null;
        }
        eventMapBuilderLIZ.appendParam("relation_tag", numValueOf2);
        Comment comment2 = params.LJIIJ;
        if (comment2 != null) {
            user = comment2.getUser();
        }
        eventMapBuilderLIZ.appendParam("relation_tag_reply", C1035290cwG.LIZIZ(user));
        eventMapBuilderLIZ.appendParamIfNotNull(Scene.SCENE_SERVICE, params.LJIIIZ);
        Comment comment3 = params.LJIIJ;
        if (comment3 != null && comment3.getAliasAweme() == null) {
            str2 = UGCMonitor.EVENT_COMMENT;
        } else {
            str2 = UGCMonitor.TYPE_VIDEO;
        }
        eventMapBuilderLIZ.appendParam("reply_object", str2);
        CommentRoot<?> commentRoot3 = params.LJIIIIZZ;
        if (commentRoot3 != null) {
            commentRoot3.LIZIZ();
        }
        eventMapBuilderLIZ.appendParam("is_author", C1044620dBJ.LJIILJJIL(params.LJIIIIZZ));
        C1044620dBJ.LIZIZ(str, eventMapBuilderLIZ);
    }

    @JvmStatic
    public static final void LIZLLL(CommentRoot<?> commentRoot, String str) {
        String uid;
        User userLIZIZ;
        if (str != null && str.equals("comment_fragment_preload")) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        String str2 = null;
        if (commentRoot != null && (userLIZIZ = commentRoot.LIZIZ()) != null) {
            uid = userLIZIZ.getUid();
        } else {
            uid = null;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", uid);
        if (commentRoot != null) {
            str2 = commentRoot.LIZ;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", str2);
        if (commentRoot != null) {
            commentRoot.LIZIZ();
        }
        eventMapBuilderNewBuilder.appendParam("is_author", C1044620dBJ.LJIILJJIL(commentRoot));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("cmt_pic_button_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.statistics.CommentViewStatistics", "com.ss.android.ugc.aweme.comment.statistics.CommentViewStatistics", "mobImageButtonShow", "(Lcom/ss/android/ugc/aweme/comment/root/CommentRoot;Ljava/lang/String;)V", ProfileManager.VERSION);
    }

    @JvmStatic
    public static final void LJII(CommentRoot<?> commentRoot, String str) {
        String uid;
        User userLIZIZ;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        String str2 = null;
        if (commentRoot != null && (userLIZIZ = commentRoot.LIZIZ()) != null) {
            uid = userLIZIZ.getUid();
        } else {
            uid = null;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", uid);
        if (commentRoot != null) {
            str2 = commentRoot.LIZ;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", str2);
        if (commentRoot != null) {
            commentRoot.LIZIZ();
        }
        eventMapBuilderNewBuilder.appendParam("is_author", C1044620dBJ.LJIILJJIL(commentRoot));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("cmt_shoot_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.statistics.CommentViewStatistics", "com.ss.android.ugc.aweme.comment.statistics.CommentViewStatistics", "mobShootIconClick", "(Lcom/ss/android/ugc/aweme/comment/root/CommentRoot;Ljava/lang/String;)V", ProfileManager.VERSION);
    }

    @JvmStatic
    public static final void LJIIIZ(CommentRoot<?> commentRoot, String str) {
        Aweme awemeLIZIZ;
        String uid;
        if (commentRoot != null && C1052020dNF.LJIILJJIL(commentRoot) && (awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot)) != null && awemeLIZIZ.isFamiliar() && awemeLIZIZ.getAuthor() != null) {
            User author = awemeLIZIZ.getAuthor();
            if (author == null || author.getFollowerCount() < 1000) {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", str);
                eventMapBuilderNewBuilder.appendParam("group_id", commentRoot.LIZ);
                User userLIZIZ = commentRoot.LIZIZ();
                if (userLIZIZ != null) {
                    uid = userLIZIZ.getUid();
                } else {
                    uid = null;
                }
                eventMapBuilderNewBuilder.appendParam("author_id", uid);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("show_video_below_thousand", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.statistics.CommentViewStatistics", "com.ss.android.ugc.aweme.comment.statistics.CommentViewStatistics", "mobShowVideoBelowThousand", "(Lcom/ss/android/ugc/aweme/comment/root/CommentRoot;Ljava/lang/String;)V", ProfileManager.VERSION);
            }
        }
    }

    @JvmStatic
    public static final void LJIIJ(int i, CommentRoot commentRoot, String str) {
        if (commentRoot == null) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("group_id", commentRoot.LIZ);
        eventMapBuilderNewBuilder.appendParam("user_id", AccountProxyService.userService().getCurUserId());
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParam("is_landscape_status", i);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_open_xigua_to_comment_button", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.statistics.CommentViewStatistics", "com.ss.android.ugc.aweme.comment.statistics.CommentViewStatistics", "mobXiguaBottomGuideTextBarClick", "(Lcom/ss/android/ugc/aweme/comment/root/CommentRoot;Ljava/lang/String;I)V", ProfileManager.VERSION);
    }

    @JvmStatic
    public static final void LJIIIIZZ(Comment comment, String str, String str2, String str3) {
        if (comment.getLabelType() == 11 && "tongxiang".length() != 0) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", str);
            eventMapBuilderNewBuilder.appendParam("user_id", str2);
            eventMapBuilderNewBuilder.appendParam("group_id", str3);
            eventMapBuilderNewBuilder.appendParam("fresh_tag", "tongxiang");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("show_comment_fresh_tag", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.statistics.CommentViewStatistics", "com.ss.android.ugc.aweme.comment.statistics.CommentViewStatistics", "mobShowCommentFreshTag", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ss/android/ugc/aweme/comment/model/Comment;)V", ProfileManager.VERSION);
        }
    }

    @JvmStatic
    public static final void LIZJ(C1055690dTA c1055690dTA, String str, Map<String, String> map, String str2) {
        String str3;
        String uid;
        String str4;
        CommentRoot<?> commentRoot;
        InterfaceC1049520dJD interfaceC1049520dJD;
        C1054510dRG c1054510dRGCd;
        CommentRoot<?> commentRoot2;
        CommentRoot<?> commentRoot3;
        User userLIZIZ;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        InterfaceC1051350dMA interfaceC1051350dMA = null;
        if (c1055690dTA != null) {
            str3 = c1055690dTA.q;
        } else {
            str3 = null;
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str3);
        if (c1055690dTA != null && (commentRoot3 = c1055690dTA.d) != null && (userLIZIZ = commentRoot3.LIZIZ()) != null) {
            uid = userLIZIZ.getUid();
        } else {
            uid = null;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", uid);
        if (c1055690dTA != null && (commentRoot2 = c1055690dTA.d) != null) {
            str4 = commentRoot2.LIZ;
        } else {
            str4 = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", str4);
        if (c1055690dTA != null) {
            CommentRoot<?> commentRoot4 = c1055690dTA.d;
            if (commentRoot4 != null) {
                commentRoot4.LIZIZ();
            }
            commentRoot = c1055690dTA.d;
        } else {
            commentRoot = null;
        }
        eventMapBuilderNewBuilder.appendParam("is_author", C1044620dBJ.LJIILJJIL(commentRoot));
        eventMapBuilderNewBuilder.appendParamIfNotNull("pic_challenge_enter_method", str);
        eventMapBuilderNewBuilder.appendParam(map);
        eventMapBuilderNewBuilder.appendParam("image_click_method", str2);
        if (c1055690dTA != null && (interfaceC1049520dJD = c1055690dTA.B) != null && (c1054510dRGCd = interfaceC1049520dJD.Cd()) != null) {
            interfaceC1051350dMA = c1054510dRGCd.LJFF;
        }
        C1053220dPB.LIZ(eventMapBuilderNewBuilder, interfaceC1051350dMA, SupportedCmtTrackChainEvents.CMT_PIC_BUTTON_CLICK);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("cmt_pic_button_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.statistics.CommentViewStatistics", "com.ss.android.ugc.aweme.comment.statistics.CommentViewStatistics", "mobImageButtonClick", "(Lcom/ss/android/ugc/aweme/comment/keyboard/refactor/CmtInputContext;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;)V", ProfileManager.VERSION);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0011 A[PHI: r5
      0x0011: PHI (r5v5 java.lang.String) = (r5v0 java.lang.String), (r5v6 java.lang.String) binds: [B:9:0x000f, B:7:0x000c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x001d A[PHI: r5
      0x001d: PHI (r5v1 java.lang.String) = (r5v0 java.lang.String), (r5v5 java.lang.String), (r5v5 java.lang.String) binds: [B:9:0x000f, B:11:0x0015, B:13:0x001b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x006e A[PHI: r5 r6
      0x006e: PHI (r5v4 java.lang.String) = (r5v1 java.lang.String), (r5v5 java.lang.String) binds: [B:15:0x001e, B:13:0x001b] A[DONT_GENERATE, DONT_INLINE]
      0x006e: PHI (r6v3 java.lang.String) = (r6v0 java.lang.String), (r6v4 java.lang.String) binds: [B:15:0x001e, B:13:0x001b] A[DONT_GENERATE, DONT_INLINE]] */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LJFF(com.ss.android.ugc.aweme.comment.root.CommentRoot<?> r7, java.lang.String r8, java.lang.String r9, java.lang.String r10) {
        /*
            r4 = r9
            X.0dRC r3 = new X.0dRC
            java.lang.String r9 = ""
            if (r4 != 0) goto L8
            r4 = r9
        L8:
            if (r7 == 0) goto Le
            java.lang.String r5 = r7.LIZ
            if (r5 != 0) goto L11
        Le:
            r5 = r9
            if (r7 == 0) goto L1d
        L11:
            com.ss.android.ugc.aweme.profile.model.User r0 = r7.LIZIZ()
            if (r0 == 0) goto L1d
            java.lang.String r6 = r0.getUid()
            if (r6 != 0) goto L6e
        L1d:
            r6 = r9
            if (r7 != 0) goto L6e
            r0 = 0
        L21:
            boolean r7 = X.C10W6.LJIL(r0)
            if (r10 == 0) goto L28
            r9 = r10
        L28:
            r8 = r8
            r3.<init>(r4, r5, r6, r7, r8, r9)
            java.lang.String r4 = "cmt_picture_delete"
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r2 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            java.lang.String r1 = r3.LIZ
            java.lang.String r0 = "enter_from"
            r2.appendParam(r0, r1)
            java.lang.String r1 = r3.LIZJ
            java.lang.String r0 = "author_id"
            r2.appendParam(r0, r1)
            java.lang.String r1 = r3.LIZIZ
            java.lang.String r0 = "group_id"
            r2.appendParam(r0, r1)
            boolean r1 = r3.LIZLLL
            java.lang.String r0 = "is_author"
            r2.appendParam(r0, r1)
            java.lang.String r1 = r3.LJ
            java.lang.String r0 = "delete_type"
            r2.appendParam(r0, r1)
            java.lang.String r1 = r3.LJFF
            java.lang.String r0 = "page_id"
            r2.appendParam(r0, r1)
            java.util.Map r5 = r2.builder()
            java.lang.String r6 = "com.ss.android.ugc.aweme.comment.statistics.CommentViewStatistics"
            java.lang.String r7 = "com.ss.android.ugc.aweme.comment.statistics.CommentViewStatistics"
            java.lang.String r8 = "mobImagePreviewDelete"
            java.lang.String r9 = "(Lcom/ss/android/ugc/aweme/comment/statistics/CmtPicDeleteParams;)V"
            java.lang.String r10 = "1"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r4, r5, r6, r7, r8, r9, r10)
            return
        L6e:
            com.ss.android.ugc.aweme.profile.model.User r0 = r7.LIZIZ()
            goto L21
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1054440dR9.LJFF(com.ss.android.ugc.aweme.comment.root.CommentRoot, java.lang.String, java.lang.String, java.lang.String):void");
    }

    @JvmStatic
    public static final void LJIIL(Comment comment, CommentRoot commentRoot, String str, String str2) {
        Integer numValueOf;
        String str3;
        String uid;
        String str4;
        Integer numValueOf2;
        String str5;
        User userLIZIZ;
        User userLIZIZ2;
        Aweme awemeLIZIZ;
        User user = null;
        if (commentRoot != null && (awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot)) != null) {
            numValueOf = Integer.valueOf(awemeLIZIZ.getAwemeType());
        } else {
            numValueOf = null;
        }
        if (CameraSupportsCommentAndReply.LIZ() && ((numValueOf == null || (numValueOf.intValue() != 134 && numValueOf.intValue() != 133)) && comment == null)) {
            str3 = "comment_via_video_show";
        } else {
            str3 = "reply_via_video_show";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_method", str);
        eventMapBuilderNewBuilder.appendParam("enter_from", str2);
        if (commentRoot != null && (userLIZIZ2 = commentRoot.LIZIZ()) != null) {
            uid = userLIZIZ2.getUid();
        } else {
            uid = null;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", uid);
        if (commentRoot != null) {
            str4 = commentRoot.LIZ;
        } else {
            str4 = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", str4);
        if (commentRoot != null && (userLIZIZ = commentRoot.LIZIZ()) != null) {
            numValueOf2 = Integer.valueOf(userLIZIZ.getFollowStatus());
        } else {
            numValueOf2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("relation_tag", numValueOf2);
        if (comment != null) {
            user = comment.getUser();
        }
        eventMapBuilderNewBuilder.appendParam("relation_tag_reply", C1035290cwG.LIZIZ(user));
        if (comment != null && comment.getAliasAweme() == null) {
            str5 = UGCMonitor.EVENT_COMMENT;
        } else {
            str5 = UGCMonitor.TYPE_VIDEO;
        }
        eventMapBuilderNewBuilder.appendParam("reply_object", str5);
        if (commentRoot != null) {
            commentRoot.LIZIZ();
        }
        eventMapBuilderNewBuilder.appendParam("is_author", C1044620dBJ.LJIILJJIL(commentRoot));
        C1044620dBJ.LIZIZ(str3, eventMapBuilderNewBuilder);
    }

    @JvmStatic
    public static final void LIZIZ(Aweme aweme, Integer num, String str, String str2, String str3, String str4) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("group_id", str);
        eventMapBuilderNewBuilder.appendParam("author_id", str2);
        eventMapBuilderNewBuilder.appendParam("enter_from", str3);
        eventMapBuilderNewBuilder.appendParam("is_author", C16EO.LJIILL(aweme));
        eventMapBuilderNewBuilder.appendParam("bar_type", "resident_text");
        eventMapBuilderNewBuilder.appendParam("remind_type", num);
        eventMapBuilderNewBuilder.appendParam("target", str4);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("comment_risk_remind_bar_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.statistics.CommentViewStatistics", "com.ss.android.ugc.aweme.comment.statistics.CommentViewStatistics", "mobCommentRiskClick", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/Integer;Ljava/lang/String;)V", ProfileManager.VERSION);
    }
}
