package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.083I, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C083I {
    public final Function0<Boolean> LIZ;
    public final Function0<List<String>> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C083I) {
            return CheckNpe.checkEqual(((C083I) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InpaintingWaitAllReadyInput:%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C083I(Function0<Boolean> isSecurityPass, Function0<? extends List<String>> outputPaths) {
        Intrinsics.checkNotNullParameter(isSecurityPass, "isSecurityPass");
        Intrinsics.checkNotNullParameter(outputPaths, "outputPaths");
        this.LIZ = isSecurityPass;
        this.LIZIZ = outputPaths;
    }
}
