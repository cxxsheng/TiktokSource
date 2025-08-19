package X;

import Y.ACallableS401S0100000_14;
import com.bytedance.android.ec.hybrid.ECHybrid;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostABService;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostService;
import com.bytedance.android.ec.hybrid.list.ECHybridListEngine;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Single;
import io.reactivex.schedulers.Schedulers;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mqb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C585220Mqb {
    public static final int LJ;
    public final ECHybridListEngine LIZ;
    public final String LIZIZ;
    public int LIZJ;
    public int LIZLLL;

    public final void LIZ() {
        Single.fromCallable(new ACallableS401S0100000_14(this, 5)).subscribeOn(Schedulers.single()).subscribe();
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        IHybridHostABService hostAB;
        Object value;
        Integer num = 50;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("mall_memory_check_item_interval", num)) != 0) {
            num = value;
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NBR c0nbr = C0NBR.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Key : ");
        sb.append("mall_memory_check_item_interval");
        sb.append(", Value: ");
        sb.append(num);
        ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
        LJ = num.intValue();
    }

    public C585220Mqb(ECHybridListEngine eCHybridListEngine, String pageName) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        this.LIZ = eCHybridListEngine;
        this.LIZIZ = pageName;
    }
}
