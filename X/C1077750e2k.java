package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0e2k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1077750e2k {
    @JvmStatic
    public static final void LIZ(C1077760e2l params) {
        Intrinsics.checkNotNullParameter(params, "params");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("group_id", params.LIZLLL);
        eventMapBuilderNewBuilder.appendParam("tab_id", params.LIZIZ);
        eventMapBuilderNewBuilder.appendParam("type", params.LIZ);
        eventMapBuilderNewBuilder.appendParam("duration_total", params.LIZJ);
        Long l = params.LJFF;
        if (l != null) {
            eventMapBuilderNewBuilder.appendParam("duration_load", l.longValue());
        }
        Long l2 = params.LJ;
        if (l2 != null) {
            eventMapBuilderNewBuilder.appendParam("duration_ui", l2.longValue());
        }
        Long l3 = params.LJI;
        if (l3 != null) {
            eventMapBuilderNewBuilder.appendParam("duration_lynxload", l3.longValue());
        }
        Long l4 = params.LJII;
        if (l4 != null) {
            eventMapBuilderNewBuilder.appendParam("duration_dataconversion", l4.longValue());
        }
        Long l5 = params.LJIIIIZZ;
        if (l5 != null) {
            eventMapBuilderNewBuilder.appendParam("duration_lynxui", l5.longValue());
        }
        String str = params.LJIIIZ;
        if (str != null) {
            eventMapBuilderNewBuilder.appendParam(PushMessageHelper.ERROR_TYPE, str);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("comment_action_sli", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.statistics.CommentHunterTabStatistics", "com.ss.android.ugc.aweme.comment.statistics.CommentHunterTabStatistics", "mobCommentHunterTabActionSli", "(Lcom/ss/android/ugc/aweme/comment/statistics/CommentTabSliMobParams;)V", ProfileManager.VERSION);
    }
}
