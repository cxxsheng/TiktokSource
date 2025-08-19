package X;

import android.view.View;
import com.bytedance.ies.ugc.aweme.hangout.feed.config.FeedScene;
import com.bytedance.ies.ugc.aweme.hangout.feed.vh.presenter.CellShowPresenter;
import com.bytedance.ies.ugc.aweme.hangout.service.HangoutWidgetGuideServiceImpl;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.awemeservice.RequestIdService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14MP, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C14MP extends CellShowPresenter {
    @Override // com.bytedance.ies.ugc.aweme.hangout.feed.vh.presenter.CellShowPresenter
    public final String LJI() {
        Aweme aweme = this.i;
        if (aweme != null) {
            return aweme.getAid();
        }
        return null;
    }

    @Override // com.bytedance.ies.ugc.aweme.hangout.feed.vh.presenter.CellShowPresenter
    public final void LJII() {
        this.l.Wc1(this.f, this.i, this.j);
        FeedScene scene = this.f;
        Aweme aweme = this.i;
        int i = this.j;
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (aweme != null) {
            C14MK.LJIIIZ(scene, aweme, "lfeed_item_show");
            if (C14M7.LIZ[scene.LIZ.ordinal()] == 2) {
                String strLIZIZ = RequestIdService.LJ().LIZIZ(scene.LIZJ, aweme);
                int size = 0;
                if (strLIZIZ == null || strLIZIZ.length() == 0) {
                    strLIZIZ = aweme.getRequestId();
                }
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("request_id", strLIZIZ);
                C14MK.LIZIZ(eventMapBuilderNewBuilder, scene, aweme);
                C14MK.LJ(eventMapBuilderNewBuilder);
                C14MK.LJIIIIZZ(eventMapBuilderNewBuilder);
                C14MK.LJFF(eventMapBuilderNewBuilder, aweme);
                C14MK.LIZ(eventMapBuilderNewBuilder, aweme, i);
                C14MK.LIZLLL(eventMapBuilderNewBuilder, aweme);
                if (aweme.getAwemeType() == 68) {
                    List<ImageUrlStruct> list = aweme.images;
                    if (list != null) {
                        size = list.size();
                    }
                    eventMapBuilderNewBuilder.appendParam("pic_cnt", size);
                }
                C14MK.LJII(eventMapBuilderNewBuilder, aweme);
                C14MK.LIZJ(eventMapBuilderNewBuilder, aweme);
                String strLJFF = C1671410tUG.LJFF(aweme);
                if (strLJFF != null) {
                    eventMapBuilderNewBuilder.appendParam("search_query_all", strLJFF);
                }
                String strLJI = C1671410tUG.LJI(aweme);
                if (strLJI != null) {
                    eventMapBuilderNewBuilder.appendParam("sim_score", strLJI);
                }
                String strLJ = C1671410tUG.LJ(aweme);
                if (strLJ != null) {
                    eventMapBuilderNewBuilder.appendParam("keyphrase_recall_type", strLJ);
                }
                String strLIZ = C1671410tUG.LIZ(aweme);
                if (strLIZ != null) {
                    eventMapBuilderNewBuilder.appendParam("content_understand_info", strLIZ);
                }
                C14MK.LJI(eventMapBuilderNewBuilder, aweme);
                eventMapBuilderNewBuilder.appendParam("list_req_cnt", C1BCM.LJFF(aweme));
                TrackerAttributionWrapper.mobClickHelperOnEventV3("hangout_show", eventMapBuilderNewBuilder.builder(), "com.bytedance.ies.ugc.aweme.hangout.utils.HangoutMob", "com.bytedance.ies.ugc.aweme.hangout.utils.HangoutMob", "mobHangoutShow", "(Lcom/bytedance/ies/ugc/aweme/hangout/feed/config/FeedScene;Lcom/ss/android/ugc/aweme/feed/model/Aweme;I)V", "0");
            }
        }
        HangoutWidgetGuideServiceImpl hangoutWidgetGuideServiceImpl = HangoutWidgetGuideServiceImpl.a;
        HangoutWidgetGuideServiceImpl.LJIL(this.e, this.i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C14MP(View itemView, C1AIX vhContext) {
        super(itemView, vhContext);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(vhContext, "vhContext");
    }
}
