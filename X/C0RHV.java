package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0RHV, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RHV extends C0RHW {
    public final boolean LIZ = true;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0RHV) {
            return CheckNpe.checkEqual(((C0RHV) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ClickStickerInterceptResult$Intercept:%s", LIZ());
    }
}
