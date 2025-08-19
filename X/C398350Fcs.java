package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fcs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C398350Fcs {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(String str, String actionType) {
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("action_type", actionType);
        eventMapBuilder.appendParam("enter_from", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("obd_bigcard", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.mate.matelist.utils.MateListMobUtils", "com.ss.android.ugc.aweme.mate.matelist.utils.MateListMobUtils", "mobObdBigCard", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LIZ(User user, String str) {
        String uid;
        if (str == null || str.length() == 0) {
            str = "friends_list";
        }
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("enter_from", str);
        eventMapBuilder.appendParam("enter_method", "click");
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        eventMapBuilder.appendParam("to_user_id", uid);
        eventMapBuilder.appendParam("is_friend", ProfileManager.VERSION);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_personal_detail", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.mate.matelist.utils.MateListMobUtils", "com.ss.android.ugc.aweme.mate.matelist.utils.MateListMobUtils", "mobEnterProfile", "(Lcom/ss/android/ugc/aweme/profile/model/User;Ljava/lang/String;)V", "0");
    }
}
