package X;

import com.bytedance.locallife.tempo2.host.TempoHostDependency;
import com.bytedance.locallife.tempo2.resourceloader.Tempo2DefaultResourceLoader;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yen, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1870140yen {
    public final InterfaceC1533620pu1 LIZ;
    public final InterfaceC1870210yeu LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1870140yen) {
            return CheckNpe.checkEqual(((C1870140yen) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TempoInitConfig:%s,%s", LIZ());
    }

    public C1870140yen(Tempo2DefaultResourceLoader resourceLoader) {
        TempoHostDependency hostDependency = TempoHostDependency.LIZ;
        Intrinsics.checkNotNullParameter(resourceLoader, "resourceLoader");
        Intrinsics.checkNotNullParameter(hostDependency, "hostDependency");
        this.LIZ = resourceLoader;
        this.LIZIZ = hostDependency;
    }
}
