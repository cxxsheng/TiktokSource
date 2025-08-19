package Y;

import X.C1534550pvW;
import com.bytedance.android.anniex.base.monitor.MonitorCenter;
import java.util.concurrent.Callable;
import kotlin.Unit;

/* loaded from: classes26.dex */
public class ACallableS3S1100100_31 implements Callable {
    public final int $t;
    public long j2;
    public Object l1;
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

    public static final Object call$1(ACallableS3S1100100_31 aCallableS3S1100100_31) {
        C1534550pvW c1534550pvW = ((MonitorCenter) aCallableS3S1100100_31.l1).LIZIZ.get(aCallableS3S1100100_31.s0);
        if (c1534550pvW != null) {
            c1534550pvW.LIZJ.put("container_show_time", Long.valueOf(aCallableS3S1100100_31.j2));
        }
        return Unit.INSTANCE;
    }

    public static final Object call$0(ACallableS3S1100100_31 aCallableS3S1100100_31) {
        long jLongValue;
        C1534550pvW c1534550pvW = ((MonitorCenter) aCallableS3S1100100_31.l1).LIZIZ.get(aCallableS3S1100100_31.s0);
        if (c1534550pvW != null) {
            long j = aCallableS3S1100100_31.j2;
            Long l = c1534550pvW.LIZJ.get("enter_background_count");
            long jLongValue2 = 1;
            if (l != null) {
                jLongValue2 = 1 + l.longValue();
            }
            c1534550pvW.LIZJ.put("enter_background_count", Long.valueOf(jLongValue2));
            Long l2 = c1534550pvW.LIZJ.get("container_show_time");
            if (l2 != null) {
                jLongValue = j - l2.longValue();
            } else {
                jLongValue = 0;
            }
            c1534550pvW.LIZJ.put("last_foreground_duration", Long.valueOf(jLongValue));
            Long l3 = c1534550pvW.LIZJ.get("total_duration");
            if (l3 != null) {
                jLongValue += l3.longValue();
            }
            c1534550pvW.LIZJ.put("total_duration", Long.valueOf(jLongValue));
        }
        return Unit.INSTANCE;
    }

    public ACallableS3S1100100_31(MonitorCenter monitorCenter, String str, long j, int i) {
        this.$t = i;
        this.l1 = monitorCenter;
        this.s0 = str;
        this.j2 = j;
    }
}
