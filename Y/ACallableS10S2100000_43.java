package Y;

import X.C21283018An;
import com.bytedance.android.livesdk.calendar.CalendarManager;
import com.bytedance.android.livesdkapi.calendar.ICalendarManager;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public class ACallableS10S2100000_43 implements Callable {
    public final int $t;
    public Object l2;
    public String s0;
    public String s1;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS10S2100000_43 aCallableS10S2100000_43) {
        ICalendarManager iCalendarManager = ((C21283018An) aCallableS10S2100000_43.l2).c;
        Intrinsics.checkNotNull(iCalendarManager);
        String str = aCallableS10S2100000_43.s0;
        Intrinsics.checkNotNull(str);
        return ((CalendarManager) iCalendarManager).LJII(str, aCallableS10S2100000_43.s1);
    }

    public static final Object call$1(ACallableS10S2100000_43 aCallableS10S2100000_43) {
        ICalendarManager iCalendarManager = (ICalendarManager) aCallableS10S2100000_43.l2;
        if (iCalendarManager != null) {
            return ((CalendarManager) iCalendarManager).LJII(aCallableS10S2100000_43.s0, aCallableS10S2100000_43.s1);
        }
        return null;
    }

    public static final Object call$2(ACallableS10S2100000_43 aCallableS10S2100000_43) {
        ICalendarManager iCalendarManager = (ICalendarManager) aCallableS10S2100000_43.l2;
        if (iCalendarManager != null) {
            return ((CalendarManager) iCalendarManager).LJII(aCallableS10S2100000_43.s0, aCallableS10S2100000_43.s1);
        }
        return null;
    }

    public ACallableS10S2100000_43(Object obj, String str, String str2, int i) {
        this.$t = i;
        this.l2 = obj;
        this.s0 = str;
        this.s1 = str2;
    }
}
