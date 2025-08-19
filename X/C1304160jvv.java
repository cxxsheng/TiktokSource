package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jvv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1304160jvv {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Aweme aweme, String enterFrom, String clickFrom, boolean z, boolean z2, boolean z3) {
        String str;
        String authorUid;
        String str2;
        String aid;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(clickFrom, "clickFrom");
        if (z) {
            str = "turn_on_autoslide";
        } else {
            str = "turn_off_autoslide";
        }
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        String str3 = "";
        if (aweme == null || (authorUid = aweme.getAuthorUid()) == null) {
            authorUid = "";
        }
        eventMapBuilder.appendParam("author_id", authorUid);
        if (aweme != null && (aid = aweme.getAid()) != null) {
            str3 = aid;
        }
        eventMapBuilder.appendParam("group_id", str3);
        eventMapBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilder.appendParam("click_from", clickFrom);
        String str4 = ProfileManager.VERSION;
        if (z2) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "2";
        }
        eventMapBuilder.appendParam("is_pad_landscape", str2);
        if (!z3) {
            str4 = "0";
        }
        eventMapBuilder.appendParam("is_teen_mode", str4);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilder.builder(), "com.ss.android.ugc.aweme.teen.commonfeed.auto.play.TeenAutoPlayMobHelper", "com.ss.android.ugc.aweme.teen.commonfeed.auto.play.TeenAutoPlayMobHelper", "mobIsEnableAutoPlayPad$teen_common_feed_release", "(ZLcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Ljava/lang/String;ZZ)V", "0");
    }
}
