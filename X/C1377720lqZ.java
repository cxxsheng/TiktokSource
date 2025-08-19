package X;

import com.ss.android.ugc.aweme.shortvideo.aigc.model.task.AigcTaskMaterialType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lqZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1377720lqZ {
    public final String LIZ;
    public final AigcTaskMaterialType LIZIZ;
    public final boolean LIZJ;
    public final String LIZLLL;
    public final boolean LJ;
    public final String LJFF;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Boolean.valueOf(this.LIZJ), this.LIZLLL, Boolean.valueOf(this.LJ), this.LJFF};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1377720lqZ) {
            return CheckNpe.checkEqual(((C1377720lqZ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AigcTaskMaterial:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1377720lqZ(String originPath) {
        AigcTaskMaterialType materialType = AigcTaskMaterialType.TYPE_IMAGE;
        Intrinsics.checkNotNullParameter(originPath, "originPath");
        Intrinsics.checkNotNullParameter(materialType, "materialType");
        this.LIZ = originPath;
        this.LIZIZ = materialType;
        this.LIZJ = true;
        this.LIZLLL = "";
        this.LJ = true;
        this.LJFF = "";
    }
}
