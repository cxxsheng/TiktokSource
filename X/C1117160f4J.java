package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0f4J, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1117160f4J {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1117160f4J) {
            return CheckNpe.checkEqual(((C1117160f4J) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("XiaomiPermissionConfig:%s,%s,%s,%s", LIZ());
    }

    public C1117160f4J(String permissionDialogTitle, String permissionDialogDescription, String confirmBtnText, String cancelBtnText) {
        Intrinsics.checkNotNullParameter(permissionDialogTitle, "permissionDialogTitle");
        Intrinsics.checkNotNullParameter(permissionDialogDescription, "permissionDialogDescription");
        Intrinsics.checkNotNullParameter(confirmBtnText, "confirmBtnText");
        Intrinsics.checkNotNullParameter(cancelBtnText, "cancelBtnText");
        this.LIZ = permissionDialogTitle;
        this.LIZIZ = permissionDialogDescription;
        this.LIZJ = confirmBtnText;
        this.LIZLLL = cancelBtnText;
    }
}
