package X;

import com.bytedance.android.monitorV2.hybridSetting.entity.BidInfo;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14UG, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C14UG {
    public final String LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C14UG) {
            return CheckNpe.checkEqual(((C14UG) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AbsBidFinder$BidMatchResult:%s,%s", LIZ());
    }

    public final boolean LIZIZ() {
        boolean z = false;
        if (this.LIZ.length() == 0 || Intrinsics.areEqual(this.LIZ, BidInfo.DEFAULT)) {
            z = true;
        }
        return !z;
    }

    public C14UG(String bid, String source) {
        Intrinsics.checkNotNullParameter(bid, "bid");
        Intrinsics.checkNotNullParameter(source, "source");
        this.LIZ = bid;
        this.LIZIZ = source;
    }
}
