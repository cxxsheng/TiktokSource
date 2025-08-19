package Y;

import com.bytedance.bdp.appbase.service.protocol.event.MpTimeLineReporterService;
import java.util.concurrent.Callable;

/* loaded from: classes4.dex */
public class ACallableS9S0001000_11 implements Callable {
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

    public static final Object call$0(ACallableS9S0001000_11 aCallableS9S0001000_11) {
        MpTimeLineReporterService.ExtraBuilder extraBuilder = new MpTimeLineReporterService.ExtraBuilder();
        extraBuilder.kv("from_process", Integer.valueOf(aCallableS9S0001000_11.i0));
        return extraBuilder.build();
    }

    public static final Object call$1(ACallableS9S0001000_11 aCallableS9S0001000_11) {
        MpTimeLineReporterService.ExtraBuilder extraBuilder = new MpTimeLineReporterService.ExtraBuilder();
        extraBuilder.kv("from_process", Integer.valueOf(aCallableS9S0001000_11.i0));
        return extraBuilder.build();
    }

    public ACallableS9S0001000_11(int i, int i2) {
        this.$t = i2;
        this.i0 = i;
    }
}
