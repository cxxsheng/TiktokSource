package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cfV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1024900cfV {
    public final String LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1024900cfV) {
            return CheckNpe.checkEqual(((C1024900cfV) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SerializeConfig:%s,%s", LIZ());
    }

    public C1024900cfV(String filePrefix) {
        Intrinsics.checkNotNullParameter(filePrefix, "filePrefix");
        this.LIZ = "y+2X0bfqfIqkZDbYHfFiN/8XI5L6pbEB5c+baWVP2GFL6LH940HpM7zcbGmHdDg2LtpV6a/S";
        this.LIZIZ = filePrefix;
    }
}
