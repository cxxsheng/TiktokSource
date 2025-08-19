package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10Xk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19304110Xk {
    public final C19318510bE LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("StateHandlerParam:%s", this.LIZ);
    }

    public C19304110Xk(C19318510bE rightBtnModuleParam) {
        Intrinsics.checkNotNullParameter(rightBtnModuleParam, "rightBtnModuleParam");
        this.LIZ = rightBtnModuleParam;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19304110Xk)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C19304110Xk) obj).LIZ}, new Object[]{this.LIZ});
    }
}
