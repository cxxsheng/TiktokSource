package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10Ro, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19288910Ro {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZ(User user) {
        return ObjectExtKt.toInt(C1DCZ.LIZIZ.LIZ().LJI(user, "profile_more"));
    }

    public static void LIZJ(User user, String str, String str2) {
        String uid;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        eventMapBuilderNewBuilder.appendParam("to_user_id", uid);
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParam("enter_method", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("friend_cancel", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.util.ProfileMoreMobUtils", "com.ss.android.ugc.aweme.profile.util.ProfileMoreMobUtils", "mobMatesCanceled", "(Lcom/ss/android/ugc/aweme/profile/model/User;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LIZLLL(User user, String actionType, String str) {
        String uid;
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        eventMapBuilderNewBuilder.appendParam("to_user_id", uid);
        eventMapBuilderNewBuilder.appendParam("action_type", actionType);
        eventMapBuilderNewBuilder.appendParam("is_friend", LIZ(user));
        eventMapBuilderNewBuilder.appendParam("enter_method", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("remove_follow", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.util.ProfileMoreMobUtils", "com.ss.android.ugc.aweme.profile.util.ProfileMoreMobUtils", "mobRemoveFollowAction", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/profile/model/User;Ljava/lang/String;)V", "0");
    }

    public static void LIZIZ(int i, User user, String actionType, String str, String str2) {
        String uid;
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        eventMapBuilderNewBuilder.appendParam("to_user_id", uid);
        eventMapBuilderNewBuilder.appendParam("action_type", actionType);
        eventMapBuilderNewBuilder.appendParam("enter_method", str);
        eventMapBuilderNewBuilder.appendParam("enter_from", str2);
        eventMapBuilderNewBuilder.appendParam("is_cancel_follow", i);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("remove_friend", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.util.ProfileMoreMobUtils", "com.ss.android.ugc.aweme.profile.util.ProfileMoreMobUtils", "mobCancelMatesAction", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/profile/model/User;Ljava/lang/String;Ljava/lang/String;I)V", "0");
    }
}
