package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TIi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C748690TIi {
    public final int LIZ;
    public final List<String> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C748690TIi) {
            return CheckNpe.checkEqual(((C748690TIi) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SocialTextSimplePermissionModel:%s,%s", LIZ());
    }

    public C748690TIi(int i, List<String> dontShareUidList) {
        Intrinsics.checkNotNullParameter(dontShareUidList, "dontShareUidList");
        this.LIZ = i;
        this.LIZIZ = dontShareUidList;
    }
}
