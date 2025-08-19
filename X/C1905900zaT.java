package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zaT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1905900zaT {
    public final boolean LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1905900zaT) {
            return CheckNpe.checkEqual(((C1905900zaT) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DitoViewModel$DitoTreeNodeWakeUpResult:%s,%s", LIZ());
    }

    public C1905900zaT(boolean z, String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.LIZ = z;
        this.LIZIZ = message;
    }
}
