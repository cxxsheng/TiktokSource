package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0dlQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1067010dlQ {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZIZ(String str, String str2, String str3, String str4) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParamIfNotNull("enter_from", str);
        eventMapBuilderNewBuilder.appendParamIfNotNull("group_id", str2);
        eventMapBuilderNewBuilder.appendParamIfNotNull("author_id", str3);
        eventMapBuilderNewBuilder.appendParamIfNotNull("relation_tag", str4);
        eventMapBuilderNewBuilder.appendParamIfNotNull("comment_category", "original");
        eventMapBuilderNewBuilder.appendParamIfNotNull("enter_method", "long_press_comment");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_text", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.statistics.FeedCommentStatistics", "com.ss.android.ugc.aweme.comment.statistics.FeedCommentStatistics", "mobFeedQuickCommentInputKeyboardShow", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
    }

    @JvmStatic
    public static final void LIZ(int i, String str, long j, String str2, String str3, String str4) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParamIfNotNull("enter_from", str);
        eventMapBuilderNewBuilder.appendParamIfNotNull("group_id", str2);
        eventMapBuilderNewBuilder.appendParamIfNotNull("author_id", str3);
        eventMapBuilderNewBuilder.appendParamIfNotNull("relation_tag", str4);
        eventMapBuilderNewBuilder.appendParam("outter_comment_cnt", j);
        eventMapBuilderNewBuilder.appendParam("is_author", i);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("long_press_comment", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.statistics.FeedCommentStatistics", "com.ss.android.ugc.aweme.comment.statistics.FeedCommentStatistics", "mobFeedQuickCommentEmojiPanelShow", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JI)V", ProfileManager.VERSION);
    }
}
