package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UbU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C779690UbU {
    public final boolean LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C779690UbU) {
            return CheckNpe.checkEqual(((C779690UbU) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BlockJsbCallResult:%s,%s", LIZ());
    }

    public C779690UbU(boolean z, String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.LIZ = z;
        this.LIZIZ = msg;
    }
}
