package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10f5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19342410f5 {
    public final C19342310f4 LIZ;
    public final List<Function0<Unit>> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19342410f5) {
            return CheckNpe.checkEqual(((C19342410f5) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SyncBasicUserResult:%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C19342410f5(C19342310f4 basicUser, List<? extends Function0<Unit>> action) {
        Intrinsics.checkNotNullParameter(basicUser, "basicUser");
        Intrinsics.checkNotNullParameter(action, "action");
        this.LIZ = basicUser;
        this.LIZIZ = action;
    }
}
