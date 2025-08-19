package X;

import com.bytedance.creationkit.domainservice.model.MaterialFeatureBean;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ynK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1875430ynK {
    public final boolean LIZ;
    public final List<MaterialFeatureBean> LIZIZ;
    public final String LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1875430ynK) {
            return CheckNpe.checkEqual(((C1875430ynK) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MaterialFeatureWrapper:%s,%s,%s", LIZ());
    }

    public C1875430ynK(boolean z, List<MaterialFeatureBean> featureBeanList, String featureString) {
        Intrinsics.checkNotNullParameter(featureBeanList, "featureBeanList");
        Intrinsics.checkNotNullParameter(featureString, "featureString");
        this.LIZ = z;
        this.LIZIZ = featureBeanList;
        this.LIZJ = featureString;
    }
}
