package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WQC, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WQC {
    public final InterfaceC2256481DDn LIZ;
    public final Object LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0WQC) {
            return CheckNpe.checkEqual(((C0WQC) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IPadDialogAdapterComponent:%s,%s", LIZ());
    }

    public C0WQC(InterfaceC2256481DDn padDialogAdapter, Object pointer) {
        Intrinsics.checkNotNullParameter(padDialogAdapter, "padDialogAdapter");
        Intrinsics.checkNotNullParameter(pointer, "pointer");
        this.LIZ = padDialogAdapter;
        this.LIZIZ = pointer;
    }
}
