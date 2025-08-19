package Y;

import X.C1221780hn3;
import X.C2387791ISo;
import X.C330200CqF;
import X.C343690DSq;
import X.InterfaceC330220CqH;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.concurrent.Callable;

/* loaded from: classes49.dex */
public class ACallableS143S0200000_52 implements Callable {
    public final int $t;
    public Object l0;
    public Object l1;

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

    public static final Object call$0(ACallableS143S0200000_52 aCallableS143S0200000_52) {
        C2387791ISo c2387791ISo = new C2387791ISo("trending_words_show");
        c2387791ISo.a = "search_product_detail_half_screen";
        C343690DSq c343690DSq = (C343690DSq) aCallableS143S0200000_52.l0;
        c2387791ISo.b = c343690DSq.LIZ;
        c2387791ISo.c = "search_order_center_video_ecom_inflow_half_screen";
        C1221780hn3 c1221780hn3 = (C1221780hn3) aCallableS143S0200000_52.l1;
        c2387791ISo.d = c1221780hn3.LJ;
        String str = c1221780hn3.LJI;
        c2387791ISo.e = str;
        c2387791ISo.f = c343690DSq.LIZJ;
        c2387791ISo.g = str;
        c2387791ISo.h = c343690DSq.LIZLLL;
        c2387791ISo.buildLogParams();
        InterfaceC330220CqH.LIZ.getClass();
        c2387791ISo.appendParam("ec_product_feed_async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
        return c2387791ISo;
    }

    public static final Object call$1(ACallableS143S0200000_52 aCallableS143S0200000_52) {
        C2387791ISo c2387791ISo = new C2387791ISo("trending_words_click");
        c2387791ISo.a = "search_product_detail_half_screen";
        C343690DSq c343690DSq = (C343690DSq) aCallableS143S0200000_52.l0;
        c2387791ISo.b = c343690DSq.LIZ;
        c2387791ISo.c = "search_order_center_video_ecom_inflow_half_screen";
        C1221780hn3 c1221780hn3 = (C1221780hn3) aCallableS143S0200000_52.l1;
        c2387791ISo.d = c1221780hn3.LJ;
        String str = c1221780hn3.LJI;
        c2387791ISo.e = str;
        c2387791ISo.f = c343690DSq.LIZJ;
        c2387791ISo.g = str;
        c2387791ISo.h = c343690DSq.LIZLLL;
        c2387791ISo.buildLogParams();
        InterfaceC330220CqH.LIZ.getClass();
        c2387791ISo.appendParam("ec_product_feed_async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
        return c2387791ISo;
    }

    public ACallableS143S0200000_52(C343690DSq c343690DSq, C1221780hn3 c1221780hn3, int i) {
        this.$t = i;
        this.l0 = c343690DSq;
        this.l1 = c1221780hn3;
    }
}
