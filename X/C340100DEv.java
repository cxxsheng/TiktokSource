package X;

import com.bytedance.android.ec.model.response.anchorv3.MarketingBanner;
import com.bytedance.android.ec.model.response.anchorv3.MarketingTip;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DEv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C340100DEv {

    @SerializedName("marketing_banner")
    public final MarketingBanner LIZ;

    @SerializedName("marketing_tip")
    public final MarketingTip LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C340100DEv)) {
            return false;
        }
        C340100DEv c340100DEv = (C340100DEv) obj;
        return Intrinsics.areEqual(this.LIZ, c340100DEv.LIZ) && Intrinsics.areEqual(this.LIZIZ, c340100DEv.LIZIZ);
    }

    public final int hashCode() {
        MarketingBanner marketingBanner = this.LIZ;
        int iHashCode = (marketingBanner == null ? 0 : marketingBanner.hashCode()) * 31;
        MarketingTip marketingTip = this.LIZIZ;
        return iHashCode + (marketingTip != null ? marketingTip.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MemberMarketingInfo(marketingBanner=");
        sb.append(this.LIZ);
        sb.append(", marketingTip=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final MarketingBanner LIZ() {
        return this.LIZ;
    }

    public final MarketingTip LIZIZ() {
        return this.LIZIZ;
    }

    public C340100DEv() {
        this(null, null);
    }

    public C340100DEv(MarketingBanner marketingBanner, MarketingTip marketingTip) {
        this.LIZ = marketingBanner;
        this.LIZIZ = marketingTip;
    }
}
