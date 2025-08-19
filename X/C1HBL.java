package X;

import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HBL, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HBL {
    public final AbstractC478120IiF LIZ;
    public final BdpTask.Builder LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1HBL) {
            return CheckNpe.checkEqual(((C1HBL) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PopTaskBuilder:%s,%s", LIZ());
    }

    public C1HBL(AbstractC478120IiF switchType, BdpTask.Builder builder) {
        Intrinsics.checkNotNullParameter(switchType, "switchType");
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.LIZ = switchType;
        this.LIZIZ = builder;
    }
}
