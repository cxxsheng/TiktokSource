package X;

import Y.AComparatorS59S0000000_5;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.utils.ntp.LiveNtpUtil;
import com.bytedance.android.livesdkapi.depend.model.live.vs.BusinessConfigure;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;

/* renamed from: X.0APP, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0APP {
    public final List<BusinessConfigure> LIZ = new ArrayList();
    public final LinkedList<BusinessConfigure> LIZIZ = new LinkedList<>();
    public final LinkedList<BusinessConfigure> LIZJ = new LinkedList<>();

    public C0APP(List<? extends BusinessConfigure> list) {
        if (list != null) {
            for (BusinessConfigure businessConfigure : list) {
                if (businessConfigure.resourceConfig != null) {
                    if (businessConfigure.displaySecond == 0) {
                        businessConfigure.displaySecond = 5;
                    }
                    long j = businessConfigure.deliveryType;
                    if (j == 1) {
                        if (businessConfigure.delaySecond == 0) {
                            businessConfigure.delaySecond = 2;
                        }
                        long j2 = businessConfigure.delaySecond * 1000;
                        businessConfigure.remainDelayMills = j2;
                        businessConfigure.delayMills = j2;
                        ((ArrayList) this.LIZ).add(businessConfigure);
                    } else if (j == 2) {
                        long j3 = businessConfigure.preciseTime;
                        if (j3 > 0) {
                            long j4 = 1000;
                            if ((j3 * j4) - LiveNtpUtil.currentTimeMillis() > 0) {
                                long jCurrentTimeMillis = (businessConfigure.preciseTime * j4) - LiveNtpUtil.currentTimeMillis();
                                businessConfigure.remainDelayMills = jCurrentTimeMillis;
                                businessConfigure.delayMills = jCurrentTimeMillis;
                                ((ArrayList) this.LIZ).add(businessConfigure);
                            }
                        }
                    }
                }
            }
        }
        ArrayList arrayList = (ArrayList) this.LIZ;
        if (arrayList.size() > 1) {
            CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new AComparatorS59S0000000_5(13));
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("business waiting list ");
        sb.append(this.LIZ);
        ALogger.i("BusinessConfigure", StringBuilderCache.release(sb));
    }
}
