package X;

import androidx.fragment.app.Fragment;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XX2, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XX2 {
    public final Fragment LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final Map<String, Object> LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0XX2) {
            return CheckNpe.checkEqual(((C0XX2) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("HomePageControllerCellContext:%s,%s,%s,%s,%s", LIZ());
    }

    public C0XX2(Fragment fragment, String moduleType, String businessId, String businessType, Map<String, Object> data) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(moduleType, "moduleType");
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        Intrinsics.checkNotNullParameter(businessType, "businessType");
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZ = fragment;
        this.LIZIZ = moduleType;
        this.LIZJ = businessId;
        this.LIZLLL = businessType;
        this.LJ = data;
    }
}
