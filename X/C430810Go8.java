package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Go8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C430810Go8 {
    public static final EventMapBuilder LIZ(ShortVideoContext shortVideoContext) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "<this>");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("creation_id", shortVideoContext.F);
        eventMapBuilderNewBuilder.appendParam("shoot_way", shortVideoContext.getEditReportModel().getShootWay());
        eventMapBuilderNewBuilder.appendParam("entrance", shortVideoContext.getEditReportModel().getShootEntrance());
        eventMapBuilderNewBuilder.appendParam("content_source", shortVideoContext.getEditReportModel().getContentSource());
        eventMapBuilderNewBuilder.appendParam("content_type", shortVideoContext.getEditReportModel().getContentType());
        eventMapBuilderNewBuilder.appendParam("enter_from", "video_shoot_page");
        return eventMapBuilderNewBuilder;
    }
}
