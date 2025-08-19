package X;

import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05Ij, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1371805Ij {
    public final String LIZ;
    public final BaseResponse LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1371805Ij) {
            return CheckNpe.checkEqual(((C1371805Ij) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DialogData:%s,%s", LIZ());
    }

    public C1371805Ij(BaseResponse data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZ = "fold_group";
        this.LIZIZ = data;
    }
}
