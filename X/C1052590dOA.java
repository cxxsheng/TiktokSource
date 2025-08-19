package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.experiment.CommentErrorMonitorExp;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dOA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1052590dOA {
    @JvmStatic
    public static final void LIZ(C1052540dO5 error, boolean z, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(error, "error");
        if (!((Boolean) CommentErrorMonitorExp.LIZ.getValue()).booleanValue()) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam(PushMessageHelper.ERROR_MESSAGE, error.toString());
        eventMapBuilderNewBuilder.appendParam("user_id", AccountProxyService.userService().getCurUserId());
        eventMapBuilderNewBuilder.appendParam("is_error", Boolean.valueOf(z));
        eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, error.LIZ.name());
        if (map != null) {
            eventMapBuilderNewBuilder.appendParam(map);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("comment_error_monitor", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.monitor.CommentErrorMonitor", "com.ss.android.ugc.aweme.monitor.CommentErrorMonitor", "monitor", "(Lcom/ss/android/ugc/aweme/monitor/ErrorBuilder;ZLjava/util/Map;)V", ProfileManager.VERSION);
    }
}
