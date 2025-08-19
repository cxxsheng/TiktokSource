package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Cke, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2243451Cke {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2243451Cke) {
            return CheckNpe.checkEqual(((C2243451Cke) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RegistryMsg:%s,%s,%s,%s", LIZ());
    }

    public C2243451Cke(String registryTaskId, String componentId, String triggerIdentify, int i) {
        Intrinsics.checkNotNullParameter(registryTaskId, "registryTaskId");
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(triggerIdentify, "triggerIdentify");
        this.LIZ = registryTaskId;
        this.LIZIZ = componentId;
        this.LIZJ = triggerIdentify;
        this.LIZLLL = i;
    }
}
