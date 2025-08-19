package X;

import com.bytedance.android.live.profile.model.EnterExitStateType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0as4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C955810as4 {
    public final EnterExitStateType LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("EnterExitState:%s", this.LIZ);
    }

    public C955810as4(EnterExitStateType stateType) {
        Intrinsics.checkNotNullParameter(stateType, "stateType");
        this.LIZ = stateType;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C955810as4)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C955810as4) obj).LIZ}, new Object[]{this.LIZ});
    }
}
