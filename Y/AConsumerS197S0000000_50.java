package Y;

import com.bytedance.android.livesdk.init.SDKServiceInitTask;
import com.ss.android.ugc.aweme.live.Live;
import io.reactivex.functions.Consumer;

/* loaded from: classes47.dex */
public class AConsumerS197S0000000_50 implements Consumer {
    public final int $t;

    public static final void accept$0(AConsumerS197S0000000_50 aConsumerS197S0000000_50, Object obj) {
        SDKServiceInitTask.lambda$run$0((Throwable) obj);
    }

    public static final void accept$1(AConsumerS197S0000000_50 aConsumerS197S0000000_50, Object obj) {
        Live.lambda$jumpToLive$7((Throwable) obj);
    }

    public static final void accept$2(AConsumerS197S0000000_50 aConsumerS197S0000000_50, Object obj) {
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
                accept$2(this, obj);
                break;
        }
    }

    public AConsumerS197S0000000_50(int i) {
        this.$t = i;
    }
}
