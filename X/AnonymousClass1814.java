package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1814, reason: invalid class name */
/* loaded from: classes39.dex */
public final class AnonymousClass1814 {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OrderData(orderId='");
        sb.append(this.LIZ);
        sb.append("', cjMerchantId='");
        sb.append(this.LIZIZ);
        sb.append("', cjAppId='");
        sb.append(this.LIZJ);
        sb.append("', iapProductId='");
        sb.append(this.LIZLLL);
        sb.append("', sdkParam='");
        sb.append(this.LJ);
        sb.append("')");
        return StringBuilderCache.release(sb);
    }

    public AnonymousClass1814(String orderId, String cjMerchantId, String cjAppId, String iapProductId, String sdkParam) {
        Intrinsics.checkNotNullParameter(orderId, "orderId");
        Intrinsics.checkNotNullParameter(cjMerchantId, "cjMerchantId");
        Intrinsics.checkNotNullParameter(cjAppId, "cjAppId");
        Intrinsics.checkNotNullParameter(iapProductId, "iapProductId");
        Intrinsics.checkNotNullParameter(sdkParam, "sdkParam");
        this.LIZ = orderId;
        this.LIZIZ = cjMerchantId;
        this.LIZJ = cjAppId;
        this.LIZLLL = iapProductId;
        this.LJ = sdkParam;
    }
}
