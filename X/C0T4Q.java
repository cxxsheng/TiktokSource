package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.publish.settingsmanager.apimanager.PageApi;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0T4Q, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0T4Q {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(EventMapBuilder eventMapBuilder, PublishData publishData, PageApi.PageType pageType) {
        String str;
        Intrinsics.checkNotNullParameter(eventMapBuilder, "eventMapBuilder");
        Intrinsics.checkNotNullParameter(publishData, "publishData");
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        BaseShortVideoContext baseShortVideoContextLIZ = C718210Rzc.LIZ(publishData);
        String strLIZIZ = C425670Gfq.LIZIZ(baseShortVideoContextLIZ);
        String strLIZ = C425670Gfq.LIZ(baseShortVideoContextLIZ);
        if (pageType == PageApi.PageType.PUBLISH_PAGE) {
            str = "video_post_page";
        } else {
            str = "video_edit_page";
        }
        eventMapBuilder.appendParam("enter_from", str);
        eventMapBuilder.appendParam("creation_id", baseShortVideoContextLIZ.getEditContextModel().getCreationId());
        eventMapBuilder.appendParam("shoot_way", baseShortVideoContextLIZ.getEditReportModel().getShootWay());
        eventMapBuilder.appendParam("content_type", strLIZIZ);
        eventMapBuilder.appendParam("content_source", strLIZ);
    }
}
