package Y;

import X.AbstractC2181241AId;
import X.AbstractC620810OGm;
import X.C620800OGl;
import X.C621190OHy;
import androidx.paging.PageKeyedDataSource;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.network.NetworkStat;
import io.reactivex.functions.Consumer;

/* loaded from: classes42.dex */
public class AConsumerS148S0300000_46 implements Consumer {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        switch (this.$t) {
            case 0:
                accept$0(this, obj);
                break;
            case 1:
                accept$1(this, obj);
                break;
        }
    }

    public static final void accept$0(AConsumerS148S0300000_46 aConsumerS148S0300000_46, Object obj) {
        AbstractC2181241AId abstractC2181241AId = (AbstractC2181241AId) aConsumerS148S0300000_46.l0;
        C620800OGl c620800OGl = (C620800OGl) aConsumerS148S0300000_46.l1;
        AbstractC620810OGm abstractC620810OGm = (AbstractC620810OGm) aConsumerS148S0300000_46.l2;
        abstractC2181241AId.LJIIIIZZ.postValue(NetworkStat.error((Throwable) obj));
        abstractC2181241AId.LJIILL = new ARunnableS95S0300000_46(abstractC2181241AId, c620800OGl, abstractC620810OGm, 4);
    }

    public static final void accept$1(AConsumerS148S0300000_46 aConsumerS148S0300000_46, Object obj) {
        AbstractC2181241AId abstractC2181241AId = (AbstractC2181241AId) aConsumerS148S0300000_46.l0;
        C621190OHy c621190OHy = (C621190OHy) aConsumerS148S0300000_46.l1;
        PageKeyedDataSource.LoadInitialCallback loadInitialCallback = (PageKeyedDataSource.LoadInitialCallback) aConsumerS148S0300000_46.l2;
        Throwable th = (Throwable) obj;
        abstractC2181241AId.LJIILIIL.LJIIIIZZ = false;
        abstractC2181241AId.LJIIIZ.postValue(NetworkStat.error(th));
        abstractC2181241AId.LJIIIIZZ.postValue(NetworkStat.error(th));
        if (!abstractC2181241AId.LJIJI()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return;
        }
        if (abstractC2181241AId.LJIILIIL.LJIIIIZZ) {
            if (abstractC2181241AId.LJIILIIL.LJIIIIZZ) {
                abstractC2181241AId.LJI.LIZLLL(abstractC2181241AId.LJFF);
                abstractC2181241AId.LJII.LIZ(abstractC2181241AId.LJFF);
                abstractC2181241AId.LJIILIIL.LJIIIIZZ = false;
            }
            abstractC2181241AId.LJIILL = new ARunnableS382S0100000_46(abstractC2181241AId, 21);
            return;
        }
        abstractC2181241AId.LJIILL = new ARunnableS95S0300000_46(abstractC2181241AId, c621190OHy, loadInitialCallback, 3);
    }

    public AConsumerS148S0300000_46(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
