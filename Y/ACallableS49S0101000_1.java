package Y;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.campaign.coin.alienation.core.business.BusinessStateHandler;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public class ACallableS49S0101000_1 implements Callable {
    public final int $t;
    public int i1;
    public Object l0;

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

    public static final Object call$0(ACallableS49S0101000_1 aCallableS49S0101000_1) {
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("notifyCoinViewDragChange dragState:");
        sb.append(aCallableS49S0101000_1.i1);
        campaignLogger.i("BusinessStateHandler", StringBuilderCache.release(sb));
        Integer value = ((BusinessStateHandler) aCallableS49S0101000_1.l0).e.getValue();
        int i = aCallableS49S0101000_1.i1;
        if (value == null || value.intValue() != i) {
            ((BusinessStateHandler) aCallableS49S0101000_1.l0).e.onNext(Integer.valueOf(aCallableS49S0101000_1.i1));
        }
        return Unit.INSTANCE;
    }

    public static final Object call$1(ACallableS49S0101000_1 aCallableS49S0101000_1) {
        boolean z;
        if (aCallableS49S0101000_1.i1 == 0) {
            z = true;
        } else {
            z = false;
        }
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("notifyCoinViewStateChange viewSate:");
        sb.append(aCallableS49S0101000_1.i1);
        sb.append(" isExpand:");
        sb.append(z);
        campaignLogger.i("BusinessStateHandler", StringBuilderCache.release(sb));
        if (!Intrinsics.areEqual(((BusinessStateHandler) aCallableS49S0101000_1.l0).d.getValue(), Boolean.valueOf(z))) {
            ((BusinessStateHandler) aCallableS49S0101000_1.l0).d.onNext(Boolean.valueOf(z));
        }
        return Unit.INSTANCE;
    }

    public ACallableS49S0101000_1(int i, BusinessStateHandler businessStateHandler, int i2) {
        this.$t = i2;
        this.i1 = i;
        this.l0 = businessStateHandler;
    }
}
