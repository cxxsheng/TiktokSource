package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cTh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1017580cTh {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(int i, String aid, String type) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        Intrinsics.checkNotNullParameter(type, "type");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "personal_homepage");
        eventMapBuilderNewBuilder.appendParam("item_id", aid);
        eventMapBuilderNewBuilder.appendParam("position", "top");
        eventMapBuilderNewBuilder.appendParam("msg_type", type);
        eventMapBuilderNewBuilder.appendParam("msg_cnt", i);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_video_msg_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.util.PostUnreadNoticeUtil", "com.ss.android.ugc.aweme.profile.util.PostUnreadNoticeUtil", "msgShowMob", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "0");
    }
}
