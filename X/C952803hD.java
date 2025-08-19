package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03hD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C952803hD {
    public final List<InterfaceC2211171BZg> LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("OperationSet:%s", this.LIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C952803hD(List<? extends InterfaceC2211171BZg> operations) {
        Intrinsics.checkNotNullParameter(operations, "operations");
        this.LIZ = operations;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C952803hD)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C952803hD) obj).LIZ}, new Object[]{this.LIZ});
    }
}
