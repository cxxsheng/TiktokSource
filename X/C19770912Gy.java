package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12Gy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19770912Gy {
    public final boolean LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final C19770812Gx LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19770912Gy) {
            return CheckNpe.checkEqual(((C19770912Gy) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("UpdateDialogPopViewConfig:%s,%s,%s,%s", LIZ());
    }

    public C19770912Gy(boolean z, int i, String enterFrom, C19770812Gx updateDialogManager) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(updateDialogManager, "updateDialogManager");
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = enterFrom;
        this.LIZLLL = updateDialogManager;
    }
}
