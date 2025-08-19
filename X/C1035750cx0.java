package X;

import kotlin.Deprecated;

@Deprecated(message = "耦合度治理后删除，已迁移到forward模块")
/* renamed from: X.0cx0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1035750cx0 {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Removed duplicated region for block: B:33:0x008f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(java.lang.String r18, com.ss.android.ugc.aweme.comment.model.Comment r19, com.ss.android.ugc.aweme.feed.model.Aweme r20, java.lang.String r21) {
        /*
            java.lang.String r15 = "beside_comment_share_to_diary_button"
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r2 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            java.lang.String r0 = "enter_from"
            r1 = r21
            r2.appendParam(r0, r1)
            java.lang.String r1 = "enter_method"
            java.lang.String r0 = "comment_share"
            r2.appendParam(r1, r0)
            java.lang.String r0 = "action_type"
            r1 = r18
            r2.appendParam(r0, r1)
            java.lang.String r3 = ""
            if (r20 == 0) goto L25
            java.lang.String r1 = r20.getAid()
            if (r1 != 0) goto L26
        L25:
            r1 = r3
        L26:
            java.lang.String r0 = "group_id"
            r2.appendParam(r0, r1)
            if (r20 == 0) goto L33
            java.lang.String r1 = r20.getAuthorUid()
            if (r1 != 0) goto L34
        L33:
            r1 = r3
        L34:
            java.lang.String r0 = "author_id"
            r2.appendParam(r0, r1)
            if (r19 == 0) goto L41
            java.lang.String r1 = r19.getCid()
            if (r1 != 0) goto L42
        L41:
            r1 = r3
        L42:
            java.lang.String r0 = "comment_id"
            r2.appendParam(r0, r1)
            if (r19 == 0) goto L8f
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            boolean r0 = X.C1044620dBJ.LJJIJIIJI(r19)
            if (r0 == 0) goto L59
            java.lang.String r0 = "pic"
            r6.add(r0)
        L59:
            java.lang.String r1 = r19.getText()
            boolean r0 = com.ss.android.ugc.aweme.utils.StringExtKt.isNotNullOrEmpty(r1)
            if (r0 == 0) goto L7f
            com.bytedance.ies.ugc.appcontext.AppContextManager r0 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE
            android.content.Context r0 = r0.getApplicationContext()
            int r5 = com.ss.android.ugc.aweme.emoji.utils.EmojiViewHelper.LIZJ(r0, r1)
            java.lang.String r4 = "text"
            if (r5 == 0) goto Le1
            r0 = 1
            java.lang.String r1 = "emoji"
            if (r5 == r0) goto Ldd
            r0 = 2
            if (r5 != r0) goto L7f
            r6.add(r4)
            r6.add(r1)
        L7f:
            java.lang.String r7 = ","
            r8 = 0
            r10 = 0
            r13 = 62
            r9 = r8
            r11 = r8
            r12 = r8
            r14 = r8
            java.lang.String r1 = kotlin.collections.CollectionsKt.joinToString$default(r6, r7, r8, r9, r10, r11, r12, r13, r14)
            if (r1 != 0) goto L90
        L8f:
            r1 = r3
        L90:
            java.lang.String r0 = "share_comment_type"
            r2.appendParam(r0, r1)
            if (r19 == 0) goto Ldb
            int r0 = r19.getDiggCount()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
        L9f:
            java.lang.String r0 = "comment_like_cnt"
            r2.appendParam(r0, r1)
            if (r19 == 0) goto Lb3
            com.ss.android.ugc.aweme.profile.model.User r0 = r19.getUser()
            if (r0 == 0) goto Lb3
            java.lang.String r0 = r0.getUid()
            if (r0 == 0) goto Lb3
            r3 = r0
        Lb3:
            java.lang.String r0 = "share_comment_to_user_id"
            r2.appendParam(r0, r3)
            if (r19 == 0) goto Ld9
            int r0 = X.C1044620dBJ.LJJIFFI(r19)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
        Lc2:
            java.lang.String r0 = "is_user_comment"
            r2.appendParam(r0, r1)
            java.util.Map r16 = r2.builder()
            java.lang.String r17 = "com.ss.android.ugc.aweme.comment.statistics.CommentShareStatistics"
            java.lang.String r18 = "com.ss.android.ugc.aweme.comment.statistics.CommentShareStatistics"
            java.lang.String r19 = "mobShareItemAction"
            java.lang.String r20 = "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/comment/model/Comment;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;)V"
            java.lang.String r21 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r15, r16, r17, r18, r19, r20, r21)
            return
        Ld9:
            r1 = 0
            goto Lc2
        Ldb:
            r1 = r3
            goto L9f
        Ldd:
            r6.add(r1)
            goto L7f
        Le1:
            r6.add(r4)
            goto L7f
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1035750cx0.LIZ(java.lang.String, com.ss.android.ugc.aweme.comment.model.Comment, com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String):void");
    }
}
