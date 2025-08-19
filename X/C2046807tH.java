package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.JvmStatic;

/* renamed from: X.07tH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2046807tH {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZ(String str, String str2, String str3) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParamIfNotNull("enter_from", str);
        eventMapBuilderNewBuilder.appendParamIfNotNull("group_id", str2);
        eventMapBuilderNewBuilder.appendParamIfNotNull("author_id", str3);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("quick_cmt_publish_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.statistics.ZeroCommentStatistics", "com.ss.android.ugc.aweme.comment.statistics.ZeroCommentStatistics", "sendEmptyGuideShow", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
    }
}
