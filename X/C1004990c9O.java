package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.homepage.api.data.NearbyTabDotInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0c9O, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1004990c9O {
    public final NearbyTabDotInfo LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1004990c9O) && Intrinsics.areEqual(this.LIZ, ((C1004990c9O) obj).LIZ);
    }

    public final int hashCode() {
        NearbyTabDotInfo nearbyTabDotInfo = this.LIZ;
        if (nearbyTabDotInfo == null) {
            return 0;
        }
        return nearbyTabDotInfo.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MsgReachGroupBuyClientParams(dotInfo=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1004990c9O() {
        this(null);
    }

    public C1004990c9O(NearbyTabDotInfo nearbyTabDotInfo) {
        this.LIZ = nearbyTabDotInfo;
    }
}
