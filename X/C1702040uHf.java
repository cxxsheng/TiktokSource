package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.PageLayoutSetting;
import com.ss.ugc.aweme.ChanFeedVideoStruct;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.0uHf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1702040uHf {
    public static final Set<String> LIZ = new LinkedHashSet();

    public static void LIZ(int i, Aweme aweme, int i2, int i3, boolean z) {
        String str;
        Set<String> set = LIZ;
        if (CollectionsKt___CollectionsKt.contains(set, aweme.getAid())) {
            return;
        }
        String aid = aweme.getAid();
        if (aid == null) {
            aid = "";
        }
        set.add(aid);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam(PushMessageHelper.ERROR_TYPE, i);
        eventMapBuilderNewBuilder.appendParam("aid", aweme.getAid());
        eventMapBuilderNewBuilder.appendParam("position", i2);
        eventMapBuilderNewBuilder.appendParam("log_id", aweme.getRequestId());
        eventMapBuilderNewBuilder.appendParam("origin_card_type", C1702050uHg.LIZ(aweme));
        eventMapBuilderNewBuilder.appendParam("trans_card_type", C1702050uHg.LIZIZ(aweme));
        ChanFeedVideoStruct chanFeedVideoStruct = aweme.chanFeedVideo;
        if (chanFeedVideoStruct != null) {
            str = chanFeedVideoStruct.source;
        } else {
            str = null;
        }
        eventMapBuilderNewBuilder.appendParam("video_source", str);
        eventMapBuilderNewBuilder.appendParam("layout_strategy", PageLayoutSetting.LIZLLL().LIZ());
        eventMapBuilderNewBuilder.appendParam("small_card_cnt", i3);
        eventMapBuilderNewBuilder.appendParam("is_fixed", Boolean.valueOf(z));
        eventMapBuilderNewBuilder.appendParam("is_new_arch", Boolean.TRUE);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_mediumvideo_layout_monitor", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.ml.video.channel.newarch.layout.monitor.LayoutMonitor", "com.ss.android.ugc.aweme.ml.video.channel.newarch.layout.monitor.LayoutMonitor", "sendEvent", "(ILcom/ss/android/ugc/aweme/feed/model/Aweme;IIZ)V", "0");
    }
}
