package X;

import com.bytedance.frameworks.baselib.netx.partner.mutable.MutableRequest;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03Ry, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C887103Ry {
    public final int LIZ;
    public final String LIZIZ;
    public final MutableRequest LIZJ;
    public final C885303Rg LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C887103Ry) {
            return CheckNpe.checkEqual(((C887103Ry) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("OnRequestData:%s,%s,%s,%s", LIZ());
    }

    public C887103Ry(int i, String pathStr, MutableRequest request, C885303Rg packTime) {
        Intrinsics.checkNotNullParameter(pathStr, "pathStr");
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(packTime, "packTime");
        this.LIZ = i;
        this.LIZIZ = pathStr;
        this.LIZJ = request;
        this.LIZLLL = packTime;
    }
}
