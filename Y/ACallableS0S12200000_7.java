package Y;

import X.C0D93;
import X.C0DIS;
import X.C0DIT;
import X.C330200CqF;
import X.C339620DCz;
import X.InterfaceC330220CqH;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.shopping.feed.fullproductinflow.event.InflowFullProductTracker;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.concurrent.Callable;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public class ACallableS0S12200000_7 implements Callable {
    public final int $t;
    public Object l12;
    public Object l13;
    public String s0;
    public String s1;
    public String s10;
    public String s11;
    public String s2;
    public String s3;
    public String s4;
    public String s5;
    public String s6;
    public String s7;
    public String s8;
    public String s9;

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

    public static final Object call$0(ACallableS0S12200000_7 aCallableS0S12200000_7) {
        C0DIT c0dit = new C0DIT();
        c0dit.a = aCallableS0S12200000_7.s0;
        c0dit.b = aCallableS0S12200000_7.s1;
        c0dit.c = aCallableS0S12200000_7.s2;
        c0dit.d = aCallableS0S12200000_7.s3;
        c0dit.e = aCallableS0S12200000_7.s4;
        c0dit.f = aCallableS0S12200000_7.s5;
        c0dit.g = aCallableS0S12200000_7.s6;
        c0dit.h = aCallableS0S12200000_7.s7;
        c0dit.i = aCallableS0S12200000_7.s8;
        c0dit.j = aCallableS0S12200000_7.s9;
        c0dit.k = aCallableS0S12200000_7.s10;
        c0dit.l = aCallableS0S12200000_7.s11;
        c0dit.f1499m = StringExtensionsKt.toMap((JSONObject) aCallableS0S12200000_7.l13);
        Integer num = (Integer) aCallableS0S12200000_7.l12;
        if (num != null) {
            if (num.intValue() == 2) {
                C0D93.LIZ(c0dit, null, null);
            } else if (num.intValue() == 0) {
                C0D93.LIZIZ(c0dit, null);
            }
        }
        c0dit.buildLogParams();
        InterfaceC330220CqH.LIZ.getClass();
        c0dit.appendParam("ec_product_feed_async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
        return c0dit;
    }

    public static final Object call$1(ACallableS0S12200000_7 aCallableS0S12200000_7) {
        C0DIS c0dis = new C0DIS();
        c0dis.a = aCallableS0S12200000_7.s0;
        c0dis.b = aCallableS0S12200000_7.s1;
        c0dis.c = aCallableS0S12200000_7.s2;
        c0dis.d = aCallableS0S12200000_7.s3;
        c0dis.e = aCallableS0S12200000_7.s4;
        c0dis.f = aCallableS0S12200000_7.s5;
        c0dis.g = aCallableS0S12200000_7.s6;
        c0dis.h = aCallableS0S12200000_7.s7;
        c0dis.i = aCallableS0S12200000_7.s8;
        c0dis.j = aCallableS0S12200000_7.s9;
        c0dis.k = aCallableS0S12200000_7.s10;
        c0dis.l = aCallableS0S12200000_7.s11;
        c0dis.f1499m = StringExtensionsKt.toMap((JSONObject) aCallableS0S12200000_7.l13);
        Integer num = (Integer) aCallableS0S12200000_7.l12;
        if (num != null) {
            if (num.intValue() == 2) {
                C0D93.LIZ(c0dis, null, null);
            } else if (num.intValue() == 0) {
                C0D93.LIZIZ(c0dis, null);
            }
        }
        c0dis.buildLogParams();
        InterfaceC330220CqH.LIZ.getClass();
        c0dis.appendParam("ec_product_feed_async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
        return c0dis;
    }

    public static final Object call$2(ACallableS0S12200000_7 aCallableS0S12200000_7) {
        C0DIT c0dit = new C0DIT();
        c0dit.a = aCallableS0S12200000_7.s0;
        c0dit.b = aCallableS0S12200000_7.s1;
        c0dit.c = aCallableS0S12200000_7.s2;
        c0dit.d = aCallableS0S12200000_7.s3;
        c0dit.e = aCallableS0S12200000_7.s4;
        c0dit.f = aCallableS0S12200000_7.s5;
        c0dit.g = aCallableS0S12200000_7.s6;
        c0dit.h = aCallableS0S12200000_7.s7;
        c0dit.i = aCallableS0S12200000_7.s8;
        c0dit.j = aCallableS0S12200000_7.s9;
        c0dit.k = aCallableS0S12200000_7.s10;
        c0dit.l = aCallableS0S12200000_7.s11;
        c0dit.f1499m = StringExtensionsKt.toMap((JSONObject) aCallableS0S12200000_7.l13);
        InflowFullProductTracker.LIZ.getClass();
        c0dit.appendParam(InflowFullProductTracker.LIZLLL());
        c0dit.appendParam("entrance_info", InflowFullProductTracker.LIZIZ((C339620DCz) aCallableS0S12200000_7.l12, InflowFullProductTracker.LIZLLL()));
        c0dit.buildLogParams();
        InterfaceC330220CqH.LIZ.getClass();
        c0dit.appendParam("ec_product_feed_async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
        c0dit.appendParam(InflowFullProductTracker.LIZ(((C339620DCz) aCallableS0S12200000_7.l12).LIZIZ()));
        c0dit.appendParam(InflowFullProductTracker.LJ());
        return c0dit;
    }

    public static final Object call$3(ACallableS0S12200000_7 aCallableS0S12200000_7) {
        C0DIT c0dit = new C0DIT();
        c0dit.a = aCallableS0S12200000_7.s0;
        c0dit.b = aCallableS0S12200000_7.s1;
        c0dit.c = aCallableS0S12200000_7.s2;
        c0dit.d = aCallableS0S12200000_7.s3;
        c0dit.e = aCallableS0S12200000_7.s4;
        c0dit.f = aCallableS0S12200000_7.s5;
        c0dit.g = aCallableS0S12200000_7.s6;
        c0dit.h = aCallableS0S12200000_7.s7;
        c0dit.i = aCallableS0S12200000_7.s8;
        c0dit.j = aCallableS0S12200000_7.s9;
        c0dit.k = aCallableS0S12200000_7.s10;
        c0dit.l = aCallableS0S12200000_7.s11;
        c0dit.f1499m = StringExtensionsKt.toMap((JSONObject) aCallableS0S12200000_7.l13);
        InflowFullProductTracker.LIZ.getClass();
        c0dit.appendParam(InflowFullProductTracker.LIZLLL());
        c0dit.appendParam("entrance_info", InflowFullProductTracker.LIZIZ((C339620DCz) aCallableS0S12200000_7.l12, InflowFullProductTracker.LIZLLL()));
        c0dit.buildLogParams();
        InterfaceC330220CqH.LIZ.getClass();
        c0dit.appendParam("ec_product_feed_async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
        c0dit.appendParam(InflowFullProductTracker.LIZ(((C339620DCz) aCallableS0S12200000_7.l12).LIZIZ()));
        c0dit.appendParam(InflowFullProductTracker.LJ());
        return c0dit;
    }

    public static final Object call$4(ACallableS0S12200000_7 aCallableS0S12200000_7) {
        C0DIS c0dis = new C0DIS();
        c0dis.a = aCallableS0S12200000_7.s0;
        c0dis.b = aCallableS0S12200000_7.s1;
        c0dis.c = aCallableS0S12200000_7.s2;
        c0dis.d = aCallableS0S12200000_7.s3;
        c0dis.e = aCallableS0S12200000_7.s4;
        c0dis.f = aCallableS0S12200000_7.s5;
        c0dis.g = aCallableS0S12200000_7.s6;
        c0dis.h = aCallableS0S12200000_7.s7;
        c0dis.i = aCallableS0S12200000_7.s8;
        c0dis.j = aCallableS0S12200000_7.s9;
        c0dis.k = aCallableS0S12200000_7.s10;
        c0dis.l = aCallableS0S12200000_7.s11;
        c0dis.f1499m = StringExtensionsKt.toMap((JSONObject) aCallableS0S12200000_7.l13);
        InflowFullProductTracker.LIZ.getClass();
        c0dis.appendParam(InflowFullProductTracker.LIZLLL());
        c0dis.appendParam("entrance_info", InflowFullProductTracker.LIZIZ((C339620DCz) aCallableS0S12200000_7.l12, InflowFullProductTracker.LIZLLL()));
        c0dis.buildLogParams();
        InterfaceC330220CqH.LIZ.getClass();
        c0dis.appendParam("ec_product_feed_async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
        c0dis.appendParam(InflowFullProductTracker.LIZ(((C339620DCz) aCallableS0S12200000_7.l12).LIZIZ()));
        c0dis.appendParam(InflowFullProductTracker.LJ());
        return c0dis;
    }

    public static final Object call$5(ACallableS0S12200000_7 aCallableS0S12200000_7) {
        C0DIS c0dis = new C0DIS();
        c0dis.a = aCallableS0S12200000_7.s0;
        c0dis.b = aCallableS0S12200000_7.s1;
        c0dis.c = aCallableS0S12200000_7.s2;
        c0dis.d = aCallableS0S12200000_7.s3;
        c0dis.e = aCallableS0S12200000_7.s4;
        c0dis.f = aCallableS0S12200000_7.s5;
        c0dis.g = aCallableS0S12200000_7.s6;
        c0dis.h = aCallableS0S12200000_7.s7;
        c0dis.i = aCallableS0S12200000_7.s8;
        c0dis.j = aCallableS0S12200000_7.s9;
        c0dis.k = aCallableS0S12200000_7.s10;
        c0dis.l = aCallableS0S12200000_7.s11;
        c0dis.f1499m = StringExtensionsKt.toMap((JSONObject) aCallableS0S12200000_7.l13);
        InflowFullProductTracker.LIZ.getClass();
        c0dis.appendParam(InflowFullProductTracker.LIZLLL());
        c0dis.appendParam("entrance_info", InflowFullProductTracker.LIZIZ((C339620DCz) aCallableS0S12200000_7.l12, InflowFullProductTracker.LIZLLL()));
        c0dis.buildLogParams();
        InterfaceC330220CqH.LIZ.getClass();
        c0dis.appendParam("ec_product_feed_async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
        c0dis.appendParam(InflowFullProductTracker.LIZ(((C339620DCz) aCallableS0S12200000_7.l12).LIZIZ()));
        c0dis.appendParam(InflowFullProductTracker.LJ());
        return c0dis;
    }

    public ACallableS0S12200000_7(Object obj, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, Object obj2, int i) {
        this.$t = i;
        this.l12 = obj;
        this.s0 = str;
        this.s1 = str2;
        this.s2 = str3;
        this.s3 = str4;
        this.s4 = str5;
        this.s5 = str6;
        this.s6 = str7;
        this.s7 = str8;
        this.s8 = str9;
        this.s9 = str10;
        this.s10 = str11;
        this.s11 = str12;
        this.l13 = obj2;
    }
}
