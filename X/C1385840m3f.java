package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0m3f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1385840m3f {
    public final C1385810m3c LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1385840m3f) {
            return CheckNpe.checkEqual(((C1385840m3f) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InfiniShowExitDialogClickActionParam:%s,%s", LIZ());
    }

    public C1385840m3f(C1385810m3c infiniReturnSheetParam, String showExitDialogClickedButtonText) {
        Intrinsics.checkNotNullParameter(infiniReturnSheetParam, "infiniReturnSheetParam");
        Intrinsics.checkNotNullParameter(showExitDialogClickedButtonText, "showExitDialogClickedButtonText");
        this.LIZ = infiniReturnSheetParam;
        this.LIZIZ = showExitDialogClickedButtonText;
    }
}
