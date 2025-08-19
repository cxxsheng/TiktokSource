package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12Zx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19820212Zx {
    public final InterfaceC19821612aB LIZ;
    public final InterfaceC1271790j5i LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19820212Zx) {
            return CheckNpe.checkEqual(((C19820212Zx) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InterceptBeforeShowParam:%s,%s", LIZ());
    }

    public C19820212Zx(InterfaceC19821612aB registry, InterfaceC1271790j5i interceptor) {
        Intrinsics.checkNotNullParameter(registry, "registry");
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        this.LIZ = registry;
        this.LIZIZ = interceptor;
    }
}
