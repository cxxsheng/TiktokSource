package Y;

import X.C0D93;
import X.C0DI5;
import X.C330200CqF;
import X.C339620DCz;
import X.InterfaceC330220CqH;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.shopping.feed.fullproductinflow.event.InflowFullProductTracker;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.Map;
import java.util.concurrent.Callable;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public class ACallableS0S8300000_7 implements Callable {
    public final int $t;
    public Object l10;
    public Object l8;
    public Object l9;
    public String s0;
    public String s1;
    public String s2;
    public String s3;
    public String s4;
    public String s5;
    public String s6;
    public String s7;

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

    public static final Object call$0(ACallableS0S8300000_7 aCallableS0S8300000_7) {
        C0DI5 c0di5 = new C0DI5();
        c0di5.a = aCallableS0S8300000_7.s0;
        c0di5.b = aCallableS0S8300000_7.s1;
        c0di5.c = aCallableS0S8300000_7.s2;
        c0di5.d = aCallableS0S8300000_7.s3;
        c0di5.e = aCallableS0S8300000_7.s4;
        c0di5.f = (Map) aCallableS0S8300000_7.l9;
        c0di5.g = aCallableS0S8300000_7.s5;
        c0di5.h = aCallableS0S8300000_7.s6;
        c0di5.i = StringExtensionsKt.toMap((JSONObject) aCallableS0S8300000_7.l10);
        c0di5.j = aCallableS0S8300000_7.s7;
        Integer num = (Integer) aCallableS0S8300000_7.l8;
        if (num != null) {
            if (num.intValue() == 2) {
                C0D93.LIZ(c0di5, null, null);
            } else if (num.intValue() == 0) {
                C0D93.LIZIZ(c0di5, null);
            }
        }
        c0di5.buildLogParams();
        InterfaceC330220CqH.LIZ.getClass();
        c0di5.appendParam("ec_product_feed_async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
        return c0di5;
    }

    public static final Object call$1(ACallableS0S8300000_7 aCallableS0S8300000_7) {
        C0DI5 c0di5 = new C0DI5();
        c0di5.a = aCallableS0S8300000_7.s0;
        c0di5.b = aCallableS0S8300000_7.s1;
        c0di5.c = aCallableS0S8300000_7.s2;
        c0di5.d = aCallableS0S8300000_7.s3;
        c0di5.e = aCallableS0S8300000_7.s4;
        c0di5.f = (Map) aCallableS0S8300000_7.l9;
        c0di5.g = aCallableS0S8300000_7.s5;
        c0di5.h = aCallableS0S8300000_7.s6;
        c0di5.i = StringExtensionsKt.toMap((JSONObject) aCallableS0S8300000_7.l10);
        c0di5.j = aCallableS0S8300000_7.s7;
        InflowFullProductTracker.LIZ.getClass();
        c0di5.appendParam(InflowFullProductTracker.LIZLLL());
        c0di5.appendParam("entrance_info", InflowFullProductTracker.LIZIZ((C339620DCz) aCallableS0S8300000_7.l8, InflowFullProductTracker.LIZLLL()));
        c0di5.buildLogParams();
        InterfaceC330220CqH.LIZ.getClass();
        c0di5.appendParam("ec_product_feed_async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
        c0di5.appendParam(InflowFullProductTracker.LIZ(((C339620DCz) aCallableS0S8300000_7.l8).LIZIZ()));
        c0di5.appendParam(InflowFullProductTracker.LJ());
        return c0di5;
    }

    public static final Object call$2(ACallableS0S8300000_7 aCallableS0S8300000_7) {
        C0DI5 c0di5 = new C0DI5();
        c0di5.a = aCallableS0S8300000_7.s0;
        c0di5.b = aCallableS0S8300000_7.s1;
        c0di5.c = aCallableS0S8300000_7.s2;
        c0di5.d = aCallableS0S8300000_7.s3;
        c0di5.e = aCallableS0S8300000_7.s4;
        c0di5.f = (Map) aCallableS0S8300000_7.l9;
        c0di5.g = aCallableS0S8300000_7.s5;
        c0di5.h = aCallableS0S8300000_7.s6;
        c0di5.i = StringExtensionsKt.toMap((JSONObject) aCallableS0S8300000_7.l10);
        c0di5.j = aCallableS0S8300000_7.s7;
        InflowFullProductTracker.LIZ.getClass();
        c0di5.appendParam(InflowFullProductTracker.LIZLLL());
        c0di5.appendParam("entrance_info", InflowFullProductTracker.LIZIZ((C339620DCz) aCallableS0S8300000_7.l8, InflowFullProductTracker.LIZLLL()));
        c0di5.buildLogParams();
        InterfaceC330220CqH.LIZ.getClass();
        c0di5.appendParam("ec_product_feed_async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
        c0di5.appendParam(InflowFullProductTracker.LIZ(((C339620DCz) aCallableS0S8300000_7.l8).LIZIZ()));
        c0di5.appendParam(InflowFullProductTracker.LJ());
        return c0di5;
    }

    public ACallableS0S8300000_7(Object obj, String str, String str2, String str3, String str4, String str5, Object obj2, String str6, String str7, Object obj3, String str8, int i) {
        this.$t = i;
        this.l8 = obj;
        this.s0 = str;
        this.s1 = str2;
        this.s2 = str3;
        this.s3 = str4;
        this.s4 = str5;
        this.l9 = obj2;
        this.s5 = str6;
        this.s6 = str7;
        this.l10 = obj3;
        this.s7 = str8;
    }
}
