package Y;

import com.bytedance.android.livesdk.feed.context.LiveFeedContext;
import com.bytedance.android.livesdk.init.IMProxyInitTask;

/* loaded from: classes46.dex */
public class ARunnableS170S0000000_49 implements Runnable {
    public final int $t;

    public static final void run$0(ARunnableS170S0000000_49 aRunnableS170S0000000_49) {
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                IMProxyInitTask.lambda$run$0();
                break;
            case 2:
                LiveFeedContext.feedProtoInit();
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public ARunnableS170S0000000_49(int i) {
        this.$t = i;
    }
}
