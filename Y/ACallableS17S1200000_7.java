package Y;

import X.C0D93;
import X.C0D96;
import X.C323690Cfk;
import X.C329630CpK;
import X.C330200CqF;
import X.C331290Cs0;
import X.InterfaceC330220CqH;
import android.content.Context;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.core.event.BaseMetricsEvent2;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.sdk.helper.ECEventService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public class ACallableS17S1200000_7 implements Callable {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            case 3:
                return call$3(this);
            case 4:
                return call$4(this);
            case 5:
                return call$5(this);
            default:
                return null;
        }
    }

    public static final Object call$1(ACallableS17S1200000_7 aCallableS17S1200000_7) {
        C323690Cfk c323690Cfk = new C323690Cfk(aCallableS17S1200000_7.s0);
        Integer num = (Integer) aCallableS17S1200000_7.l1;
        if (num != null) {
            if (num.intValue() == 2) {
                C0D93.LIZ(c323690Cfk, (Context) aCallableS17S1200000_7.l2, null);
            } else if (num.intValue() == 0) {
                C0D93.LIZIZ(c323690Cfk, (Context) aCallableS17S1200000_7.l2);
            }
        }
        c323690Cfk.buildLogParams();
        InterfaceC330220CqH.LIZ.getClass();
        c323690Cfk.appendParam("ec_product_feed_async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
        return c323690Cfk;
    }

    public static final Object call$0(ACallableS17S1200000_7 aCallableS17S1200000_7) {
        try {
            if (((PageFinder) aCallableS17S1200000_7.l1) != null && aCallableS17S1200000_7.s0 != null) {
                ECEventService eCEventService = ECEventService.INSTANCE;
                String eventName = ((BaseMetricsEvent2) aCallableS17S1200000_7.l2).getEventName();
                Map params = ((BaseMetricsEvent2) aCallableS17S1200000_7.l2).getParams();
                if (!(params instanceof Map) || params == null) {
                    params = MapsKt__MapsKt.emptyMap();
                }
                eCEventService.logV3(eventName, new JSONObject(params), aCallableS17S1200000_7.s0, (PageFinder) aCallableS17S1200000_7.l1);
            } else {
                ECEventService eCEventService2 = ECEventService.INSTANCE;
                String eventName2 = ((BaseMetricsEvent2) aCallableS17S1200000_7.l2).getEventName();
                Map params2 = ((BaseMetricsEvent2) aCallableS17S1200000_7.l2).getParams();
                if (!(params2 instanceof Map) || params2 == null) {
                    params2 = MapsKt__MapsKt.emptyMap();
                }
                eCEventService2.logV3(eventName2, new JSONObject(params2));
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ev.BaseMetricsEvent2$post$2", "cal", "java/lang/Throwable", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(th);
        }
        return Unit.INSTANCE;
    }

    public static final Object call$2(ACallableS17S1200000_7 aCallableS17S1200000_7) {
        String strLJ;
        String str;
        C331290Cs0 c331290Cs0 = new C331290Cs0();
        c331290Cs0.a = aCallableS17S1200000_7.s0;
        C329630CpK c329630CpK = (C329630CpK) aCallableS17S1200000_7.l1;
        String strLJ2 = null;
        if (c329630CpK != null) {
            strLJ = c329630CpK.LJ();
        } else {
            strLJ = null;
        }
        c331290Cs0.b = strLJ;
        C329630CpK c329630CpK2 = (C329630CpK) aCallableS17S1200000_7.l1;
        if (c329630CpK2 != null) {
            strLJ2 = c329630CpK2.LJ();
        }
        c331290Cs0.c = strLJ2;
        c331290Cs0.e = true;
        if (NetworkUtils.isWifi((Context) aCallableS17S1200000_7.l2)) {
            str = "wifi";
        } else {
            str = "mobile";
        }
        c331290Cs0.d = str;
        c331290Cs0.buildLogParams();
        InterfaceC330220CqH.LIZ.getClass();
        c331290Cs0.appendParam("async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
        return c331290Cs0;
    }

    public static final Object call$3(ACallableS17S1200000_7 aCallableS17S1200000_7) {
        String strLJ;
        String str;
        C331290Cs0 c331290Cs0 = new C331290Cs0();
        c331290Cs0.a = aCallableS17S1200000_7.s0;
        C329630CpK c329630CpK = (C329630CpK) aCallableS17S1200000_7.l1;
        String strLJ2 = null;
        if (c329630CpK != null) {
            strLJ = c329630CpK.LJ();
        } else {
            strLJ = null;
        }
        c331290Cs0.b = strLJ;
        C329630CpK c329630CpK2 = (C329630CpK) aCallableS17S1200000_7.l1;
        if (c329630CpK2 != null) {
            strLJ2 = c329630CpK2.LJ();
        }
        c331290Cs0.c = strLJ2;
        c331290Cs0.e = false;
        if (NetworkUtils.isWifi((Context) aCallableS17S1200000_7.l2)) {
            str = "wifi";
        } else {
            str = "mobile";
        }
        c331290Cs0.d = str;
        c331290Cs0.buildLogParams();
        InterfaceC330220CqH.LIZ.getClass();
        c331290Cs0.appendParam("async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
        return c331290Cs0;
    }

    public static final Object call$4(ACallableS17S1200000_7 aCallableS17S1200000_7) {
        C0D96 c0d96 = new C0D96("click_mall_entrance");
        c0d96.a = "product_flow_float";
        c0d96.b = aCallableS17S1200000_7.s0;
        Integer num = (Integer) aCallableS17S1200000_7.l1;
        if (num != null) {
            if (num.intValue() == 2) {
                C0D93.LIZ(c0d96, (Context) aCallableS17S1200000_7.l2, null);
            } else if (num.intValue() == 0) {
                C0D93.LIZIZ(c0d96, (Context) aCallableS17S1200000_7.l2);
            }
        }
        c0d96.buildLogParams();
        InterfaceC330220CqH.LIZ.getClass();
        c0d96.appendParam("ec_product_feed_async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
        return c0d96;
    }

    public static final Object call$5(ACallableS17S1200000_7 aCallableS17S1200000_7) {
        C0D96 c0d96 = new C0D96("show_mall_entrance");
        c0d96.a = "product_flow_float";
        c0d96.b = aCallableS17S1200000_7.s0;
        Integer num = (Integer) aCallableS17S1200000_7.l1;
        if (num != null) {
            if (num.intValue() == 2) {
                C0D93.LIZ(c0d96, (Context) aCallableS17S1200000_7.l2, null);
            } else if (num.intValue() == 0) {
                C0D93.LIZIZ(c0d96, (Context) aCallableS17S1200000_7.l2);
            }
        }
        c0d96.buildLogParams();
        InterfaceC330220CqH.LIZ.getClass();
        c0d96.appendParam("ec_product_feed_async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
        return c0d96;
    }

    public ACallableS17S1200000_7(Object obj, String str, Object obj2, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
        this.l2 = obj2;
    }
}
