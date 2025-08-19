package X;

import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LRS, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LRS {
    public final NearbyC2CardData LIZ;
    public final int LIZIZ;
    public final int LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0LRS) {
            return CheckNpe.checkEqual(((C0LRS) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NearbyInsertCardData:%s,%s,%s", LIZ());
    }

    public C0LRS(NearbyC2CardData waitToInsertCardData, int i, int i2) {
        Intrinsics.checkNotNullParameter(waitToInsertCardData, "waitToInsertCardData");
        this.LIZ = waitToInsertCardData;
        this.LIZIZ = i;
        this.LIZJ = i2;
    }
}
