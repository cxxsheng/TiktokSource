package X;

import com.bytedance.android.live.wallet.pay.iap.model.LiveIAPProductType;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IRm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2387511IRm {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final LiveIAPProductType LIZLLL;
    public final String LJ;
    public final String LJFF;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveIAPPayParams(appId='");
        sb.append(this.LIZ);
        sb.append("', merchantId='");
        sb.append(this.LIZIZ);
        sb.append("', orderId='");
        sb.append(this.LIZJ);
        sb.append("', productType=");
        sb.append(this.LIZLLL);
        sb.append(", productId='");
        sb.append(this.LJ);
        sb.append("', sdkParams='");
        sb.append(this.LJFF);
        sb.append("')");
        return StringBuilderCache.release(sb);
    }

    public C2387511IRm(String appId, String merchantId, String orderId, LiveIAPProductType productType, String productId, String sdkParams) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(merchantId, "merchantId");
        Intrinsics.checkNotNullParameter(orderId, "orderId");
        Intrinsics.checkNotNullParameter(productType, "productType");
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(sdkParams, "sdkParams");
        this.LIZ = appId;
        this.LIZIZ = merchantId;
        this.LIZJ = orderId;
        this.LIZLLL = productType;
        this.LJ = productId;
        this.LJFF = sdkParams;
    }
}
