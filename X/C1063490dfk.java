package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.player.sdk.smart.ISmartVolumeService;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dfk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1063490dfk {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZJ(C1063550dfq params) {
        String uid;
        String cid;
        String str;
        Integer numValueOf;
        Integer numValueOf2;
        String strLIZ;
        User user;
        boolean z;
        User userLIZIZ;
        float fFloatValue;
        String awemeId;
        User userLIZIZ2;
        Intrinsics.checkNotNullParameter(params, "params");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", params.LIZ);
        CommentRoot<?> commentRoot = params.LIZIZ;
        String strLIZ2 = null;
        if (commentRoot != null && (userLIZIZ2 = commentRoot.LIZIZ()) != null) {
            uid = userLIZIZ2.getUid();
        } else {
            uid = null;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", uid);
        Comment comment = params.LIZJ;
        if (comment != null) {
            cid = comment.getCid();
        } else {
            cid = null;
        }
        eventMapBuilderNewBuilder.appendParam("comment_id", cid);
        CommentRoot<?> commentRoot2 = params.LIZIZ;
        if (commentRoot2 != null) {
            str = commentRoot2.LIZ;
        } else {
            str = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", str);
        CommentRoot<?> commentRoot3 = params.LIZIZ;
        if (commentRoot3 != null) {
            commentRoot3.LIZIZ();
        }
        eventMapBuilderNewBuilder.appendParam("is_author", C1044620dBJ.LJIILJJIL(params.LIZIZ));
        Comment comment2 = params.LIZJ;
        if (comment2 != null) {
            numValueOf = Integer.valueOf(C1044620dBJ.LJJIFFI(comment2));
        } else {
            numValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("is_cmt_author", numValueOf);
        eventMapBuilderNewBuilder.appendParam("button_type", params.LIZLLL);
        eventMapBuilderNewBuilder.appendParam("bubble_type", params.LJ);
        if (params.LJFF != null) {
            numValueOf2 = Integer.valueOf(FeedDescExternalKt.LJ(r0.longValue() / 1000.0d));
        } else {
            numValueOf2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("audio_duration", numValueOf2);
        if (C1044620dBJ.LJJII(params.LIZJ)) {
            eventMapBuilderNewBuilder.appendParam("relation_tag", 0);
        } else {
            Comment comment3 = params.LIZJ;
            if (comment3 != null && (user = comment3.getUser()) != null) {
                strLIZ = C10YG.LIZ(user);
            } else {
                strLIZ = null;
            }
            eventMapBuilderNewBuilder.appendParam("relation_tag", strLIZ);
        }
        CommentRoot<?> commentRoot4 = params.LIZIZ;
        if (commentRoot4 != null && commentRoot4.LJ()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            eventMapBuilderNewBuilder.appendParam("relation_tag_author", 0);
        } else {
            CommentRoot<?> commentRoot5 = params.LIZIZ;
            if (commentRoot5 != null && (userLIZIZ = commentRoot5.LIZIZ()) != null) {
                strLIZ2 = C10YG.LIZ(userLIZIZ);
            }
            eventMapBuilderNewBuilder.appendParam("relation_tag_author", strLIZ2);
        }
        if (Intrinsics.areEqual(params.LJII, Boolean.FALSE)) {
            eventMapBuilderNewBuilder.appendParam("play_from_start", 1);
        }
        Float f = params.LJI;
        if (f != null && !Float.isNaN(f.floatValue())) {
            fFloatValue = params.LJI.floatValue();
        } else {
            fFloatValue = 0.0f;
        }
        eventMapBuilderNewBuilder.appendParam("cmt_audio_volume", Float.valueOf(fFloatValue));
        Comment comment4 = params.LIZJ;
        if (comment4 != null && (awemeId = comment4.getAwemeId()) != null) {
            eventMapBuilderNewBuilder.appendParam("video_volume", Float.valueOf(ISmartVolumeService.CC.get().getTargetLoudness(awemeId, LiveAudienceAvatarConfig.DEFAULT)));
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("cmt_audio_play", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.statistics.AudioCommentStatistics", "com.ss.android.ugc.aweme.comment.statistics.AudioCommentStatistics", "mobCommentAudioClick", "(Lcom/ss/android/ugc/aweme/comment/statistics/CommentAudioMobParams;)V", "0");
    }

    public static void LJFF(CommentRoot commentRoot, String str) {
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
        TrackerAttributionWrapper.mobClickHelperOnEventV3("cmt_mic_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.statistics.AudioCommentStatistics", "com.ss.android.ugc.aweme.comment.statistics.AudioCommentStatistics", "mobMicClick", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/comment/root/CommentRoot;)V", "0");
    }

    public static void LIZIZ(String str, CommentRoot commentRoot, Long l, boolean z) {
        String uid;
        String str2;
        User userLIZIZ;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        String string = null;
        if (commentRoot != null && (userLIZIZ = commentRoot.LIZIZ()) != null) {
            uid = userLIZIZ.getUid();
        } else {
            uid = null;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", uid);
        if (commentRoot != null) {
            str2 = commentRoot.LIZ;
        } else {
            str2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", str2);
        if (commentRoot != null) {
            commentRoot.LIZIZ();
        }
        eventMapBuilderNewBuilder.appendParam("is_author", C1044620dBJ.LJIILJJIL(commentRoot));
        if (l != null) {
            string = Integer.valueOf(FeedDescExternalKt.LJ(l.longValue() / 1000.0d)).toString();
        }
        eventMapBuilderNewBuilder.appendParam("duration", string);
        eventMapBuilderNewBuilder.appendParam("is_cleared", C987580bhJ.LIZ(z));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("cmt_audio_record", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.statistics.AudioCommentStatistics", "com.ss.android.ugc.aweme.comment.statistics.AudioCommentStatistics", "mobAudioRecord", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/comment/root/CommentRoot;Ljava/lang/Long;Z)V", "0");
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00a6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(com.ss.android.ugc.aweme.comment.root.CommentRoot r9, com.ss.android.ugc.aweme.comment.model.Comment r10, java.lang.Long r11, java.lang.String r12) {
        /*
            java.lang.String r6 = "cmt_audio_play_finish"
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r5 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            r4 = 0
            if (r9 == 0) goto Lc4
            com.ss.android.ugc.aweme.profile.model.User r0 = r9.LIZIZ()
            if (r0 == 0) goto Lc4
            java.lang.String r1 = r0.getUid()
        L13:
            java.lang.String r0 = "author_id"
            r5.appendParam(r0, r1)
            if (r10 == 0) goto Lc1
            java.lang.String r1 = r10.getCid()
        L1e:
            java.lang.String r0 = "comment_id"
            r5.appendParam(r0, r1)
            if (r9 == 0) goto Lbe
            java.lang.String r1 = r9.LIZ
        L27:
            java.lang.String r0 = "group_id"
            r5.appendParam(r0, r1)
            if (r9 == 0) goto L31
            r9.LIZIZ()
        L31:
            java.lang.String r1 = X.C1044620dBJ.LJIILJJIL(r9)
            java.lang.String r0 = "is_author"
            r5.appendParam(r0, r1)
            if (r10 == 0) goto Lbc
            int r0 = X.C1044620dBJ.LJJIFFI(r10)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
        L44:
            java.lang.String r0 = "is_cmt_author"
            r5.appendParam(r0, r1)
            if (r11 == 0) goto Lba
            long r2 = r11.longValue()
            double r0 = (double) r2
            r2 = 4652007308841189376(0x408f400000000000, double:1000.0)
            double r0 = r0 / r2
            int r0 = com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt.LJ(r0)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
        L5e:
            java.lang.String r0 = "audio_duration"
            r5.appendParam(r0, r1)
            java.lang.String r0 = "bubble_type"
            r5.appendParam(r0, r12)
            boolean r0 = X.C1044620dBJ.LJJII(r10)
            java.lang.String r1 = "relation_tag"
            r2 = 0
            if (r0 == 0) goto La8
            r5.appendParam(r1, r2)
        L74:
            if (r9 == 0) goto La6
            boolean r1 = r9.LJ()
            r0 = 1
            if (r1 != r0) goto La6
        L7d:
            java.lang.String r1 = "relation_tag_author"
            if (r0 == 0) goto L96
            r5.appendParam(r1, r2)
        L84:
            java.util.Map r7 = r5.builder()
            java.lang.String r8 = "com.ss.android.ugc.aweme.comment.statistics.AudioCommentStatistics"
            java.lang.String r9 = "com.ss.android.ugc.aweme.comment.statistics.AudioCommentStatistics"
            java.lang.String r10 = "mobAudioPlayFinish"
            java.lang.String r11 = "(Lcom/ss/android/ugc/aweme/comment/root/CommentRoot;Lcom/ss/android/ugc/aweme/comment/model/Comment;Ljava/lang/Long;Ljava/lang/String;)V"
            java.lang.String r12 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r6, r7, r8, r9, r10, r11, r12)
            return
        L96:
            if (r9 == 0) goto La2
            com.ss.android.ugc.aweme.profile.model.User r0 = r9.LIZIZ()
            if (r0 == 0) goto La2
            java.lang.String r4 = X.C10YG.LIZ(r0)
        La2:
            r5.appendParam(r1, r4)
            goto L84
        La6:
            r0 = 0
            goto L7d
        La8:
            if (r10 == 0) goto Lb8
            com.ss.android.ugc.aweme.profile.model.User r0 = r10.getUser()
            if (r0 == 0) goto Lb8
            java.lang.String r0 = X.C10YG.LIZ(r0)
        Lb4:
            r5.appendParam(r1, r0)
            goto L74
        Lb8:
            r0 = r4
            goto Lb4
        Lba:
            r1 = r4
            goto L5e
        Lbc:
            r1 = r4
            goto L44
        Lbe:
            r1 = r4
            goto L27
        Lc1:
            r1 = r4
            goto L1e
        Lc4:
            r1 = r4
            goto L13
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1063490dfk.LIZ(com.ss.android.ugc.aweme.comment.root.CommentRoot, com.ss.android.ugc.aweme.comment.model.Comment, java.lang.Long, java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00bb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZLLL(java.lang.Long r10, com.ss.android.ugc.aweme.comment.root.CommentRoot r11, com.ss.android.ugc.aweme.comment.model.Comment r12, java.lang.String r13, java.lang.Long r14) {
        /*
            java.lang.String r8 = "cmt_audio_play_time"
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r5 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            r4 = 0
            if (r11 == 0) goto Ldc
            com.ss.android.ugc.aweme.profile.model.User r0 = r11.LIZIZ()
            if (r0 == 0) goto Ldc
            java.lang.String r1 = r0.getUid()
        L13:
            java.lang.String r0 = "author_id"
            r5.appendParam(r0, r1)
            if (r12 == 0) goto Ld9
            java.lang.String r1 = r12.getCid()
        L1e:
            java.lang.String r0 = "comment_id"
            r5.appendParam(r0, r1)
            if (r11 == 0) goto Ld6
            java.lang.String r1 = r11.LIZ
        L27:
            java.lang.String r0 = "group_id"
            r5.appendParam(r0, r1)
            if (r11 == 0) goto L31
            r11.LIZIZ()
        L31:
            java.lang.String r1 = X.C1044620dBJ.LJIILJJIL(r11)
            java.lang.String r0 = "is_author"
            r5.appendParam(r0, r1)
            if (r12 == 0) goto Ld3
            int r0 = X.C1044620dBJ.LJJIFFI(r12)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
        L44:
            java.lang.String r0 = "is_cmt_author"
            r5.appendParam(r0, r1)
            java.lang.String r0 = "bubble_type"
            r5.appendParam(r0, r13)
            r6 = 4652007308841189376(0x408f400000000000, double:1000.0)
            if (r14 == 0) goto Ld1
            long r2 = r14.longValue()
            double r0 = (double) r2
            double r0 = r0 / r6
            int r0 = com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt.LJ(r0)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
        L63:
            java.lang.String r0 = "audio_duration"
            r5.appendParam(r0, r1)
            if (r10 == 0) goto Lcf
            long r2 = r10.longValue()
            double r0 = (double) r2
            double r0 = r0 / r6
            int r0 = com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt.LJ(r0)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
        L78:
            java.lang.String r0 = "audio_play_time"
            r5.appendParam(r0, r1)
            boolean r0 = X.C1044620dBJ.LJJII(r12)
            java.lang.String r1 = "relation_tag"
            r2 = 0
            if (r0 == 0) goto Lbd
            r5.appendParam(r1, r2)
        L89:
            if (r11 == 0) goto Lbb
            boolean r1 = r11.LJ()
            r0 = 1
            if (r1 != r0) goto Lbb
        L92:
            java.lang.String r1 = "relation_tag_author"
            if (r0 == 0) goto Lab
            r5.appendParam(r1, r2)
        L99:
            java.util.Map r9 = r5.builder()
            java.lang.String r10 = "com.ss.android.ugc.aweme.comment.statistics.AudioCommentStatistics"
            java.lang.String r11 = "com.ss.android.ugc.aweme.comment.statistics.AudioCommentStatistics"
            java.lang.String r12 = "mobCommentAudioPlayTime"
            java.lang.String r13 = "(Ljava/lang/Long;Lcom/ss/android/ugc/aweme/comment/root/CommentRoot;Lcom/ss/android/ugc/aweme/comment/model/Comment;Ljava/lang/String;Ljava/lang/Long;)V"
            java.lang.String r14 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r8, r9, r10, r11, r12, r13, r14)
            return
        Lab:
            if (r11 == 0) goto Lb7
            com.ss.android.ugc.aweme.profile.model.User r0 = r11.LIZIZ()
            if (r0 == 0) goto Lb7
            java.lang.String r4 = X.C10YG.LIZ(r0)
        Lb7:
            r5.appendParam(r1, r4)
            goto L99
        Lbb:
            r0 = 0
            goto L92
        Lbd:
            if (r12 == 0) goto Lcd
            com.ss.android.ugc.aweme.profile.model.User r0 = r12.getUser()
            if (r0 == 0) goto Lcd
            java.lang.String r0 = X.C10YG.LIZ(r0)
        Lc9:
            r5.appendParam(r1, r0)
            goto L89
        Lcd:
            r0 = r4
            goto Lc9
        Lcf:
            r1 = r4
            goto L78
        Ld1:
            r1 = r4
            goto L63
        Ld3:
            r1 = r4
            goto L44
        Ld6:
            r1 = r4
            goto L27
        Ld9:
            r1 = r4
            goto L1e
        Ldc:
            r1 = r4
            goto L13
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1063490dfk.LIZLLL(java.lang.Long, com.ss.android.ugc.aweme.comment.root.CommentRoot, com.ss.android.ugc.aweme.comment.model.Comment, java.lang.String, java.lang.Long):void");
    }

    public static void LJ(Comment comment, CommentRoot commentRoot, Long l, String str, String str2) {
        String uid;
        String cid;
        String str3;
        Integer numValueOf;
        User userLIZIZ;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        Integer numValueOf2 = null;
        if (commentRoot != null && (userLIZIZ = commentRoot.LIZIZ()) != null) {
            uid = userLIZIZ.getUid();
        } else {
            uid = null;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", uid);
        if (comment != null) {
            cid = comment.getCid();
        } else {
            cid = null;
        }
        eventMapBuilderNewBuilder.appendParam("comment_id", cid);
        if (commentRoot != null) {
            str3 = commentRoot.LIZ;
        } else {
            str3 = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", str3);
        if (commentRoot != null) {
            commentRoot.LIZIZ();
        }
        eventMapBuilderNewBuilder.appendParam("is_author", C1044620dBJ.LJIILJJIL(commentRoot));
        if (comment != null) {
            numValueOf = Integer.valueOf(C1044620dBJ.LJJIFFI(comment));
        } else {
            numValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("is_cmt_author", numValueOf);
        eventMapBuilderNewBuilder.appendParam("bubble_type", str2);
        if (l != null) {
            numValueOf2 = Integer.valueOf(FeedDescExternalKt.LJ(l.longValue() / 1000.0d));
        }
        eventMapBuilderNewBuilder.appendParam("audio_duration", numValueOf2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("cmt_audio_play_stop", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.statistics.AudioCommentStatistics", "com.ss.android.ugc.aweme.comment.statistics.AudioCommentStatistics", "mobCommentAudioStop", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/comment/root/CommentRoot;Lcom/ss/android/ugc/aweme/comment/model/Comment;Ljava/lang/String;Ljava/lang/Long;)V", "0");
    }

    public static void LJI(Comment comment, CommentRoot commentRoot, Long l, String str, String str2) {
        String uid;
        String cid;
        String str3;
        Integer numValueOf;
        User userLIZIZ;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Integer numValueOf2 = null;
        if (commentRoot != null && (userLIZIZ = commentRoot.LIZIZ()) != null) {
            uid = userLIZIZ.getUid();
        } else {
            uid = null;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", uid);
        if (comment != null) {
            cid = comment.getCid();
        } else {
            cid = null;
        }
        eventMapBuilderNewBuilder.appendParam("comment_id", cid);
        if (commentRoot != null) {
            str3 = commentRoot.LIZ;
        } else {
            str3 = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", str3);
        if (commentRoot != null) {
            commentRoot.LIZIZ();
        }
        eventMapBuilderNewBuilder.appendParam("is_author", C1044620dBJ.LJIILJJIL(commentRoot));
        if (comment != null) {
            numValueOf = Integer.valueOf(C1044620dBJ.LJJIFFI(comment));
        } else {
            numValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("is_cmt_author", numValueOf);
        eventMapBuilderNewBuilder.appendParam("bubble_type", str);
        eventMapBuilderNewBuilder.appendParam("slide_way", str2);
        if (l != null) {
            numValueOf2 = Integer.valueOf(FeedDescExternalKt.LJ(l.longValue() / 1000.0d));
        }
        eventMapBuilderNewBuilder.appendParam("slide_play_time", numValueOf2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("slide_audio_bar", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.statistics.AudioCommentStatistics", "com.ss.android.ugc.aweme.comment.statistics.AudioCommentStatistics", "mobSlideAudioBar", "(Lcom/ss/android/ugc/aweme/comment/root/CommentRoot;Lcom/ss/android/ugc/aweme/comment/model/Comment;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)V", "0");
    }
}
