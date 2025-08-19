package Y;

import X.C0D93;
import X.C330200CqF;
import X.C339620DCz;
import X.C341000DIh;
import X.InterfaceC330220CqH;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.shopping.feed.fullproductinflow.event.InflowFullProductTracker;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.Map;
import java.util.concurrent.Callable;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public class ACallableS0S7300000_7 implements Callable {
    public final int $t;
    public Object l7;
    public Object l8;
    public Object l9;
    public String s0;
    public String s1;
    public String s2;
    public String s3;
    public String s4;
    public String s5;
    public String s6;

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

    public static final Object call$0(ACallableS0S7300000_7 aCallableS0S7300000_7) {
        C341000DIh c341000DIh = new C341000DIh();
        c341000DIh.a = aCallableS0S7300000_7.s0;
        c341000DIh.b = aCallableS0S7300000_7.s1;
        c341000DIh.c = aCallableS0S7300000_7.s2;
        c341000DIh.d = aCallableS0S7300000_7.s3;
        c341000DIh.e = aCallableS0S7300000_7.s4;
        c341000DIh.f = (Map) aCallableS0S7300000_7.l8;
        c341000DIh.g = aCallableS0S7300000_7.s5;
        c341000DIh.h = aCallableS0S7300000_7.s6;
        c341000DIh.i = StringExtensionsKt.toMap((JSONObject) aCallableS0S7300000_7.l9);
        Integer num = (Integer) aCallableS0S7300000_7.l7;
        if (num != null) {
            if (num.intValue() == 2) {
                C0D93.LIZ(c341000DIh, null, null);
            } else if (num.intValue() == 0) {
                C0D93.LIZIZ(c341000DIh, null);
            }
        }
        c341000DIh.buildLogParams();
        InterfaceC330220CqH.LIZ.getClass();
        c341000DIh.appendParam("ec_product_feed_async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
        return c341000DIh;
    }

    public static final Object call$1(ACallableS0S7300000_7 aCallableS0S7300000_7) {
        C341000DIh c341000DIh = new C341000DIh();
        c341000DIh.a = aCallableS0S7300000_7.s0;
        c341000DIh.b = aCallableS0S7300000_7.s1;
        c341000DIh.c = aCallableS0S7300000_7.s2;
        c341000DIh.d = aCallableS0S7300000_7.s3;
        c341000DIh.e = aCallableS0S7300000_7.s4;
        c341000DIh.f = (Map) aCallableS0S7300000_7.l8;
        c341000DIh.g = aCallableS0S7300000_7.s5;
        c341000DIh.h = aCallableS0S7300000_7.s6;
        c341000DIh.i = StringExtensionsKt.toMap((JSONObject) aCallableS0S7300000_7.l9);
        InflowFullProductTracker.LIZ.getClass();
        c341000DIh.appendParam(InflowFullProductTracker.LIZLLL());
        c341000DIh.appendParam("entrance_info", InflowFullProductTracker.LIZIZ((C339620DCz) aCallableS0S7300000_7.l7, InflowFullProductTracker.LIZLLL()));
        c341000DIh.buildLogParams();
        InterfaceC330220CqH.LIZ.getClass();
        c341000DIh.appendParam("ec_product_feed_async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
        c341000DIh.appendParam(InflowFullProductTracker.LIZ(((C339620DCz) aCallableS0S7300000_7.l7).LIZIZ()));
        c341000DIh.appendParam(InflowFullProductTracker.LJ());
        return c341000DIh;
    }

    public static final Object call$2(ACallableS0S7300000_7 aCallableS0S7300000_7) {
        C341000DIh c341000DIh = new C341000DIh();
        c341000DIh.a = aCallableS0S7300000_7.s0;
        c341000DIh.b = aCallableS0S7300000_7.s1;
        c341000DIh.c = aCallableS0S7300000_7.s2;
        c341000DIh.d = aCallableS0S7300000_7.s3;
        c341000DIh.e = aCallableS0S7300000_7.s4;
        c341000DIh.f = (Map) aCallableS0S7300000_7.l8;
        c341000DIh.g = aCallableS0S7300000_7.s5;
        c341000DIh.h = aCallableS0S7300000_7.s6;
        c341000DIh.i = StringExtensionsKt.toMap((JSONObject) aCallableS0S7300000_7.l9);
        InflowFullProductTracker.LIZ.getClass();
        c341000DIh.appendParam(InflowFullProductTracker.LIZLLL());
        c341000DIh.appendParam("entrance_info", InflowFullProductTracker.LIZIZ((C339620DCz) aCallableS0S7300000_7.l7, InflowFullProductTracker.LIZLLL()));
        c341000DIh.buildLogParams();
        InterfaceC330220CqH.LIZ.getClass();
        c341000DIh.appendParam("ec_product_feed_async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
        c341000DIh.appendParam(InflowFullProductTracker.LIZ(((C339620DCz) aCallableS0S7300000_7.l7).LIZIZ()));
        c341000DIh.appendParam(InflowFullProductTracker.LJ());
        return c341000DIh;
    }

    public ACallableS0S7300000_7(Object obj, String str, String str2, String str3, String str4, String str5, Object obj2, String str6, String str7, Object obj3, int i) {
        this.$t = i;
        this.l7 = obj;
        this.s0 = str;
        this.s1 = str2;
        this.s2 = str3;
        this.s3 = str4;
        this.s4 = str5;
        this.l8 = obj2;
        this.s5 = str6;
        this.s6 = str7;
        this.l9 = obj3;
    }
}
