package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10lC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19380310lC implements InterfaceC19312310aE, InterfaceC19380510lE {
    public final InterfaceC19380510lE LIZ;

    @Override // X.InterfaceC19312310aE
    public final void onDialogDismiss() {
        this.LIZ.onDialogDismiss();
    }

    @Override // X.InterfaceC19312310aE
    public final void onDialogShow() {
        this.LIZ.onDialogShow();
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("WrapperKt$unwrap$Internal:%s", this.LIZ);
    }

    public C19380310lC(C1857920yL5 real) {
        Intrinsics.checkNotNullParameter(real, "real");
        this.LIZ = real;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19380310lC)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C19380310lC) obj).LIZ}, new Object[]{this.LIZ});
    }
}
