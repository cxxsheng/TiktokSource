package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aWz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C942740aWz {
    @JvmStatic
    public static final void LIZ(String userId, String feedbackType, String actionType) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(feedbackType, "feedbackType");
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "chat_message");
        eventMapBuilderNewBuilder.appendParam("from_user_id", userId);
        eventMapBuilderNewBuilder.appendParam("feedback_type", feedbackType);
        eventMapBuilderNewBuilder.appendParam("action_type", actionType);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("feedback_to_fans_notice_popup", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.socialnotice.view.diyview.thanks.ThanksDiggMobHelper", "com.ss.android.ugc.aweme.socialnotice.view.diyview.thanks.ThanksDiggMobHelper", "mobThanksDiggDialog", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
    }
}
