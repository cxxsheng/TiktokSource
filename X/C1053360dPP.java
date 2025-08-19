package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.statistics.CommentMobParameters;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dPP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1053360dPP {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZIZ(CommentMobParameters commentMobParameters) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", commentMobParameters.getEnterFrom());
        eventMapBuilderNewBuilder.appendParam("author_id", commentMobParameters.getAuthorId());
        eventMapBuilderNewBuilder.appendParam("group_id", commentMobParameters.getGroupId());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("show_posted_comment_emoji", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.social.statistics.CommentGifStatistics", "com.ss.android.ugc.aweme.social.statistics.CommentGifStatistics", "sendCommentShowGif", "(Lcom/ss/android/ugc/aweme/comment/statistics/CommentMobParameters;)V", ProfileManager.VERSION);
    }

    @JvmStatic
    public static final void LIZ(String str, String buttonType) {
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParam("button_type", buttonType);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_comment_emoji_button", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.social.statistics.CommentGifStatistics", "com.ss.android.ugc.aweme.social.statistics.CommentGifStatistics", "sendCommentGifAction", "(Ljava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
    }
}
