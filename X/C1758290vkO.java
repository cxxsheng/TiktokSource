package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vkO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1758290vkO {
    public final String LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1758290vkO) {
            return CheckNpe.checkEqual(((C1758290vkO) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RechargeFastPayLog:%s,%s", LIZ());
    }

    public C1758290vkO() {
        this("", "");
    }

    public C1758290vkO(String isFastPay, String fastPayOpt) {
        Intrinsics.checkNotNullParameter(isFastPay, "isFastPay");
        Intrinsics.checkNotNullParameter(fastPayOpt, "fastPayOpt");
        this.LIZ = isFastPay;
        this.LIZIZ = fastPayOpt;
    }
}
