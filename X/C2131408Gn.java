package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.channel.repository.filter.NoFilterReason;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08Gn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2131408Gn {
    public static final void LIZ(Aweme aweme, int i, int i2, boolean z, long j, long j2, NoFilterReason noFilterReason) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("aid", aweme.getAid());
        eventMapBuilderNewBuilder.appendParam("log_pb", aweme.getRequestId());
        eventMapBuilderNewBuilder.appendParam("strategy", i);
        eventMapBuilderNewBuilder.appendParam("ttl", i2);
        eventMapBuilderNewBuilder.appendParam("is_eliminate", Boolean.valueOf(z));
        eventMapBuilderNewBuilder.appendParam("last_rep_time", j);
        eventMapBuilderNewBuilder.appendParam("cur_rep_time", j2);
        eventMapBuilderNewBuilder.appendParam("time_gap", j2 - j);
        if (noFilterReason != null) {
            eventMapBuilderNewBuilder.appendParam("no_filter_reason", noFilterReason.ordinal());
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_mediumvideo_data_repeat_error", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.ml.video.channel.repository.filter.RepeatFilterKt", "com.ss.android.ugc.aweme.ml.video.channel.repository.filter.RepeatFilterKt", "mobRepeatError", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;IIZJJLcom/ss/android/ugc/aweme/ml/video/channel/repository/filter/NoFilterReason;)V", ProfileManager.VERSION);
    }
}
