package X;

import com.ss.android.ugc.aweme.bizmodule.fullfeed.api.NearbyFeedItemList;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0c3w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1001610c3w {
    public final String LIZ;
    public final long LIZIZ;
    public final NearbyFeedItemList LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1001610c3w) {
            return CheckNpe.checkEqual(((C1001610c3w) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NearbyCombineCacheData:%s,%s,%s", LIZ());
    }

    public C1001610c3w(String cityCode, long j, NearbyFeedItemList responseData) {
        Intrinsics.checkNotNullParameter(cityCode, "cityCode");
        Intrinsics.checkNotNullParameter(responseData, "responseData");
        this.LIZ = cityCode;
        this.LIZIZ = j;
        this.LIZJ = responseData;
    }
}
