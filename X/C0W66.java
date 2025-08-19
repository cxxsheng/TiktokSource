package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;

/* renamed from: X.0W66, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0W66 {
    public static void LIZ(int i, int i2, String str) {
        String str2;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        String str3 = "friends";
        if (i2 == 0) {
            str2 = "public";
        } else if (i2 == 1) {
            str2 = "private";
        } else if (i2 == 2) {
            str2 = "friends";
        } else {
            str2 = "";
        }
        eventMapBuilderNewBuilder.appendParam("to_status", str2);
        if (i == 0) {
            str3 = "public";
        } else if (i == 1) {
            str3 = "private";
        } else if (i != 2) {
            str3 = "";
        }
        eventMapBuilderNewBuilder.appendParam("from_status", str3);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("like_information_button_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.utils.SettingsHelper", "com.ss.android.ugc.aweme.utils.SettingsHelper", "sendLikeVideoControlMobEvent", "(IILjava/lang/String;)V", ProfileManager.VERSION);
    }
}
