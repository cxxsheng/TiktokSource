package X;

import com.bytedance.android.ec.hybrid.ECHybrid;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostABService;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostService;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.android.ec.hybrid.monitor.HybridAppInfoService;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MpQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C584490MpQ {
    public static final C584490MpQ LIZ = new C584490MpQ();

    /* JADX WARN: Multi-variable type inference failed */
    public static int LIZ(String key) {
        IHybridHostABService hostAB;
        Object value;
        IHybridHostABService hostAB2;
        Object value2;
        Intrinsics.checkNotNullParameter(key, "key");
        String appId = HybridAppInfoService.INSTANCE.getAppId();
        if (appId != null && (Intrinsics.areEqual(appId, "1128") || Intrinsics.areEqual(appId, "2329"))) {
            Integer num = 1;
            IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
            if (iHybridHostServiceObtainECHostService != null && (hostAB2 = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value2 = hostAB2.getValue(key, num)) != 0) {
                num = value2;
            }
            Lazy lazy = ECMallLogUtil.LIZ;
            C0NBR c0nbr = C0NBR.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Key : ");
            sb.append(key);
            sb.append(", Value: ");
            sb.append(num);
            ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
            return num.intValue();
        }
        Integer num2 = 0;
        IHybridHostService iHybridHostServiceObtainECHostService2 = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService2 != null && (hostAB = iHybridHostServiceObtainECHostService2.getHostAB()) != null && (value = hostAB.getValue(key, num2)) != 0) {
            num2 = value;
        }
        Lazy lazy2 = ECMallLogUtil.LIZ;
        C0NBR c0nbr2 = C0NBR.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Key : ");
        sb2.append(key);
        sb2.append(", Value: ");
        sb2.append(num2);
        ECMallLogUtil.LIZLLL(c0nbr2, StringBuilderCache.release(sb2));
        return num2.intValue();
    }
}
