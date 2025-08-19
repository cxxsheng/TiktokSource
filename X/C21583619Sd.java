package X;

import com.ss.android.ugc.aweme.feed.mensa.model.MensaFunctionType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19Sd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21583619Sd {
    public final MensaFunctionType LIZ;
    public final long LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C21583619Sd) {
            return CheckNpe.checkEqual(((C21583619Sd) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MensaFunctionClickRecord:%s,%s", LIZ());
    }

    public C21583619Sd(MensaFunctionType functionType, long j) {
        Intrinsics.checkNotNullParameter(functionType, "functionType");
        this.LIZ = functionType;
        this.LIZIZ = j;
    }
}
