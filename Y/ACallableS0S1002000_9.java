package Y;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.concurrent.Callable;
import kotlin.Unit;

/* loaded from: classes2.dex */
public class ACallableS0S1002000_9 implements Callable {
    public final int $t;
    public int i1;
    public int i2;
    public String s0;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS0S1002000_9 aCallableS0S1002000_9) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("type", aCallableS0S1002000_9.i1);
        eventMapBuilderNewBuilder.appendParam(MiPushCommandMessage.KEY_REASON, aCallableS0S1002000_9.s0);
        eventMapBuilderNewBuilder.appendParam("background_type", aCallableS0S1002000_9.i2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("feed_background_scroll_to_highest_score", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.component.FeedOptComponentMob", "com.ss.android.ugc.aweme.feed.component.FeedOptComponentMob$mobMonitorScrollToHighestScore$1", "call", "()V", "0");
        return Unit.INSTANCE;
    }

    public static final Object call$1(ACallableS0S1002000_9 aCallableS0S1002000_9) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("type", aCallableS0S1002000_9.i1);
        eventMapBuilderNewBuilder.appendParam(MiPushCommandMessage.KEY_REASON, aCallableS0S1002000_9.s0);
        eventMapBuilderNewBuilder.appendParam("background_type", aCallableS0S1002000_9.i2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("feed_background_scroll_to_next", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.component.FeedOptComponentMob", "com.ss.android.ugc.aweme.feed.component.FeedOptComponentMob$mobMonitorScrollToNext$1", "call", "()V", "0");
        return Unit.INSTANCE;
    }

    public ACallableS0S1002000_9(int i, String str, int i2) {
        this.$t = i2;
        this.i1 = i;
        this.s0 = str;
        this.i2 = 1;
    }

    public ACallableS0S1002000_9(int i, String str, int i2, int i3) {
        this.$t = i3;
        this.i1 = i;
        this.s0 = str;
        this.i2 = i2;
    }
}
