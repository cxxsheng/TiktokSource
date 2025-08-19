package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CLW, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CLW {
    public final C0CLV LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0CLW) {
            return CheckNpe.checkEqual(((C0CLW) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Injector:%s,%s", LIZ());
    }

    public C0CLW(C0CLV injector, boolean z) {
        Intrinsics.checkNotNullParameter(injector, "injector");
        this.LIZ = injector;
        this.LIZIZ = z;
    }
}
