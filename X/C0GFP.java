package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GFP, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GFP {
    public final Function1<String, Unit> LIZ;
    public final Function1<String, Unit> LIZIZ;
    public final Function1<Boolean, Unit> LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0GFP) {
            return CheckNpe.checkEqual(((C0GFP) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InpaintingCheckSecurityOutput:%s,%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0GFP(Function1<? super String, Unit> onLogId, Function1<? super String, Unit> onTaskId, Function1<? super Boolean, Unit> onResult) {
        Intrinsics.checkNotNullParameter(onLogId, "onLogId");
        Intrinsics.checkNotNullParameter(onTaskId, "onTaskId");
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        this.LIZ = onLogId;
        this.LIZIZ = onTaskId;
        this.LIZJ = onResult;
    }
}
