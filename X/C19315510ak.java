package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;

/* renamed from: X.10ak, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19315510ak {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String str) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParam("enter_method", "click_inner_push");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_message_fans", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.socialnotice.innerpush.SocialInnerPushMobHelper", "com.ss.android.ugc.aweme.socialnotice.innerpush.SocialInnerPushMobHelper", "mobEnterMessageFans", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
