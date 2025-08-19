package X;

import com.bytedance.android.live.profile.model.LifecycleStateType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UXU, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UXU {
    public final LifecycleStateType LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LifecycleState:%s", this.LIZ);
    }

    public C0UXU(LifecycleStateType stateType) {
        Intrinsics.checkNotNullParameter(stateType, "stateType");
        this.LIZ = stateType;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0UXU)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C0UXU) obj).LIZ}, new Object[]{this.LIZ});
    }
}
