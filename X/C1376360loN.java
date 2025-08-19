package X;

import com.ss.android.ugc.aweme.shortvideo.aigc.model.task.AigcTaskType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0loN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1376360loN {
    public final AigcTaskType LIZ;
    public final List<C1377720lqZ> LIZIZ;
    public final AbstractC420440GTv LIZJ;
    public final C1376520lod LIZLLL;
    public final C745600T6l LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1376360loN) {
            return CheckNpe.checkEqual(((C1376360loN) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AigcTaskModel:%s,%s,%s,%s,%s", LIZ());
    }

    public C1376360loN(AigcTaskType aigcTaskType, List<C1377720lqZ> materials, AbstractC420440GTv bizModel, C1376520lod config, C745600T6l perfModel) {
        Intrinsics.checkNotNullParameter(aigcTaskType, "aigcTaskType");
        Intrinsics.checkNotNullParameter(materials, "materials");
        Intrinsics.checkNotNullParameter(bizModel, "bizModel");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(perfModel, "perfModel");
        this.LIZ = aigcTaskType;
        this.LIZIZ = materials;
        this.LIZJ = bizModel;
        this.LIZLLL = config;
        this.LJ = perfModel;
    }
}
