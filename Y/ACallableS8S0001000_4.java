package Y;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import java.util.concurrent.Callable;
import kotlin.Unit;

/* loaded from: classes45.dex */
public class ACallableS8S0001000_4 implements Callable {
    public final int $t;
    public int i0;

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

    public static final Object call$0(ACallableS8S0001000_4 aCallableS8S0001000_4) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadStory ");
        sb.append(aCallableS8S0001000_4.i0);
        sb.append(", not prepared");
        return new RuntimeException(StringBuilderCache.release(sb));
    }

    public static final Object call$1(ACallableS8S0001000_4 aCallableS8S0001000_4) {
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        eventJsonBuilderNewBuilder.addValuePair("requestCount", Integer.valueOf(aCallableS8S0001000_4.i0));
        TerminalMonitor.monitorStatusRate("combine_settings_monitor_service", 0, eventJsonBuilderNewBuilder.build());
        return Unit.INSTANCE;
    }

    public ACallableS8S0001000_4(int i, int i2) {
        this.$t = i2;
        this.i0 = i;
    }
}
