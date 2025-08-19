package X;

import com.bytedance.android.live.profile.event.SpreadStateType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0apr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C954440apr {
    public final SpreadStateType LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InfoSpreadState:%s", this.LIZ);
    }

    public C954440apr(SpreadStateType spreadStateType) {
        Intrinsics.checkNotNullParameter(spreadStateType, "spreadStateType");
        this.LIZ = spreadStateType;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C954440apr)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C954440apr) obj).LIZ}, new Object[]{this.LIZ});
    }
}
