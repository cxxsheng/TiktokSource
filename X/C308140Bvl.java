package X;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Bvl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C308140Bvl {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(int i, String str, String str2, String eventType, String button, String str3) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(button, "button");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (str == null) {
            str = "";
        }
        eventMapBuilderNewBuilder.appendParam("game_id", str);
        if (str2 == null) {
            str2 = "";
        }
        eventMapBuilderNewBuilder.appendParam("game_name", str2);
        eventMapBuilderNewBuilder.appendParam("enter_from", eventType);
        eventMapBuilderNewBuilder.appendParam("author_id", AccountProxyService.userService().getCurUserId());
        eventMapBuilderNewBuilder.appendParam("video_id", str3);
        eventMapBuilderNewBuilder.appendParam("promote_scene", UGCMonitor.TYPE_VIDEO);
        eventMapBuilderNewBuilder.appendParam("button", button);
        eventMapBuilderNewBuilder.appendParam("show_time", i);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("game_comment_invite_click", eventMapBuilderNewBuilder.builder(), "com.bytedance.android.gamecp_business_impl.service.commentlynx.GamePromoteMob", "com.bytedance.android.gamecp_business_impl.service.commentlynx.GamePromoteMob", "onGameCommentInviteClick", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "0");
    }
}
