package X;

import com.ss.android.ugc.aweme.tools.infini.core.container.AreaPriority;
import com.ss.android.ugc.aweme.tools.infini.core.container.AreaType;
import com.ss.android.ugc.aweme.tools.infini.core.container.PermanentType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QeE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C679470QeE {
    public final AreaType LIZ;
    public final PermanentType LIZIZ;
    public final AreaPriority LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C679470QeE) {
            return CheckNpe.checkEqual(((C679470QeE) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("UIAreaInfo:%s,%s,%s", LIZ());
    }

    public C679470QeE(AreaType areaType, PermanentType permanentType, AreaPriority priority) {
        Intrinsics.checkNotNullParameter(areaType, "areaType");
        Intrinsics.checkNotNullParameter(permanentType, "permanentType");
        Intrinsics.checkNotNullParameter(priority, "priority");
        this.LIZ = areaType;
        this.LIZIZ = permanentType;
        this.LIZJ = priority;
    }
}
