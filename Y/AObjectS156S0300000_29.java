package Y;

import com.ss.android.ugc.aweme.feed.model.FeedPlayReadyParam;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import kotlin.jvm.functions.Function0;

/* loaded from: classes24.dex */
public class AObjectS156S0300000_29 implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static final Object invoke$0(AObjectS156S0300000_29 aObjectS156S0300000_29) {
        VideoItemParams videoItemParams = (VideoItemParams) aObjectS156S0300000_29.l0;
        FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) aObjectS156S0300000_29.l1;
        FeedPlayReadyParam feedPlayReadyParam = (FeedPlayReadyParam) aObjectS156S0300000_29.l2;
        videoItemParams.mDataCenter.bl1(null, "on_render_ready");
        feedItemFragmentVM.p1.setValue(feedPlayReadyParam.LJI());
        return null;
    }

    public static final Object invoke$1(AObjectS156S0300000_29 aObjectS156S0300000_29) {
        VideoItemParams videoItemParams = (VideoItemParams) aObjectS156S0300000_29.l0;
        FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) aObjectS156S0300000_29.l1;
        FeedPlayReadyParam feedPlayReadyParam = (FeedPlayReadyParam) aObjectS156S0300000_29.l2;
        videoItemParams.mDataCenter.bl1(null, "on_render_ready");
        feedItemFragmentVM.p1.setValue(feedPlayReadyParam.LJI());
        return null;
    }

    public AObjectS156S0300000_29(FeedPlayReadyParam feedPlayReadyParam, VideoItemParams videoItemParams, FeedItemFragmentVM feedItemFragmentVM, int i) {
        this.$t = i;
        this.l0 = videoItemParams;
        this.l1 = feedItemFragmentVM;
        this.l2 = feedPlayReadyParam;
    }
}
