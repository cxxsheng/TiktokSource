package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0dQq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1054250dQq {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:219:0x03e2  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZ(com.ss.android.ugc.aweme.comment.root.CommentRoot<?> r11, com.ss.android.ugc.aweme.comment.model.Comment r12, com.ss.android.ugc.aweme.comment.model.Comment r13, com.ss.android.ugc.aweme.comment.param.PublishMobParam r14) {
        /*
            Method dump skipped, instructions count: 1208
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1054250dQq.LIZ(com.ss.android.ugc.aweme.comment.root.CommentRoot, com.ss.android.ugc.aweme.comment.model.Comment, com.ss.android.ugc.aweme.comment.model.Comment, com.ss.android.ugc.aweme.comment.param.PublishMobParam):void");
    }

    @JvmStatic
    public static final void LIZIZ(Integer num, String str, String str2, String str3, String str4, String str5) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParamIfNotNull("enter_from", str2);
        eventMapBuilderNewBuilder.appendParamIfNotNull("comment_id", str4);
        eventMapBuilderNewBuilder.appendParamIfNotNull("comment_category", str5);
        eventMapBuilderNewBuilder.appendParamIfNotNull("group_id", str3);
        eventMapBuilderNewBuilder.appendParamIfNotNull("author_id", str);
        eventMapBuilderNewBuilder.appendParam("is_author", num);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("cmt_publish_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.statistics.PublishCommentStatistics", "com.ss.android.ugc.aweme.comment.statistics.PublishCommentStatistics", "sendPublishBtnShowEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", ProfileManager.VERSION);
    }
}
