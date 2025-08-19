package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.HashSet;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fmg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C404430Fmg {
    public final boolean LIZ;
    public final HashSet<String> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C404430Fmg) {
            return CheckNpe.checkEqual(((C404430Fmg) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LynxBridgeHookOpt:%s,%s", LIZ());
    }

    public C404430Fmg(HashSet whiteListJSB) {
        Intrinsics.checkNotNullParameter(whiteListJSB, "whiteListJSB");
        this.LIZ = true;
        this.LIZIZ = whiteListJSB;
    }
}
