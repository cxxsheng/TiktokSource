package X;

import android.text.TextUtils;
import android.view.View;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.tools.external.changeban.FeedChangeBanMusicHelper;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0l45, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1347660l45 extends FeedBottomBasePresenter {
    public FeedChangeBanMusicHelper s;

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
    public final int LJJJJZ() {
        return R.color.__res_0x7f06028c;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
    public final void LJJJLL() {
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
    public final void LJJL() {
        String eventType;
        VideoItemParams videoItemParamsLJJIZ;
        if (!isVideoItemParamInitialized() || (videoItemParamsLJJIZ = LJJIZ()) == null || (eventType = videoItemParamsLJJIZ.getEventType()) == null) {
            eventType = "";
        }
        if (TextUtils.equals("message", eventType)) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", eventType);
            eventMapBuilderNewBuilder.appendParam("enter_method", "inner_letter");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("click_music_mute_detail", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.tools.external.changeban.FeedBottomChangBanMusicPresenter", "com.ss.android.ugc.aweme.tools.external.changeban.FeedBottomChangBanMusicPresenter", "mobShowRealImpl", "()V", "0");
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter, com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJIJIL() {
        String eventType;
        Aweme awemeLJJIJLIJ;
        VideoItemParams videoItemParamsLJJIZ;
        if (!isVideoItemParamInitialized() || (videoItemParamsLJJIZ = LJJIZ()) == null || (eventType = videoItemParamsLJJIZ.getEventType()) == null) {
            eventType = "";
        }
        if (LJJIJLIJ() != null) {
            C1347650l44 c1347650l44 = C1347650l44.LIZ;
            Aweme awemeLJJIJLIJ2 = LJJIJLIJ();
            c1347650l44.getClass();
            if (C1347650l44.LIZLLL(awemeLJJIJLIJ2, eventType) && ((awemeLJJIJLIJ = LJJIJLIJ()) == null || !awemeLJJIJLIJ.isNoRightAndShouldTell())) {
                getQuery().LJIIJ(R.id.lo0).LJJIJLIJ(0);
                getQuery().LJJ(new ALambdaS859S0100000_28(this, 964));
                LJJJZ();
                getQuery().LJIIJ(R.id.lo0).LJJIJLIJ(0);
                return;
            }
        }
        getQuery().LJIIJ(R.id.lo0).LJJIJLIJ(8);
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter, com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJIL(View view, QModel qModel) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (LJJIJLIJ() == null) {
            return;
        }
        super.LJJJIL(view, qModel);
        getQuery().LJIIJ(R.id.r_a_res_0x7f0a78d4).LJJIJLIJ(8);
        getQuery().LJIIJ(R.id.lo0).LJJIJLIJ(0);
        getQuery().LJJ(new ALambdaS859S0100000_28(this, 964));
    }
}
