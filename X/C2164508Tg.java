package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;

/* renamed from: X.08Tg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2164508Tg {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String str) {
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        if (str == null) {
            str = "";
        }
        eventMapBuilder.appendParam("enter_from", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_setting_decoration", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.profile.ui.avatar.statistics.AvatarDetailMobUtils", "com.ss.android.ugc.aweme.profile.ui.avatar.statistics.AvatarDetailMobUtils", "mobClickDeco", "(Ljava/lang/String;)V", "0");
    }
}
