package X;

import com.bytedance.live.livelink.kmp.api.base.interceptor.InterceptModule;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.HashMap;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0P2g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C642590P2g {
    public final InterceptModule LIZ;
    public final C0P4Q LIZIZ;
    public final HashMap<String, Object> LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C642590P2g) {
            return CheckNpe.checkEqual(((C642590P2g) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LinkInterceptorCall:%s,%s,%s", LIZ());
    }

    public C642590P2g(InterceptModule intcModule, C0P4Q intcStep, HashMap<String, Object> intcFunParam) {
        Intrinsics.checkNotNullParameter(intcModule, "intcModule");
        Intrinsics.checkNotNullParameter(intcStep, "intcStep");
        Intrinsics.checkNotNullParameter(intcFunParam, "intcFunParam");
        this.LIZ = intcModule;
        this.LIZIZ = intcStep;
        this.LIZJ = intcFunParam;
    }
}
