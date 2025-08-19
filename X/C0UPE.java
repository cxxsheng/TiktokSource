package X;

import com.bytedance.android.live.ai.impl.services.scheduling.ServiceConfigurationProvider;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UPE, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UPE {
    public final Map<String, Boolean> LIZ;
    public final ServiceConfigurationProvider.ConfigSource LIZIZ;
    public final long LIZJ;

    public C0UPE() {
        throw null;
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Long.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0UPE) {
            return CheckNpe.checkEqual(((C0UPE) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ServiceConfigurationProvider$ServiceConfiguration:%s,%s,%s", LIZ());
    }

    public C0UPE(Map enabledServices, ServiceConfigurationProvider.ConfigSource source) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Intrinsics.checkNotNullParameter(enabledServices, "enabledServices");
        Intrinsics.checkNotNullParameter(source, "source");
        this.LIZ = enabledServices;
        this.LIZIZ = source;
        this.LIZJ = jCurrentTimeMillis;
    }
}
