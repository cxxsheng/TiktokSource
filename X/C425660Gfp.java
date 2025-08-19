package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Gfp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C425660Gfp {
    public static final Map<String, String> LIZ(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("creation_id", creationData.getEditContextModel().getCreationId());
        eventMapBuilderNewBuilder.appendParam("content_type", CreationReviewerExtKt.LJJIL(creationData));
        eventMapBuilderNewBuilder.appendParam("content_source", CreationReviewerExtKt.LJJIJLIJ(creationData));
        eventMapBuilderNewBuilder.appendParam("shoot_way", creationData.getEditReportModel().getShootWay());
        eventMapBuilderNewBuilder.appendParam("is_note", CreationReviewerExtKt.LLLZ(creationData) ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("is_draft", String.valueOf(ObjectExtKt.toInt(creationData.fromDraft())));
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        return mapBuilder;
    }
}
