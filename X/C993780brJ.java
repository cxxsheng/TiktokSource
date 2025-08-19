package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0brJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C993780brJ {
    public final String LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C993780brJ) {
            return CheckNpe.checkEqual(((C993780brJ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ErrorWrapper:%s,%s", LIZ());
    }

    public C993780brJ(String errorMsg, String errorCode) {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        this.LIZ = errorMsg;
        this.LIZIZ = errorCode;
    }
}
