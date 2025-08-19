package Y;

import com.bytedance.android.livesdkapi.depend.live.ILiveRecordService;
import com.ss.android.ugc.aweme.live.Live;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import io.reactivex.functions.Consumer;

/* loaded from: classes37.dex */
public class AConsumerS192S0000000_41 implements Consumer {
    public final int $t;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        switch (this.$t) {
            case 0:
                accept$0(this, obj);
                break;
            case 1:
                LiveOuterService.LJI;
                break;
            case 2:
                LiveOuterService.LJI;
                break;
        }
    }

    public AConsumerS192S0000000_41(int i) {
        this.$t = i;
    }

    public static final void accept$0(AConsumerS192S0000000_41 aConsumerS192S0000000_41, Object obj) {
        LiveOuterService liveOuterService = LiveOuterService.LJI;
        Live.getService().changePublishStatus(ILiveRecordService.PublishStatus.ADMIN_RECORD_ANCHOR_PUBLISH_SUCCESS, 100);
    }
}
