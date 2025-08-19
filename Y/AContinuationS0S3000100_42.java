package Y;

import X.C16O1;
import X.C16O2;
import X.C16W5;
import X.C16W6;
import X.C20322414Xb;
import X.C20322514Xc;
import X.C20807216Nn;
import X.C20807316No;
import X.C20807416Np;
import X.C20807516Nq;
import X.C20808016Nv;
import X.C20808416Nz;
import X.InterfaceC1913610zmu;
import X.InterfaceC1913620zmv;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.locallife.dito.data.DitoPage;
import com.bytedance.locallife.host.poi.plugin.pdp.delivery.DeliveryGoodsDetailPrefetchDataManager;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.Unit;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes38.dex */
public class AContinuationS0S3000100_42 implements Continuation {
    public final int $t;
    public long j3;
    public String s0;
    public String s1;
    public String s2;

    @Override // bolts.Continuation
    public final Object then(Task task) {
        switch (this.$t) {
            case 0:
                return then$0(this, task);
            case 1:
                return then$1(this, task);
            default:
                return null;
        }
    }

    public static final Object then$0(AContinuationS0S3000100_42 aContinuationS0S3000100_42, Task task) {
        DitoPage ditoPage = (DitoPage) task.getResult();
        if (ditoPage != null) {
            C20807316No c20807316No = C20807216Nn.LIZ;
            if (c20807316No.LIZLLL() - aContinuationS0S3000100_42.j3 <= 0) {
                DeliveryGoodsDetailPrefetchDataManager.LIZ.getClass();
                DeliveryGoodsDetailPrefetchDataManager.LJ("already_expired", null, false);
            } else {
                DeliveryGoodsDetailPrefetchDataManager.LIZ.getClass();
                DeliveryGoodsDetailPrefetchDataManager.LJ(null, null, true);
                ConcurrentHashMap<InterfaceC1913620zmv, ConcurrentLinkedQueue<C16O2>> concurrentHashMap = C16W6.LIZ;
                C16W6.LIZ(new C20322414Xb(aContinuationS0S3000100_42.s1, aContinuationS0S3000100_42.s0, aContinuationS0S3000100_42.s2), ditoPage, new C20808016Nv((Integer) 1, "delivery_shelf", RangesKt___RangesKt.coerceAtLeast(c20807316No.LIZLLL() - aContinuationS0S3000100_42.j3, 0L), 8));
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object then$1(AContinuationS0S3000100_42 aContinuationS0S3000100_42, Task task) {
        com.bytedance.ies.ugc.aweme.dito.data.DitoPage ditoPage = (com.bytedance.ies.ugc.aweme.dito.data.DitoPage) task.getResult();
        if (ditoPage != null) {
            C20807416Np c20807416Np = C20807516Nq.LIZ;
            if (c20807416Np.LIZJ() - aContinuationS0S3000100_42.j3 <= 0) {
                com.ss.android.ugc.aweme.trade.goods.biz.delivery.prefetch.DeliveryGoodsDetailPrefetchDataManager.LIZ.getClass();
                com.ss.android.ugc.aweme.trade.goods.biz.delivery.prefetch.DeliveryGoodsDetailPrefetchDataManager.LJFF("already_expired", null, false);
            } else {
                com.ss.android.ugc.aweme.trade.goods.biz.delivery.prefetch.DeliveryGoodsDetailPrefetchDataManager.LIZ.getClass();
                com.ss.android.ugc.aweme.trade.goods.biz.delivery.prefetch.DeliveryGoodsDetailPrefetchDataManager.LJFF(null, null, true);
                ConcurrentHashMap<InterfaceC1913610zmu, ConcurrentLinkedQueue<C16O1>> concurrentHashMap = C16W5.LIZ;
                C16W5.LIZ(new C20322514Xc(aContinuationS0S3000100_42.s1, aContinuationS0S3000100_42.s0, aContinuationS0S3000100_42.s2), ditoPage, new C20808416Nz(RangesKt___RangesKt.coerceAtLeast(c20807416Np.LIZJ() - aContinuationS0S3000100_42.j3, 0L), (Integer) 1, "delivery_shelf"));
            }
        }
        return Unit.INSTANCE;
    }

    public AContinuationS0S3000100_42(long j, String str, String str2, String str3, int i) {
        this.$t = i;
        this.j3 = j;
        this.s0 = str;
        this.s1 = str2;
        this.s2 = str3;
    }
}
