package X;

import androidx.fragment.app.Fragment;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XEd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C849520XEd {
    public final Fragment LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public Map<String, Object> LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C849520XEd) {
            return CheckNpe.checkEqual(((C849520XEd) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SideBarEntranceContext:%s,%s,%s,%s", LIZ());
    }

    public C849520XEd(Fragment fragment, String businessId, String moduleUiType, Map<String, Object> data) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        Intrinsics.checkNotNullParameter(moduleUiType, "moduleUiType");
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZ = fragment;
        this.LIZIZ = businessId;
        this.LIZJ = moduleUiType;
        this.LIZLLL = data;
    }
}
