package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10a3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19311210a3 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(String eventType, String str) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("event_type", eventType);
        eventMapBuilder.appendParam("enter_from", "other_homepage");
        eventMapBuilder.appendParam("to_user_id", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("follow_post", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.profile.postscript.PostscriptLogger", "com.ss.android.ugc.aweme.profile.postscript.PostscriptLogger", "logFollowPost", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LIZ(String enterFrom, String eventType, String str) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("event_type", eventType);
        eventMapBuilder.appendParam("enter_from", enterFrom);
        if (str != null) {
            eventMapBuilder.appendParam("to_user_id", str);
        }
        eventMapBuilder.builder();
        TrackerAttributionWrapper.mobClickHelperOnEventV3("follow_ask", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.profile.postscript.PostscriptLogger", "com.ss.android.ugc.aweme.profile.postscript.PostscriptLogger", "logFollowAsk", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
