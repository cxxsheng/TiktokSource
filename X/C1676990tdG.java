package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tdG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1676990tdG {
    public final String LIZ;
    public final String LIZIZ;
    public final int LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1676990tdG) {
            return CheckNpe.checkEqual(((C1676990tdG) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SocialFetchCardParam:%s,%s,%s", LIZ());
    }

    public C1676990tdG(String businessId, String transType, int i) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        Intrinsics.checkNotNullParameter(transType, "transType");
        this.LIZ = businessId;
        this.LIZIZ = transType;
        this.LIZJ = i;
    }
}
