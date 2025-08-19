package X;

import android.widget.Toast;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hZI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1213250hZI {
    public final Toast LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1213250hZI) {
            return CheckNpe.checkEqual(((C1213250hZI) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ToastWrapper:%s,%s", LIZ());
    }

    public C1213250hZI(Toast toast, boolean z) {
        Intrinsics.checkNotNullParameter(toast, "toast");
        this.LIZ = toast;
        this.LIZIZ = z;
    }
}
