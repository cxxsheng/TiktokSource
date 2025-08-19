package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02ZO, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02ZO {
    public static final String LIZ() {
        String curUserId = AccountProxyService.get().userService().getCurUserId();
        if (curUserId == null) {
            return "";
        }
        return curUserId;
    }

    public static final void LIZIZ(String actionType) {
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("user_id", LIZ());
        eventMapBuilderNewBuilder.appendParam("action_type", actionType);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_live_replay_compilation_publish", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.mix.playback.util.PlaybackMobUtilKt", "com.ss.android.ugc.aweme.mix.playback.util.PlaybackMobUtilKt", "mobPublishBtn", "(Ljava/lang/String;)V", ProfileManager.VERSION);
    }
}
