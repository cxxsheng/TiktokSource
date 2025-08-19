package X;

import com.bytedance.creationkit.domainservice.model.MaterialFeatureBean;
import com.bytedance.creationkit.jni.NPFollowShootParam;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0U82, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0U82 {
    public final boolean LIZ;
    public final NPFollowShootParam LIZIZ;
    public final MaterialFeatureBean LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0U82) {
            return CheckNpe.checkEqual(((C0U82) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FollowData:%s,%s,%s", LIZ());
    }

    public C0U82(boolean z, NPFollowShootParam followData, MaterialFeatureBean materialFeatureBean) {
        Intrinsics.checkNotNullParameter(followData, "followData");
        Intrinsics.checkNotNullParameter(materialFeatureBean, "materialFeatureBean");
        this.LIZ = z;
        this.LIZIZ = followData;
        this.LIZJ = materialFeatureBean;
    }
}
