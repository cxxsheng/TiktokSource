package X;

import com.ss.android.ugc.aweme.xtab.newtab.viewmodel.RequestSourceType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aII, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C933630aII {
    public final RequestSourceType LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C933630aII) {
            return CheckNpe.checkEqual(((C933630aII) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SplitRefreshDataStatusResult:%s,%s,%s", LIZ());
    }

    public C933630aII(RequestSourceType requestSourceType, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(requestSourceType, "requestSourceType");
        this.LIZ = requestSourceType;
        this.LIZIZ = z;
        this.LIZJ = z2;
    }
}
