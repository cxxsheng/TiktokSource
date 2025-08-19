package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantCenterText;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConfAmount;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03sp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C1024803sp {
    public CoinPendantCenterText LIZ = null;
    public float LIZIZ = 0.0f;
    public CoinPendantConfAmount LIZJ = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1024803sp)) {
            return false;
        }
        C1024803sp c1024803sp = (C1024803sp) obj;
        return Intrinsics.areEqual(this.LIZ, c1024803sp.LIZ) && Float.compare(this.LIZIZ, c1024803sp.LIZIZ) == 0 && Intrinsics.areEqual(this.LIZJ, c1024803sp.LIZJ);
    }

    public final int hashCode() {
        CoinPendantCenterText coinPendantCenterText = this.LIZ;
        int iHashCode = (((coinPendantCenterText == null ? 0 : coinPendantCenterText.hashCode()) * 31) + Float.floatToIntBits(this.LIZIZ)) * 31;
        CoinPendantConfAmount coinPendantConfAmount = this.LIZJ;
        return iHashCode + (coinPendantConfAmount != null ? coinPendantConfAmount.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WatchExperienceDataBean(centerText=");
        sb.append(this.LIZ);
        sb.append(", progress=");
        sb.append(this.LIZIZ);
        sb.append(", confAmount=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
