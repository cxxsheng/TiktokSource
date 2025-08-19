package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.jvm.internal.ALambdaS20S1101000_18;
import kotlin.jvm.internal.ALambdaS2S2102000_18;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0To1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C761980To1 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZJ(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        CreativeMonitorExperiment.LJII("multi_photo_add_picture", new ALambdaS20S1101000_18(creationData, -1, "video_post_page", 4));
    }

    public static void LIZ(CreationData creationData, int i) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        CreativeMonitorExperiment.LJII("delete_multi_photo", new ALambdaS20S1101000_18(creationData, i, "video_post_page", 3));
    }

    public static void LIZLLL(int i, CreationData creationData, int i2) {
        String str;
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        if (i > i2) {
            str = "back";
        } else if (i == i2) {
            str = "none";
        } else {
            str = "forward";
        }
        CreativeMonitorExperiment.LJII("multi_photo_adjust_order", new ALambdaS2S2102000_18(creationData, i2, i, "video_post_page", str, 1));
    }

    public static EventMapBuilder LIZIZ(CreationData creationData, int i, boolean z) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("shoot_way", creationData.getEditReportModel().getShootWay());
        eventMapBuilderNewBuilder.appendParam("creation_id", creationData.getEditContextModel().getCreationId());
        eventMapBuilderNewBuilder.appendParam("content_type", CreationReviewerExtKt.LJJIL(creationData));
        eventMapBuilderNewBuilder.appendParam("content_source", CreationReviewerExtKt.LJJIJLIJ(creationData));
        eventMapBuilderNewBuilder.appendParam("is_infini", 1);
        if (z) {
            eventMapBuilderNewBuilder.appendParam("pic_cnt", creationData.getEditorData().getPackData().size() + 1);
        } else {
            eventMapBuilderNewBuilder.appendParam("pic_cnt", creationData.getEditorData().getPackData().size());
        }
        if (i != -1) {
            eventMapBuilderNewBuilder.appendParam("pic_location", i + 1);
        }
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        return eventMapBuilderNewBuilder;
    }
}
