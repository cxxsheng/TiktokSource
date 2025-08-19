package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;

/* renamed from: X.020R, reason: invalid class name */
/* loaded from: classes.dex */
public final class C020R {
    public static void LIZ(String str) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("reflowStrategy", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("ug_dy_token_friendly_fire", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.backflow.command.patterns.MobUtils", "com.ss.android.ugc.aweme.backflow.command.patterns.MobUtils", "reportTokenFriendlyFire", "(Ljava/lang/String;)V", ProfileManager.VERSION);
    }
}
