package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;

/* renamed from: X.10Xw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19305310Xw {
    public static String LIZ() {
        if (TiktokSkinHelper.isNightMode()) {
            return "dark";
        }
        return "light";
    }

    public static void LIZIZ(User user, String str, String str2, String str3, String str4) {
        if (!C10W6.LJJI(user)) {
            return;
        }
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("enter_from", str2);
        eventMapBuilder.appendParam("enter_method", str);
        eventMapBuilder.appendParam("is_vs", 1);
        eventMapBuilder.appendParam("official_user_id", user.getUid());
        eventMapBuilder.appendParam("group_id", str3);
        eventMapBuilder.appendParam("author_id", str4);
        eventMapBuilder.appendParam("vs_app_theme", LIZ());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("vs_official_homepage_show", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.vs.VSLoggerUtils", "com.ss.android.ugc.aweme.vs.VSLoggerUtils", "logVSOfficialPageShow", "(Lcom/ss/android/ugc/aweme/profile/model/User;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
    }

    public static void LIZJ(User user, String str, String str2, String str3, String str4, long j) {
        if (!C10W6.LJJI(user)) {
            return;
        }
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("enter_from", str2);
        eventMapBuilder.appendParam("enter_method", str);
        eventMapBuilder.appendParam("is_vs", 1);
        eventMapBuilder.appendParam("official_user_id", user.getUid());
        eventMapBuilder.appendParam("group_id", str3);
        eventMapBuilder.appendParam("author_id", str4);
        eventMapBuilder.appendParam("duration", j);
        eventMapBuilder.appendParam("vs_app_theme", LIZ());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("vs_official_homepage_stay_duration", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.vs.VSLoggerUtils", "com.ss.android.ugc.aweme.vs.VSLoggerUtils", "logVSOfficialPageShowDuration", "(Lcom/ss/android/ugc/aweme/profile/model/User;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V", ProfileManager.VERSION);
    }
}
