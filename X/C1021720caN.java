package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0caN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1021720caN {
    public final AbstractC1021500ca1 LIZ;
    public C1021690caK LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1021720caN) {
            return CheckNpe.checkEqual(((C1021720caN) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DelayRequestMsg:%s,%s", LIZ());
    }

    public C1021720caN(AbstractC1021500ca1 originTrigger, C1021690caK extraMessage) {
        Intrinsics.checkNotNullParameter(originTrigger, "originTrigger");
        Intrinsics.checkNotNullParameter(extraMessage, "extraMessage");
        this.LIZ = originTrigger;
        this.LIZIZ = extraMessage;
    }
}
