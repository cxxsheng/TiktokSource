package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01xh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C545401xh {
    @JvmStatic
    public static final void LIZ(String action, String key, Function1<? super EventMapBuilder, Unit> function1) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(key, "key");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        function1.invoke(eventMapBuilderNewBuilder);
        eventMapBuilderNewBuilder.appendParam("detect_action", action);
        eventMapBuilderNewBuilder.appendParam("user_id", AccountProxyService.userService().getCurUserId());
        eventMapBuilderNewBuilder.appendParam("action_key", key);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("comment_detect_event", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.monitor.DetectMobUtils", "com.ss.android.ugc.aweme.monitor.DetectMobUtils", "uploadMonitorMob", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", ProfileManager.VERSION);
    }
}
