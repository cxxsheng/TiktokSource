package X;

import android.view.View;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import kotlin.jvm.internal.ALambdaS293S0300000_19;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Vry, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C815390Vry extends FeedKtAsyncPresenter {
    public static final /* synthetic */ int q = 0;

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJIJIL() {
        String aid;
        if (!getQuery().LJIIZILJ()) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        String eventType = LJJIZ().getEventType();
        String str = "";
        if (eventType == null) {
            eventType = "";
        }
        eventMapBuilderNewBuilder.appendParam("current_page", eventType);
        Aweme aweme = LJJIZ().getAweme();
        if (aweme != null && (aid = aweme.getAid()) != null) {
            str = aid;
        }
        eventMapBuilderNewBuilder.appendParam("from_item_id", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("flow_entrance_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.flow.impl.feed.FeedFlowPresenter", "com.ss.android.ugc.flow.impl.feed.FeedFlowPresenter", "asyncPageSelected", "()V", "0");
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJIL(View view, QModel qModel) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNull(qModel, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.model.VideoItemParams");
        getQuery().LJJ(new ALambdaS293S0300000_19(this, (VideoItemParams) qModel, view, 19));
    }
}
