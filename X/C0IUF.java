package X;

import com.bytedance.android.anniex.detect.FailureStage;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0IUF, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IUF extends C0IUD {
    public final int LIZ;
    public final String LIZIZ;
    public final FailureStage LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0IUF) {
            return CheckNpe.checkEqual(((C0IUF) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BlankCheckResult$Error:%s,%s,%s", LIZ());
    }

    public C0IUF(int i, String errorMsg, FailureStage stage) {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        Intrinsics.checkNotNullParameter(stage, "stage");
        this.LIZ = i;
        this.LIZIZ = errorMsg;
        this.LIZJ = stage;
    }
}
