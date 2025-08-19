package Y;

import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.sdk.helper.DLog;
import com.bytedance.android.ec.sdk.helper.ECEventService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public class ACallableS0S2200000_7 implements Callable {
    public final int $t;
    public Object l2;
    public Object l3;
    public String s0;
    public String s1;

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

    public static final Object call$1(ACallableS0S2200000_7 aCallableS0S2200000_7) {
        String str = aCallableS0S2200000_7.s0;
        Map map = (Map) aCallableS0S2200000_7.l2;
        try {
            ECEventService.INSTANCE.logV3(str, new JSONObject(map), aCallableS0S2200000_7.s1, (PageFinder) aCallableS0S2200000_7.l3);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.liv.r.ecl7", "lam6ev3$1", "java/lang/Throwable", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(th);
            DLog.INSTANCE.w("live logEventV3", "post event failed: $event", th);
        }
        return 1;
    }

    public static final Object call$0(ACallableS0S2200000_7 aCallableS0S2200000_7) {
        try {
            if (aCallableS0S2200000_7.s0 != null && ((PageFinder) aCallableS0S2200000_7.l2) != null) {
                ECEventService eCEventService = ECEventService.INSTANCE;
                String str = aCallableS0S2200000_7.s1;
                Map mapEmptyMap = (Map) aCallableS0S2200000_7.l3;
                if (!(mapEmptyMap instanceof Map) || mapEmptyMap == null) {
                    mapEmptyMap = MapsKt__MapsKt.emptyMap();
                }
                eCEventService.logV3(str, new JSONObject(mapEmptyMap), aCallableS0S2200000_7.s0, (PageFinder) aCallableS0S2200000_7.l2);
            } else {
                ECEventService eCEventService2 = ECEventService.INSTANCE;
                String str2 = aCallableS0S2200000_7.s1;
                Map mapEmptyMap2 = (Map) aCallableS0S2200000_7.l3;
                if (!(mapEmptyMap2 instanceof Map) || mapEmptyMap2 == null) {
                    mapEmptyMap2 = MapsKt__MapsKt.emptyMap();
                }
                eCEventService2.logV3(str2, new JSONObject(mapEmptyMap2));
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.ma.mul.ev.ECEventActionImpl$doEventAction$3", "cal", "java/lang/Throwable", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(th);
        }
        return Unit.INSTANCE;
    }

    public ACallableS0S2200000_7(String str, String str2, PageFinder pageFinder, Map map, int i) {
        this.$t = i;
        if (i != 0) {
            this.s0 = str;
            this.l2 = map;
            this.s1 = str2;
            this.l3 = pageFinder;
            return;
        }
        this.s0 = str;
        this.l2 = pageFinder;
        this.s1 = str2;
        this.l3 = map;
    }
}
