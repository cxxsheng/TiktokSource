package X;

import com.ss.android.ugc.aweme.services.social.memories.sharememories.Memory;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0m6Z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1387640m6Z {
    public final InterfaceC1387650m6a<? extends Memory> LIZ;
    public boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1387640m6Z) {
            return CheckNpe.checkEqual(((C1387640m6Z) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RangeDataOfferManager$OfferData:%s,%s", LIZ());
    }

    public C1387640m6Z(InterfaceC1387650m6a offer) {
        Intrinsics.checkNotNullParameter(offer, "offer");
        this.LIZ = offer;
        this.LIZIZ = true;
    }
}
