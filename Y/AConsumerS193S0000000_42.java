package Y;

import X.C21223317um;
import com.bytedance.android.live.core.log.ALogger;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import io.reactivex.functions.Consumer;

/* loaded from: classes38.dex */
public class AConsumerS193S0000000_42 implements Consumer {
    public final int $t;

    public static final void accept$1(AConsumerS193S0000000_42 aConsumerS193S0000000_42, Object obj) {
    }

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        switch (this.$t) {
            case 0:
                accept$0(this, obj);
                break;
            case 1:
                accept$1(this, obj);
                break;
            case 2:
                C21223317um.LIZLLL("SeiServiceImpl", "push stream success");
                break;
            case 3:
                ToolsLogUtil.LIZ("draft delete success");
                break;
            case 4:
                ALogger.e("LiveAnchorBacktrackService", "report success");
                break;
            case 5:
                accept$5(this, obj);
                break;
        }
    }

    public AConsumerS193S0000000_42(int i) {
        this.$t = i;
    }

    public static final void accept$0(AConsumerS193S0000000_42 aConsumerS193S0000000_42, Object obj) {
        ALogger.e("Tab Request", (Throwable) obj);
    }

    public static final void accept$5(AConsumerS193S0000000_42 aConsumerS193S0000000_42, Object obj) {
        ALogger.e("LiveAnchorBacktrackService", (Throwable) obj);
    }
}
